package cn.smallstrides.feign.spring.bip.login.model;

import com.fasterxml.jackson.annotation.*;
import java.util.*;

/**
 * Full login payload. Tokens and security material must never be logged.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BipLoginResult {
  /** Wire field access_token. */
  private String accessToken;

  /** Wire field refresh_token. */
  private String refreshToken;

  /** Wire field expires_in. */
  private Long expiresIn;

  /** Wire field security_key. */
  private String securityKey;

  /** Wire field ts. */
  private Long ts;

  /** Wire field grant_type. */
  private String grantType;

  /** Wire field security_level. */
  private String securityLevel;

  /**
   * @return wire field access_token
   */
  @JsonProperty("access_token")
  public String getAccessToken() {
    return accessToken;
  }

  /**
   * @param value wire field access_token
   */
  @JsonProperty("access_token")
  public void setAccessToken(String value) {
    accessToken = value;
  }

  /**
   * @return wire field refresh_token
   */
  @JsonProperty("refresh_token")
  public String getRefreshToken() {
    return refreshToken;
  }

  /**
   * @param value wire field refresh_token
   */
  @JsonProperty("refresh_token")
  public void setRefreshToken(String value) {
    refreshToken = value;
  }

  /**
   * @return wire field expires_in
   */
  @JsonProperty("expires_in")
  public Long getExpiresIn() {
    return expiresIn;
  }

  /**
   * @param value wire field expires_in
   */
  @JsonProperty("expires_in")
  public void setExpiresIn(Long value) {
    expiresIn = value;
  }

  /**
   * @return wire field security_key
   */
  @JsonProperty("security_key")
  public String getSecurityKey() {
    return securityKey;
  }

  /**
   * @param value wire field security_key
   */
  @JsonProperty("security_key")
  public void setSecurityKey(String value) {
    securityKey = value;
  }

  /**
   * @return wire field ts
   */
  @JsonProperty("ts")
  public Long getTs() {
    return ts;
  }

  /**
   * @param value wire field ts
   */
  @JsonProperty("ts")
  public void setTs(Long value) {
    ts = value;
  }

  /**
   * @return wire field grant_type
   */
  @JsonProperty("grant_type")
  public String getGrantType() {
    return grantType;
  }

  /**
   * @param value wire field grant_type
   */
  @JsonProperty("grant_type")
  public void setGrantType(String value) {
    grantType = value;
  }

  /**
   * @return wire field security_level
   */
  @JsonProperty("security_level")
  public String getSecurityLevel() {
    return securityLevel;
  }

  /**
   * @param value wire field security_level
   */
  @JsonProperty("security_level")
  public void setSecurityLevel(String value) {
    securityLevel = value;
  }
}
