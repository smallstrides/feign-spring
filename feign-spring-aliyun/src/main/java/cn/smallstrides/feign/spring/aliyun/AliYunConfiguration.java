package cn.smallstrides.feign.spring.aliyun;

import feign.Logger;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;

/**
 * Alibaba Cloud signing and logging configuration.
 *
 * @author smallstrides
 */
@Configuration
@Conditional(AliYunEnableCondition.class)
public class AliYunConfiguration {

  /**
   * Create the Aliyun ACS3 signing interceptor.
   *
   * @param properties outbound Aliyun credentials
   * @return interceptor that sets the Authorization header
   */
  @Bean
  public ACS3AuthRequestInterceptor authInterceptor(AliYunProperties properties) {
    return new ACS3AuthRequestInterceptor(properties);
  }

  /**
   * Creates a logging adapter without selecting a concrete logging backend.
   *
   * @return SLF4J adapter that filters credential headers
   */
  @Bean
  public Logger aliyunFeignLogger() {
    return new AliYunSlf4jLogger();
  }

  /**
   * Resolves HTTP logging detail when the client is created.
   *
   * @param level NONE, BASIC, HEADERS, or FULL; defaults to NONE and accepts case-insensitive
   *     values
   * @return Feign logging detail; invalid values fail during initialization
   */
  @Bean
  public Logger.Level aliyunFeignLogLevel(@Value("${aliyun.logging.level:NONE}") String level) {
    return Logger.Level.valueOf(level.trim().toUpperCase(Locale.ROOT));
  }
}
