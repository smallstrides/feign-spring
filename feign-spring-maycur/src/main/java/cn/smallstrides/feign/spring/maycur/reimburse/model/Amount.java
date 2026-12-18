package cn.smallstrides.feign.spring.maycur.reimburse.model;

import com.fasterxml.jackson.annotation.*;
import java.math.BigDecimal;
import java.util.*;

/**
 * Request model for the documented Maycur reimbursement import contract. Optional fields are
 * omitted when null.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Amount {
  /** Maycur amount value. */
  @JsonProperty("amount")
  private BigDecimal amount;

  /**
   * Returns amount.
   *
   * @return Maycur amount value.
   */
  public BigDecimal getAmount() {
    return amount;
  }

  /**
   * Sets amount.
   *
   * @param value Maycur amount value.
   */
  public void setAmount(BigDecimal value) {
    this.amount = value;
  }

  /** Maycur currency value. */
  @JsonProperty("currency")
  private String currency;

  /**
   * Returns currency.
   *
   * @return Maycur currency value.
   */
  public String getCurrency() {
    return currency;
  }

  /**
   * Sets currency.
   *
   * @param value Maycur currency value.
   */
  public void setCurrency(String value) {
    this.currency = value;
  }

  /** Optional currency-formatted amount from the linked amount reference. */
  private String amountStr;

  /**
   * @return the optional currency-formatted amount
   */
  public String getAmountStr() {
    return amountStr;
  }

  /**
   * @param value the optional currency-formatted amount
   */
  public void setAmountStr(String value) {
    amountStr = value;
  }
}
