package cn.smallstrides.feign.spring.maycur.account.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Deletion error from the response example.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PersonalAccountDeleteError {
  /** Reported failing row index; its base is not documented. */
  private Integer idx;

  /** Service item error code. */
  private String errorCode;

  /** Per-account failure detail. */
  private String errorMessage;

  /**
   * @return Reported failing row index; its base is not documented.
   */
  @JsonProperty("idx")
  public Integer getIdx() {
    return idx;
  }

  /**
   * @param value Reported failing row index; its base is not documented.
   */
  @JsonProperty("idx")
  public void setIdx(Integer value) {
    this.idx = value;
  }

  /**
   * @return Service item error code.
   */
  @JsonProperty("errorCode")
  public String getErrorCode() {
    return errorCode;
  }

  /**
   * @param value Service item error code.
   */
  @JsonProperty("errorCode")
  public void setErrorCode(String value) {
    this.errorCode = value;
  }

  /**
   * @return Per-account failure detail.
   */
  @JsonProperty("errorMessage")
  public String getErrorMessage() {
    return errorMessage;
  }

  /**
   * @param value Per-account failure detail.
   */
  @JsonProperty("errorMessage")
  public void setErrorMessage(String value) {
    this.errorMessage = value;
  }
}
