package cn.smallstrides.feign.spring.aliyun;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import cn.smallstrides.feign.spring.HttpMessageConverterCodec;
import cn.smallstrides.feign.spring.SpringMvcContract;
import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.DescribeRegionsApi;
import feign.Feign;
import feign.Logger;
import feign.Response;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.MapPropertySource;

/**
 * Verifies injected log levels, credential filtering, and response decoding through actual Feign
 * calls.
 *
 * @author smallstrides
 */
public class AliYunSlf4jLoggerTest {
  private ch.qos.logback.classic.Logger logger;
  private Level originalLevel;
  private ListAppender<ILoggingEvent> appender;

  @Before
  public void captureLogs() {
    logger = (ch.qos.logback.classic.Logger) LoggerFactory.getLogger(AliYunSlf4jLogger.CATEGORY);
    originalLevel = logger.getLevel();
    logger.setLevel(Level.DEBUG);
    appender = new ListAppender<>();
    appender.start();
    logger.addAppender(appender);
  }

  @After
  public void restoreLogger() {
    logger.detachAppender(appender);
    appender.stop();
    logger.setLevel(originalLevel);
  }

  @Test
  public void loggingIsDisabledByDefault() {
    assertEquals(Logger.Level.NONE, invoke(null));
    assertTrue(appender.list.isEmpty());
  }

  @Test
  public void basicLogsSummaryWithoutHeadersOrBody() {
    assertEquals(Logger.Level.BASIC, invoke("basic"));
    assertTrue(messages().contains("POST"));
    assertFalse(messages().contains("x-demo-response"));
    assertFalse(messages().contains("stub-request"));
  }

  @Test
  public void headersLogsHeadersWithoutBody() {
    assertEquals(Logger.Level.HEADERS, invoke("HEADERS"));
    assertTrue(messages().contains("x-demo-response"));
    assertFalse(messages().contains("stub-request"));
    assertSensitiveValuesAreAbsent();
  }

  @Test
  public void fullLogsResponseBodyAndLeavesItDecodable() {
    assertEquals(Logger.Level.FULL, invoke(" full "));
    assertTrue(messages().contains("stub-request"));
    assertSensitiveValuesAreAbsent();
  }

  @Test
  public void frameworkLevelCanDisableFullLogging() {
    logger.setLevel(Level.INFO);
    invoke("FULL");
    assertTrue(appender.list.isEmpty());
  }

  /** Creates configuration beans in Spring and supplies in-memory transport responses. */
  private Logger.Level invoke(String configuredLevel) {
    Map<String, Object> properties = new HashMap<>();
    properties.put("aliyun.enable", "true");
    if (configuredLevel != null) {
      properties.put("aliyun.logging.level", configuredLevel);
    }
    try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
      context
          .getEnvironment()
          .getPropertySources()
          .addFirst(new MapPropertySource("test", properties));
      context.registerBean(AliYunProperties.class, () -> credentials());
      context.register(AliYunConfiguration.class);
      context.refresh();
      Logger.Level level = context.getBean(Logger.Level.class);
      DescribeRegionsApi api =
          Feign.builder()
              .contract(new SpringMvcContract())
              .decoder(new HttpMessageConverterCodec())
              .logger(context.getBean(Logger.class))
              .logLevel(level)
              .requestInterceptor(context.getBean(ACS3AuthRequestInterceptor.class))
              .client(
                  (request, options) -> {
                    Map<String, java.util.Collection<String>> headers = new HashMap<>();
                    headers.put("Content-Type", Arrays.asList("application/json"));
                    headers.put("X-Demo-Response", Arrays.asList("visible"));
                    headers.put("Set-Cookie", Arrays.asList("session=private-cookie"));
                    return Response.builder()
                        .status(200)
                        .reason("OK")
                        .request(request)
                        .headers(headers)
                        .body(
                            "{\"RequestId\":\"stub-request\",\"Regions\":{\"Region\":[]}}",
                            StandardCharsets.UTF_8)
                        .build();
                  })
              .target(DescribeRegionsApi.class, "https://ecs.aliyuncs.com");
      assertEquals("stub-request", api.describeRegions().getRequestId());
      return level;
    }
  }

  /** Collects messages emitted to the HTTP logging category. */
  private String messages() {
    StringBuilder result = new StringBuilder();
    appender.list.forEach(event -> result.append(event.getFormattedMessage()).append('\n'));
    return result.toString();
  }

  /** Checks that authorization values and STS tokens are absent from HTTP logs. */
  private void assertSensitiveValuesAreAbsent() {
    assertFalse(messages().contains("Credential=test-id"));
    assertFalse(messages().contains("test-token"));
    assertFalse(messages().contains("private-cookie"));
  }

  /** Supplies fixed test credentials without reading local configuration. */
  private static AliYunProperties credentials() {
    return new AliYunProperties() {
      public String configNo() {
        return "test";
      }

      public String accessKeyId() {
        return "test-id";
      }

      public String accessKeySecret() {
        return "test-secret";
      }

      public String securityToken() {
        return "test-token";
      }
    };
  }
}
