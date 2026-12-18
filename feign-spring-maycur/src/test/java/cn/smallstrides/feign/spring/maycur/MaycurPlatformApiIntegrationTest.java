package cn.smallstrides.feign.spring.maycur;

import static org.junit.Assert.*;

import cn.smallstrides.feign.spring.EnableFeignClients;
import cn.smallstrides.feign.spring.authentication.*;
import cn.smallstrides.feign.spring.maycur.login.MaycurLoginApi;
import cn.smallstrides.feign.spring.maycur.platform.formsubtype.PlatformFormSubTypeApi;
import cn.smallstrides.feign.spring.maycur.platform.formsubtype.model.*;
import cn.smallstrides.feign.spring.maycur.platform.login.MaycurPlatformLoginApi;
import cn.smallstrides.feign.spring.maycur.platform.login.model.*;
import cn.smallstrides.feign.spring.maycur.thirdparty.ThirdPartyPlatformApi;
import com.fasterxml.jackson.databind.*;
import com.sun.net.httpserver.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.MapPropertySource;

/**
 * Verifies platform and enterprise credentials stay isolated across container-created proxies.
 *
 * @author smallstrides
 */
public class MaycurPlatformApiIntegrationTest {
  private final ObjectMapper mapper = new ObjectMapper();
  private HttpServer enterpriseServer;
  private HttpServer platformServer;
  private AnnotationConfigApplicationContext context;
  private final AtomicInteger enterpriseLogins = new AtomicInteger();
  private final AtomicInteger platformLogins = new AtomicInteger();
  private final AtomicInteger platformQueries = new AtomicInteger();
  private volatile JsonNode authorizeBody;
  private volatile JsonNode queryBody;
  private volatile String enterpriseTokenHeader;
  private volatile String platformTokenHeader;
  private volatile String platformEnterpriseHeader;
  private volatile String platformLoginTokenHeader;
  private volatile String authorizeResponse =
      "{\"response_code\":0,\"response_message\":null,\"data\":{\"platform_code\":\"platform-test\",\"access_token\":\"platform-token\",\"refresh_token\":\"platform-refresh\"}}";
  private volatile String queryResponse =
      "{\"code\":\"ACK\",\"message\":null,\"data\":{\"hasNextPage\":false,\"list\":[{\"code\":\"FT-LOCAL\",\"bizCode\":\"FORM-LOCAL\",\"referenceFormCode\":\"REF-LOCAL\",\"nameZh\":\"Local"
          + " form\",\"nameEn\":\"Local form\",\"formType\":\"REIMBURSE\",\"categoryName\":\"Local"
          + " category\"}]}}";
  private volatile int authorizeStatus = 200;

  /** Starts independent loopback service origins with synthetic accounts. */
  @Before
  public void start() throws Exception {
    enterpriseServer = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    platformServer = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    enterpriseServer.createContext(
        "/api/openapi/auth/login",
        exchange -> {
          enterpriseLogins.incrementAndGet();
          reply(
              exchange,
              200,
              "{\"code\":\"ACK\",\"data\":{\"entCode\":\"enterprise-test\",\"tokenId\":\"enterprise-token\"}}");
        });
    enterpriseServer.createContext(
        "/api/openapi/platform/list",
        exchange -> {
          enterpriseTokenHeader = exchange.getRequestHeaders().getFirst("tokenId");
          reply(exchange, 200, "{\"code\":\"ACK\",\"data\":[]}");
        });
    platformServer.createContext(
        "/api/platform/auth/authorize",
        exchange -> {
          platformLogins.incrementAndGet();
          platformLoginTokenHeader = exchange.getRequestHeaders().getFirst("tokenId");
          authorizeBody = mapper.readTree(exchange.getRequestBody());
          reply(exchange, authorizeStatus, authorizeResponse);
        });
    platformServer.createContext(
        "/api/platform/formSubType/query",
        exchange -> {
          platformQueries.incrementAndGet();
          platformTokenHeader = exchange.getRequestHeaders().getFirst("tokenId");
          platformEnterpriseHeader = exchange.getRequestHeaders().getFirst("entCode");
          queryBody = mapper.readTree(exchange.getRequestBody());
          reply(exchange, 200, queryResponse);
        });
    enterpriseServer.start();
    platformServer.start();
    context = new AnnotationConfigApplicationContext();
    Map<String, Object> settings = new HashMap<>();
    settings.put("maycur.enable", true);
    settings.put("maycur.platform.enable", true);
    settings.put("maycur.base-url", origin(enterpriseServer));
    settings.put("maycur.platform.base-url", origin(platformServer));
    context.getEnvironment().getPropertySources().addFirst(new MapPropertySource("test", settings));
    context.registerBean(
        MaycurProperties.class,
        () ->
            new MaycurProperties() {
              public String configNo() {
                return "same-number";
              }

              public String appCode() {
                return "enterprise-code";
              }

              public String appSecret() {
                return "enterprise-secret";
              }
            });
    context.registerBean(MaycurPlatformProperties.class, () -> properties(Duration.ofMinutes(30)));
    context.register(Clients.class);
    context.refresh();
  }

