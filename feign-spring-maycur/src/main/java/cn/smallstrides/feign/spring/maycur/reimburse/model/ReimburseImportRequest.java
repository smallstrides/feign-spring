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
public class ReimburseImportRequest {
  /** Maycur formCode value. */
  @JsonProperty("formCode")
  private String formCode;

  /**
   * Returns formCode.
   *
   * @return Maycur formCode value.
   */
  public String getFormCode() {
    return formCode;
  }

  /**
   * Sets formCode.
   *
   * @param value Maycur formCode value.
   */
  public void setFormCode(String value) {
    this.formCode = value;
  }

  /** Maycur reimburseName value. */
  @JsonProperty("reimburseName")
  private String reimburseName;

  /**
   * Returns reimburseName.
   *
   * @return Maycur reimburseName value.
   */
  public String getReimburseName() {
    return reimburseName;
  }

  /**
   * Sets reimburseName.
   *
   * @param value Maycur reimburseName value.
   */
  public void setReimburseName(String value) {
    this.reimburseName = value;
  }

  /** Maycur formSubTypeBizCode value. */
  @JsonProperty("formSubTypeBizCode")
  private String formSubTypeBizCode;

  /**
   * Returns formSubTypeBizCode.
   *
   * @return Maycur formSubTypeBizCode value.
   */
  public String getFormSubTypeBizCode() {
    return formSubTypeBizCode;
  }

  /**
   * Sets formSubTypeBizCode.
   *
   * @param value Maycur formSubTypeBizCode value.
   */
  public void setFormSubTypeBizCode(String value) {
    this.formSubTypeBizCode = value;
  }

  /** Maycur submittedUserEmployeeId value. */
  @JsonProperty("submittedUserEmployeeId")
  private String submittedUserEmployeeId;

  /**
   * Returns submittedUserEmployeeId.
   *
   * @return Maycur submittedUserEmployeeId value.
   */
  public String getSubmittedUserEmployeeId() {
    return submittedUserEmployeeId;
  }

  /**
   * Sets submittedUserEmployeeId.
   *
   * @param value Maycur submittedUserEmployeeId value.
   */
  public void setSubmittedUserEmployeeId(String value) {
    this.submittedUserEmployeeId = value;
  }

  /** Maycur legalEntityBizCode value. */
  @JsonProperty("legalEntityBizCode")
  private String legalEntityBizCode;

  /**
   * Returns legalEntityBizCode.
   *
   * @return Maycur legalEntityBizCode value.
   */
  public String getLegalEntityBizCode() {
    return legalEntityBizCode;
  }

  /**
   * Sets legalEntityBizCode.
   *
   * @param value Maycur legalEntityBizCode value.
   */
  public void setLegalEntityBizCode(String value) {
    this.legalEntityBizCode = value;
  }

  /** Maycur coverUserEmployeeId value. */
  @JsonProperty("coverUserEmployeeId")
  private String coverUserEmployeeId;

  /**
   * Returns coverUserEmployeeId.
   *
   * @return Maycur coverUserEmployeeId value.
   */
  public String getCoverUserEmployeeId() {
    return coverUserEmployeeId;
  }

  /**
   * Sets coverUserEmployeeId.
   *
   * @param value Maycur coverUserEmployeeId value.
   */
  public void setCoverUserEmployeeId(String value) {
    this.coverUserEmployeeId = value;
  }

  /** Maycur coverDepartmentBizCode value. */
  @JsonProperty("coverDepartmentBizCode")
  private String coverDepartmentBizCode;

  /**
   * Returns coverDepartmentBizCode.
   *
   * @return Maycur coverDepartmentBizCode value.
   */
  public String getCoverDepartmentBizCode() {
    return coverDepartmentBizCode;
  }

  /**
   * Sets coverDepartmentBizCode.
   *
   * @param value Maycur coverDepartmentBizCode value.
   */
  public void setCoverDepartmentBizCode(String value) {
    this.coverDepartmentBizCode = value;
  }

  /** Maycur requestDepartmentBizCode value. */
  @JsonProperty("requestDepartmentBizCode")
  private String requestDepartmentBizCode;

