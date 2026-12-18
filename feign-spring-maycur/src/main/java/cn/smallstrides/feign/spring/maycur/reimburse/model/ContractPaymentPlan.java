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
public class ContractPaymentPlan {
  /** Maycur code value. */
  @JsonProperty("code")
  private String code;

  /**
   * Returns code.
   *
   * @return Maycur code value.
   */
  public String getCode() {
    return code;
  }

  /**
   * Sets code.
   *
   * @param value Maycur code value.
   */
  public void setCode(String value) {
    this.code = value;
  }

  /** Maycur paymentPlanAmountNow value. */
  @JsonProperty("paymentPlanAmountNow")
  private Amount paymentPlanAmountNow;

  /**
   * Returns paymentPlanAmountNow.
   *
   * @return Maycur paymentPlanAmountNow value.
   */
  public Amount getPaymentPlanAmountNow() {
    return paymentPlanAmountNow;
  }

  /**
   * Sets paymentPlanAmountNow.
   *
   * @param value Maycur paymentPlanAmountNow value.
   */
  public void setPaymentPlanAmountNow(Amount value) {
    this.paymentPlanAmountNow = value;
  }

  /** Maycur receiptAmountNow value. */
  @JsonProperty("receiptAmountNow")
  private Amount receiptAmountNow;

  /**
   * Returns receiptAmountNow.
   *
   * @return Maycur receiptAmountNow value.
   */
  public Amount getReceiptAmountNow() {
    return receiptAmountNow;
  }

  /**
   * Sets receiptAmountNow.
   *
   * @param value Maycur receiptAmountNow value.
   */
  public void setReceiptAmountNow(Amount value) {
    this.receiptAmountNow = value;
  }
}
