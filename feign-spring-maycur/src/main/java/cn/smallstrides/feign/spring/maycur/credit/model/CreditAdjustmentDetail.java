package cn.smallstrides.feign.spring.maycur.credit.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Credit adjustment record. adjustDate remains the server string without inferred timezone.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreditAdjustmentDetail {
  /** User code. */
  private String userCode;

  /** User name. */
  private String userName;

  /** Credit. */
  private java.math.BigDecimal credit;

  /** Reason. */
  private String reason;

  /** Adjust type. */
  private String adjustType;

  /** Adjust date. */
  private String adjustDate;

  /**
   * @return User code.
   */
  @JsonProperty("userCode")
  public String getUserCode() {
    return userCode;
  }

  /**
   * @param value User code.
   */
  @JsonProperty("userCode")
  public void setUserCode(String value) {
    this.userCode = value;
  }

  /**
   * @return User name.
   */
  @JsonProperty("userName")
  public String getUserName() {
    return userName;
  }

  /**
   * @param value User name.
   */
  @JsonProperty("userName")
  public void setUserName(String value) {
    this.userName = value;
  }

  /**
   * @return Credit.
   */
  @JsonProperty("credit")
  public java.math.BigDecimal getCredit() {
    return credit;
  }

  /**
   * @param value Credit.
   */
  @JsonProperty("credit")
  public void setCredit(java.math.BigDecimal value) {
    this.credit = value;
  }

  /**
   * @return Reason.
   */
  @JsonProperty("reason")
  public String getReason() {
    return reason;
  }

  /**
   * @param value Reason.
   */
  @JsonProperty("reason")
  public void setReason(String value) {
    this.reason = value;
  }

  /**
   * @return Adjust type.
   */
  @JsonProperty("adjustType")
  public String getAdjustType() {
    return adjustType;
  }

  /**
   * @param value Adjust type.
   */
  @JsonProperty("adjustType")
  public void setAdjustType(String value) {
    this.adjustType = value;
  }

  /**
   * @return Adjust date.
   */
  @JsonProperty("adjustDate")
  public String getAdjustDate() {
    return adjustDate;
  }

  /**
   * @param value Adjust date.
   */
  @JsonProperty("adjustDate")
  public void setAdjustDate(String value) {
    this.adjustDate = value;
  }
}
