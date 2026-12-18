package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.authentication.AuthenticationProperties;

/**
 * Caller-supplied Maycur account credentials. Implementations must be stable during token reuse.
 *
 * @author smallstrides
 */
public interface MaycurProperties extends AuthenticationProperties {
  /**
   * @return stable account/environment configuration ID
   */
  String configNo();

  /**
   * @return OpenAPI application code
   */
  String appCode();

  /**
   * @return application secret; never log this value
   */
  String appSecret();

  /** {@inheritDoc} */
  @Override
  default String propertiesNo() {
    return configNo();
  }

  /** {@inheritDoc} */
  @Override
  default String propertiesName() {
    return "maycur";
  }
}
