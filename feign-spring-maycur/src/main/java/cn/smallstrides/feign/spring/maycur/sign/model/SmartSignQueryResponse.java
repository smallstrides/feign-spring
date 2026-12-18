package cn.smallstrides.feign.spring.maycur.sign.model;

import com.fasterxml.jackson.annotation.*;

/**
 * Completed-signing response envelope.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SmartSignQueryResponse {
  /** Business result code (ACK on success). */
  private String code;

  /**
   * @return Business result code (ACK on success).
   */
  public String getCode() {
    return code;
  }

  /**
   * @param value Business result code (ACK on success).
   */
  public void setCode(String value) {
    code = value;
  }

  /** Service result message. */
  private String message;

  /**
   * @return Service result message.
   */
  public String getMessage() {
    return message;
  }

  /**
   * @param value Service result message.
   */
  public void setMessage(String value) {
    message = value;
  }

  /** Optional service error code. */
  private String errorCode;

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
    errorCode = value;
  }

  /** Page of completed signing records. */
  private cn.smallstrides.feign.spring.maycur.sign.model.SmartSignPage data;

  /**
   * @return Page of completed signing records.
   */
  public cn.smallstrides.feign.spring.maycur.sign.model.SmartSignPage getData() {
    return data;
  }

  /**
   * @param value Page of completed signing records.
   */
  public void setData(cn.smallstrides.feign.spring.maycur.sign.model.SmartSignPage value) {
    data = value;
  }
}
