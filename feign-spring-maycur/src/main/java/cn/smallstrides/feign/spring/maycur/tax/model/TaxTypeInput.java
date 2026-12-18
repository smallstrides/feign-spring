package cn.smallstrides.feign.spring.maycur.tax.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Tax type to synchronize with its rate nodes.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaxTypeInput {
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

  /** Tax rates. */
  private List<TaxRate> taxRates;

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

  /**
   * @return Tax rates.
   */
  @JsonProperty("taxRates")
  public List<TaxRate> getTaxRates() {
    return taxRates;
  }

  /**
   * @param value Tax rates.
   */
  @JsonProperty("taxRates")
  public void setTaxRates(List<TaxRate> value) {
    this.taxRates = value;
  }
}
