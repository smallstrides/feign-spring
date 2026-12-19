package cn.smallstrides.feign.spring.bip;

import cn.smallstrides.feign.spring.authentication.DefaultAuthenticationTokenManager;
import cn.smallstrides.feign.spring.bip.login.BipBaseDataLoginApi;
import java.time.Clock;
import java.util.Collections;
import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;

/**
 * Fixed base-data account binding in an isolated client context. Configuration is not
 * component-scanned.
 *
 * @author smallstrides
 */
@Import(BipTransportConfiguration.class)
public class BipBaseDataConfiguration {
  /**
   * @param login container-managed group login proxy
   * @return account-specific authentication strategy
   */
  @Bean
  public BipAuthenticationTokenStrategy bipStrategy(BipBaseDataLoginApi login) {
    return new BipAuthenticationTokenStrategy(login, Clock.systemUTC());
  }

  /**
   * @param strategy account-specific token acquisition
   * @return core DCL manager scoped to this group; no new cache implementation
   */
  @Bean
  public DefaultAuthenticationTokenManager bipTokenManager(
      BipAuthenticationTokenStrategy strategy) {
    return new DefaultAuthenticationTokenManager(Collections.singletonMap("bip", strategy));
  }

  /**
   * @param manager scoped core cache
   * @param dao caller-owned account storage
   * @param environment group binding supplied by the application
   * @return exact-body signing interceptor
   */
  @Bean
  public BipAuthRequestInterceptor bipAuthentication(
      DefaultAuthenticationTokenManager manager, BipPropertiesDao dao, Environment environment) {
    return new BipAuthRequestInterceptor(
        manager, dao, environment.getRequiredProperty("bip.groups.base-data.config-no"));
  }
}