  /**
   * Returns requestDepartmentBizCode.
   *
   * @return Maycur requestDepartmentBizCode value.
   */
  public String getRequestDepartmentBizCode() {
    return requestDepartmentBizCode;
  }

  /**
   * Sets requestDepartmentBizCode.
   *
   * @param value Maycur requestDepartmentBizCode value.
   */
  public void setRequestDepartmentBizCode(String value) {
    this.requestDepartmentBizCode = value;
  }

  /** Maycur comments value. */
  @JsonProperty("comments")
  private String comments;

  /**
   * Returns comments.
   *
   * @return Maycur comments value.
   */
  public String getComments() {
    return comments;
  }

  /**
   * Sets comments.
   *
   * @param value Maycur comments value.
   */
  public void setComments(String value) {
    this.comments = value;
  }

  /** Maycur paymentSceneBizCode value. */
  @JsonProperty("paymentSceneBizCode")
  private String paymentSceneBizCode;

  /**
   * Returns paymentSceneBizCode.
   *
   * @return Maycur paymentSceneBizCode value.
   */
  public String getPaymentSceneBizCode() {
    return paymentSceneBizCode;
  }

  /**
   * Sets paymentSceneBizCode.
   *
   * @param value Maycur paymentSceneBizCode value.
   */
  public void setPaymentSceneBizCode(String value) {
    this.paymentSceneBizCode = value;
  }

  /** Maycur installmentExpectDateZoneId value. */
  @JsonProperty("installmentExpectDateZoneId")
  private String installmentExpectDateZoneId;

  /**
   * Returns installmentExpectDateZoneId.
   *
   * @return Maycur installmentExpectDateZoneId value.
   */
  public String getInstallmentExpectDateZoneId() {
    return installmentExpectDateZoneId;
  }

  /**
   * Sets installmentExpectDateZoneId.
   *
   * @param value Maycur installmentExpectDateZoneId value.
   */
  public void setInstallmentExpectDateZoneId(String value) {
    this.installmentExpectDateZoneId = value;
  }

  /** Maycur tradingPartnerBizCode value. */
  @JsonProperty("tradingPartnerBizCode")
  private String tradingPartnerBizCode;

  /**
   * Returns tradingPartnerBizCode.
   *
   * @return Maycur tradingPartnerBizCode value.
   */
  public String getTradingPartnerBizCode() {
    return tradingPartnerBizCode;
  }

  /**
   * Sets tradingPartnerBizCode.
   *
   * @param value Maycur tradingPartnerBizCode value.
   */
  public void setTradingPartnerBizCode(String value) {
    this.tradingPartnerBizCode = value;
  }

  /** Maycur contractCode value. */
  @JsonProperty("contractCode")
  private String contractCode;

  /**
   * Returns contractCode.
   *
   * @return Maycur contractCode value.
   */
  public String getContractCode() {
    return contractCode;
  }

  /**
   * Sets contractCode.
   *
   * @param value Maycur contractCode value.
   */
  public void setContractCode(String value) {
    this.contractCode = value;
  }

  /** Maycur reimburseFormDataPlanPayTimeZoneId value. */
  @JsonProperty("reimburseFormDataPlanPayTimeZoneId")
  private String reimburseFormDataPlanPayTimeZoneId;

  /**
   * Returns reimburseFormDataPlanPayTimeZoneId.
   *
   * @return Maycur reimburseFormDataPlanPayTimeZoneId value.
   */
  public String getReimburseFormDataPlanPayTimeZoneId() {
    return reimburseFormDataPlanPayTimeZoneId;
  }

  /**
   * Sets reimburseFormDataPlanPayTimeZoneId.
   *
   * @param value Maycur reimburseFormDataPlanPayTimeZoneId value.
   */
  public void setReimburseFormDataPlanPayTimeZoneId(String value) {
    this.reimburseFormDataPlanPayTimeZoneId = value;
  }

  /** Maycur acceptCcyCode value. */
  @JsonProperty("acceptCcyCode")
  private String acceptCcyCode;

