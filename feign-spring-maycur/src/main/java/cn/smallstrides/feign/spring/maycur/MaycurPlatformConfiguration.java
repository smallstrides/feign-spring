package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.authentication.DefaultAuthenticationTokenManager;
import cn.smallstrides.feign.spring.maycur.platform.login.MaycurPlatformLoginApi;
import java.time.Clock;
import java.util.Collections;
import org.springframework.context.annotation.*;

/**
 * Platform account authentication beans in a context separate from enterprise accounts.
 *
 * @author smallstrides
 */
@Configuration
@Conditional(MaycurPlatformEnableCondition.class)
@Import({MaycurLoggingConfiguration.class, MaycurBusinessConfiguration.class})
public class MaycurPlatformConfiguration {
  /**
   * Creates the platform strategy with the container-managed platform login proxy.
   *
   * @param login platform authorization API
   * @return platform-only strategy
   */
  @Bean
  public MaycurPlatformAuthenticationTokenStrategy maycurPlatformStrategy(
      MaycurPlatformLoginApi login) {
    return new MaycurPlatformAuthenticationTokenStrategy(login, Clock.systemUTC());
  }

  /**
   * Creates a platform-only cache, so an enterprise configuration ID can never select its token.
   *
   * @param strategy platform strategy
   * @return isolated platform token manager
   */
  @Bean
  public DefaultAuthenticationTokenManager maycurPlatformTokenManager(
      MaycurPlatformAuthenticationTokenStrategy strategy) {
    return new DefaultAuthenticationTokenManager(
        Collections.singletonMap("maycur-platform", strategy));
  }

  /**
   * Adds platform credentials and the enterprise scope carried by the request.
   *
   * @param manager platform-only token cache
   * @param properties caller-owned platform credentials
   * @return platform business interceptor
   */
  @Bean
  public MaycurPlatformAuthRequestInterceptor maycurPlatformAuthentication(
      DefaultAuthenticationTokenManager manager, MaycurPlatformProperties properties) {
    return new MaycurPlatformAuthRequestInterceptor(manager, properties);
  }
}
