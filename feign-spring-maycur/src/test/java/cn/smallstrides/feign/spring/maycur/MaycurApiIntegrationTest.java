package cn.smallstrides.feign.spring.maycur;

import static org.junit.Assert.*;

import cn.smallstrides.feign.spring.maycur.login.MaycurLoginApi;
import cn.smallstrides.feign.spring.maycur.reimburse.ReimburseImportApi;
import cn.smallstrides.feign.spring.maycur.reimburse.model.*;
import cn.smallstrides.feign.spring.maycur.reimburse.model.CollectionSchedule;
import cn.smallstrides.feign.spring.maycur.reimburse.model.PayerAccount;
import cn.smallstrides.feign.spring.maycur.reimburse.model.ReimburseImportRequest;
import cn.smallstrides.feign.spring.maycur.reimburse.model.ReimburseImportResponse;
import cn.smallstrides.feign.spring.maycur.sign.SmartSignQueryApi;
import cn.smallstrides.feign.spring.maycur.sign.model.*;
import cn.smallstrides.feign.spring.maycur.sign.model.SmartSignQueryRequest;
import cn.smallstrides.feign.spring.maycur.sign.model.SmartSignQueryResponse;
import cn.smallstrides.feign.spring.maycur.thirdparty.ThirdPartyPlatformApi;
import cn.smallstrides.feign.spring.maycur.thirdparty.model.ThirdPartyPlatformResponse;
import com.fasterxml.jackson.databind.*;
import com.sun.net.httpserver.HttpServer;
import feign.Client;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.*;

/**
 * Exercises authentication and reimbursement over local HTTP, without cloud credentials.
 *
 * @author smallstrides
 */
public class MaycurApiIntegrationTest {
  private final ObjectMapper json = new ObjectMapper();
  private String loggingLevel = "NONE";
  private HttpServer server;
  private final AtomicInteger platformCalls = new AtomicInteger();
  private volatile String platformMethod;
  private volatile String platformBody;
  private volatile String platformEnterprise;
  private volatile String platformToken;
  private volatile int platformStatus = 200;
  private volatile String platformResponse =
      "{\"code\":\"ACK\",\"message\":null,\"messageCode\":null,\"errorCode\":null,\"success\":true,\"data\":[{\"code\":\"synthetic-platform\",\"name\":\"Local"
          + " platform\"}]}";

  private final AtomicInteger queries = new AtomicInteger();
  private volatile JsonNode queryBody;
  private String queryContentType = "application/json";
  private volatile String queryResponse =
      "{\"code\":\"ACK\",\"message\":\"ok\",\"errorCode\":\"\",\"data\":{\"hasNextPage\":true,\"list\":[{\"formCode\":\"signed-test\",\"submittedAt\":\"2026-05-10"
          + " 16:00:00\",\"signCompleteAt\":1778374832400}]}}";

  private ExecutorService serverExecutor;
  private String baseUrl;
  private final AtomicInteger inheritedLoginCalls = new AtomicInteger();
  private final AtomicInteger inheritedBusinessCalls = new AtomicInteger();
  private final AtomicInteger logins = new AtomicInteger();
  private final AtomicInteger imports = new AtomicInteger();
  private final List<JsonNode> bodies = Collections.synchronizedList(new ArrayList<>());
  private volatile String loginResponse =
      "{\"code\":\"ACK\",\"data\":{\"entCode\":\"test-ent\",\"tokenId\":\"test-token\"}}";
  private volatile String importResponse =
      "{\"code\":\"ACK\",\"success\":true,\"data\":\"FORM-TEST\"}";
  private volatile int importStatus = 200;
  private volatile int loginStatus = 200;
  private volatile String loginTokenHeader;
  private volatile String enterpriseHeader;
  private volatile String tokenHeader;
  private final MutableClock clock = new MutableClock();

