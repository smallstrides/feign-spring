package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.authentication.*;
import cn.smallstrides.feign.spring.maycur.platform.login.MaycurPlatformLoginApi;
import cn.smallstrides.feign.spring.maycur.platform.login.model.*;
import com.fasterxml.jackson.databind.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.time.*;
import java.util.*;

/**
 * Acquires platform tokens with platform signatures and numeric authorization results.
 *
 * @author smallstrides
 */
public final class MaycurPlatformAuthenticationTokenStrategy
    implements AuthenticationTokenStrategy {
  private final MaycurPlatformLoginApi login;
  private final Clock clock;

  /**
   * Creates a platform strategy using a container-supplied login proxy.
   *
   * @param login declarative platform authorization API
   * @param clock expiry/signature clock, supplied directly in tests
   */
  public MaycurPlatformAuthenticationTokenStrategy(MaycurPlatformLoginApi login, Clock clock) {
    this.login = Objects.requireNonNull(login, "login");
    this.clock = Objects.requireNonNull(clock, "clock");
  }

  @Override
  public AuthenticationToken authenticationCredential(AuthenticationProperties configuration) {
    if (!(configuration instanceof MaycurPlatformProperties))
      throw new IllegalArgumentException("Expected MaycurPlatformProperties");
    MaycurPlatformProperties properties = (MaycurPlatformProperties) configuration;
    required(properties.platformCode());
    required(properties.platformSecret());
    Duration lifetime = properties.accessTokenLifetime();
    if (lifetime != null && lifetime.compareTo(Duration.ofMinutes(1)) <= 0)
      throw new IllegalArgumentException("Configured platform lifetime must exceed one minute");
    Instant issued = clock.instant();
    PlatformAuthorizeRequest request = new PlatformAuthorizeRequest();
    request.setPlatformCode(properties.platformCode());
    request.setTimestamp(issued.toEpochMilli());
    request.setSignature(
        sign(
            properties.platformSecret()
                + ":"
                + properties.platformCode()
                + ":"
                + issued.toEpochMilli()));
    PlatformAuthorizeResponse response;
    try {
      response = login.authorize(request);
    } catch (feign.FeignException failure) {
      // Feign wraps decoder failures; preserve sanitized business errors without retaining the
      // request.
      Throwable cause = failure;
      while (cause != null) {
        if (cause instanceof MaycurException) throw (MaycurException) cause;
        cause = cause.getCause();
      }
      throw new MaycurException("PLATFORM_LOGIN_HTTP_" + failure.status(), null);
    }
    if (response == null
        || !Integer.valueOf(0).equals(response.getResponseCode())
        || response.getData() == null)
      throw new MaycurException("INVALID_PLATFORM_AUTH_RESPONSE", null);
    PlatformCredentials credentials = response.getData();
    required(credentials.getAccessToken());
    if (!properties.platformCode().equals(credentials.getPlatformCode()))
      throw new MaycurException("PLATFORM_ACCOUNT_MISMATCH", null);
    Instant expires = expiry(credentials.getAccessToken(), issued, lifetime);
    return new MaycurPlatformAuthenticationToken(
        properties.platformCode(), credentials.getAccessToken(), expires, clock);
  }

  @Override
  public AuthenticationToken refreshIdentityCredential(
      AuthenticationToken current, AuthenticationProperties properties) {
    return authenticationCredential(properties);
  }

  /** Computes the documented SHA-256 signature without a third-party crypto dependency. */
  private String sign(String value) {
    try {
      byte[] digest =
          MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
      StringBuilder result = new StringBuilder(64);
      for (byte part : digest) {
        result
            .append(Character.forDigit((part >> 4) & 15, 16))
            .append(Character.forDigit(part & 15, 16));
      }
      return result.toString();
    } catch (NoSuchAlgorithmException impossible) {
      throw new IllegalStateException("SHA-256 unavailable", impossible);
    }
  }

  /**
   * Uses server-provided expiration as a scheduling hint, bounded by any explicit account lifetime.
   */
  private Instant expiry(String token, Instant issued, Duration lifetime) {
    Instant configured = lifetime == null ? null : issued.plus(lifetime);
    Instant claim = jwtExpiry(token);
    Instant limit =
        claim == null
            ? configured
            : configured == null || claim.isBefore(configured) ? claim : configured;
    if (limit == null) throw new MaycurException("PLATFORM_TOKEN_LIFETIME_REQUIRED", null);
    Instant expires = limit.minusSeconds(60);
    if (!expires.isAfter(clock.instant()))
      throw new MaycurException("PLATFORM_TOKEN_EXPIRED", null);
    return expires;
  }

  /** Reads exp only for cache scheduling; authorization remains enforced by the server. */
  private Instant jwtExpiry(String token) {
    String[] parts = token.split("\\.");
    if (parts.length != 3) return null;
    try {
      JsonNode payload = new ObjectMapper().readTree(Base64.getUrlDecoder().decode(parts[1]));
      JsonNode exp = payload.path("exp");
      return exp.isIntegralNumber() && exp.canConvertToLong()
          ? Instant.ofEpochSecond(exp.asLong())
          : null;
    } catch (java.io.IOException | IllegalArgumentException | DateTimeException invalid) {
      return null;
    }
  }

  /** Rejects missing account values without disclosing them. */
  private void required(String value) {
    if (value == null || value.trim().isEmpty())
      throw new IllegalArgumentException("Required platform credential is missing");
  }
}
