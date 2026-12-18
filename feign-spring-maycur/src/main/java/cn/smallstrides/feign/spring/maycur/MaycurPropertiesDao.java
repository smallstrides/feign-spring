package cn.smallstrides.feign.spring.maycur;

/**
 * Optional lookup contract for application-owned account storage.
 *
 * @author smallstrides
 */
public interface MaycurPropertiesDao {
  /**
   * Looks up Maycur credentials.
   *
   * @param configNo account/environment configuration ID
   * @return account credentials
   */
  MaycurProperties maycurProperties(String configNo);
}