  /** Starts a loopback server recording login bodies and business authentication headers. */
  @Before
  public void startServer() throws Exception {
    server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    serverExecutor = Executors.newCachedThreadPool();
    server.setExecutor(serverExecutor);
    server.createContext(
        "/api/openapi/auth/login",
        exchange -> {
          logins.incrementAndGet();
          loginTokenHeader = exchange.getRequestHeaders().getFirst("tokenId");
          bodies.add(json.readTree(exchange.getRequestBody()));
          byte[] bytes = loginResponse.getBytes(StandardCharsets.UTF_8);
          exchange.getResponseHeaders().set("Content-Type", "application/json");
          exchange.sendResponseHeaders(loginStatus, bytes.length);
          exchange.getResponseBody().write(bytes);
          exchange.close();
        });
    server.createContext(
        "/api/openapi/receive/reimburse",
        exchange -> {
          imports.incrementAndGet();
          enterpriseHeader = exchange.getRequestHeaders().getFirst("entCode");
          tokenHeader = exchange.getRequestHeaders().getFirst("tokenId");
          bodies.add(json.readTree(exchange.getRequestBody()));
          byte[] bytes = importResponse.getBytes(StandardCharsets.UTF_8);
          exchange.getResponseHeaders().set("Content-Type", "application/json");
          exchange.sendResponseHeaders(importStatus, bytes.length);
          exchange.getResponseBody().write(bytes);
          exchange.close();
        });
    server.createContext(
        "/api/openapi/sign/query/completed",
        exchange -> {
          queries.incrementAndGet();
          queryBody = json.readTree(exchange.getRequestBody());
          enterpriseHeader = exchange.getRequestHeaders().getFirst("entCode");
          tokenHeader = exchange.getRequestHeaders().getFirst("tokenId");
          byte[] bytes = queryResponse.getBytes(StandardCharsets.UTF_8);
          exchange.getResponseHeaders().set("Content-Type", queryContentType);
          exchange.sendResponseHeaders(200, bytes.length);
          exchange.getResponseBody().write(bytes);
          exchange.close();
        });
    server.createContext(
        "/api/openapi/platform/list",
        exchange -> {
          platformCalls.incrementAndGet();
          platformMethod = exchange.getRequestMethod();
          platformBody =
              new String(feign.Util.toByteArray(exchange.getRequestBody()), StandardCharsets.UTF_8);
          platformEnterprise = exchange.getRequestHeaders().getFirst("entCode");
          platformToken = exchange.getRequestHeaders().getFirst("tokenId");
          byte[] bytes = platformResponse.getBytes(StandardCharsets.UTF_8);
          exchange.getResponseHeaders().set("Content-Type", "text/plain;charset=UTF-8");
          exchange.sendResponseHeaders(platformStatus, bytes.length);
          exchange.getResponseBody().write(bytes);
          exchange.close();
        });
    server.start();
    baseUrl = "http://127.0.0.1:" + server.getAddress().getPort();
  }

  /** Releases all local sockets and worker threads even after failed assertions. */
  @After
  public void stopServer() {
    contexts.forEach(
        org.springframework.context.annotation.AnnotationConfigApplicationContext::close);
    if (server != null) server.stop(0);
    if (serverExecutor != null) serverExecutor.shutdownNow();
  }

  /** Verifies signing, header isolation and reuse of the same account token. */
  @Test
  public void signsLoginAndCachesCredentials() throws Exception {
    ReimburseImportApi client = client();
    assertEquals("FORM-TEST", client.importReimburse(request()).getFormCode());
    client.importReimburse(request());
    assertEquals(1, logins.get());
    assertEquals(2, imports.get());
    JsonNode login = bodies.get(0);
    assertEquals("test-code", login.path("appCode").asText());
    assertTrue(Math.abs(System.currentTimeMillis() - login.path("timestamp").asLong()) < 5000);
    byte[] digest =
        MessageDigest.getInstance("SHA-256")
            .digest(
                ("test-secret:test-code:" + login.path("timestamp").asLong())
                    .getBytes(StandardCharsets.UTF_8));
    StringBuilder expected = new StringBuilder();
    for (byte b : digest) expected.append(String.format(Locale.ROOT, "%02x", b & 255));
    assertEquals(expected.toString(), login.path("secret").asText());
    assertNull(loginTokenHeader);
    assertEquals(0, inheritedLoginCalls.get());
    assertEquals(2, inheritedBusinessCalls.get());
    assertEquals("test-ent", enterpriseHeader);
    assertEquals("test-token", tokenHeader);
  }

  /** Accepts the flat credential form because the authentication page omits its envelope. */
  @Test
  public void acceptsFlatLoginResponse() {
    loginResponse = "{\"entCode\":\"test-ent\",\"tokenId\":\"test-token\"}";
    assertEquals("FORM-TEST", client().importReimburse(request()).getFormCode());
  }

