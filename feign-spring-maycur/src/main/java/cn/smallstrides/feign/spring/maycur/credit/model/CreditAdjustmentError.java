package cn.smallstrides.feign.spring.maycur.credit.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Credit validation error retaining the original submitted fields.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreditAdjustmentError {
  /** Code. */
  private String code;

  /** Msg. */
  private String msg;

  /** Employee credit score dto. */
  private CreditAdjustment employeeCreditScoreDto;

  /**
   * @return Code.
   */
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  /**
   * @param value Code.
   */
  @JsonProperty("code")
  public void setCode(String value) {
    this.code = value;
  }

  /**
   * @return Msg.
   */
  @JsonProperty("msg")
  public String getMsg() {
    return msg;
  }

  /**
   * @param value Msg.
   */
  @JsonProperty("msg")
  public void setMsg(String value) {
    this.msg = value;
  }

  /**
   * @return Employee credit score dto.
   */
  @JsonProperty("employeeCreditScoreDto")
  public CreditAdjustment getEmployeeCreditScoreDto() {
    return employeeCreditScoreDto;
  }

  /**
   * @param value Employee credit score dto.
   */
  @JsonProperty("employeeCreditScoreDto")
  public void setEmployeeCreditScoreDto(CreditAdjustment value) {
    this.employeeCreditScoreDto = value;
  }
}
