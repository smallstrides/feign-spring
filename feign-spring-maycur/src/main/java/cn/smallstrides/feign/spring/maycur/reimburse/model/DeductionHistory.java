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
public class DeductionHistory {
  /** Maycur loanFormCode value. */
  @JsonProperty("loanFormCode")
  private String loanFormCode;

  /**
   * Returns loanFormCode.
   *
   * @return Maycur loanFormCode value.
   */
  public String getLoanFormCode() {
    return loanFormCode;
  }

  /**
   * Sets loanFormCode.
   *
   * @param value Maycur loanFormCode value.
   */
  public void setLoanFormCode(String value) {
    this.loanFormCode = value;
  }

  /** Maycur deductionAmount value. */
  @JsonProperty("deductionAmount")
  private BigDecimal deductionAmount;

  /**
   * Returns deductionAmount.
   *
   * @return Maycur deductionAmount value.
   */
  public BigDecimal getDeductionAmount() {
    return deductionAmount;
  }

  /**
   * Sets deductionAmount.
   *
   * @param value Maycur deductionAmount value.
   */
  public void setDeductionAmount(BigDecimal value) {
    this.deductionAmount = value;
  }
}