  /** Tests expiry using a directly supplied clock, without registering a Clock bean. */
  @Test
  public void refreshesExpiredTokenUsingExplicitTestClock() {
    client();
    MaycurLoginApi login = contexts.get(contexts.size() - 1).getBean(MaycurLoginApi.class);
    MaycurAuthenticationTokenStrategy strategy =
        new MaycurAuthenticationTokenStrategy(login, clock);
    cn.smallstrides.feign.spring.authentication.DefaultAuthenticationTokenManager manager =
        new cn.smallstrides.feign.spring.authentication.DefaultAuthenticationTokenManager(
            Collections.singletonMap("maycur", strategy));
    MaycurProperties properties = properties("expiry-test");
    cn.smallstrides.feign.spring.authentication.AuthenticationToken first =
        manager.authenticationCredential(properties);
    assertTrue(first.checkValid());
    assertSame(first, manager.authenticationCredential(properties));
    assertEquals(1, logins.get());
    clock.now = clock.now.plus(Duration.ofMinutes(29));
    assertFalse(first.checkValid());
    loginResponse =
        "{\"code\":\"200\",\"data\":{\"entCode\":\"test-ent\",\"tokenId\":\"replacement\"}}";
    cn.smallstrides.feign.spring.authentication.AuthenticationToken refreshed =
        manager.authenticationCredential(properties);
    assertNotSame(first, refreshed);
    assertEquals("replacement", refreshed.credentials().credentials());
    assertEquals(2, logins.get());
    assertEquals(0, imports.get());
  }

  /** Preserves detailed budget failures even though HTTP transport succeeded. */
  @Test
  public void preservesBusinessFailureDetails() {
    importResponse =
        "{\"code\":\"NACK\",\"success\":false,\"message\":\"validation"
            + " failed\",\"data\":[{\"level\":\"ERROR\",\"ruleClassify\":\"BUDGET_MATCH\",\"needReason\":false}]}";
    MaycurException error =
        assertThrows(MaycurException.class, () -> client().importReimburse(request()));
    assertEquals("NACK", error.getCode());
    assertEquals(
        "BUDGET_MATCH", error.getDetails().path("data").get(0).path("ruleClassify").asText());
    ((com.fasterxml.jackson.databind.node.ObjectNode) error.getDetails()).put("code", "changed");
    assertEquals("NACK", error.getDetails().path("code").asText());
    assertFalse(error.getMessage().contains("validation failed"));
    assertEquals(1, imports.get());
  }

  /** Rejects a nominal ACK without a valid success flag and form code. */
  @Test
  public void rejectsMalformedSuccess() {
    importResponse = "{\"code\":\"ACK\",\"success\":true,\"data\":{}}";
    assertEquals(
        "INVALID_RESPONSE",
        assertThrows(MaycurException.class, () -> client().importReimburse(request())).getCode());
  }

  /** A server error must result in one import attempt, never an automatic replay. */
  @Test
  public void doesNotRetryServerFailure() {
    importStatus = 503;
    assertEquals(
        "HTTP_503",
        assertThrows(MaycurException.class, () -> client().importReimburse(request())).getCode());
    assertEquals(1, imports.get());
  }

  /** An unauthorized business result is not replayed or followed by another login. */
  @Test
  public void doesNotRetryRejectedToken() {
    importStatus = 401;
    assertThrows(MaycurException.class, () -> client().importReimburse(request()));
    assertEquals(1, logins.get());
    assertEquals(1, imports.get());
  }

  /** Login failure prevents import, and a later caller can retry acquisition. */
  @Test
  public void loginFailureIsNotCached() {
    ReimburseImportApi client = client();
    loginResponse = "{\"code\":\"NACK\",\"success\":false}";
    assertThrows(MaycurException.class, () -> client.importReimburse(request()));
    assertEquals(0, imports.get());
    loginResponse = "{\"entCode\":\"test-ent\",\"tokenId\":\"test-token\"}";
    client.importReimburse(request());
    assertEquals(2, logins.get());
    assertEquals(1, imports.get());
  }

  /** HTTP login failures must not trigger an import or repeated login attempts. */
  @Test
  public void loginHttpFailureIsNotRetried() {
    loginStatus = 503;
    assertThrows(MaycurException.class, () -> client().importReimburse(request()));
    assertEquals(1, logins.get());
    assertEquals(0, imports.get());
  }

  /** Missing credentials are rejected before any business request is sent. */
  @Test
  public void rejectsIncompleteLogin() {
    loginResponse = "{\"data\":{\"entCode\":\"test-ent\"}}";
    assertThrows(MaycurException.class, () -> client().importReimburse(request()));
    assertEquals(0, imports.get());
  }

