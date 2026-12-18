package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.authentication.*;
import cn.smallstrides.feign.spring.maycur.login.MaycurLoginApi;
import com.fasterxml.jackson.databind.JsonNode;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.*;

/**
 * Obtains replacement tokens through enterprise login; no refresh endpoint is assumed.
 *
 * @author smallstrides
 */
public final class MaycurAuthenticationTokenStrategy implements AuthenticationTokenStrategy {
  private final MaycurLoginApi loginApi;
  private final Clock clock;

  /**
   * Creates a strategy with an injectable clock for deterministic expiry checks.
   *
   * @param loginApi isolated unauthenticated login client
   * @param clock clock used for signing and expiration
   */
  public MaycurAuthenticationTokenStrategy(MaycurLoginApi loginApi, Clock clock) {
    this.loginApi = Objects.requireNonNull(loginApi, "loginApi");
    this.clock = Objects.requireNonNull(clock, "clock");
  }

  @Override
  public AuthenticationToken authenticationCredential(AuthenticationProperties configuration) {
    if (!(configuration instanceof MaycurProperties))
      throw new IllegalArgumentException("Expected MaycurProperties");
    MaycurProperties properties = (MaycurProperties) configuration;
    if (properties.appCode() == null
        || properties.appCode().trim().isEmpty()
        || properties.appSecret() == null
        || properties.appSecret().trim().isEmpty()) {
      throw new IllegalArgumentException("Maycur appCode and appSecret are required");
    }
    Instant issuedAt = clock.instant();
    long timestamp = issuedAt.toEpochMilli();
    Map<String, Object> request = new LinkedHashMap<>();
    request.put("appCode", properties.appCode());
    request.put("timestamp", timestamp);
    request.put("secret", sign(properties, timestamp));
    JsonNode response;
    try {
      response = loginApi.login(request);
    } catch (feign.FeignException failure) {
      // Do not retain the Feign exception: its request can contain signing material.
      throw new MaycurException("LOGIN_HTTP_" + failure.status(), null);
    }
    return parseToken(response, issuedAt);
  }

  @Override
  public AuthenticationToken refreshIdentityCredential(
      AuthenticationToken current, AuthenticationProperties properties) {
    return authenticationCredential(properties);
  }

  private AuthenticationToken parseToken(JsonNode response, Instant issuedAt) {
    if (response == null
        || !response.isObject()
        || response.path("success").isBoolean() && !response.path("success").asBoolean()
        || response.hasNonNull("code")
            && !("ACK".equals(response.path("code").asText())
                || "200".equals(response.path("code").asText()))) {
      throw new MaycurException("LOGIN_REJECTED", null);
    }
    JsonNode data = response.has("data") ? response.path("data") : response;
    String enterprise = text(data, "entCode");
    String token = text(data, "tokenId");
    // The service lifetime is 30 minutes; stop reuse one minute early.
    return new MaycurAuthenticationToken(
        enterprise, token, issuedAt.plus(Duration.ofMinutes(29)), clock);
  }

  private String text(JsonNode data, String name) {
    JsonNode field = data.path(name);
    if (!field.isTextual() || field.asText().trim().isEmpty())
      throw new MaycurException("INVALID_LOGIN_RESPONSE", null);
    return field.asText();
  }

  private String sign(MaycurProperties properties, long timestamp) {
    try {
      String value = properties.appSecret() + ":" + properties.appCode() + ":" + timestamp;
      byte[] digest =
          MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
      StringBuilder hex = new StringBuilder(64);
      for (byte part : digest) hex.append(String.format(Locale.ROOT, "%02x", part & 0xff));
      return hex.toString();
    } catch (NoSuchAlgorithmException impossible) {
      throw new IllegalStateException("SHA-256 unavailable", impossible);
    }
  }
}
