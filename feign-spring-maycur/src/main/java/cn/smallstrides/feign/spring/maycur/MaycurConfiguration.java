package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.*;
import cn.smallstrides.feign.spring.authentication.*;
import cn.smallstrides.feign.spring.maycur.login.MaycurLoginApi;
import feign.*;
import feign.codec.*;
import java.time.Clock;
import java.util.Collections;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * Client-scoped authentication, encoding, decoding and retry configuration.
 *
 * <p>Registered only by the business interface. The login proxy is injected from the application
 * context and uses its own client configuration. Callers coordinate the enterprise-wide import
 * rate.
 *
 * @author smallstrides
 */
@Configuration
@Conditional(MaycurEnableCondition.class)
@Import({MaycurLoggingConfiguration.class, MaycurBusinessConfiguration.class})
public class MaycurConfiguration {
  /**
   * Creates the account strategy using the container-managed declarative login proxy.
   *
   * @param login registered login interface proxy
   * @return authentication strategy
   */
  @Bean
  public MaycurAuthenticationTokenStrategy maycurTokenStrategy(MaycurLoginApi login) {
    return new MaycurAuthenticationTokenStrategy(login, Clock.systemUTC());
  }

  /**
   * Creates the cached token manager for this business client context.
   *
   * @param strategy container-managed authentication strategy
   * @return per-account token manager
   */
  @Bean
  public DefaultAuthenticationTokenManager maycurTokenManager(
      MaycurAuthenticationTokenStrategy strategy) {
    return new DefaultAuthenticationTokenManager(Collections.singletonMap("maycur", strategy));
  }

  /**
   * Creates the business interceptor without logging in during startup.
   *
   * @param manager container-managed token manager
   * @param properties immutable account settings
   * @return authentication interceptor
   */
  @Bean
  public MaycurAuthRequestInterceptor maycurAuthentication(
      DefaultAuthenticationTokenManager manager, MaycurProperties properties) {
    return new MaycurAuthRequestInterceptor(manager, properties);
  }
}
