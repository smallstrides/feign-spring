package cn.smallstrides.feign.spring.maycur.tax.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Tax type metadata returned by query, without nested rates.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaxType {
  /** Tax type code. */
  private String taxTypeCode;

  /** Name zh. */
  private String nameZh;

  /** Name en. */
  private String nameEn;

  /** Calc method. */
  private String calcMethod;

  /** Withholding tax. */
  private Boolean withholdingTax;

  /**
   * @return Tax type code.
   */
  @JsonProperty("taxTypeCode")
  public String getTaxTypeCode() {
    return taxTypeCode;
  }

  /**
   * @param value Tax type code.
   */
  @JsonProperty("taxTypeCode")
  public void setTaxTypeCode(String value) {
    this.taxTypeCode = value;
  }

  /**
   * @return Name zh.
   */
  @JsonProperty("nameZh")
  public String getNameZh() {
    return nameZh;
  }

  /**
   * @param value Name zh.
   */
  @JsonProperty("nameZh")
  public void setNameZh(String value) {
    this.nameZh = value;
  }

  /**
   * @return Name en.
   */
  @JsonProperty("nameEn")
  public String getNameEn() {
    return nameEn;
  }

  /**
   * @param value Name en.
   */
  @JsonProperty("nameEn")
  public void setNameEn(String value) {
    this.nameEn = value;
  }

  /**
   * @return Calc method.
   */
  @JsonProperty("calcMethod")
  public String getCalcMethod() {
    return calcMethod;
  }

  /**
   * @param value Calc method.
   */
  @JsonProperty("calcMethod")
  public void setCalcMethod(String value) {
    this.calcMethod = value;
  }

  /**
   * @return Withholding tax.
   */
  @JsonProperty("withholdingTax")
  public Boolean getWithholdingTax() {
    return withholdingTax;
  }

  /**
   * @param value Withholding tax.
   */
  @JsonProperty("withholdingTax")
  public void setWithholdingTax(Boolean value) {
    this.withholdingTax = value;
  }
}