  /**
   * Returns acceptCcyCode.
   *
   * @return Maycur acceptCcyCode value.
   */
  public String getAcceptCcyCode() {
    return acceptCcyCode;
  }

  /**
   * Sets acceptCcyCode.
   *
   * @param value Maycur acceptCcyCode value.
   */
  public void setAcceptCcyCode(String value) {
    this.acceptCcyCode = value;
  }

  /** Maycur remittanceRemark value. */
  @JsonProperty("remittanceRemark")
  private String remittanceRemark;

  /**
   * Returns remittanceRemark.
   *
   * @return Maycur remittanceRemark value.
   */
  public String getRemittanceRemark() {
    return remittanceRemark;
  }

  /**
   * Sets remittanceRemark.
   *
   * @param value Maycur remittanceRemark value.
   */
  public void setRemittanceRemark(String value) {
    this.remittanceRemark = value;
  }

  /** Maycur invoiceBagCode value. */
  @JsonProperty("invoiceBagCode")
  private String invoiceBagCode;

  /**
   * Returns invoiceBagCode.
   *
   * @return Maycur invoiceBagCode value.
   */
  public String getInvoiceBagCode() {
    return invoiceBagCode;
  }

  /**
   * Sets invoiceBagCode.
   *
   * @param value Maycur invoiceBagCode value.
   */
  public void setInvoiceBagCode(String value) {
    this.invoiceBagCode = value;
  }

  /** Maycur reportPositionBizCode value. */
  @JsonProperty("reportPositionBizCode")
  private String reportPositionBizCode;

  /**
   * Returns reportPositionBizCode.
   *
   * @return Maycur reportPositionBizCode value.
   */
  public String getReportPositionBizCode() {
    return reportPositionBizCode;
  }

  /**
   * Sets reportPositionBizCode.
   *
   * @param value Maycur reportPositionBizCode value.
   */
  public void setReportPositionBizCode(String value) {
    this.reportPositionBizCode = value;
  }

  /** Maycur budgetOccupyTimeZoneId value. */
  @JsonProperty("budgetOccupyTimeZoneId")
  private String budgetOccupyTimeZoneId;

  /**
   * Returns budgetOccupyTimeZoneId.
   *
   * @return Maycur budgetOccupyTimeZoneId value.
   */
  public String getBudgetOccupyTimeZoneId() {
    return budgetOccupyTimeZoneId;
  }

  /**
   * Sets budgetOccupyTimeZoneId.
   *
   * @param value Maycur budgetOccupyTimeZoneId value.
   */
  public void setBudgetOccupyTimeZoneId(String value) {
    this.budgetOccupyTimeZoneId = value;
  }

  /** Maycur submittedTime value. */
  @JsonProperty("submittedTime")
  private Long submittedTime;

  /**
   * Returns submittedTime.
   *
   * @return Maycur submittedTime value.
   */
  public Long getSubmittedTime() {
    return submittedTime;
  }

  /**
   * Sets submittedTime.
   *
   * @param value Maycur submittedTime value.
   */
  public void setSubmittedTime(Long value) {
    this.submittedTime = value;
  }

  /** Maycur reimburseFormDataPlanPayTime value. */
  @JsonProperty("reimburseFormDataPlanPayTime")
  private Long reimburseFormDataPlanPayTime;

  /**
   * Returns reimburseFormDataPlanPayTime.
   *
   * @return Maycur reimburseFormDataPlanPayTime value.
   */
  public Long getReimburseFormDataPlanPayTime() {
    return reimburseFormDataPlanPayTime;
  }

  /**
   * Sets reimburseFormDataPlanPayTime.
   *
   * @param value Maycur reimburseFormDataPlanPayTime value.
   */
  public void setReimburseFormDataPlanPayTime(Long value) {
    this.reimburseFormDataPlanPayTime = value;
  }

  /** Maycur budgetOccupyTime value. */
  @JsonProperty("budgetOccupyTime")
  private Long budgetOccupyTime;

  /**
   * Returns budgetOccupyTime.
   *
   * @return Maycur budgetOccupyTime value.
   */
  public Long getBudgetOccupyTime() {
    return budgetOccupyTime;
  }

