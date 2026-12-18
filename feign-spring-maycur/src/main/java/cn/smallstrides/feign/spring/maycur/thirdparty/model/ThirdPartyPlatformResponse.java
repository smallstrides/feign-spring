package cn.smallstrides.feign.spring.maycur.thirdparty.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

/**
 * Complete documented platform-list response, including table and example metadata.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ThirdPartyPlatformResponse {
  /** Business result code, ACK or NACK. */
  private String code;

  /**
   * @return Business result code, ACK or NACK.
   */
  public String getCode() {
    return code;
  }

  /**
   * @param value Business result code, ACK or NACK.
   */
  public void setCode(String value) {
    code = value;
  }

  /** Business message, which may be null. */
  private String message;

  /**
   * @return Business message, which may be null.
   */
  public String getMessage() {
    return message;
  }

  /**
   * @param value Business message, which may be null.
   */
  public void setMessage(String value) {
    message = value;
  }

  /** Message code documented in the response field table. */
  private String messageCode;

  /**
   * @return Message code documented in the response field table.
   */
  public String getMessageCode() {
    return messageCode;
  }

  /**
   * @param value Message code documented in the response field table.
   */
  public void setMessageCode(String value) {
    messageCode = value;
  }

  /** Error code present in the documented example; may be null. */
  private String errorCode;

  /**
   * @return Error code present in the documented example; may be null.
   */
  public String getErrorCode() {
    return errorCode;
  }

  /**
   * @param value Error code present in the documented example; may be null.
   */
  public void setErrorCode(String value) {
    errorCode = value;
  }

  /** Optional success flag present in the documented example. */
  private Boolean success;

  /**
   * @return Optional success flag present in the documented example.
   */
  public Boolean getSuccess() {
    return success;
  }

  /**
   * @param value Optional success flag present in the documented example.
   */
  public void setSuccess(Boolean value) {
    success = value;
  }

  /** Supported platform records, including an empty list. */
  private List<ThirdPartyPlatform> data;

  /**
   * @return Supported platform records, including an empty list.
   */
  public List<ThirdPartyPlatform> getData() {
    return data;
  }

  /**
   * @param value Supported platform records, including an empty list.
   */
  public void setData(List<ThirdPartyPlatform> value) {
    data = value;
  }
}
