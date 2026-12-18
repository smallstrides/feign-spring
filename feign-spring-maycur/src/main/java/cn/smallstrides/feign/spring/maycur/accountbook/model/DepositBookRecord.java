package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import java.util.Map;

/**
 * Deposit/guarantee ledger entry. Bad-debt remaining amount and bad-debt snapshot remain distinct.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepositBookRecord {
  /** Deposit no. */
  private String depositNo;

  /** Reimburse code. */
  private String reimburseCode;

  /** Contract codes. */
  private List<String> contractCodes;

  /** Expense type biz code. */
  private String expenseTypeBizCode;

  /** No receipt sub type biz code. */
  private String noReceiptSubTypeBizCode;

  /** No receipt type. */
  private String noReceiptType;

  /** Trading partner biz code. */
  private String tradingPartnerBizCode;

  /** Legal entity biz code. */
  private String legalEntityBizCode;

  /** Consume amount. */
  private LedgerAmount consumeAmount;

  /** Done return amount. */
  private LedgerAmount doneReturnAmount;

  /** Process return amount. */
  private LedgerAmount processReturnAmount;

  /** Done amount. */
  private LedgerAmount doneAmount;

  /** Process amount. */
  private LedgerAmount processAmount;

  /** Non receipt amount. */
  private LedgerAmount nonReceiptAmount;

  /** Consume ccy. */
  private String consumeCcy;

  /** Payment date. */
  private Long paymentDate;

  /** Forecast receipt date. */
  private Long forecastReceiptDate;

  /** Receipt medium. */
  private String receiptMedium;

  /** Receipt status. */
  private String receiptStatus;

  /** Status. */
  private String status;

  /** Bad debt reason. */
  private String badDebtReason;

  /** Bad debt amount. */
  private LedgerAmount badDebtAmount;

  /** External voucher no. */
  private String externalVoucherNo;

  /** Custom object. */
  private Map<String, JsonNode> customObject;

  /** Receipt attachments. */
  private List<LedgerAttachment> receiptAttachments;

  /** Created at. */
  private Long createdAt;

  /** Created by employee id. */
  private String createdByEmployeeId;

  /** Age days. */
  private Integer ageDays;

  /**
   * @return Deposit no.
   */
  @JsonProperty("depositNo")
  public String getDepositNo() {
    return depositNo;
  }

  /**
   * @param value Deposit no.
   */
  @JsonProperty("depositNo")
  public void setDepositNo(String value) {
    this.depositNo = value;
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
   * @return Contract codes.
   */
  @JsonProperty("contractCodes")
  public List<String> getContractCodes() {
    return contractCodes;
  }

  /**
   * @param value Contract codes.
   */
  @JsonProperty("contractCodes")
  public void setContractCodes(List<String> value) {
    this.contractCodes = value;
  }

  /**
   * @return Expense type biz code.
   */
  @JsonProperty("expenseTypeBizCode")
  public String getExpenseTypeBizCode() {
    return expenseTypeBizCode;
  }

  /**
   * @param value Expense type biz code.
   */
  @JsonProperty("expenseTypeBizCode")
  public void setExpenseTypeBizCode(String value) {
    this.expenseTypeBizCode = value;
  }

  /**
   * @return No receipt sub type biz code.
   */
  @JsonProperty("noReceiptSubTypeBizCode")
  public String getNoReceiptSubTypeBizCode() {
    return noReceiptSubTypeBizCode;
  }

  /**
   * @param value No receipt sub type biz code.
   */
  @JsonProperty("noReceiptSubTypeBizCode")
  public void setNoReceiptSubTypeBizCode(String value) {
    this.noReceiptSubTypeBizCode = value;
  }

  /**
   * @return No receipt type.
   */
  @JsonProperty("noReceiptType")
  public String getNoReceiptType() {
    return noReceiptType;
  }

  /**
   * @param value No receipt type.
   */
  @JsonProperty("noReceiptType")
  public void setNoReceiptType(String value) {
    this.noReceiptType = value;
  }

  /**
   * @return Trading partner biz code.
   */
  @JsonProperty("tradingPartnerBizCode")
  public String getTradingPartnerBizCode() {
    return tradingPartnerBizCode;
  }

  /**
   * @param value Trading partner biz code.
   */
  @JsonProperty("tradingPartnerBizCode")
  public void setTradingPartnerBizCode(String value) {
    this.tradingPartnerBizCode = value;
  }

  /**
   * @return Legal entity biz code.
   */
  @JsonProperty("legalEntityBizCode")
  public String getLegalEntityBizCode() {
    return legalEntityBizCode;
  }

  /**
   * @param value Legal entity biz code.
   */
  @JsonProperty("legalEntityBizCode")
  public void setLegalEntityBizCode(String value) {
    this.legalEntityBizCode = value;
  }

  /**
   * @return Consume amount.
   */
  @JsonProperty("consumeAmount")
  public LedgerAmount getConsumeAmount() {
    return consumeAmount;
  }

  /**
   * @param value Consume amount.
   */
  @JsonProperty("consumeAmount")
  public void setConsumeAmount(LedgerAmount value) {
    this.consumeAmount = value;
  }

  /**
   * @return Done return amount.
   */
  @JsonProperty("doneReturnAmount")
  public LedgerAmount getDoneReturnAmount() {
    return doneReturnAmount;
  }

  /**
   * @param value Done return amount.
   */
  @JsonProperty("doneReturnAmount")
  public void setDoneReturnAmount(LedgerAmount value) {
    this.doneReturnAmount = value;
  }

  /**
   * @return Process return amount.
   */
  @JsonProperty("processReturnAmount")
  public LedgerAmount getProcessReturnAmount() {
    return processReturnAmount;
  }

  /**
   * @param value Process return amount.
   */
  @JsonProperty("processReturnAmount")
  public void setProcessReturnAmount(LedgerAmount value) {
    this.processReturnAmount = value;
  }

  /**
   * @return Done amount.
   */
  @JsonProperty("doneAmount")
  public LedgerAmount getDoneAmount() {
    return doneAmount;
  }

  /**
   * @param value Done amount.
   */
  @JsonProperty("doneAmount")
  public void setDoneAmount(LedgerAmount value) {
    this.doneAmount = value;
  }

  /**
   * @return Process amount.
   */
  @JsonProperty("processAmount")
  public LedgerAmount getProcessAmount() {
    return processAmount;
  }

  /**
   * @param value Process amount.
   */
  @JsonProperty("processAmount")
  public void setProcessAmount(LedgerAmount value) {
    this.processAmount = value;
  }

  /**
   * @return Non receipt amount.
   */
  @JsonProperty("nonReceiptAmount")
  public LedgerAmount getNonReceiptAmount() {
    return nonReceiptAmount;
  }

  /**
   * @param value Non receipt amount.
   */
  @JsonProperty("nonReceiptAmount")
  public void setNonReceiptAmount(LedgerAmount value) {
    this.nonReceiptAmount = value;
  }

  /**
   * @return Consume ccy.
   */
  @JsonProperty("consumeCcy")
  public String getConsumeCcy() {
    return consumeCcy;
  }

  /**
   * @param value Consume ccy.
   */
  @JsonProperty("consumeCcy")
  public void setConsumeCcy(String value) {
    this.consumeCcy = value;
  }

  /**
   * @return Payment date.
   */
  @JsonProperty("paymentDate")
  public Long getPaymentDate() {
    return paymentDate;
  }

  /**
   * @param value Payment date.
   */
  @JsonProperty("paymentDate")
  public void setPaymentDate(Long value) {
    this.paymentDate = value;
  }

  /**
   * @return Forecast receipt date.
   */
  @JsonProperty("forecastReceiptDate")
  public Long getForecastReceiptDate() {
    return forecastReceiptDate;
  }

  /**
   * @param value Forecast receipt date.
   */
  @JsonProperty("forecastReceiptDate")
  public void setForecastReceiptDate(Long value) {
    this.forecastReceiptDate = value;
  }

  /**
   * @return Receipt medium.
   */
  @JsonProperty("receiptMedium")
  public String getReceiptMedium() {
    return receiptMedium;
  }

  /**
   * @param value Receipt medium.
   */
  @JsonProperty("receiptMedium")
  public void setReceiptMedium(String value) {
    this.receiptMedium = value;
  }

  /**
   * @return Receipt status.
   */
  @JsonProperty("receiptStatus")
  public String getReceiptStatus() {
    return receiptStatus;
  }

  /**
   * @param value Receipt status.
   */
  @JsonProperty("receiptStatus")
  public void setReceiptStatus(String value) {
    this.receiptStatus = value;
  }

  /**
   * @return Status.
   */
  @JsonProperty("status")
  public String getStatus() {
    return status;
  }

  /**
   * @param value Status.
   */
  @JsonProperty("status")
  public void setStatus(String value) {
    this.status = value;
  }

  /**
   * @return Bad debt reason.
   */
  @JsonProperty("badDebtReason")
  public String getBadDebtReason() {
    return badDebtReason;
  }

  /**
   * @param value Bad debt reason.
   */
  @JsonProperty("badDebtReason")
  public void setBadDebtReason(String value) {
    this.badDebtReason = value;
  }

  /**
   * @return Bad debt amount.
   */
  @JsonProperty("badDebtAmount")
  public LedgerAmount getBadDebtAmount() {
    return badDebtAmount;
  }

  /**
   * @param value Bad debt amount.
   */
  @JsonProperty("badDebtAmount")
  public void setBadDebtAmount(LedgerAmount value) {
    this.badDebtAmount = value;
  }

  /**
   * @return External voucher no.
   */
  @JsonProperty("externalVoucherNo")
  public String getExternalVoucherNo() {
    return externalVoucherNo;
  }

  /**
   * @param value External voucher no.
   */
  @JsonProperty("externalVoucherNo")
  public void setExternalVoucherNo(String value) {
    this.externalVoucherNo = value;
  }

  /**
   * @return Custom object.
   */
  @JsonProperty("customObject")
  public Map<String, JsonNode> getCustomObject() {
    return customObject;
  }

  /**
   * @param value Custom object.
   */
  @JsonProperty("customObject")
  public void setCustomObject(Map<String, JsonNode> value) {
    this.customObject = value;
  }

  /**
   * @return Receipt attachments.
   */
  @JsonProperty("receiptAttachments")
  public List<LedgerAttachment> getReceiptAttachments() {
    return receiptAttachments;
  }

  /**
   * @param value Receipt attachments.
   */
  @JsonProperty("receiptAttachments")
  public void setReceiptAttachments(List<LedgerAttachment> value) {
    this.receiptAttachments = value;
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
   * @return Created by employee id.
   */
  @JsonProperty("createdByEmployeeId")
  public String getCreatedByEmployeeId() {
    return createdByEmployeeId;
  }

  /**
   * @param value Created by employee id.
   */
  @JsonProperty("createdByEmployeeId")
  public void setCreatedByEmployeeId(String value) {
    this.createdByEmployeeId = value;
  }

  /**
   * @return Age days.
   */
  @JsonProperty("ageDays")
  public Integer getAgeDays() {
    return ageDays;
  }

  /**
   * @param value Age days.
   */
  @JsonProperty("ageDays")
  public void setAgeDays(Integer value) {
    this.ageDays = value;
  }
}
