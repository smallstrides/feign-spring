package cn.smallstrides.feign.spring.maycur.platform.login.model;

import com.fasterxml.jackson.annotation.*;

/**
 * Platform credentials preserving both the documented examples and the conflicting linked-table
 * field.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PlatformCredentials {
  /** Platform account code; the linked response schema allows up to 100 characters. */
  @JsonProperty("platform_code")
  private String platformCode;

  /**
   * @return Platform account code; the linked response schema allows up to 100 characters.
   */
  public String getPlatformCode() {
    return platformCode;
  }

  /**
   * @param value Platform account code; the linked response schema allows up to 100 characters.
   */
  public void setPlatformCode(String value) {
    platformCode = value;
  }

  /** Platform access token; never log its value. */
  @JsonProperty("access_token")
  private String accessToken;

  /**
   * @return Platform access token; never log its value.
   */
  public String getAccessToken() {
    return accessToken;
  }

  /**
   * @param value Platform access token; never log its value.
   */
  public void setAccessToken(String value) {
    accessToken = value;
  }

  /** Refresh token named by both official response examples; never log its value. */
  @JsonProperty("refresh_token")
  private String refreshToken;

  /**
   * @return Refresh token named by both official response examples; never log its value.
   */
  public String getRefreshToken() {
    return refreshToken;
  }

  /**
   * @param value Refresh token named by both official response examples; never log its value.
   */
  public void setRefreshToken(String value) {
    refreshToken = value;
  }

  /**
   * Ambiguous linked-table refresh-token field; preserved separately and never treated as an error
   * message or used as a credential.
   */
  @JsonProperty("response_message")
  private String legacyResponseMessage;

  /**
   * @return Ambiguous linked-table refresh-token field; preserved separately and never treated as
   *     an error message or used as a credential.
   */
  public String getLegacyResponseMessage() {
    return legacyResponseMessage;
  }

  /**
   * @param value Ambiguous linked-table refresh-token field; preserved separately and never treated
   *     as an error message or used as a credential.
   */
  public void setLegacyResponseMessage(String value) {
    legacyResponseMessage = value;
  }
}