  /** Concurrent business calls for one client share one successful login. */
  @Test
  public void concurrentImportsShareLogin() throws Exception {
    ReimburseImportApi client = client();
    ExecutorService executor = Executors.newFixedThreadPool(6);
    CountDownLatch start = new CountDownLatch(1);
    try {
      List<Future<ReimburseImportResponse>> futures = new ArrayList<>();
      for (int i = 0; i < 6; i++)
        futures.add(
            executor.submit(
                () -> {
                  if (!start.await(5, TimeUnit.SECONDS))
                    throw new AssertionError("start timed out");
                  return client.importReimburse(request());
                }));
      start.countDown();
      for (Future<ReimburseImportResponse> f : futures)
        assertEquals("FORM-TEST", f.get(10, TimeUnit.SECONDS).getFormCode());
      assertEquals(1, logins.get());
      assertEquals(6, imports.get());
    } finally {
      start.countDown();
      executor.shutdownNow();
    }
  }

  /** Preserves nested accounts, decimal amounts, dynamic fields and explicit false flags. */
  @Test
  public void serializesNestedImportPayload() throws Exception {
    String fixture =
        "{\"formCode\":\"local-fixture\",\"reimburseName\":\"test\",\"stagingFlag\":true,\"deleteFail\":false,\"customObject\":{\"attachment\":[{\"fileKey\":\"local-file\"}],\"lines\":[{\"value\":1}]},\"collectionSchedule\":[{\"amount\":{\"amount\":12.34,\"currency\":\"CNY\"},\"payerAccount\":{\"bankAcctName\":\"test\",\"paymentType\":\"CASH\"}}],\"associatedPayableForms\":[{\"formCode\":\"payable\",\"amount\":12.34,\"currency\":\"CNY\"}],\"travelRouteList\":[{\"travelTimeRange\":{\"startDate\":{\"currentTime\":1},\"endDate\":2}}]}";
    ReimburseImportRequest request = json.readValue(fixture, ReimburseImportRequest.class);
    client().importReimburse(request);
    assertEquals(json.readTree(fixture), bodies.get(1));
    assertFalse(bodies.get(1).has("appSecret"));
    assertFalse(bodies.get(1).has("payerAccount"));
  }

  /** Conflicting account component levels fail locally before login or import. */
  @Test
  public void rejectsMutuallyExclusiveAccounts() {
    ReimburseImportRequest request = request();
    request.setPayerAccount(new PayerAccount());
    request.setCollectionSchedule(Collections.singletonList(new CollectionSchedule()));
    assertThrows(IllegalArgumentException.class, () -> client().importReimburse(request));
    assertEquals(0, logins.get());
    assertEquals(0, imports.get());
  }

  /**
   * Verifies optional Spring wiring creates one reusable client and does not authenticate early.
   */
  @Test
  public void springConfigurationCreatesLazyAuthenticatedClient() {
    try (org.springframework.context.annotation.AnnotationConfigApplicationContext context =
        new org.springframework.context.annotation.AnnotationConfigApplicationContext()) {
      Map<String, Object> values = new HashMap<>();
      values.put("maycur.base-url", baseUrl);
      values.put("maycur.app-code", "test-code");
      values.put("maycur.app-secret", "test-secret");
      context
          .getEnvironment()
          .getPropertySources()
          .addFirst(new org.springframework.core.env.MapPropertySource("test", values));
      values.put("maycur.enable", "true");
      context.registerBean(MaycurProperties.class, () -> properties("spring-test"));
      context
          .getEnvironment()
          .getPropertySources()
          .addFirst(
              new org.springframework.core.env.MapPropertySource(
                  "logging-test", Collections.singletonMap("maycur.logging.level", loggingLevel)));
      context.register(ClientRegistration.class);
      context.refresh();
      assertEquals(0, logins.get());
      MaycurLoginApi login = context.getBean(MaycurLoginApi.class);
      assertTrue(java.lang.reflect.Proxy.isProxyClass(login.getClass()));
      assertSame(login, context.getBean(MaycurLoginApi.class));
      ReimburseImportApi client = context.getBean(ReimburseImportApi.class);
      client.importReimburse(request());
      client.importReimburse(request());
      assertEquals(1, logins.get());
    }
  }

  /** Transport uncertainty during a write produces one attempt and a sanitized failure. */
  @Test
  public void doesNotRetryTransportFailure() {
    AtomicInteger writes = new AtomicInteger();
    Client delegate = new Client.Default(null, null);
    Client transport =
        (request, options) -> {
          if (request.url().endsWith("/receive/reimburse")) {
            writes.incrementAndGet();
            throw new IOException("Simulated uncertain transport result");
          }
          return delegate.execute(request, options);
        };
    ReimburseImportApi client = api(transport);
    assertThrows(MaycurException.class, () -> client.importReimburse(request()));
    assertEquals(1, writes.get());
  }

