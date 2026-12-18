package cn.smallstrides.feign.spring.maycur.reimburse.model;

import com.fasterxml.jackson.annotation.*;
import java.util.*;

/**
 * Request model for the documented Maycur reimbursement import contract. Optional fields are
 * omitted when null.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContractPayRecord {
  /** Maycur expenseCode value. */
  @JsonProperty("expenseCode")
  private String expenseCode;

  /**
   * Returns expenseCode.
   *
   * @return Maycur expenseCode value.
   */
  public String getExpenseCode() {
    return expenseCode;
  }

  /**
   * Sets expenseCode.
   *
   * @param value Maycur expenseCode value.
   */
  public void setExpenseCode(String value) {
    this.expenseCode = value;
  }

  /** Maycur payAmount value. */
  @JsonProperty("payAmount")
  private Amount payAmount;

  /**
   * Returns payAmount.
   *
   * @return Maycur payAmount value.
   */
  public Amount getPayAmount() {
    return payAmount;
  }

  /**
   * Sets payAmount.
   *
   * @param value Maycur payAmount value.
   */
  public void setPayAmount(Amount value) {
    this.payAmount = value;
  }

  /** Maycur receiveAmount value. */
  @JsonProperty("receiveAmount")
  private Amount receiveAmount;

  /**
   * Returns receiveAmount.
   *
   * @return Maycur receiveAmount value.
   */
  public Amount getReceiveAmount() {
    return receiveAmount;
  }

  /**
   * Sets receiveAmount.
   *
   * @param value Maycur receiveAmount value.
   */
  public void setReceiveAmount(Amount value) {
    this.receiveAmount = value;
  }
}