  /** Releases client contexts before their local service endpoints. */
  @After
  public void stop() {
    if (context != null) context.close();
    if (enterpriseServer != null) enterpriseServer.stop(0);
    if (platformServer != null) platformServer.stop(0);
  }

  /** Different auth families with the same config number must keep separate tokens and origins. */
  @Test
  public void platformQueryAndEnterpriseCallsKeepSeparateCredentials() {
    ThirdPartyPlatformApi enterprise = context.getBean(ThirdPartyPlatformApi.class);
    PlatformFormSubTypeApi platform = context.getBean(PlatformFormSubTypeApi.class);
    enterprise.listPlatforms();
    PlatformFormSubTypeResponse response = platform.query(request("ENT-PLATFORM"));
    platform.query(request("ANOTHER-ENT"));
    enterprise.listPlatforms();
    assertEquals(1, enterpriseLogins.get());
    assertEquals(1, platformLogins.get());
    assertEquals("enterprise-token", enterpriseTokenHeader);
    assertEquals("platform-token", platformTokenHeader);
    assertEquals("ANOTHER-ENT", platformEnterpriseHeader);
    assertEquals("ANOTHER-ENT", queryBody.path("entCode").asText());
    assertNull(platformLoginTokenHeader);
    assertEquals("platform-test", authorizeBody.path("platform_code").asText());
    assertFalse(authorizeBody.has("appCode"));
    assertEquals("FORM-LOCAL", response.getData().getList().get(0).getBizCode());
    assertEquals("REF-LOCAL", response.getData().getList().get(0).getReferenceFormCode());
    assertEquals("Local form", response.getData().getList().get(0).getNameEn());
    assertEquals("Local category", response.getData().getList().get(0).getCategoryName());
  }

  /**
   * A worked signature vector verifies platform_code and timestamp use the documented algorithm.
   */
  @Test
  public void platformSignatureAndExplicitLifetimeAreCorrect() {
    MutableClock clock = new MutableClock();
    MaycurPlatformAuthenticationTokenStrategy strategy =
        new MaycurPlatformAuthenticationTokenStrategy(
            context.getBean(MaycurPlatformLoginApi.class), clock);
    DefaultAuthenticationTokenManager manager =
        new DefaultAuthenticationTokenManager(
            Collections.singletonMap("maycur-platform", strategy));
    MaycurPlatformProperties properties = properties(Duration.ofMinutes(2));
    AuthenticationToken first = manager.authenticationCredential(properties);
    assertEquals(
        "b7ecbbbecfa979c52583e33d24df34359923bb38fafdd013756c1533d9a845dd",
        authorizeBody.path("signature").asText());
    assertEquals(1700000000000L, authorizeBody.path("timestamp").asLong());
    assertSame(first, manager.authenticationCredential(properties));
    clock.now = clock.now.plusSeconds(60);
    assertFalse(first.checkValid());
    AuthenticationToken refreshed = manager.authenticationCredential(properties);
    assertNotSame(first, refreshed);
    assertEquals(2, platformLogins.get());
    assertEquals(0, enterpriseLogins.get());
  }

  /** Platform authorization errors use numeric codes and must never reach the business endpoint. */
  @Test
  public void platformAuthorizationFailureDoesNotQuery() {
    authorizeResponse =
        "{\"response_code\":1003,\"response_message\":\"signature invalid\",\"data\":null}";
    MaycurException error =
        assertThrows(
            MaycurException.class,
            () -> context.getBean(PlatformFormSubTypeApi.class).query(request("ENT")));
    assertEquals("PLATFORM_AUTH_1003", error.getCode());
    assertEquals("signature invalid", error.getDetails().path("response_message").asText());
    assertFalse(error.getDetails().has("data"));
    assertEquals(1, platformLogins.get());
    assertEquals(0, platformQueries.get());
  }

  /** Business NACK remains distinct from numeric authorization errors. */
  @Test
  public void platformQueryFailurePreservesBusinessEnvelope() {
    queryResponse = "{\"code\":\"NACK\",\"message\":\"employee unavailable\",\"data\":null}";
    MaycurException error =
        assertThrows(
            MaycurException.class,
            () -> context.getBean(PlatformFormSubTypeApi.class).query(request("ENT")));
    assertEquals("NACK", error.getCode());
    assertEquals("employee unavailable", error.getDetails().path("message").asText());
    assertEquals(1, platformLogins.get());
    assertEquals(1, platformQueries.get());
  }

