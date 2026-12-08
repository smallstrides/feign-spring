package cn.smallstrides.feign.spring.authentication;

/**
 * Authentication token.
 *
 * @author smallstrides
 */
public interface AuthenticationToken {

    /**
     * Returns the principal.
     *
     * @return the principal
     */
    Principal principal();

    /**
     * Returns the credentials.
     *
     * @return the credentials
     */
    Credentials credentials();

    /**
     * Checks whether this token is valid.
     *
     * @return true if valid; false if unavailable or expired
     */
    Boolean checkValid();

}
