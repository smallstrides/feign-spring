package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Expense ledger record including complete participant and international withholding tax details.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExpenseBookRecord {
  /** Code. */
  private String code;

  /** Expense type name. */
  private String expenseTypeName;

  /** Expense type code. */
  private String expenseTypeCode;

  /** Reimburse status. */
  private String reimburseStatus;

  /** Created at. */
  private Long createdAt;

  /** Consume time. */
  private LedgerDate consumeTime;

  /** User name. */
  private String userName;

  /** Employee id. */
  private String employeeId;

  /** Legal entity name. */
  private String legalEntityName;

  /** Department name. */
  private String departmentName;

  /** Receipt amount. */
  private LedgerAmount receiptAmount;

  /** Approved consume amount. */
  private LedgerAmount approvedConsumeAmount;

  /** Tax amount. */
  private LedgerAmount taxAmount;

  /** Tax deduction amount. */
  private LedgerAmount taxDeductionAmount;

  /** Settle type. */
  private String settleType;

  /** Corp type. */
  private String corpType;

  /** Dyna tags. */
  private List<LedgerTag> dynaTags;

  /** Source type. */
  private String sourceType;

  /** Reimburse code. */
  private String reimburseCode;

  /** Corp expense responsible users. */
  private List<LedgerCoverUser> corpExpenseResponsibleUsers;

  /** Budget fail reason. */
  private String budgetFailReason;

  /** Comments. */
  private String comments;

  /** Pre consume code. */
  private String preConsumeCode;

  /** Pre consume status. */
  private String preConsumeStatus;

  /** Withholding tax. */
  private List<LedgerWithholdingTax> withholdingTax;

  /**
   * @return Code.
   */
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  /**
   * @param value Code.
   */
  @JsonProperty("code")
  public void setCode(String value) {
    this.code = value;
  }

  /**
   * @return Expense type name.
   */
  @JsonProperty("expenseTypeName")
  public String getExpenseTypeName() {
    return expenseTypeName;
  }

  /**
   * @param value Expense type name.
   */
  @JsonProperty("expenseTypeName")
  public void setExpenseTypeName(String value) {
    this.expenseTypeName = value;
  }

  /**
   * @return Expense type code.
   */
  @JsonProperty("expenseTypeCode")
  public String getExpenseTypeCode() {
    return expenseTypeCode;
  }

  /**
   * @param value Expense type code.
   */
  @JsonProperty("expenseTypeCode")
  public void setExpenseTypeCode(String value) {
    this.expenseTypeCode = value;
  }

  /**
   * @return Reimburse status.
   */
  @JsonProperty("reimburseStatus")
  public String getReimburseStatus() {
    return reimburseStatus;
  }

  /**
   * @param value Reimburse status.
   */
  @JsonProperty("reimburseStatus")
  public void setReimburseStatus(String value) {
    this.reimburseStatus = value;
  }

  /**
   * @return Created at.
   */
  @JsonProperty("createdAt")
  public Long getCreatedAt() {
    return createdAt;
  }

  /**
   * @param value Created at.
   */
  @JsonProperty("createdAt")
  public void setCreatedAt(Long value) {
    this.createdAt = value;
  }

  /**
   * @return Consume time.
   */
  @JsonProperty("consumeTime")
  public LedgerDate getConsumeTime() {
    return consumeTime;
  }

  /**
   * @param value Consume time.
   */
  @JsonProperty("consumeTime")
  public void setConsumeTime(LedgerDate value) {
    this.consumeTime = value;
  }

  /**
   * @return User name.
   */
  @JsonProperty("userName")
  public String getUserName() {
    return userName;
  }

  /**
   * @param value User name.
   */
  @JsonProperty("userName")
  public void setUserName(String value) {
    this.userName = value;
  }

  /**
   * @return Employee id.
   */
  @JsonProperty("employeeId")
  public String getEmployeeId() {
    return employeeId;
  }

  /**
   * @param value Employee id.
   */
  @JsonProperty("employeeId")
  public void setEmployeeId(String value) {
    this.employeeId = value;
  }

  /**
   * @return Legal entity name.
   */
  @JsonProperty("legalEntityName")
  public String getLegalEntityName() {
    return legalEntityName;
  }

  /**
   * @param value Legal entity name.
   */
  @JsonProperty("legalEntityName")
  public void setLegalEntityName(String value) {
    this.legalEntityName = value;
  }

  /**
   * @return Department name.
   */
  @JsonProperty("departmentName")
  public String getDepartmentName() {
    return departmentName;
  }

  /**
   * @param value Department name.
   */
  @JsonProperty("departmentName")
  public void setDepartmentName(String value) {
    this.departmentName = value;
  }

  /**
   * @return Receipt amount.
   */
  @JsonProperty("receiptAmount")
  public LedgerAmount getReceiptAmount() {
    return receiptAmount;
  }

  /**
   * @param value Receipt amount.
   */
  @JsonProperty("receiptAmount")
  public void setReceiptAmount(LedgerAmount value) {
    this.receiptAmount = value;
  }

  /**
   * @return Approved consume amount.
   */
  @JsonProperty("approvedConsumeAmount")
  public LedgerAmount getApprovedConsumeAmount() {
    return approvedConsumeAmount;
  }

  /**
   * @param value Approved consume amount.
   */
  @JsonProperty("approvedConsumeAmount")
  public void setApprovedConsumeAmount(LedgerAmount value) {
    this.approvedConsumeAmount = value;
  }

  /**
   * @return Tax amount.
   */
  @JsonProperty("taxAmount")
  public LedgerAmount getTaxAmount() {
    return taxAmount;
  }

  /**
   * @param value Tax amount.
   */
  @JsonProperty("taxAmount")
  public void setTaxAmount(LedgerAmount value) {
    this.taxAmount = value;
  }

  /**
   * @return Tax deduction amount.
   */
  @JsonProperty("taxDeductionAmount")
  public LedgerAmount getTaxDeductionAmount() {
    return taxDeductionAmount;
  }

  /**
   * @param value Tax deduction amount.
   */
  @JsonProperty("taxDeductionAmount")
  public void setTaxDeductionAmount(LedgerAmount value) {
    this.taxDeductionAmount = value;
  }

  /**
   * @return Settle type.
   */
  @JsonProperty("settleType")
  public String getSettleType() {
    return settleType;
  }

  /**
   * @param value Settle type.
   */
  @JsonProperty("settleType")
  public void setSettleType(String value) {
    this.settleType = value;
  }

  /**
   * @return Corp type.
   */
  @JsonProperty("corpType")
  public String getCorpType() {
    return corpType;
  }

  /**
   * @param value Corp type.
   */
  @JsonProperty("corpType")
  public void setCorpType(String value) {
    this.corpType = value;
  }

  /**
   * @return Dyna tags.
   */
  @JsonProperty("dynaTags")
  public List<LedgerTag> getDynaTags() {
    return dynaTags;
  }

  /**
   * @param value Dyna tags.
   */
  @JsonProperty("dynaTags")
  public void setDynaTags(List<LedgerTag> value) {
    this.dynaTags = value;
  }

  /**
   * @return Source type.
   */
  @JsonProperty("sourceType")
  public String getSourceType() {
    return sourceType;
  }

  /**
   * @param value Source type.
   */
  @JsonProperty("sourceType")
  public void setSourceType(String value) {
    this.sourceType = value;
  }

  /**
   * @return Reimburse code.
   */
  @JsonProperty("reimburseCode")
  public String getReimburseCode() {
    return reimburseCode;
  }

  /**
   * @param value Reimburse code.
   */
  @JsonProperty("reimburseCode")
  public void setReimburseCode(String value) {
    this.reimburseCode = value;
  }

  /**
   * @return Corp expense responsible users.
   */
  @JsonProperty("corpExpenseResponsibleUsers")
  public List<LedgerCoverUser> getCorpExpenseResponsibleUsers() {
    return corpExpenseResponsibleUsers;
  }

  /**
   * @param value Corp expense responsible users.
   */
  @JsonProperty("corpExpenseResponsibleUsers")
  public void setCorpExpenseResponsibleUsers(List<LedgerCoverUser> value) {
    this.corpExpenseResponsibleUsers = value;
  }

  /**
   * @return Budget fail reason.
   */
  @JsonProperty("budgetFailReason")
  public String getBudgetFailReason() {
    return budgetFailReason;
  }

  /**
   * @param value Budget fail reason.
   */
  @JsonProperty("budgetFailReason")
  public void setBudgetFailReason(String value) {
    this.budgetFailReason = value;
  }

  /**
   * @return Comments.
   */
  @JsonProperty("comments")
  public String getComments() {
    return comments;
  }

  /**
   * @param value Comments.
   */
  @JsonProperty("comments")
  public void setComments(String value) {
    this.comments = value;
  }

  /**
   * @return Pre consume code.
   */
  @JsonProperty("preConsumeCode")
  public String getPreConsumeCode() {
    return preConsumeCode;
  }

  /**
   * @param value Pre consume code.
   */
  @JsonProperty("preConsumeCode")
  public void setPreConsumeCode(String value) {
    this.preConsumeCode = value;
  }

  /**
   * @return Pre consume status.
   */
  @JsonProperty("preConsumeStatus")
  public String getPreConsumeStatus() {
    return preConsumeStatus;
  }

  /**
   * @param value Pre consume status.
   */
  @JsonProperty("preConsumeStatus")
  public void setPreConsumeStatus(String value) {
    this.preConsumeStatus = value;
  }

  /**
   * @return Withholding tax.
   */
  @JsonProperty("withholdingTax")
  public List<LedgerWithholdingTax> getWithholdingTax() {
    return withholdingTax;
  }

  /**
   * @param value Withholding tax.
   */
  @JsonProperty("withholdingTax")
  public void setWithholdingTax(List<LedgerWithholdingTax> value) {
    this.withholdingTax = value;
  }
}
