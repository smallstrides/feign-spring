package cn.smallstrides.feign.spring.bip;

import cn.smallstrides.feign.spring.authentication.*;
import cn.smallstrides.feign.spring.bip.login.BipLoginOperations;
import cn.smallstrides.feign.spring.bip.login.model.*;
import java.time.*;
import java.util.Objects;

/**
 * Acquires BIP tokens through the container proxy; refresh reauthorizes using the proven source
 * grant.
 *
 * @author smallstrides
 */
public final class BipAuthenticationTokenStrategy implements AuthenticationTokenStrategy {
  private final BipLoginOperations login;
  private final Clock clock;

  /**
   * @param login group-specific login proxy
   * @param clock expiry clock supplied directly in tests, never a mandatory application bean
   */
  public BipAuthenticationTokenStrategy(BipLoginOperations login, Clock clock) {
    this.login = Objects.requireNonNull(login, "login");
    this.clock = Objects.requireNonNull(clock, "clock");
  }

  @Override
  public AuthenticationToken authenticationCredential(AuthenticationProperties configuration) {
    if (!(configuration instanceof BipProperties))
      throw new IllegalArgumentException("Expected BipProperties");
    BipProperties properties = (BipProperties) configuration;
    validate(properties);
    Instant issued = clock.instant();
    BipResponse<BipLoginResult> response = authorize(request(properties));
    if (response == null || !response.successful() || response.getData() == null)
      throw new BipException("INVALID_LOGIN_RESPONSE", null);
    BipLoginResult data = response.getData();
    if (data.getAccessToken() == null
        || data.getAccessToken().trim().isEmpty()
        || data.getExpiresIn() == null
        || data.getExpiresIn() <= 0) throw new BipException("INVALID_LOGIN_RESPONSE", null);
    long ttl = data.getExpiresIn();
    Instant expires;
    try {
      expires = issued.plusSeconds(ttl - Math.min(60, ttl / 10));
    } catch (DateTimeException | ArithmeticException invalid) {
      throw new BipException("INVALID_LOGIN_RESPONSE", null);
    }
    if (!expires.isAfter(clock.instant())) throw new BipException("LOGIN_TOKEN_EXPIRED", null);
    return new BipAuthenticationToken(properties.clientId(), data.getAccessToken(), expires, clock);
  }

  @Override
  public AuthenticationToken refreshIdentityCredential(
      AuthenticationToken previous, AuthenticationProperties properties) {
    return authenticationCredential(properties);
  }

  /** Builds the source's client_credentials parameters without pre-URL-encoding ciphertext. */
  private BipLoginRequest request(BipProperties p) {
    BipLoginRequest request = new BipLoginRequest();
    request.setGrant_type("client_credentials");
    request.setClient_id(p.clientId());
    request.setClient_secret(BipCryptography.encrypt(p.publicKey(), p.clientSecret()));
    request.setUsercode(p.userCode());
    request.setBiz_center(p.bizCenter());
    request.setSignature(
        BipCryptography.sign(p.clientId() + p.clientSecret() + p.publicKey(), p.publicKey()));
    return request;
  }

  /**
   * Preserves sanitized business failures while dropping any credential-bearing transport request.
   */
  private BipResponse<BipLoginResult> authorize(BipLoginRequest request) {
    try {
      return login.login(request);
    } catch (BipException failure) {
      throw new BipException(
          failure.getCode().startsWith("HTTP_") ? "LOGIN_" + failure.getCode() : failure.getCode(),
          null);
    } catch (feign.FeignException failure) {
      throw new BipException("LOGIN_HTTP_" + failure.status(), null);
    }
  }

  /** Validates configuration without incorporating values into messages. */
  private void validate(BipProperties p) {
    for (String value :
        new String[] {
          p.configNo(), p.clientId(), p.clientSecret(), p.publicKey(), p.userCode(), p.bizCenter()
        })
      if (value == null || value.trim().isEmpty())
        throw new IllegalArgumentException("Required BIP account setting is missing");
  }
}