  /** Disabled integration must not require credentials or instantiate authentication beans. */
  @Test
  public void disabledConfigurationNeedsNoAccountBeans() {
    try (org.springframework.context.annotation.AnnotationConfigApplicationContext context =
        new org.springframework.context.annotation.AnnotationConfigApplicationContext()) {
      context
          .getEnvironment()
          .getPropertySources()
          .addFirst(
              new org.springframework.core.env.MapPropertySource(
                  "disabled", Collections.singletonMap("maycur.enable", "false")));
      context.register(MaycurConfiguration.class, MaycurLoginFeignConfiguration.class);
      context.refresh();
      assertTrue(context.getBeansOfType(MaycurAuthRequestInterceptor.class).isEmpty());
      assertTrue(context.getBeansOfType(MaycurAuthenticationTokenStrategy.class).isEmpty());
      assertTrue(context.getBeansOfType(MaycurProperties.class).isEmpty());
    }
  }

  /** Queries flat JSON with authentication and preserves both documented timestamp shapes. */
  @Test
  public void queriesCompletedSignatures() {
    ReimburseImportApi importsApi = client();
    SmartSignQueryApi api = contexts.get(contexts.size() - 1).getBean(SmartSignQueryApi.class);
    SmartSignQueryResponse response = api.queryCompleted(signRequest());
    assertEquals("ACK", response.getCode());
    assertTrue(response.getData().getHasNextPage());
    assertEquals("signed-test", response.getData().getList().get(0).getFormCode());
    assertTrue(response.getData().getList().get(0).getSubmittedAt().isTextual());
    assertEquals(1778374832400L, response.getData().getList().get(0).getSignCompleteAt().asLong());
    assertFalse(queryBody.has("request"));
    assertEquals("1778000000000", queryBody.path("completeStartTime").asText());
    assertEquals(100, queryBody.path("length").asInt());
    assertEquals("test-ent", enterpriseHeader);
    assertEquals("test-token", tokenHeader);
    importsApi.importReimburse(request());
    assertEquals(1, logins.get());
    assertEquals(1, queries.get());
  }

  /** Empty pages do not require a success flag that is absent from the official example. */
  @Test
  public void acceptsEmptyFinalSigningPage() {
    client();
    queryResponse = "{\"code\":\"ACK\",\"data\":{\"hasNextPage\":false,\"list\":[]}}";
    SmartSignQueryResponse response =
        contexts
            .get(contexts.size() - 1)
            .getBean(SmartSignQueryApi.class)
            .queryCompleted(signRequest());
    assertFalse(response.getData().getHasNextPage());
    assertTrue(response.getData().getList().isEmpty());
  }

  /** Invalid bounds and pagination fail before login or query HTTP. */
  @Test
  public void validatesCompletedQueryBeforeAuthentication() {
    client();
    SmartSignQueryApi api = contexts.get(contexts.size() - 1).getBean(SmartSignQueryApi.class);
    SmartSignQueryRequest request = signRequest();
    request.setLength(101);
    assertThrows(IllegalArgumentException.class, () -> api.queryCompleted(request));
    request.setLength(0);
    assertThrows(IllegalArgumentException.class, () -> api.queryCompleted(request));
    request.setLength(1);
    request.setStart(-1);
    assertThrows(IllegalArgumentException.class, () -> api.queryCompleted(request));
    request.setStart(0);
    request.setCompleteEndTime(null);
    assertThrows(IllegalArgumentException.class, () -> api.queryCompleted(request));
    request.setCompleteEndTime(1L);
    assertThrows(IllegalArgumentException.class, () -> api.queryCompleted(request));
    assertEquals(0, logins.get());
    assertEquals(0, queries.get());
  }

  /** Business query failures retain their envelope without replaying the POST request. */
  @Test
  public void preservesSigningQueryFailure() {
    client();
    queryResponse = "{\"code\":\"NACK\",\"errorCode\":\"QUERY_DENIED\",\"data\":null}";
    MaycurException failure =
        assertThrows(
            MaycurException.class,
            () ->
                contexts
                    .get(contexts.size() - 1)
                    .getBean(SmartSignQueryApi.class)
                    .queryCompleted(signRequest()));
    assertEquals("QUERY_DENIED", failure.getDetails().path("errorCode").asText());
    assertEquals(1, queries.get());
  }

