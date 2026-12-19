package cn.smallstrides.feign.spring.bip;

import cn.smallstrides.feign.spring.authentication.AuthenticationProperties;

/**
 * Caller-owned, stable BIP credentials; no credentials or endpoint defaults are embedded.
 *
 * @author smallstrides
 */
public interface BipProperties extends AuthenticationProperties {
  /**
   * @return stable configuration number
   */
  String configNo();

  /**
   * @return application client ID
   */
  String clientId();

  /**
   * @return application client secret
   */
  String clientSecret();

  /**
   * @return Base64 X.509 RSA public key from the BIP application
   */
  String publicKey();

  /**
   * @return user code for client credentials authorization
   */
  String userCode();

  /**
   * @return BIP business center code
   */
  String bizCenter();

  @Override
  default String propertiesNo() {
    return configNo();
  }

  @Override
  default String propertiesName() {
    return "bip";
  }
}
