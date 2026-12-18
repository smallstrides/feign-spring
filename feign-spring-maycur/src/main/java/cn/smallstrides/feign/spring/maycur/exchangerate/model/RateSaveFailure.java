package cn.smallstrides.feign.spring.maycur.exchangerate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Per-rate import failure; ACK and success=true can still carry these entries.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RateSaveFailure {
  /** From. */
  private String from;

  /** To. */
  private String to;

  /** Error msg. */
  private String errorMsg;

  /** Error code. */
  private String errorCode;

  /**
   * @return From.
   */
  @JsonProperty("from")
  public String getFrom() {
    return from;
  }

  /**
   * @param value From.
   */
  @JsonProperty("from")
  public void setFrom(String value) {
    this.from = value;
  }

  /**
   * @return To.
   */
  @JsonProperty("to")
  public String getTo() {
    return to;
  }

  /**
   * @param value To.
   */
  @JsonProperty("to")
  public void setTo(String value) {
    this.to = value;
  }

  /**
   * @return Error msg.
   */
  @JsonProperty("errorMsg")
  public String getErrorMsg() {
    return errorMsg;
  }

  /**
   * @param value Error msg.
   */
  @JsonProperty("errorMsg")
  public void setErrorMsg(String value) {
    this.errorMsg = value;
  }

  /**
   * @return Error code.
   */
  @JsonProperty("errorCode")
  public String getErrorCode() {
    return errorCode;
  }

  /**
   * @param value Error code.
   */
  @JsonProperty("errorCode")
  public void setErrorCode(String value) {
    this.errorCode = value;
  }
}
