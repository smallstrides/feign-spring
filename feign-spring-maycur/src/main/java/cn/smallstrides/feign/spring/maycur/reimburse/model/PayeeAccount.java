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
public class PayeeAccount {
  /** Maycur bankAcctName value. */
  @JsonProperty("bankAcctName")
  private String bankAcctName;

  /**
   * Returns bankAcctName.
   *
   * @return Maycur bankAcctName value.
   */
  public String getBankAcctName() {
    return bankAcctName;
  }

  /**
   * Sets bankAcctName.
   *
   * @param value Maycur bankAcctName value.
   */
  public void setBankAcctName(String value) {
    this.bankAcctName = value;
  }

  /** Maycur bankAcctNumber value. */
  @JsonProperty("bankAcctNumber")
  private String bankAcctNumber;

  /**
   * Returns bankAcctNumber.
   *
   * @return Maycur bankAcctNumber value.
   */
  public String getBankAcctNumber() {
    return bankAcctNumber;
  }

  /**
   * Sets bankAcctNumber.
   *
   * @param value Maycur bankAcctNumber value.
   */
  public void setBankAcctNumber(String value) {
    this.bankAcctNumber = value;
  }

  /** Maycur paymentType value. */
  @JsonProperty("paymentType")
  private String paymentType;

  /**
   * Returns paymentType.
   *
   * @return Maycur paymentType value.
   */
  public String getPaymentType() {
    return paymentType;
  }

  /**
   * Sets paymentType.
   *
   * @param value Maycur paymentType value.
   */
  public void setPaymentType(String value) {
    this.paymentType = value;
  }

  /** Maycur accountType value. */
  @JsonProperty("accountType")
  private String accountType;

  /**
   * Returns accountType.
   *
   * @return Maycur accountType value.
   */
  public String getAccountType() {
    return accountType;
  }

  /**
   * Sets accountType.
   *
   * @param value Maycur accountType value.
   */
  public void setAccountType(String value) {
    this.accountType = value;
  }

  /** Maycur bankBranchNo value. */
  @JsonProperty("bankBranchNo")
  private String bankBranchNo;

  /**
   * Returns bankBranchNo.
   *
   * @return Maycur bankBranchNo value.
   */
  public String getBankBranchNo() {
    return bankBranchNo;
  }

  /**
   * Sets bankBranchNo.
   *
   * @param value Maycur bankBranchNo value.
   */
  public void setBankBranchNo(String value) {
    this.bankBranchNo = value;
  }
}
