package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One expense-standard lookup. The rule determines which optional dimensions are required.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CostRuleQuery {
  /** Rule code. */
  private String ruleCode;

  /** Biz code. */
  private String bizCode;

  /** Employee codes. */
  private List<String> employeeCodes;

  /** City. */
  private CostRuleCity city;

  /** Ref data detail code. */
  private String refDataDetailCode;

  /** Invoice type code. */
  private String invoiceTypeCode;

  /** Date. */
  private CostRuleDate date;

  /**
   * @return Rule code.
   */
  @JsonProperty("ruleCode")
  public String getRuleCode() {
    return ruleCode;
  }

  /**
   * @param value Rule code.
   */
  @JsonProperty("ruleCode")
  public void setRuleCode(String value) {
    this.ruleCode = value;
  }

  /**
   * @return Biz code.
   */
  @JsonProperty("bizCode")
  public String getBizCode() {
    return bizCode;
  }

  /**
   * @param value Biz code.
   */
  @JsonProperty("bizCode")
  public void setBizCode(String value) {
    this.bizCode = value;
  }

  /**
   * @return Employee codes.
   */
  @JsonProperty("employeeCodes")
  public List<String> getEmployeeCodes() {
    return employeeCodes;
  }

  /**
   * @param value Employee codes.
   */
  @JsonProperty("employeeCodes")
  public void setEmployeeCodes(List<String> value) {
    this.employeeCodes = value;
  }

  /**
   * @return City.
   */
  @JsonProperty("city")
  public CostRuleCity getCity() {
    return city;
  }

  /**
   * @param value City.
   */
  @JsonProperty("city")
  public void setCity(CostRuleCity value) {
    this.city = value;
  }

  /**
   * @return Ref data detail code.
   */
  @JsonProperty("refDataDetailCode")
  public String getRefDataDetailCode() {
    return refDataDetailCode;
  }

  /**
   * @param value Ref data detail code.
   */
  @JsonProperty("refDataDetailCode")
  public void setRefDataDetailCode(String value) {
    this.refDataDetailCode = value;
  }

  /**
   * @return Invoice type code.
   */
  @JsonProperty("invoiceTypeCode")
  public String getInvoiceTypeCode() {
    return invoiceTypeCode;
  }

  /**
   * @param value Invoice type code.
   */
  @JsonProperty("invoiceTypeCode")
  public void setInvoiceTypeCode(String value) {
    this.invoiceTypeCode = value;
  }

  /**
   * @return Date.
   */
  @JsonProperty("date")
  public CostRuleDate getDate() {
    return date;
  }

  /**
   * @param value Date.
   */
  @JsonProperty("date")
  public void setDate(CostRuleDate value) {
    this.date = value;
  }
}
