package cn.smallstrides.feign.spring.bip;

import static org.junit.Assert.*;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import feign.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import org.junit.Test;
import org.slf4j.LoggerFactory;

/**
 * Checks log-only redaction without changing signed request or decoded response bytes.
 *
 * @author smallstrides
 */
public class BipLoggingTest {
  /**
   * BASIC hides query secrets; FULL also masks headers and nested response credentials.
   *
   * @throws Exception if response buffering fails
   */
  @Test
  public void redactsEveryLevelWithoutChangingPayloads() throws Exception {
    Logger backend = (Logger) LoggerFactory.getLogger(BipSlf4jLogger.CATEGORY);
    Level previous = backend.getLevel();
    backend.setLevel(Level.DEBUG);
    ListAppender<ILoggingEvent> capture = new ListAppender<>();
    capture.start();
    backend.addAppender(capture);
    try {
      BipSlf4jLogger logger = new BipSlf4jLogger();
      byte[] body =
          "{\"client_secret\":\"body-secret\",\"data\":\"visible\"}"
              .getBytes(StandardCharsets.UTF_8);
      Request request =
          Request.create(
              Request.HttpMethod.POST,
              "http://local/nccloud/opm/accesstoken?client_secret=query-secret&signature=query-sign",
              Collections.singletonMap("access_token", Collections.singletonList("header-token")),
              body,
              StandardCharsets.UTF_8);
      logger.logRequest("Login#login()", feign.Logger.Level.BASIC, request);
      logger.logRequest("Login#login()", feign.Logger.Level.FULL, request);
      String text =
          "{\"data\":{\"access_token\":\"response-token\",\"refresh_token\":\"response-refresh\",\"security_key\":\"response-key\"},\"message\":\"visible\"}";
      Response response =
          Response.builder()
              .request(request)
              .status(200)
              .reason("OK")
              .headers(Collections.emptyMap())
              .body(text, StandardCharsets.UTF_8)
              .build();
      Response buffered =
          logger.logAndRebufferResponse("Login#login()", feign.Logger.Level.FULL, response, 1);
      assertEquals(
          text,
          new String(Util.toByteArray(buffered.body().asInputStream()), StandardCharsets.UTF_8));
      assertArrayEquals(body, request.body());
      logger.logIOException(
          "Login#login()",
          feign.Logger.Level.FULL,
          new java.io.IOException("http://local?client_secret=exception-secret"),
          1);
      StringBuilder output = new StringBuilder();
      for (ILoggingEvent event : capture.list) output.append(event.getFormattedMessage());
      String logs = output.toString();
      for (String secret :
          new String[] {
            "body-secret",
            "query-secret",
            "query-sign",
            "header-token",
            "response-token",
            "response-refresh",
            "response-key",
            "exception-secret"
          }) assertFalse(logs, logs.contains(secret));
      assertTrue(logs.contains("visible"));
      assertTrue(logs.contains("<REDACTED>"));
    } finally {
      backend.detachAppender(capture);
      backend.setLevel(previous);
      capture.stop();
    }
  }
}
