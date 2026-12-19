package cn.smallstrides.feign.spring.bip;

/**
 * Resolves caller-owned credential storage without coupling the library to a database.
 *
 * @author smallstrides
 */
@FunctionalInterface
public interface BipPropertiesDao {
  /**
   * @param configNo stable account configuration number
   * @return credentials, or null when unavailable
   */
  BipProperties authenticationProperties(String configNo);
}
