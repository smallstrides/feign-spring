package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Exact monetary amount and currency, retaining sample-only exchange and display metadata.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LedgerAmount {
  /** Amount. */
  private java.math.BigDecimal amount;

  /** Currency. */
  private String currency;

  /** Sample-only custom exchange rate. */
  private java.math.BigDecimal customExchangeRate;

  /** Sample-only original formatted amount string. */
  private String amountStr;

  /**
   * @return Amount.
   */
  @JsonProperty("amount")
  public java.math.BigDecimal getAmount() {
    return amount;
  }

  /**
   * @param value Amount.
   */
  @JsonProperty("amount")
  public void setAmount(java.math.BigDecimal value) {
    this.amount = value;
  }

  /**
   * @return Currency.
   */
  @JsonProperty("currency")
  public String getCurrency() {
    return currency;
  }

  /**
   * @param value Currency.
   */
  @JsonProperty("currency")
  public void setCurrency(String value) {
    this.currency = value;
  }

  /**
   * @return Sample-only custom exchange rate.
   */
  @JsonProperty("customExchangeRate")
  public java.math.BigDecimal getCustomExchangeRate() {
    return customExchangeRate;
  }

  /**
   * @param value Sample-only custom exchange rate.
   */
  @JsonProperty("customExchangeRate")
  public void setCustomExchangeRate(java.math.BigDecimal value) {
    this.customExchangeRate = value;
  }

  /**
   * @return Sample-only original formatted amount string.
   */
  @JsonProperty("amountStr")
  public String getAmountStr() {
    return amountStr;
  }

  /**
   * @param value Sample-only original formatted amount string.
   */
  @JsonProperty("amountStr")
  public void setAmountStr(String value) {
    this.amountStr = value;
  }
}
