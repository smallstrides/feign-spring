package cn.smallstrides.feign.spring.authentication;

/**
 * Authentication configuration.
 *
 * @author smallstrides
 */
public interface AuthenticationProperties {

    /**
     * Returns the configuration name.
     *
     * @return the configuration name
     */
    String propertiesName();

    /**
     * Returns the configuration number.
     *
     * @return the configuration number
     */
    String propertiesNo();

}
