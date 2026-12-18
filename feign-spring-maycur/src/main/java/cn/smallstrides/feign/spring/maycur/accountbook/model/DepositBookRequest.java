package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Deposit/guarantee ledger search with explicit pagination, business-code filters and typed custom
 * searches.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepositBookRequest {
  /** Statuses. */
  private List<String> statuses;

  /** Reimburse codes. */
  private List<String> reimburseCodes;

  /** Expense type biz codes. */
  private List<String> expenseTypeBizCodes;

  /** No receipt sub type biz codes. */
  private List<String> noReceiptSubTypeBizCodes;

  /** No receipt types. */
  private List<String> noReceiptTypes;

  /** Trading partner biz codes. */
  private List<String> tradingPartnerBizCodes;

  /** Legal entity biz codes. */
  private List<String> legalEntityBizCodes;

  /** External voucher nos. */
  private List<String> externalVoucherNos;

  /** Receipt statuses. */
  private List<String> receiptStatuses;

  /** Receipt medium. */
  private String receiptMedium;

  /** Responsible employee ids. */
  private List<String> responsibleEmployeeIds;

  /** Payment date start. */
  private Long paymentDateStart;

  /** Payment date end. */
  private Long paymentDateEnd;

  /** Forecast receipt date start. */
  private Long forecastReceiptDateStart;

  /** Forecast receipt date end. */
  private Long forecastReceiptDateEnd;

  /** Item searches. */
  private List<DepositBookSearch> itemSearches;

  /** Single text searches. */
  private List<DepositBookSearch> singleTextSearches;

  /** Multi text searches. */
  private List<DepositBookSearch> multiTextSearches;

  /** Number searches. */
  private List<DepositBookSearch> numberSearches;

  /** Amount searches. */
  private List<DepositBookSearch> amountSearches;

  /** Date time searches. */
  private List<DepositBookSearch> dateTimeSearches;

  /** Staff searches. */
  private List<DepositBookSearch> staffSearches;

  /** Serial number searches. */
  private List<DepositBookSearch> serialNumberSearches;

  /** Sort field. */
  private String sortField;

  /** Sort direction. */
  private String sortDirection;

  /** Page no. */
  private Integer pageNo;

  /** Page size. */
  private Integer pageSize;

  /**
   * @return Statuses.
   */
  @JsonProperty("statuses")
  public List<String> getStatuses() {
    return statuses;
  }

  /**
   * @param value Statuses.
   */
  @JsonProperty("statuses")
  public void setStatuses(List<String> value) {
    this.statuses = value;
  }

  /**
   * @return Reimburse codes.
   */
  @JsonProperty("reimburseCodes")
  public List<String> getReimburseCodes() {
    return reimburseCodes;
  }

  /**
   * @param value Reimburse codes.
   */
  @JsonProperty("reimburseCodes")
  public void setReimburseCodes(List<String> value) {
    this.reimburseCodes = value;
  }

  /**
   * @return Expense type biz codes.
   */
  @JsonProperty("expenseTypeBizCodes")
  public List<String> getExpenseTypeBizCodes() {
    return expenseTypeBizCodes;
  }

  /**
   * @param value Expense type biz codes.
   */
  @JsonProperty("expenseTypeBizCodes")
  public void setExpenseTypeBizCodes(List<String> value) {
    this.expenseTypeBizCodes = value;
  }

  /**
   * @return No receipt sub type biz codes.
   */
  @JsonProperty("noReceiptSubTypeBizCodes")
  public List<String> getNoReceiptSubTypeBizCodes() {
    return noReceiptSubTypeBizCodes;
  }

  /**
   * @param value No receipt sub type biz codes.
   */
  @JsonProperty("noReceiptSubTypeBizCodes")
  public void setNoReceiptSubTypeBizCodes(List<String> value) {
    this.noReceiptSubTypeBizCodes = value;
  }

  /**
   * @return No receipt types.
   */
  @JsonProperty("noReceiptTypes")
  public List<String> getNoReceiptTypes() {
    return noReceiptTypes;
  }

  /**
   * @param value No receipt types.
   */
  @JsonProperty("noReceiptTypes")
  public void setNoReceiptTypes(List<String> value) {
    this.noReceiptTypes = value;
  }

  /**
   * @return Trading partner biz codes.
   */
  @JsonProperty("tradingPartnerBizCodes")
  public List<String> getTradingPartnerBizCodes() {
    return tradingPartnerBizCodes;
  }

  /**
   * @param value Trading partner biz codes.
   */
  @JsonProperty("tradingPartnerBizCodes")
  public void setTradingPartnerBizCodes(List<String> value) {
    this.tradingPartnerBizCodes = value;
  }

  /**
   * @return Legal entity biz codes.
   */
  @JsonProperty("legalEntityBizCodes")
  public List<String> getLegalEntityBizCodes() {
    return legalEntityBizCodes;
  }

  /**
   * @param value Legal entity biz codes.
   */
  @JsonProperty("legalEntityBizCodes")
  public void setLegalEntityBizCodes(List<String> value) {
    this.legalEntityBizCodes = value;
  }

  /**
   * @return External voucher nos.
   */
  @JsonProperty("externalVoucherNos")
  public List<String> getExternalVoucherNos() {
    return externalVoucherNos;
  }

  /**
   * @param value External voucher nos.
   */
  @JsonProperty("externalVoucherNos")
  public void setExternalVoucherNos(List<String> value) {
    this.externalVoucherNos = value;
  }

  /**
   * @return Receipt statuses.
   */
  @JsonProperty("receiptStatuses")
  public List<String> getReceiptStatuses() {
    return receiptStatuses;
  }

  /**
   * @param value Receipt statuses.
   */
  @JsonProperty("receiptStatuses")
  public void setReceiptStatuses(List<String> value) {
    this.receiptStatuses = value;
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
   * @return Responsible employee ids.
   */
  @JsonProperty("responsibleEmployeeIds")
  public List<String> getResponsibleEmployeeIds() {
    return responsibleEmployeeIds;
  }

  /**
   * @param value Responsible employee ids.
   */
  @JsonProperty("responsibleEmployeeIds")
  public void setResponsibleEmployeeIds(List<String> value) {
    this.responsibleEmployeeIds = value;
  }

  /**
   * @return Payment date start.
   */
  @JsonProperty("paymentDateStart")
  public Long getPaymentDateStart() {
    return paymentDateStart;
  }

  /**
   * @param value Payment date start.
   */
  @JsonProperty("paymentDateStart")
  public void setPaymentDateStart(Long value) {
    this.paymentDateStart = value;
  }

  /**
   * @return Payment date end.
   */
  @JsonProperty("paymentDateEnd")
  public Long getPaymentDateEnd() {
    return paymentDateEnd;
  }

  /**
   * @param value Payment date end.
   */
  @JsonProperty("paymentDateEnd")
  public void setPaymentDateEnd(Long value) {
    this.paymentDateEnd = value;
  }

  /**
   * @return Forecast receipt date start.
   */
  @JsonProperty("forecastReceiptDateStart")
  public Long getForecastReceiptDateStart() {
    return forecastReceiptDateStart;
  }

  /**
   * @param value Forecast receipt date start.
   */
  @JsonProperty("forecastReceiptDateStart")
  public void setForecastReceiptDateStart(Long value) {
    this.forecastReceiptDateStart = value;
  }

  /**
   * @return Forecast receipt date end.
   */
  @JsonProperty("forecastReceiptDateEnd")
  public Long getForecastReceiptDateEnd() {
    return forecastReceiptDateEnd;
  }

  /**
   * @param value Forecast receipt date end.
   */
  @JsonProperty("forecastReceiptDateEnd")
  public void setForecastReceiptDateEnd(Long value) {
    this.forecastReceiptDateEnd = value;
  }

  /**
   * @return Item searches.
   */
  @JsonProperty("itemSearches")
  public List<DepositBookSearch> getItemSearches() {
    return itemSearches;
  }

  /**
   * @param value Item searches.
   */
  @JsonProperty("itemSearches")
  public void setItemSearches(List<DepositBookSearch> value) {
    this.itemSearches = value;
  }

  /**
   * @return Single text searches.
   */
  @JsonProperty("singleTextSearches")
  public List<DepositBookSearch> getSingleTextSearches() {
    return singleTextSearches;
  }

  /**
   * @param value Single text searches.
   */
  @JsonProperty("singleTextSearches")
  public void setSingleTextSearches(List<DepositBookSearch> value) {
    this.singleTextSearches = value;
  }

  /**
   * @return Multi text searches.
   */
  @JsonProperty("multiTextSearches")
  public List<DepositBookSearch> getMultiTextSearches() {
    return multiTextSearches;
  }

  /**
   * @param value Multi text searches.
   */
  @JsonProperty("multiTextSearches")
  public void setMultiTextSearches(List<DepositBookSearch> value) {
    this.multiTextSearches = value;
  }

  /**
   * @return Number searches.
   */
  @JsonProperty("numberSearches")
  public List<DepositBookSearch> getNumberSearches() {
    return numberSearches;
  }

  /**
   * @param value Number searches.
   */
  @JsonProperty("numberSearches")
  public void setNumberSearches(List<DepositBookSearch> value) {
    this.numberSearches = value;
  }

  /**
   * @return Amount searches.
   */
  @JsonProperty("amountSearches")
  public List<DepositBookSearch> getAmountSearches() {
    return amountSearches;
  }

  /**
   * @param value Amount searches.
   */
  @JsonProperty("amountSearches")
  public void setAmountSearches(List<DepositBookSearch> value) {
    this.amountSearches = value;
  }

  /**
   * @return Date time searches.
   */
  @JsonProperty("dateTimeSearches")
  public List<DepositBookSearch> getDateTimeSearches() {
    return dateTimeSearches;
  }

  /**
   * @param value Date time searches.
   */
  @JsonProperty("dateTimeSearches")
  public void setDateTimeSearches(List<DepositBookSearch> value) {
    this.dateTimeSearches = value;
  }

  /**
   * @return Staff searches.
   */
  @JsonProperty("staffSearches")
  public List<DepositBookSearch> getStaffSearches() {
    return staffSearches;
  }

  /**
   * @param value Staff searches.
   */
  @JsonProperty("staffSearches")
  public void setStaffSearches(List<DepositBookSearch> value) {
    this.staffSearches = value;
  }

  /**
   * @return Serial number searches.
   */
  @JsonProperty("serialNumberSearches")
  public List<DepositBookSearch> getSerialNumberSearches() {
    return serialNumberSearches;
  }

  /**
   * @param value Serial number searches.
   */
  @JsonProperty("serialNumberSearches")
  public void setSerialNumberSearches(List<DepositBookSearch> value) {
    this.serialNumberSearches = value;
  }

  /**
   * @return Sort field.
   */
  @JsonProperty("sortField")
  public String getSortField() {
    return sortField;
  }

  /**
   * @param value Sort field.
   */
  @JsonProperty("sortField")
  public void setSortField(String value) {
    this.sortField = value;
  }

  /**
   * @return Sort direction.
   */
  @JsonProperty("sortDirection")
  public String getSortDirection() {
    return sortDirection;
  }

  /**
   * @param value Sort direction.
   */
  @JsonProperty("sortDirection")
  public void setSortDirection(String value) {
    this.sortDirection = value;
  }

  /**
   * @return Page no.
   */
  @JsonProperty("pageNo")
  public Integer getPageNo() {
    return pageNo;
  }

  /**
   * @param value Page no.
   */
  @JsonProperty("pageNo")
  public void setPageNo(Integer value) {
    this.pageNo = value;
  }

  /**
   * @return Page size.
   */
  @JsonProperty("pageSize")
  public Integer getPageSize() {
    return pageSize;
  }

  /**
   * @param value Page size.
   */
  @JsonProperty("pageSize")
  public void setPageSize(Integer value) {
    this.pageSize = value;
  }
}
