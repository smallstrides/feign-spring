package cn.smallstrides.feign.spring.aliyun;

/**
 * Looks up Alibaba Cloud credentials.
 *
 * @author smallstrides
 */
public interface AliYunPropertiesDao {

  /**
   * Looks up Alibaba Cloud credentials.
   *
   * @param configNo configuration ID
   * @return Alibaba Cloud configuration
   */
  AliYunProperties aliYunProperties(String configNo);
}
