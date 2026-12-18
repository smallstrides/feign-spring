package cn.smallstrides.feign.spring.maycur.tax.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Tax filters with one-based pageNumber and pageSize in 1..200; omitted values use server defaults.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaxQueryRequest {
  /** Authority code. */
  private String authorityCode;

  /** Tax type code. */
  private String taxTypeCode;

  /** Tax rate code. */
  private String taxRateCode;

  /** Page number. */
  private Integer pageNumber;

  /** Page size. */
  private Integer pageSize;

  /**
   * @return Authority code.
   */
  @JsonProperty("authorityCode")
  public String getAuthorityCode() {
    return authorityCode;
  }

  /**
   * @param value Authority code.
   */
  @JsonProperty("authorityCode")
  public void setAuthorityCode(String value) {
    this.authorityCode = value;
  }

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
   * @return Tax rate code.
   */
  @JsonProperty("taxRateCode")
  public String getTaxRateCode() {
    return taxRateCode;
  }

  /**
   * @param value Tax rate code.
   */
  @JsonProperty("taxRateCode")
  public void setTaxRateCode(String value) {
    this.taxRateCode = value;
  }

  /**
   * @return Page number.
   */
  @JsonProperty("pageNumber")
  public Integer getPageNumber() {
    return pageNumber;
  }

  /**
   * @param value Page number.
   */
  @JsonProperty("pageNumber")
  public void setPageNumber(Integer value) {
    this.pageNumber = value;
  }

  /**
   * @return Page size.
   */
  @JsonProperty("pageSize")
  public Integer getPageSize() {
    return pageSize;
  }

  /**
   * @param value Page size.
   */
  @JsonProperty("pageSize")
  public void setPageSize(Integer value) {
    this.pageSize = value;
  }
}
