package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Expense type sum comparison. Amount is a string and operators remain literal.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExpenseAmountCondition {
  /** Expense type total amount comparison. */
  private String expenseTypeTotalAmountComparison;

  /** Expense type total amount included expense type biz codes. */
  private List<String> expenseTypeTotalAmountIncludedExpenseTypeBizCodes;

  /** Expense type total amount. */
  private String expenseTypeTotalAmount;

  /**
   * @return Expense type total amount comparison.
   */
  public String getExpenseTypeTotalAmountComparison() {
    return expenseTypeTotalAmountComparison;
  }

  /**
   * @param value Expense type total amount comparison.
   */
  public void setExpenseTypeTotalAmountComparison(String value) {
    this.expenseTypeTotalAmountComparison = value;
  }

  /**
   * @return Expense type total amount included expense type biz codes.
   */
  public List<String> getExpenseTypeTotalAmountIncludedExpenseTypeBizCodes() {
    return expenseTypeTotalAmountIncludedExpenseTypeBizCodes;
  }

  /**
   * @param value Expense type total amount included expense type biz codes.
   */
  public void setExpenseTypeTotalAmountIncludedExpenseTypeBizCodes(List<String> value) {
    this.expenseTypeTotalAmountIncludedExpenseTypeBizCodes = value;
  }

  /**
   * @return Expense type total amount.
   */
  public String getExpenseTypeTotalAmount() {
    return expenseTypeTotalAmount;
  }

  /**
   * @param value Expense type total amount.
   */
  public void setExpenseTypeTotalAmount(String value) {
    this.expenseTypeTotalAmount = value;
  }
}
