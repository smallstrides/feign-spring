package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Complete withholding/VAT detail with independent tax bearer fields and original-currency amounts.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LedgerWithholdingTax {
  /** Consume amount. */
  private LedgerAmount consumeAmount;

  /** Tax authority name. */
  private String taxAuthorityName;

  /** Tax rate. */
  private java.math.BigDecimal taxRate;

  /** Withholding tax amount. */
  private LedgerAmount withholdingTaxAmount;

  /** Current payable amount. */
  private LedgerAmount currentPayableAmount;

  /** Withholding tax bearer. */
  private String withholdingTaxBearer;

  /** Vat tax rate. */
  private java.math.BigDecimal vatTaxRate;

  /** Vat amount. */
  private LedgerAmount vatAmount;

  /** Vat tax bearer. */
  private String vatTaxBearer;

  /**
   * @return Consume amount.
   */
  @JsonProperty("consumeAmount")
  public LedgerAmount getConsumeAmount() {
    return consumeAmount;
  }

  /**
   * @param value Consume amount.
   */
  @JsonProperty("consumeAmount")
  public void setConsumeAmount(LedgerAmount value) {
    this.consumeAmount = value;
  }

  /**
   * @return Tax authority name.
   */
  @JsonProperty("taxAuthorityName")
  public String getTaxAuthorityName() {
    return taxAuthorityName;
  }

  /**
   * @param value Tax authority name.
   */
  @JsonProperty("taxAuthorityName")
  public void setTaxAuthorityName(String value) {
    this.taxAuthorityName = value;
  }

  /**
   * @return Tax rate.
   */
  @JsonProperty("taxRate")
  public java.math.BigDecimal getTaxRate() {
    return taxRate;
  }

  /**
   * @param value Tax rate.
   */
  @JsonProperty("taxRate")
  public void setTaxRate(java.math.BigDecimal value) {
    this.taxRate = value;
  }

  /**
   * @return Withholding tax amount.
   */
  @JsonProperty("withholdingTaxAmount")
  public LedgerAmount getWithholdingTaxAmount() {
    return withholdingTaxAmount;
  }

  /**
   * @param value Withholding tax amount.
   */
  @JsonProperty("withholdingTaxAmount")
  public void setWithholdingTaxAmount(LedgerAmount value) {
    this.withholdingTaxAmount = value;
  }

  /**
   * @return Current payable amount.
   */
  @JsonProperty("currentPayableAmount")
  public LedgerAmount getCurrentPayableAmount() {
    return currentPayableAmount;
  }

  /**
   * @param value Current payable amount.
   */
  @JsonProperty("currentPayableAmount")
  public void setCurrentPayableAmount(LedgerAmount value) {
    this.currentPayableAmount = value;
  }

  /**
   * @return Withholding tax bearer.
   */
  @JsonProperty("withholdingTaxBearer")
  public String getWithholdingTaxBearer() {
    return withholdingTaxBearer;
  }

  /**
   * @param value Withholding tax bearer.
   */
  @JsonProperty("withholdingTaxBearer")
  public void setWithholdingTaxBearer(String value) {
    this.withholdingTaxBearer = value;
  }

  /**
   * @return Vat tax rate.
   */
  @JsonProperty("vatTaxRate")
  public java.math.BigDecimal getVatTaxRate() {
    return vatTaxRate;
  }

  /**
   * @param value Vat tax rate.
   */
  @JsonProperty("vatTaxRate")
  public void setVatTaxRate(java.math.BigDecimal value) {
    this.vatTaxRate = value;
  }

  /**
   * @return Vat amount.
   */
  @JsonProperty("vatAmount")
  public LedgerAmount getVatAmount() {
    return vatAmount;
  }

  /**
   * @param value Vat amount.
   */
  @JsonProperty("vatAmount")
  public void setVatAmount(LedgerAmount value) {
    this.vatAmount = value;
  }

  /**
   * @return Vat tax bearer.
   */
  @JsonProperty("vatTaxBearer")
  public String getVatTaxBearer() {
    return vatTaxBearer;
  }

  /**
   * @param value Vat tax bearer.
   */
  @JsonProperty("vatTaxBearer")
  public void setVatTaxBearer(String value) {
    this.vatTaxBearer = value;
  }
}
