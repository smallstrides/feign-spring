package cn.smallstrides.feign.spring.bip;

import com.fasterxml.jackson.annotation.*;
import java.util.*;

/**
 * Complete BIP response; per-item results remain in data for the application.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BipResponse<T> {
  /** Wire field success. */
  private Boolean success;

  /** Wire field code. */
  private String code;

  /** Wire field message. */
  private String message;

  /** Wire field data. */
  private T data;

  /** Wire field errorStack. */
  private String errorStack;

  /** Wire field pageInfo. */
  private BipPageInfo pageInfo;

  /**
   * @return wire field success
   */
  @JsonProperty("success")
  public Boolean getSuccess() {
    return success;
  }

  /**
   * @param value wire field success
   */
  @JsonProperty("success")
  public void setSuccess(Boolean value) {
    success = value;
  }

  /**
   * @return wire field code
   */
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  /**
   * @param value wire field code
   */
  @JsonProperty("code")
  public void setCode(String value) {
    code = value;
  }

  /**
   * @return wire field message
   */
  @JsonProperty("message")
  public String getMessage() {
    return message;
  }

  /**
   * @param value wire field message
   */
  @JsonProperty("message")
  public void setMessage(String value) {
    message = value;
  }

  /**
   * @return wire field data
   */
  @JsonProperty("data")
  public T getData() {
    return data;
  }

  /**
   * @param value wire field data
   */
  @JsonProperty("data")
  public void setData(T value) {
    data = value;
  }

  /**
   * @return wire field errorStack
   */
  @JsonProperty("errorStack")
  public String getErrorStack() {
    return errorStack;
  }

  /**
   * @param value wire field errorStack
   */
  @JsonProperty("errorStack")
  public void setErrorStack(String value) {
    errorStack = value;
  }

  /**
   * @return wire field pageInfo
   */
  @JsonProperty("pageInfo")
  public BipPageInfo getPageInfo() {
    return pageInfo;
  }

  /**
   * @param value wire field pageInfo
   */
  @JsonProperty("pageInfo")
  public void setPageInfo(BipPageInfo value) {
    pageInfo = value;
  }

  /**
   * @return whether both source success indicators are satisfied
   */
  public boolean successful() {
    return Boolean.TRUE.equals(success) && "1000000000".equals(code);
  }
}