  /** Rejects malformed ACK pages rather than returning a misleading empty result. */
  @Test
  public void rejectsMalformedSigningQueryPage() {
    client();
    queryResponse = "{\"code\":\"ACK\",\"data\":{\"list\":[]}}";
    assertEquals(
        "INVALID_RESPONSE",
        assertThrows(
                MaycurException.class,
                () ->
                    contexts
                        .get(contexts.size() - 1)
                        .getBean(SmartSignQueryApi.class)
                        .queryCompleted(signRequest()))
            .getCode());
  }

  /** Supplies valid synthetic query bounds and maximum allowed page length. */
  private SmartSignQueryRequest signRequest() {
    SmartSignQueryRequest request = new SmartSignQueryRequest();
    request.setCompleteStartTime(1778000000000L);
    request.setCompleteEndTime(1778374832400L);
    request.setStart(0);
    request.setLength(100);
    return request;
  }

  /** Distinguishes a login HTTP 401 from a business endpoint HTTP 401 without exposing tokens. */
  @Test
  public void identifiesLoginUnauthorizedStage() {
    loginStatus = 401;
    MaycurException failure =
        assertThrows(MaycurException.class, () -> client().importReimburse(request()));
    assertEquals("LOGIN_HTTP_401", failure.getCode());
    assertEquals(1, logins.get());
    assertEquals(0, imports.get());
    assertNull(failure.getDetails());
  }

  /** FULL logs request and response JSON but preserves credentials only on the real wire. */
  @Test
  public void fullLoggingMasksCredentialsAndPreservesDecoding() {
    loginResponse =
        "{\"code\":\"ACK\",\"data\":{\"entCode\":\"test-ent\",\"tokenId\":\"test-token\",\"refreshTokenId\":\"synthetic-refresh-credential\"}}";
    loggingLevel = "full";
    ch.qos.logback.classic.Logger logger =
        (ch.qos.logback.classic.Logger)
            org.slf4j.LoggerFactory.getLogger(MaycurSlf4jLogger.CATEGORY);
    ch.qos.logback.classic.Level previous = logger.getLevel();
    ch.qos.logback.core.read.ListAppender<ch.qos.logback.classic.spi.ILoggingEvent> appender =
        new ch.qos.logback.core.read.ListAppender<>();
    appender.start();
    logger.addAppender(appender);
    logger.setLevel(ch.qos.logback.classic.Level.DEBUG);
    try {
      assertEquals("FORM-TEST", client().importReimburse(request()).getFormCode());
      StringBuilder messages = new StringBuilder();
      appender.list.forEach(event -> messages.append(event.getFormattedMessage()).append('\n'));
      String output = messages.toString();
      assertTrue(output.contains("/api/openapi/auth/login"));
      assertTrue(output.contains("/api/openapi/receive/reimburse"));
      assertTrue(output.contains("FORM-TEST"));
      assertTrue(output.contains("<REDACTED>"));
      assertFalse(output.contains("test-token"));
      assertFalse(output.contains("test-secret"));
      assertFalse(output.contains("synthetic-refresh-credential"));
      assertFalse(output.contains(bodies.get(0).path("secret").asText()));
      assertEquals("test-token", tokenHeader);
    } finally {
      logger.detachAppender(appender);
      appender.stop();
      logger.setLevel(previous);
    }
  }

  /** Both Feign detail and the backend DEBUG switch control output. */
  @Test
  public void loggingLevelsAndBackendSwitchAreRespected() {
    ch.qos.logback.classic.Logger logger =
        (ch.qos.logback.classic.Logger)
            org.slf4j.LoggerFactory.getLogger(MaycurSlf4jLogger.CATEGORY);
    ch.qos.logback.classic.Level previous = logger.getLevel();
    ch.qos.logback.core.read.ListAppender<ch.qos.logback.classic.spi.ILoggingEvent> appender =
        new ch.qos.logback.core.read.ListAppender<>();
    appender.start();
    logger.addAppender(appender);
    logger.setLevel(ch.qos.logback.classic.Level.DEBUG);
    try {
      client().importReimburse(request());
      assertTrue(appender.list.isEmpty());
      loggingLevel = "BASIC";
      client().importReimburse(request());
      assertFalse(appender.list.isEmpty());
      assertFalse(
          appender.list.stream()
              .anyMatch(event -> event.getFormattedMessage().contains("FORM-TEST")));
      appender.list.clear();
      loggingLevel = "HEADERS";
      client().importReimburse(request());
      assertTrue(
          appender.list.stream()
              .anyMatch(
                  event ->
                      event
                          .getFormattedMessage()
                          .toLowerCase(java.util.Locale.ROOT)
                          .contains("content-type")));
      assertFalse(
          appender.list.stream()
              .anyMatch(event -> event.getFormattedMessage().contains("test-token")));
      appender.list.clear();
      loggingLevel = "FULL";
      logger.setLevel(ch.qos.logback.classic.Level.INFO);
      assertEquals("FORM-TEST", client().importReimburse(request()).getFormCode());
      assertTrue(appender.list.isEmpty());
    } finally {
      logger.detachAppender(appender);
      appender.stop();
      logger.setLevel(previous);
    }
  }

