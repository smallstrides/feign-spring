package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * One management scope condition. Conditions are ORed; fields within a condition are ANDed.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserGroupCondition {
  /** Department biz codes. */
  private List<String> departmentBizCodes;

  /** Current department biz codes. */
  private List<String> currentDepartmentBizCodes;

  /** Department biz codes include allocations. */
  private List<String> departmentBizCodesIncludeAllocations;

  /** Current department biz codes include allocations. */
  private List<String> currentDepartmentBizCodesIncludeAllocations;

  /** Request user department biz codes. */
  private List<String> requestUserDepartmentBizCodes;

  /** Request user current department biz codes. */
  private List<String> requestUserCurrentDepartmentBizCodes;

  /** Internal user department biz codes. */
  private List<String> internalUserDepartmentBizCodes;

  /** Internal user current department biz codes. */
  private List<String> internalUserCurrentDepartmentBizCodes;

  /** Legal entity biz codes. */
  private List<String> legalEntityBizCodes;

  /** Reference datas. */
  private List<InternalReferenceCondition> referenceDatas;

  /** External reference datas. */
  private List<ExternalReferenceCondition> externalReferenceDatas;

  /** Share reference datas. */
  private List<InternalReferenceCondition> shareReferenceDatas;

  /** Not expression. */
  private Boolean notExpression;

  /** Expense type total amount condition. */
  private ExpenseAmountCondition expenseTypeTotalAmountCondition;

  /** Loan form amount condition. */
  private LoanAmountCondition loanFormAmountCondition;

  /**
   * @return Department biz codes.
   */
  public List<String> getDepartmentBizCodes() {
    return departmentBizCodes;
  }

  /**
   * @param value Department biz codes.
   */
  public void setDepartmentBizCodes(List<String> value) {
    this.departmentBizCodes = value;
  }

  /**
   * @return Current department biz codes.
   */
  public List<String> getCurrentDepartmentBizCodes() {
    return currentDepartmentBizCodes;
  }

  /**
   * @param value Current department biz codes.
   */
  public void setCurrentDepartmentBizCodes(List<String> value) {
    this.currentDepartmentBizCodes = value;
  }

  /**
   * @return Department biz codes include allocations.
   */
  public List<String> getDepartmentBizCodesIncludeAllocations() {
    return departmentBizCodesIncludeAllocations;
  }

  /**
   * @param value Department biz codes include allocations.
   */
  public void setDepartmentBizCodesIncludeAllocations(List<String> value) {
    this.departmentBizCodesIncludeAllocations = value;
  }

  /**
   * @return Current department biz codes include allocations.
   */
  public List<String> getCurrentDepartmentBizCodesIncludeAllocations() {
    return currentDepartmentBizCodesIncludeAllocations;
  }

  /**
   * @param value Current department biz codes include allocations.
   */
  public void setCurrentDepartmentBizCodesIncludeAllocations(List<String> value) {
    this.currentDepartmentBizCodesIncludeAllocations = value;
  }

  /**
   * @return Request user department biz codes.
   */
  public List<String> getRequestUserDepartmentBizCodes() {
    return requestUserDepartmentBizCodes;
  }

  /**
   * @param value Request user department biz codes.
   */
  public void setRequestUserDepartmentBizCodes(List<String> value) {
    this.requestUserDepartmentBizCodes = value;
  }

  /**
   * @return Request user current department biz codes.
   */
  public List<String> getRequestUserCurrentDepartmentBizCodes() {
    return requestUserCurrentDepartmentBizCodes;
  }

  /**
   * @param value Request user current department biz codes.
   */
  public void setRequestUserCurrentDepartmentBizCodes(List<String> value) {
    this.requestUserCurrentDepartmentBizCodes = value;
  }

  /**
   * @return Internal user department biz codes.
   */
  public List<String> getInternalUserDepartmentBizCodes() {
    return internalUserDepartmentBizCodes;
  }

  /**
   * @param value Internal user department biz codes.
   */
  public void setInternalUserDepartmentBizCodes(List<String> value) {
    this.internalUserDepartmentBizCodes = value;
  }

  /**
   * @return Internal user current department biz codes.
   */
  public List<String> getInternalUserCurrentDepartmentBizCodes() {
    return internalUserCurrentDepartmentBizCodes;
  }

  /**
   * @param value Internal user current department biz codes.
   */
  public void setInternalUserCurrentDepartmentBizCodes(List<String> value) {
    this.internalUserCurrentDepartmentBizCodes = value;
  }

  /**
   * @return Legal entity biz codes.
   */
  public List<String> getLegalEntityBizCodes() {
    return legalEntityBizCodes;
  }

  /**
   * @param value Legal entity biz codes.
   */
  public void setLegalEntityBizCodes(List<String> value) {
    this.legalEntityBizCodes = value;
  }

  /**
   * @return Reference datas.
   */
  public List<InternalReferenceCondition> getReferenceDatas() {
    return referenceDatas;
  }

  /**
   * @param value Reference datas.
   */
  public void setReferenceDatas(List<InternalReferenceCondition> value) {
    this.referenceDatas = value;
  }

  /**
   * @return External reference datas.
   */
  public List<ExternalReferenceCondition> getExternalReferenceDatas() {
    return externalReferenceDatas;
  }

  /**
   * @param value External reference datas.
   */
  public void setExternalReferenceDatas(List<ExternalReferenceCondition> value) {
    this.externalReferenceDatas = value;
  }

  /**
   * @return Share reference datas.
   */
  public List<InternalReferenceCondition> getShareReferenceDatas() {
    return shareReferenceDatas;
  }

  /**
   * @param value Share reference datas.
   */
  public void setShareReferenceDatas(List<InternalReferenceCondition> value) {
    this.shareReferenceDatas = value;
  }

  /**
   * @return Not expression.
   */
  public Boolean getNotExpression() {
    return notExpression;
  }

  /**
   * @param value Not expression.
   */
  public void setNotExpression(Boolean value) {
    this.notExpression = value;
  }

  /**
   * @return Expense type total amount condition.
   */
  public ExpenseAmountCondition getExpenseTypeTotalAmountCondition() {
    return expenseTypeTotalAmountCondition;
  }

  /**
   * @param value Expense type total amount condition.
   */
  public void setExpenseTypeTotalAmountCondition(ExpenseAmountCondition value) {
    this.expenseTypeTotalAmountCondition = value;
  }

  /**
   * @return Loan form amount condition.
   */
  public LoanAmountCondition getLoanFormAmountCondition() {
    return loanFormAmountCondition;
  }

  /**
   * @param value Loan form amount condition.
   */
  public void setLoanFormAmountCondition(LoanAmountCondition value) {
    this.loanFormAmountCondition = value;
  }
}