  /**
   * Sets budgetOccupyTime.
   *
   * @param value Maycur budgetOccupyTime value.
   */
  public void setBudgetOccupyTime(Long value) {
    this.budgetOccupyTime = value;
  }

  /** Maycur stagingFlag value. */
  @JsonProperty("stagingFlag")
  private Boolean stagingFlag;

  /**
   * Returns stagingFlag.
   *
   * @return Maycur stagingFlag value.
   */
  public Boolean getStagingFlag() {
    return stagingFlag;
  }

  /**
   * Sets stagingFlag.
   *
   * @param value Maycur stagingFlag value.
   */
  public void setStagingFlag(Boolean value) {
    this.stagingFlag = value;
  }

  /** Maycur deleteFail value. */
  @JsonProperty("deleteFail")
  private Boolean deleteFail;

  /**
   * Returns deleteFail.
   *
   * @return Maycur deleteFail value.
   */
  public Boolean getDeleteFail() {
    return deleteFail;
  }

  /**
   * Sets deleteFail.
   *
   * @param value Maycur deleteFail value.
   */
  public void setDeleteFail(Boolean value) {
    this.deleteFail = value;
  }

  /** Maycur deleteReimburseExpense value. */
  @JsonProperty("deleteReimburseExpense")
  private Boolean deleteReimburseExpense;

  /**
   * Returns deleteReimburseExpense.
   *
   * @return Maycur deleteReimburseExpense value.
   */
  public Boolean getDeleteReimburseExpense() {
    return deleteReimburseExpense;
  }

  /**
   * Sets deleteReimburseExpense.
   *
   * @param value Maycur deleteReimburseExpense value.
   */
  public void setDeleteReimburseExpense(Boolean value) {
    this.deleteReimburseExpense = value;
  }

  /** Maycur nonCheckContractAgent value. */
  @JsonProperty("nonCheckContractAgent")
  private Boolean nonCheckContractAgent;

  /**
   * Returns nonCheckContractAgent.
   *
   * @return Maycur nonCheckContractAgent value.
   */
  public Boolean getNonCheckContractAgent() {
    return nonCheckContractAgent;
  }

  /**
   * Sets nonCheckContractAgent.
   *
   * @param value Maycur nonCheckContractAgent value.
   */
  public void setNonCheckContractAgent(Boolean value) {
    this.nonCheckContractAgent = value;
  }

  /** Maycur autoFillTradingPartnerByContract value. */
  @JsonProperty("autoFillTradingPartnerByContract")
  private Boolean autoFillTradingPartnerByContract;

  /**
   * Returns autoFillTradingPartnerByContract.
   *
   * @return Maycur autoFillTradingPartnerByContract value.
   */
  public Boolean getAutoFillTradingPartnerByContract() {
    return autoFillTradingPartnerByContract;
  }

  /**
   * Sets autoFillTradingPartnerByContract.
   *
   * @param value Maycur autoFillTradingPartnerByContract value.
   */
  public void setAutoFillTradingPartnerByContract(Boolean value) {
    this.autoFillTradingPartnerByContract = value;
  }

  /** Maycur checkUserScope value. */
  @JsonProperty("checkUserScope")
  private Boolean checkUserScope;

  /**
   * Returns checkUserScope.
   *
   * @return Maycur checkUserScope value.
   */
  public Boolean getCheckUserScope() {
    return checkUserScope;
  }

  /**
   * Sets checkUserScope.
   *
   * @param value Maycur checkUserScope value.
   */
  public void setCheckUserScope(Boolean value) {
    this.checkUserScope = value;
  }

  /** Maycur payeeAccount value. */
  @JsonProperty("payeeAccount")
  private PayeeAccount payeeAccount;

  /**
   * Returns payeeAccount.
   *
   * @return Maycur payeeAccount value.
   */
  public PayeeAccount getPayeeAccount() {
    return payeeAccount;
  }

  /**
   * Sets payeeAccount.
   *
   * @param value Maycur payeeAccount value.
   */
  public void setPayeeAccount(PayeeAccount value) {
    this.payeeAccount = value;
  }

  /** Maycur payerAccount value. */
  @JsonProperty("payerAccount")
  private PayerAccount payerAccount;