  /** Valid JSON from an endpoint labelled text/plain must still decode as a query result. */
  @Test
  public void decodesJsonQueryWithTextContentType() {
    queryContentType = "text/plain;charset=UTF-8";
    client();
    SmartSignQueryResponse response =
        contexts
            .get(contexts.size() - 1)
            .getBean(SmartSignQueryApi.class)
            .queryCompleted(signRequest());
    assertEquals("ACK", response.getCode());
    assertEquals("signed-test", response.getData().getList().get(0).getFormCode());
  }

  /** Malformed payloads are classified as JSON failures rather than successful HTTP statuses. */
  @Test
  public void reportsMalformedJsonWithoutHttp200Label() {
    queryResponse = "{\"code\":\"ACK\",broken";
    client();
    MaycurException error =
        assertThrows(
            MaycurException.class,
            () ->
                contexts
                    .get(contexts.size() - 1)
                    .getBean(SmartSignQueryApi.class)
                    .queryCompleted(signRequest()));
    assertEquals("INVALID_JSON_RESPONSE", error.getCode());
    assertNull(error.getCause());
    assertNull(error.getDetails());
  }

  /** A large PageHelper-shaped response remains readable after FULL logging re-buffers it. */
  @Test
  public void decodesLargeSigningPageAfterFullLogging() throws Exception {
    com.fasterxml.jackson.databind.node.ObjectNode root = json.createObjectNode();
    root.put("code", "ACK");
    root.put("success", true);
    com.fasterxml.jackson.databind.node.ObjectNode data = root.putObject("data");
    data.put("total", 100);
    data.put("hasNextPage", true);
    data.put("pageNum", 1);
    com.fasterxml.jackson.databind.node.ArrayNode list = data.putArray("list");
    char[] padding = new char[500];
    java.util.Arrays.fill(padding, 'x');
    for (int i = 0; i < 100; i++)
      list.addObject()
          .put("formCode", "synthetic-" + i)
          .put("submittedAt", 1778000000000L)
          .put("signCompleteAt", 1778100000000L)
          .put("extension", new String(padding));
    queryResponse = root.toString();
    loggingLevel = "FULL";
    ch.qos.logback.classic.Logger logger =
        (ch.qos.logback.classic.Logger)
            org.slf4j.LoggerFactory.getLogger(MaycurSlf4jLogger.CATEGORY);
    ch.qos.logback.classic.Level previous = logger.getLevel();
    logger.setLevel(ch.qos.logback.classic.Level.DEBUG);
    try {
      client();
      SmartSignQueryResponse response =
          contexts
              .get(contexts.size() - 1)
              .getBean(SmartSignQueryApi.class)
              .queryCompleted(signRequest());
      assertEquals(100, response.getData().getList().size());
      assertEquals("synthetic-99", response.getData().getList().get(99).getFormCode());
    } finally {
      logger.setLevel(previous);
    }
  }

  /** The platform catalog is an enterprise-authenticated GET, with no request body. */
  @Test
  public void listsThirdPartyPlatformsWithSharedEnterpriseToken() {
    ReimburseImportApi reimbursement = client();
    ThirdPartyPlatformApi api =
        contexts.get(contexts.size() - 1).getBean(ThirdPartyPlatformApi.class);
    ThirdPartyPlatformResponse response = api.listPlatforms();
    assertEquals("ACK", response.getCode());
    assertTrue(response.getSuccess());
    assertNull(response.getMessage());
    assertNull(response.getMessageCode());
    assertNull(response.getErrorCode());
    assertEquals("synthetic-platform", response.getData().get(0).getCode());
    assertEquals("Local platform", response.getData().get(0).getName());
    assertEquals("GET", platformMethod);
    assertEquals("", platformBody);
    assertEquals("test-ent", platformEnterprise);
    assertEquals("test-token", platformToken);
    reimbursement.importReimburse(request());
    assertEquals(1, logins.get());
  }

