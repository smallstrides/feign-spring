package cn.smallstrides.feign.spring.maycur.credit.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One credit change. At most 100 entries; one invalid entry aborts the entire operation.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreditAdjustment {
  /** Adjust type. */
  private String adjustType;

  /** Operator id. */
  private String operatorId;

  /** User employee id. */
  private String userEmployeeId;

  /** Credit. */
  private java.math.BigDecimal credit;

  /** Operator name. */
  private String operatorName;

  /** Reason. */
  private String reason;

  /** User name. */
  private String userName;

  /** Form code. */
  private String formCode;

  /** Sample-only form data code; no additional semantics are assumed. */
  private String formDataCode;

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
   * @return Operator id.
   */
  @JsonProperty("operatorId")
  public String getOperatorId() {
    return operatorId;
  }

  /**
   * @param value Operator id.
   */
  @JsonProperty("operatorId")
  public void setOperatorId(String value) {
    this.operatorId = value;
  }

  /**
   * @return User employee id.
   */
  @JsonProperty("userEmployeeId")
  public String getUserEmployeeId() {
    return userEmployeeId;
  }

  /**
   * @param value User employee id.
   */
  @JsonProperty("userEmployeeId")
  public void setUserEmployeeId(String value) {
    this.userEmployeeId = value;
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
   * @return Operator name.
   */
  @JsonProperty("operatorName")
  public String getOperatorName() {
    return operatorName;
  }

  /**
   * @param value Operator name.
   */
  @JsonProperty("operatorName")
  public void setOperatorName(String value) {
    this.operatorName = value;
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
   * @return Form code.
   */
  @JsonProperty("formCode")
  public String getFormCode() {
    return formCode;
  }

  /**
   * @param value Form code.
   */
  @JsonProperty("formCode")
  public void setFormCode(String value) {
    this.formCode = value;
  }

  /**
   * @return Sample-only form data code; no additional semantics are assumed.
   */
  @JsonProperty("formDataCode")
  public String getFormDataCode() {
    return formDataCode;
  }

  /**
   * @param value Sample-only form data code; no additional semantics are assumed.
   */
  @JsonProperty("formDataCode")
  public void setFormDataCode(String value) {
    this.formDataCode = value;
  }
}