  /** Missing required identifiers are rejected before fetching an access token. */
  @Test
  public void invalidPlatformQueryDoesNotAuthenticate() {
    PlatformFormSubTypeRequest request = request(" ");
    assertThrows(
        IllegalArgumentException.class,
        () -> context.getBean(PlatformFormSubTypeApi.class).query(request));
    request.setEntCode("ENT");
    request.setEmployeeId(null);
    assertThrows(
        IllegalArgumentException.class,
        () -> context.getBean(PlatformFormSubTypeApi.class).query(request));
    assertEquals(0, platformLogins.get());
    assertEquals(0, platformQueries.get());
  }

  /** Optional fields stay absent; this endpoint does not document a maximum page size. */
  @Test
  public void platformOptionalFieldsAndLargePageSizeArePreserved() {
    PlatformFormSubTypeApi api = context.getBean(PlatformFormSubTypeApi.class);
    api.query(request("ENT"));
    assertFalse(queryBody.has("pageNo"));
    assertFalse(queryBody.has("pageSize"));
    assertFalse(queryBody.has("formType"));
    PlatformFormSubTypeRequest request = request("ENT");
    request.setPageNo(2);
    request.setPageSize(201);
    request.setFormType("REIMBURSE");
    api.query(request);
    assertEquals(2, queryBody.path("pageNo").asInt());
    assertEquals(201, queryBody.path("pageSize").asInt());
    assertEquals("REIMBURSE", queryBody.path("formType").asText());
  }

  /** Opaque tokens without an explicit lifetime are not cached with a fabricated TTL. */
  @Test
  public void opaquePlatformTokenRequiresExplicitLifetime() {
    MaycurPlatformAuthenticationTokenStrategy strategy =
        new MaycurPlatformAuthenticationTokenStrategy(
            context.getBean(MaycurPlatformLoginApi.class), Clock.systemUTC());
    assertEquals(
        "PLATFORM_TOKEN_LIFETIME_REQUIRED",
        assertThrows(
                MaycurException.class, () -> strategy.authenticationCredential(properties(null)))
            .getCode());
  }

  /** Actual returned JWT exp is used only for cache scheduling when no lifetime was configured. */
  @Test
  public void jwtExpirationProvidesCacheBoundary() throws Exception {
    MutableClock clock = new MutableClock();
    String payload =
        Base64.getUrlEncoder()
            .withoutPadding()
            .encodeToString("{\"exp\":1700000120}".getBytes(StandardCharsets.UTF_8));
    String token = "eyJhbGciOiJub25lIn0." + payload + ".synthetic";
    authorizeResponse =
        "{\"response_code\":0,\"data\":{\"platform_code\":\"platform-test\",\"access_token\":\""
            + token
            + "\",\"refresh_token\":\"local-refresh\"}}";
    MaycurPlatformAuthenticationTokenStrategy strategy =
        new MaycurPlatformAuthenticationTokenStrategy(
            context.getBean(MaycurPlatformLoginApi.class), clock);
    AuthenticationToken acquired = strategy.authenticationCredential(properties(null));
    assertTrue(acquired.checkValid());
    clock.now = clock.now.plusSeconds(60);
    assertFalse(acquired.checkValid());
  }

  /** Direct login callers retain both the example and conflicting linked-table token fields. */
  @Test
  public void directPlatformLoginRetainsCompleteResponse() {
    authorizeResponse =
        "{\"response_code\":0,\"response_message\":null,\"data\":{\"platform_code\":\"platform-test\",\"access_token\":\"platform-token\",\"refresh_token\":\"platform-refresh\",\"response_message\":\"legacy-refresh\"}}";
    PlatformAuthorizeRequest request = new PlatformAuthorizeRequest();
    request.setPlatformCode("platform-test");
    request.setSignature("synthetic-signature");
    request.setTimestamp(1700000000000L);
    PlatformAuthorizeResponse response =
        context.getBean(MaycurPlatformLoginApi.class).authorize(request);
    assertEquals(Integer.valueOf(0), response.getResponseCode());
    assertNull(response.getResponseMessage());
    assertEquals("platform-test", response.getData().getPlatformCode());
    assertEquals("platform-token", response.getData().getAccessToken());
    assertEquals("platform-refresh", response.getData().getRefreshToken());
    assertEquals("legacy-refresh", response.getData().getLegacyResponseMessage());
  }