  /** An empty list is a successful response even without the optional success flag. */
  @Test
  public void acceptsEmptyPlatformCatalog() {
    client();
    platformResponse = "{\"code\":\"ACK\",\"data\":[]}";
    assertTrue(
        contexts
            .get(contexts.size() - 1)
            .getBean(ThirdPartyPlatformApi.class)
            .listPlatforms()
            .getData()
            .isEmpty());
  }

  /** Business failures retain error metadata and never become an empty platform list. */
  @Test
  public void preservesPlatformBusinessFailure() {
    client();
    platformResponse = "{\"code\":\"NACK\",\"messageCode\":\"LOCAL_DENIED\",\"data\":null}";
    MaycurException failure =
        assertThrows(
            MaycurException.class,
            () ->
                contexts
                    .get(contexts.size() - 1)
                    .getBean(ThirdPartyPlatformApi.class)
                    .listPlatforms());
    assertEquals("LOCAL_DENIED", failure.getDetails().path("messageCode").asText());
    assertEquals(1, platformCalls.get());
  }

  /** ACK with the wrong data shape fails instead of returning partial models. */
  @Test
  public void rejectsMalformedPlatformResponse() {
    client();
    platformResponse = "{\"code\":\"ACK\",\"data\":{}}";
    assertEquals(
        "INVALID_RESPONSE",
        assertThrows(
                MaycurException.class,
                () ->
                    contexts
                        .get(contexts.size() - 1)
                        .getBean(ThirdPartyPlatformApi.class)
                        .listPlatforms())
            .getCode());
  }

  /** Creates the real client against the loopback server with a controllable clock. */
  private final List<org.springframework.context.annotation.AnnotationConfigApplicationContext>
      contexts = new ArrayList<>();

  /** Registers an actual declarative API proxy with test account, clock and transport beans. */
  private ReimburseImportApi client() {
    return api(new Client.Default(null, null));
  }

  /** Builds the same client context used by application injection. */
  private ReimburseImportApi api(Client transport) {
    org.springframework.context.annotation.AnnotationConfigApplicationContext context =
        new org.springframework.context.annotation.AnnotationConfigApplicationContext();
    contexts.add(context);
    context
        .getEnvironment()
        .getPropertySources()
        .addFirst(
            new org.springframework.core.env.MapPropertySource(
                "test", Collections.singletonMap("maycur.base-url", baseUrl)));
    context.registerBean(MaycurProperties.class, () -> properties("local-test"));
    context.registerBean(Client.class, () -> transport);
    context.registerBean(
        feign.RequestInterceptor.class,
        () ->
            template -> {
              if (template.feignTarget().type() == MaycurLoginApi.class)
                inheritedLoginCalls.incrementAndGet();
              else inheritedBusinessCalls.incrementAndGet();
            });
    context
        .getEnvironment()
        .getPropertySources()
        .addFirst(
            new org.springframework.core.env.MapPropertySource(
                "enabled", Collections.singletonMap("maycur.enable", "true")));
    context
        .getEnvironment()
        .getPropertySources()
        .addFirst(
            new org.springframework.core.env.MapPropertySource(
                "logging-test", Collections.singletonMap("maycur.logging.level", loggingLevel)));
    context.register(ClientRegistration.class);
    context.refresh();
    return context.getBean(ReimburseImportApi.class);
  }

  /** Declarative registration without changing application-level component scanning. */
  @cn.smallstrides.feign.spring.EnableFeignClients(
      clients = {
        MaycurLoginApi.class,
        ReimburseImportApi.class,
        SmartSignQueryApi.class,
        ThirdPartyPlatformApi.class
      })
  static class ClientRegistration {}

  /** Supplies a stable caller-owned account interface, just like application configuration. */
  private MaycurProperties properties(String number) {
    return new MaycurProperties() {
      public String configNo() {
        return number;
      }

      public String appCode() {
        return "test-code";
      }

      public String appSecret() {
        return "test-secret";
      }
    };
  }

  /** Creates a synthetic staging payload that cannot reach a live enterprise. */
  private ReimburseImportRequest request() {
    ReimburseImportRequest request = new ReimburseImportRequest();
    request.setFormCode("local-test");
    request.setReimburseName("Local test");
    request.setStagingFlag(true);
    return request;
  }

  /**
   * Thread-visible clock controlled by tests rather than elapsed wall time.
   *
   * @author smallstrides
   */
  private static final class MutableClock extends Clock {
    private volatile Instant now = Instant.parse("2026-12-08T00:00:00Z");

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
}
