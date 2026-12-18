package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.authentication.AuthenticationProperties;
import java.time.Duration;

/**
 * Caller-owned platform credentials, unrelated to enterprise AppCode/AppSecret credentials.
 *
 * @author smallstrides
 */
public interface MaycurPlatformProperties extends AuthenticationProperties {
  /**
   * @return stable platform account configuration ID
   */
  String configNo();

  /**
   * @return platform account code
   */
  String platformCode();

  /**
   * @return platform signing secret; never log it
   */
  String platformSecret();

  /**
   * Supplies an account-specific cache lifetime only when known by the application. The source does
   * not specify a fixed platform lifetime. If null, the returned JWT exp claim supplies a
   * scheduling hint; opaque tokens require an explicit lifetime.
   *
   * @return configured lifetime longer than one minute, or null
   */
  default Duration accessTokenLifetime() {
    return null;
  }

  /** {@inheritDoc} */
  @Override
  default String propertiesNo() {
    return configNo();
  }

  /** {@inheritDoc} */
  @Override
  default String propertiesName() {
    return "maycur-platform";
  }
}
