package cn.smallstrides.feign.spring.maycur.tax.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Validation failure at a specific tax hierarchy node; an error rolls back the entire batch.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaxSyncError {
  /** Authority code. */
  private String authorityCode;

  /** Tax type code. */
  private String taxTypeCode;

  /** Tax rate code. */
  private String taxRateCode;

  /** Error code. */
  private String errorCode;

  /** Message. */
  private String message;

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
   * @return Error code.
   */
  @JsonProperty("errorCode")
  public String getErrorCode() {
    return errorCode;
  }

  /**
   * @param value Error code.
   */
  @JsonProperty("errorCode")
  public void setErrorCode(String value) {
    this.errorCode = value;
  }

  /**
   * @return Message.
   */
  @JsonProperty("message")
  public String getMessage() {
    return message;
  }

  /**
   * @param value Message.
   */
  @JsonProperty("message")
  public void setMessage(String value) {
    this.message = value;
  }
}