  /**
   * Returns payerAccount.
   *
   * @return Maycur payerAccount value.
   */
  public PayerAccount getPayerAccount() {
    return payerAccount;
  }

  /**
   * Sets payerAccount.
   *
   * @param value Maycur payerAccount value.
   */
  public void setPayerAccount(PayerAccount value) {
    this.payerAccount = value;
  }

  /** Maycur collectionSchedule value. */
  @JsonProperty("collectionSchedule")
  private List<CollectionSchedule> collectionSchedule;

  /**
   * Returns collectionSchedule.
   *
   * @return Maycur collectionSchedule value.
   */
  public List<CollectionSchedule> getCollectionSchedule() {
    return collectionSchedule;
  }

  /**
   * Sets collectionSchedule.
   *
   * @param value Maycur collectionSchedule value.
   */
  public void setCollectionSchedule(List<CollectionSchedule> value) {
    this.collectionSchedule = value;
  }

  /** Maycur expenseCodes value. */
  @JsonProperty("expenseCodes")
  private List<String> expenseCodes;

  /**
   * Returns expenseCodes.
   *
   * @return Maycur expenseCodes value.
   */
  public List<String> getExpenseCodes() {
    return expenseCodes;
  }

  /**
   * Sets expenseCodes.
   *
   * @param value Maycur expenseCodes value.
   */
  public void setExpenseCodes(List<String> value) {
    this.expenseCodes = value;
  }

  /** Maycur customObject value. */
  @JsonProperty("customObject")
  private Map<String, Object> customObject;

  /**
   * Returns customObject.
   *
   * @return Maycur customObject value.
   */
  public Map<String, Object> getCustomObject() {
    return customObject;
  }

  /**
   * Sets customObject.
   *
   * @param value Maycur customObject value.
   */
  public void setCustomObject(Map<String, Object> value) {
    this.customObject = value;
  }

  /** Maycur preConsumeCodeList value. */
  @JsonProperty("preConsumeCodeList")
  private List<String> preConsumeCodeList;

  /**
   * Returns preConsumeCodeList.
   *
   * @return Maycur preConsumeCodeList value.
   */
  public List<String> getPreConsumeCodeList() {
    return preConsumeCodeList;
  }

  /**
   * Sets preConsumeCodeList.
   *
   * @param value Maycur preConsumeCodeList value.
   */
  public void setPreConsumeCodeList(List<String> value) {
    this.preConsumeCodeList = value;
  }

  /** Maycur contractList value. */
  @JsonProperty("contractList")
  private List<ContractAssociated> contractList;

  /**
   * Returns contractList.
   *
   * @return Maycur contractList value.
   */
  public List<ContractAssociated> getContractList() {
    return contractList;
  }

  /**
   * Sets contractList.
   *
   * @param value Maycur contractList value.
   */
  public void setContractList(List<ContractAssociated> value) {
    this.contractList = value;
  }

  /** Maycur contractPaymentPlans value. */
  @JsonProperty("contractPaymentPlans")
  private List<ContractPaymentPlan> contractPaymentPlans;

  /**
   * Returns contractPaymentPlans.
   *
   * @return Maycur contractPaymentPlans value.
   */
  public List<ContractPaymentPlan> getContractPaymentPlans() {
    return contractPaymentPlans;
  }

  /**
   * Sets contractPaymentPlans.
   *
   * @param value Maycur contractPaymentPlans value.
   */
  public void setContractPaymentPlans(List<ContractPaymentPlan> value) {
    this.contractPaymentPlans = value;
  }

  /** Maycur contractPayRecords value. */
  @JsonProperty("contractPayRecords")
  private List<ContractPayRecord> contractPayRecords;

  /**
   * Returns contractPayRecords.
   *
   * @return Maycur contractPayRecords value.
   */
  public List<ContractPayRecord> getContractPayRecords() {
    return contractPayRecords;
  }

  /**
   * Sets contractPayRecords.
   *
   * @param value Maycur contractPayRecords value.
   */
  public void setContractPayRecords(List<ContractPayRecord> value) {
    this.contractPayRecords = value;
  }

