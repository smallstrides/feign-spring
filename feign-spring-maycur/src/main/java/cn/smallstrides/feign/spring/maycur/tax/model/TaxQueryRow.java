package cn.smallstrides.feign.spring.maycur.tax.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One flat tax-rate result with its type and authority metadata.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaxQueryRow {
  /** Tax rate. */
  private TaxRate taxRate;

  /** Tax type. */
  private TaxType taxType;

  /** Authority. */
  private TaxAuthority authority;

  /**
   * @return Tax rate.
   */
  @JsonProperty("taxRate")
  public TaxRate getTaxRate() {
    return taxRate;
  }

  /**
   * @param value Tax rate.
   */
  @JsonProperty("taxRate")
  public void setTaxRate(TaxRate value) {
    this.taxRate = value;
  }

  /**
   * @return Tax type.
   */
  @JsonProperty("taxType")
  public TaxType getTaxType() {
    return taxType;
  }

  /**
   * @param value Tax type.
   */
  @JsonProperty("taxType")
  public void setTaxType(TaxType value) {
    this.taxType = value;
  }

  /**
   * @return Authority.
   */
  @JsonProperty("authority")
  public TaxAuthority getAuthority() {
    return authority;
  }

  /**
   * @param value Authority.
   */
  @JsonProperty("authority")
  public void setAuthority(TaxAuthority value) {
    this.authority = value;
  }
}
