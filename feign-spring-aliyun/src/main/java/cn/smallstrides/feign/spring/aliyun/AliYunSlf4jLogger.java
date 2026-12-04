package cn.smallstrides.feign.spring.aliyun;

import feign.Response;
import feign.slf4j.Slf4jLogger;
import java.io.IOException;
import java.util.Locale;
import org.slf4j.LoggerFactory;

/**
 * Logs Alibaba Cloud HTTP exchanges through SLF4J while filtering credential headers.
 *
 * @author smallstrides
 */
public class AliYunSlf4jLogger extends Slf4jLogger {
  /** Dedicated category for application log-level and output configuration. */
  public static final String CATEGORY = "cn.smallstrides.feign.spring.aliyun.http";

  /** Creates an adapter whose logging backend is selected by the application. */
  public AliYunSlf4jLogger() {
    super(CATEGORY);
  }

  /** Leaves the response body unread when DEBUG logging is disabled. */
  @Override
  protected Response logAndRebufferResponse(
      String configKey, Level level, Response response, long elapsedTime) throws IOException {
    if (!LoggerFactory.getLogger(CATEGORY).isDebugEnabled()) {
      return response;
    }
    return super.logAndRebufferResponse(configKey, level, response, elapsedTime);
  }

  /** Filters authorization, temporary credentials, and cookies from request headers. */
  @Override
  protected boolean shouldLogRequestHeader(String header) {
    return !isSensitiveHeader(header);
  }

  /** Filters authorization, temporary credentials, and cookies from response headers. */
  @Override
  protected boolean shouldLogResponseHeader(String header) {
    return !isSensitiveHeader(header);
  }

  /** Identifies credential-bearing headers without regard to case. */
  private static boolean isSensitiveHeader(String name) {
    String lower = name.toLowerCase(Locale.ROOT);
    return lower.equals("authorization")
        || lower.equals("proxy-authorization")
        || lower.equals("x-acs-security-token")
        || lower.equals("cookie")
        || lower.equals("set-cookie");
  }
}