  /** Participant container or list; the root field table and linked schema disagree. */
  @JsonProperty("travelPartnerInfo")
  private Object travelPartnerInfo;

  /**
   * Returns travelPartnerInfo.
   *
   * @return Participant container or list; the root field table and linked schema disagree.
   */
  public Object getTravelPartnerInfo() {
    return travelPartnerInfo;
  }

  /**
   * Sets travelPartnerInfo.
   *
   * @param value Participant container or list; the root field table and linked schema disagree.
   */
  public void setTravelPartnerInfo(Object value) {
    this.travelPartnerInfo = value;
  }

  /** Maycur travelRouteList value. */
  @JsonProperty("travelRouteList")
  private List<TravelRoute> travelRouteList;

  /**
   * Returns travelRouteList.
   *
   * @return Maycur travelRouteList value.
   */
  public List<TravelRoute> getTravelRouteList() {
    return travelRouteList;
  }

  /**
   * Sets travelRouteList.
   *
   * @param value Maycur travelRouteList value.
   */
  public void setTravelRouteList(List<TravelRoute> value) {
    this.travelRouteList = value;
  }

  /** Maycur associatedForm value. */
  @JsonProperty("associatedForm")
  private List<AssociatedForm> associatedForm;

  /**
   * Returns associatedForm.
   *
   * @return Maycur associatedForm value.
   */
  public List<AssociatedForm> getAssociatedForm() {
    return associatedForm;
  }

  /**
   * Sets associatedForm.
   *
   * @param value Maycur associatedForm value.
   */
  public void setAssociatedForm(List<AssociatedForm> value) {
    this.associatedForm = value;
  }

  /** Maycur associatedExternalFormCodes value. */
  @JsonProperty("associatedExternalFormCodes")
  private List<String> associatedExternalFormCodes;

  /**
   * Returns associatedExternalFormCodes.
   *
   * @return Maycur associatedExternalFormCodes value.
   */
  public List<String> getAssociatedExternalFormCodes() {
    return associatedExternalFormCodes;
  }

  /**
   * Sets associatedExternalFormCodes.
   *
   * @param value Maycur associatedExternalFormCodes value.
   */
  public void setAssociatedExternalFormCodes(List<String> value) {
    this.associatedExternalFormCodes = value;
  }

  /** Maycur associatedPayableForms value. */
  @JsonProperty("associatedPayableForms")
  private List<AssociatedPayableForm> associatedPayableForms;

  /**
   * Returns associatedPayableForms.
   *
   * @return Maycur associatedPayableForms value.
   */
  public List<AssociatedPayableForm> getAssociatedPayableForms() {
    return associatedPayableForms;
  }

  /**
   * Sets associatedPayableForms.
   *
   * @param value Maycur associatedPayableForms value.
   */
  public void setAssociatedPayableForms(List<AssociatedPayableForm> value) {
    this.associatedPayableForms = value;
  }

  /** Maycur loanFormCodes value. */
  @JsonProperty("loanFormCodes")
  private List<String> loanFormCodes;

  /**
   * Returns loanFormCodes.
   *
   * @return Maycur loanFormCodes value.
   */
  public List<String> getLoanFormCodes() {
    return loanFormCodes;
  }

  /**
   * Sets loanFormCodes.
   *
   * @param value Maycur loanFormCodes value.
   */
  public void setLoanFormCodes(List<String> value) {
    this.loanFormCodes = value;
  }

  /** Maycur loanDeductionHistoryList value. */
  @JsonProperty("loanDeductionHistoryList")
  private List<DeductionHistory> loanDeductionHistoryList;

  /**
   * Returns loanDeductionHistoryList.
   *
   * @return Maycur loanDeductionHistoryList value.
   */
  public List<DeductionHistory> getLoanDeductionHistoryList() {
    return loanDeductionHistoryList;
  }

  /**
   * Sets loanDeductionHistoryList.
   *
   * @param value Maycur loanDeductionHistoryList value.
   */
  public void setLoanDeductionHistoryList(List<DeductionHistory> value) {
    this.loanDeductionHistoryList = value;
  }
}
