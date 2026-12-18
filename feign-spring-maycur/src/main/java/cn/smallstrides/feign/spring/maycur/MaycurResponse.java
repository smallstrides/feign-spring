package cn.smallstrides.feign.spring.maycur;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Shared enterprise ACK/NACK envelope; payload types remain specific to each API.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MaycurResponse<T> {
  /** Service result code. */
  private String code;

  /** Human-readable service message. */
  private String message;

  /** Optional message identifier. */
  private String messageCode;

  /** Optional service error code. */
  private String errorCode;

  /** Optional explicit success flag. */
  private Boolean success;

  /** Typed operation-specific payload. */
  private T data;

  /**
   * @return Service result code.
   */
  public String getCode() {
    return code;
  }

  /**
   * @param value Service result code.
   */
  public void setCode(String value) {
    this.code = value;
  }

  /**
   * @return Human-readable service message.
   */
  public String getMessage() {
    return message;
  }

  /**
   * @param value Human-readable service message.
   */
  public void setMessage(String value) {
    this.message = value;
  }

  /**
   * @return Optional message identifier.
   */
  public String getMessageCode() {
    return messageCode;
  }

  /**
   * @param value Optional message identifier.
   */
  public void setMessageCode(String value) {
    this.messageCode = value;
  }

  /**
   * @return Optional service error code.
   */
  public String getErrorCode() {
    return errorCode;
  }

  /**
   * @param value Optional service error code.
   */
  public void setErrorCode(String value) {
    this.errorCode = value;
  }

  /**
   * @return Optional explicit success flag.
   */
  public Boolean getSuccess() {
    return success;
  }

  /**
   * @param value Optional explicit success flag.
   */
  public void setSuccess(Boolean value) {
    this.success = value;
  }

  /**
   * @return Typed operation-specific payload.
   */
  public T getData() {
    return data;
  }

  /**
   * @param value Typed operation-specific payload.
   */
  public void setData(T value) {
    this.data = value;
  }

  /** Optional raw service arguments, null in the documented mapping response. */
  private JsonNode args;

  /** Optional link-detail flag from the ID mapping response. */
  private Boolean linkDetail;

  /** Optional non-business-error flag from the ID mapping response. */
  private Boolean nonBizError;

  /**
   * @return optional raw service arguments
   */
  public JsonNode getArgs() {
    return args;
  }

  /**
   * @param value optional raw service arguments
   */
  public void setArgs(JsonNode value) {
    args = value;
  }

  /**
   * @return optional link-detail flag
   */
  public Boolean getLinkDetail() {
    return linkDetail;
  }

  /**
   * @param value optional link-detail flag
   */
  public void setLinkDetail(Boolean value) {
    linkDetail = value;
  }

  /**
   * @return optional non-business-error flag
   */
  public Boolean getNonBizError() {
    return nonBizError;
  }

  /**
   * @param value optional non-business-error flag
   */
  public void setNonBizError(Boolean value) {
    nonBizError = value;
  }

  /** Optional request identifier; only null is specified by the ledger examples. */
  private JsonNode requestId;

  /** Optional business metadata; only null is specified by the account import example. */
  private JsonNode bizCode;

  /**
   * @return raw optional request identifier metadata
   */
  public JsonNode getRequestId() {
    return requestId;
  }

  /**
   * @param value raw optional request identifier metadata
   */
  public void setRequestId(JsonNode value) {
    requestId = value;
  }

  /**
   * @return raw optional business metadata
   */
  public JsonNode getBizCode() {
    return bizCode;
  }

  /**
   * @param value raw optional business metadata
   */
  public void setBizCode(JsonNode value) {
    bizCode = value;
  }
}
