package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Loan amount comparison retaining the documented spelling discrepancy without silent aliases.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LoanAmountCondition {
  /** Loan form amount comparison. */
  private String loanFormAmountComparison;

  /** Loan forml amount. */
  private String loanFormlAmount;

  /** Loan amount field used by the example, distinct from table spelling loanFormlAmount. */
  private String loanFormAmount;

  /**
   * @return Loan form amount comparison.
   */
  public String getLoanFormAmountComparison() {
    return loanFormAmountComparison;
  }

  /**
   * @param value Loan form amount comparison.
   */
  public void setLoanFormAmountComparison(String value) {
    this.loanFormAmountComparison = value;
  }

  /**
   * @return Loan forml amount.
   */
  public String getLoanFormlAmount() {
    return loanFormlAmount;
  }

  /**
   * @param value Loan forml amount.
   */
  public void setLoanFormlAmount(String value) {
    this.loanFormlAmount = value;
  }

  /**
   * @return Loan amount field used by the example, distinct from table spelling loanFormlAmount.
   */
  public String getLoanFormAmount() {
    return loanFormAmount;
  }

  /**
   * @param value Loan amount field used by the example, distinct from table spelling
   *     loanFormlAmount.
   */
  public void setLoanFormAmount(String value) {
    this.loanFormAmount = value;
  }
}
