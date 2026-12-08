package cn.smallstrides.feign.spring.authentication;

/**
 * Strategy for acquiring and refreshing authentication tokens.
 *
 * @author smallstrides
 */
public interface AuthenticationTokenStrategy {

    /**
     * Acquires the authentication token.
     *
     * @param authenticationProperties the authentication configuration
     * @return the authentication token
     */
    AuthenticationToken authenticationCredential(AuthenticationProperties authenticationProperties);

    /**
     * Refreshes the authentication token.
     *
     * @param currentToken             the current authentication token
     * @param authenticationProperties the authentication configuration
     * @return the refreshed authentication token
     */
    AuthenticationToken refreshIdentityCredential(AuthenticationToken currentToken,
                                                  AuthenticationProperties authenticationProperties);

}
