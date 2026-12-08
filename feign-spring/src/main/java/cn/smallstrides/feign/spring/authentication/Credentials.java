package cn.smallstrides.feign.spring.authentication;

/**
 * Authentication credentials.
 *
 * @author smallstrides
 */
public interface Credentials {

    /**
     * Returns the credentials.
     *
     * @return the credentials
     */
    String credentials();

}
