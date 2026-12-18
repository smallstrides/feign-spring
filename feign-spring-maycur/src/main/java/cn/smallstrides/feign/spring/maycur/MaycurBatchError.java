package cn.smallstrides.feign.spring.maycur;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Structured error from an enterprise batch operation.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MaycurBatchError {
  /** Business identifier of the failed item. */
  private String key;

  /** Per-item error code. */
  private String errorCode;

  /** Per-item validation or processing error. */
  private String errorMessage;

  /** Reported failing item index. */
  private Integer errorIndex;

  /**
   * @return Business identifier of the failed item.
   */
  public String getKey() {
    return key;
  }

  /**
   * @param value Business identifier of the failed item.
   */
  public void setKey(String value) {
    this.key = value;
  }

  /**
   * @return Per-item error code.
   */
  public String getErrorCode() {
    return errorCode;
  }

  /**
   * @param value Per-item error code.
   */
  public void setErrorCode(String value) {
    this.errorCode = value;
  }

  /**
   * @return Per-item validation or processing error.
   */
  public String getErrorMessage() {
    return errorMessage;
  }

  /**
   * @param value Per-item validation or processing error.
   */
  public void setErrorMessage(String value) {
    this.errorMessage = value;
  }

  /**
   * @return Reported failing item index.
   */
  public Integer getErrorIndex() {
    return errorIndex;
  }

  /**
   * @param value Reported failing item index.
   */
  public void setErrorIndex(Integer value) {
    this.errorIndex = value;
  }
}
