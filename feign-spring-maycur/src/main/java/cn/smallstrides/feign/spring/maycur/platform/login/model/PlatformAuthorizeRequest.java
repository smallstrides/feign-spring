package cn.smallstrides.feign.spring.maycur.platform.login.model;

import com.fasterxml.jackson.annotation.*;

/**
 * Platform account authorization body.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PlatformAuthorizeRequest {
  /** Lowercase SHA-256 signature; required, documented maximum 256 characters. */
  @JsonProperty("signature")
  private String signature;

  /**
   * @return Lowercase SHA-256 signature; required, documented maximum 256 characters.
   */
  public String getSignature() {
    return signature;
  }

  /**
   * @param value Lowercase SHA-256 signature; required, documented maximum 256 characters.
   */
  public void setSignature(String value) {
    signature = value;
  }

  /** Platform account code; required, maximum 50 characters in the request. */
  @JsonProperty("platform_code")
  private String platformCode;

  /**
   * @return Platform account code; required, maximum 50 characters in the request.
   */
  public String getPlatformCode() {
    return platformCode;
  }

  /**
   * @param value Platform account code; required, maximum 50 characters in the request.
   */
  public void setPlatformCode(String value) {
    platformCode = value;
  }

  /** Required Unix milliseconds, identical to the value used for signing. */
  @JsonProperty("timestamp")
  private Long timestamp;

  /**
   * @return Required Unix milliseconds, identical to the value used for signing.
   */
  public Long getTimestamp() {
    return timestamp;
  }

  /**
   * @param value Required Unix milliseconds, identical to the value used for signing.
   */
  public void setTimestamp(Long value) {
    timestamp = value;
  }
}
