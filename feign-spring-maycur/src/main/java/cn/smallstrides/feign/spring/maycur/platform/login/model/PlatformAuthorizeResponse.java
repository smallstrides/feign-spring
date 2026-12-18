package cn.smallstrides.feign.spring.maycur.platform.login.model;

import com.fasterxml.jackson.annotation.*;

/**
 * Platform authorization envelope, distinct from enterprise ACK/NACK responses.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PlatformAuthorizeResponse {
  /** Numeric authorization result; 0 denotes success. */
  @JsonProperty("response_code")
  private Integer responseCode;

  /**
   * @return Numeric authorization result; 0 denotes success.
   */
  public Integer getResponseCode() {
    return responseCode;
  }

  /**
   * @param value Numeric authorization result; 0 denotes success.
   */
  public void setResponseCode(Integer value) {
    responseCode = value;
  }

  /** Optional authorization error message. */
  @JsonProperty("response_message")
  private String responseMessage;

  /**
   * @return Optional authorization error message.
   */
  public String getResponseMessage() {
    return responseMessage;
  }

  /**
   * @param value Optional authorization error message.
   */
  public void setResponseMessage(String value) {
    responseMessage = value;
  }

  /** Platform credentials; present on successful authorization. */
  @JsonProperty("data")
  private PlatformCredentials data;

  /**
   * @return Platform credentials; present on successful authorization.
   */
  public PlatformCredentials getData() {
    return data;
  }

  /**
   * @param value Platform credentials; present on successful authorization.
   */
  public void setData(PlatformCredentials value) {
    data = value;
  }
}
