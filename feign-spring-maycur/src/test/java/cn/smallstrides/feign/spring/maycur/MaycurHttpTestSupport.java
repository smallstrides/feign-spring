package cn.smallstrides.feign.spring.maycur;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.After;
import org.junit.Before;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.MapPropertySource;

/**
 * Shared loopback HTTP boundary for public container-managed enterprise APIs.
 *
 * @author smallstrides
 */
public abstract class MaycurHttpTestSupport {
  protected final ObjectMapper mapper =
      new ObjectMapper()
          .enable(com.fasterxml.jackson.databind.DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS);
  protected final AtomicInteger logins = new AtomicInteger();
  protected final AtomicInteger calls = new AtomicInteger();
  protected AnnotationConfigApplicationContext context;
  protected volatile String path;
  protected volatile String query;
  protected volatile String method;
  protected volatile String token;
  protected volatile JsonNode body;
  protected volatile int status = 200;
  protected volatile String result = "{\"code\":\"ACK\",\"data\":null}";
  private HttpServer server;

  /**
   * @return declarative client registration for the domain under test
   */
  protected abstract Class<?> clients();

  /** Starts a synthetic enterprise service and registers the real API proxies. */
  @Before
  public void startHttpBoundary() throws Exception {
    server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    server.createContext(
        "/api/openapi/auth/login",
        exchange -> {
          logins.incrementAndGet();
          reply(
              exchange,
              200,
              "{\"code\":\"ACK\",\"data\":{\"entCode\":\"enterprise-local\",\"tokenId\":\"token-local\"}}",
              true);
        });
    server.createContext(
        "/",
        exchange -> {
          calls.incrementAndGet();
          path = exchange.getRequestURI().getPath();
          query = exchange.getRequestURI().getRawQuery();
          method = exchange.getRequestMethod();
          token = exchange.getRequestHeaders().getFirst("tokenId");
          body = mapper.readTree(exchange.getRequestBody());
          reply(exchange, status, result, false);
        });
    server.start();
    context = new AnnotationConfigApplicationContext();
    Map<String, Object> settings = new HashMap<>();
    settings.put("maycur.enable", true);
    settings.put("maycur.base-url", "http://127.0.0.1:" + server.getAddress().getPort());
    context
        .getEnvironment()
        .getPropertySources()
        .addFirst(new MapPropertySource("local-http", settings));
    context.registerBean(
        MaycurProperties.class,
        () ->
            new MaycurProperties() {
              public String configNo() {
                return "enterprise-local";
              }

              public String appCode() {
                return "application-local";
              }

              public String appSecret() {
                return "secret-local";
              }
            });
    context.register(clients());
    context.refresh();
  }

  /** Closes client contexts and sockets after every independent behavior. */
  @After
  public void stopHttpBoundary() {
    if (context != null) context.close();
    if (server != null) server.stop(0);
  }

  /** Writes nonstandard business media types to verify endpoint JSON decoding is independent. */
  private static void reply(HttpExchange exchange, int status, String text, boolean login)
      throws java.io.IOException {
    byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
    exchange
        .getResponseHeaders()
        .set("Content-Type", login ? "application/json" : "text/plain;charset=UTF-8");
    exchange.sendResponseHeaders(status, bytes.length);
    exchange.getResponseBody().write(bytes);
    exchange.close();
  }
}