  /** Server failure during platform authorization is reported once with its own stage label. */
  @Test
  public void platformLoginHttpFailureIsNotRetried() {
    authorizeStatus = 503;
    assertEquals(
        "PLATFORM_LOGIN_HTTP_503",
        assertThrows(
                MaycurException.class,
                () -> context.getBean(PlatformFormSubTypeApi.class).query(request("ENT")))
            .getCode());
    assertEquals(1, platformLogins.get());
    assertEquals(0, platformQueries.get());
  }

  /** Platform credentials and signatures are masked while the actual request remains unchanged. */
  @Test
  public void platformFullLoggingRedactsAllCredentialForms() {
    authorizeResponse =
        "{\"response_code\":0,\"data\":{\"platform_code\":\"platform-test\",\"access_token\":\"platform-token\",\"refresh_token\":\"platform-refresh\",\"response_message\":\"legacy-refresh\"}}";
    context
        .getEnvironment()
        .getPropertySources()
        .addFirst(
            new MapPropertySource(
                "logging", Collections.singletonMap("maycur.logging.level", "FULL")));
    ch.qos.logback.classic.Logger logger =
        (ch.qos.logback.classic.Logger)
            org.slf4j.LoggerFactory.getLogger(MaycurSlf4jLogger.CATEGORY);
    ch.qos.logback.classic.Level previous = logger.getLevel();
    logger.setLevel(ch.qos.logback.classic.Level.DEBUG);
    ch.qos.logback.core.read.ListAppender<ch.qos.logback.classic.spi.ILoggingEvent> appender =
        new ch.qos.logback.core.read.ListAppender<>();
    appender.start();
    logger.addAppender(appender);
    try {
      context.getBean(PlatformFormSubTypeApi.class).query(request("ENT"));
      StringBuilder messages = new StringBuilder();
      appender.list.forEach(event -> messages.append(event.getFormattedMessage()).append('\n'));
      String output = messages.toString();
      assertTrue(output.contains("<REDACTED>"));
      assertTrue(output.contains("/api/platform/auth/authorize"));
      assertFalse(output.contains("platform-token"));
      assertFalse(output.contains("platform-refresh"));
      assertFalse(output.contains("legacy-refresh"));
      assertFalse(output.contains(authorizeBody.path("signature").asText()));
      assertEquals("platform-token", platformTokenHeader);
    } finally {
      logger.detachAppender(appender);
      appender.stop();
      logger.setLevel(previous);
    }
  }

  /** A controlled clock verifies expiry without changing application-level clock injection. */
  private static final class MutableClock extends Clock {
    private Instant now = Instant.ofEpochMilli(1700000000000L);

    @Override
    public ZoneId getZone() {
      return ZoneOffset.UTC;
    }

    @Override
    public Clock withZone(ZoneId zone) {
      return this;
    }

    @Override
    public Instant instant() {
      return now;
    }
  }

  /** Makes account lifetime explicit when the service returns an opaque access token. */
  private MaycurPlatformProperties properties(Duration lifetime) {
    return new MaycurPlatformProperties() {
      public String configNo() {
        return "same-number";
      }

      public String platformCode() {
        return "platform-test";
      }

      public String platformSecret() {
        return "platform-secret";
      }

      public Duration accessTokenLifetime() {
        return lifetime;
      }
    };
  }

  /** Creates the smallest valid platform form-subtype query. */
  private PlatformFormSubTypeRequest request(String enterprise) {
    PlatformFormSubTypeRequest request = new PlatformFormSubTypeRequest();
    request.setEntCode(enterprise);
    request.setEmployeeId("employee-test");
    return request;
  }

  /** Sends a JSON response with a deliberately nonstandard media type. */
  private void reply(HttpExchange exchange, int status, String body) throws java.io.IOException {
    byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
    exchange
        .getResponseHeaders()
        .set(
            "Content-Type",
            exchange.getRequestURI().getPath().equals("/api/openapi/auth/login")
                ? "application/json"
                : "text/plain;charset=UTF-8");
    exchange.sendResponseHeaders(status, bytes.length);
    exchange.getResponseBody().write(bytes);
    exchange.close();
  }

  /** Returns a loopback origin owned by this test. */
  private String origin(HttpServer server) {
    return "http://127.0.0.1:" + server.getAddress().getPort();
  }

  /** Registers both auth families through their actual declarative interfaces. */
  @EnableFeignClients(
      clients = {
        MaycurLoginApi.class,
        ThirdPartyPlatformApi.class,
        MaycurPlatformLoginApi.class,
        PlatformFormSubTypeApi.class
      })
  static class Clients {}
}
