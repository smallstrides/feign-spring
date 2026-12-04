package cn.smallstrides.feign.spring.aliyun;

/**
 * Alibaba Cloud outbound credentials.
 *
 * @author smallstrides
 */
public interface AliYunProperties {

  /**
   * Returns the configuration ID.
   *
   * @return configuration ID
   */
  String configNo();

  /**
   * Returns the access key ID.
   *
   * @return accessKeyId
   */
  String accessKeyId();

  /**
   * Returns the access key secret.
   *
   * @return accessKeySecret
   */
  String accessKeySecret();

  /**
   * Returns the security token for STS credentials, or null for permanent credentials.
   *
   * @return securityToken
   */
  String securityToken();
}
