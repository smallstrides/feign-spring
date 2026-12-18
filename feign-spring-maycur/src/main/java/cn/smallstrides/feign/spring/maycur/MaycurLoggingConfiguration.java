package cn.smallstrides.feign.spring.maycur;

import feign.Logger;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

/**
 * Shared logging defaults for isolated login and business client contexts.
 *
 * @author smallstrides
 */
public class MaycurLoggingConfiguration {
  /**
   * @return SLF4J HTTP logger with credential redaction
   */
  @Bean
  public Logger maycurLogger() {
    return new MaycurSlf4jLogger();
  }

  /**
   * Resolves detail when the client proxy is built, following the Alibaba Cloud module pattern.
   *
   * @param level NONE, BASIC, HEADERS or FULL (case-insensitive)
   * @return configured detail, defaulting to NONE
   */
  @Bean
  public Logger.Level maycurLogLevel(@Value("${maycur.logging.level:NONE}") String level) {
    return Logger.Level.valueOf(level.trim().toUpperCase(Locale.ROOT));
  }
}
