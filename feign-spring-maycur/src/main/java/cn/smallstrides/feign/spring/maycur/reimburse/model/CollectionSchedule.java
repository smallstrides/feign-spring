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
public class CollectionSchedule {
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

  /** Maycur amountRatio value. */
  @JsonProperty("amountRatio")
  private Object amountRatio;

  /**
   * Returns amountRatio.
   *
   * @return Maycur amountRatio value.
   */
  public Object getAmountRatio() {
    return amountRatio;
  }

  /**
   * Sets amountRatio.
   *
   * @param value Maycur amountRatio value.
   */
  public void setAmountRatio(Object value) {
    this.amountRatio = value;
  }

  /** Maycur amount value. */
  @JsonProperty("amount")
  private Amount amount;

  /**
   * Returns amount.
   *
   * @return Maycur amount value.
   */
  public Amount getAmount() {
    return amount;
  }

  /**
   * Sets amount.
   *
   * @param value Maycur amount value.
   */
  public void setAmount(Amount value) {
    this.amount = value;
  }

  /** Maycur installmentInfo value. */
  @JsonProperty("installmentInfo")
  private InstallmentInfo installmentInfo;

  /**
   * Returns installmentInfo.
   *
   * @return Maycur installmentInfo value.
   */
  public InstallmentInfo getInstallmentInfo() {
    return installmentInfo;
  }

  /**
   * Sets installmentInfo.
   *
   * @param value Maycur installmentInfo value.
   */
  public void setInstallmentInfo(InstallmentInfo value) {
    this.installmentInfo = value;
  }

  /** Maycur collectionTradingPartnerBizCode value. */
  @JsonProperty("collectionTradingPartnerBizCode")
  private String collectionTradingPartnerBizCode;

  /**
   * Returns collectionTradingPartnerBizCode.
   *
   * @return Maycur collectionTradingPartnerBizCode value.
   */
  public String getCollectionTradingPartnerBizCode() {
    return collectionTradingPartnerBizCode;
  }

  /**
   * Sets collectionTradingPartnerBizCode.
   *
   * @param value Maycur collectionTradingPartnerBizCode value.
   */
  public void setCollectionTradingPartnerBizCode(String value) {
    this.collectionTradingPartnerBizCode = value;
  }

  /** Maycur collectionUserEmployeeId value. */
  @JsonProperty("collectionUserEmployeeId")
  private String collectionUserEmployeeId;

  /**
   * Returns collectionUserEmployeeId.
   *
   * @return Maycur collectionUserEmployeeId value.
   */
  public String getCollectionUserEmployeeId() {
    return collectionUserEmployeeId;
  }

  /**
   * Sets collectionUserEmployeeId.
   *
   * @param value Maycur collectionUserEmployeeId value.
   */
  public void setCollectionUserEmployeeId(String value) {
    this.collectionUserEmployeeId = value;
  }

  /** Maycur collectionUserName value. */
  @JsonProperty("collectionUserName")
  private String collectionUserName;

  /**
   * Returns collectionUserName.
   *
   * @return Maycur collectionUserName value.
   */
  public String getCollectionUserName() {
    return collectionUserName;
  }

  /**
   * Sets collectionUserName.
   *
   * @param value Maycur collectionUserName value.
   */
  public void setCollectionUserName(String value) {
    this.collectionUserName = value;
  }

  /** Maycur collectionUserTargetScope value. */
  @JsonProperty("collectionUserTargetScope")
  private String collectionUserTargetScope;

  /**
   * Returns collectionUserTargetScope.
   *
   * @return Maycur collectionUserTargetScope value.
   */
  public String getCollectionUserTargetScope() {
    return collectionUserTargetScope;
  }

  /**
   * Sets collectionUserTargetScope.
   *
   * @param value Maycur collectionUserTargetScope value.
   */
  public void setCollectionUserTargetScope(String value) {
    this.collectionUserTargetScope = value;
  }

  /** Maycur collectionType value. */
  @JsonProperty("collectionType")
  private String collectionType;

  /**
   * Returns collectionType.
   *
   * @return Maycur collectionType value.
   */
  public String getCollectionType() {
    return collectionType;
  }

  /**
   * Sets collectionType.
   *
   * @param value Maycur collectionType value.
   */
  public void setCollectionType(String value) {
    this.collectionType = value;
  }

  /** Maycur acceptanceDraftCode value. */
  @JsonProperty("acceptanceDraftCode")
  private String acceptanceDraftCode;

  /**
   * Returns acceptanceDraftCode.
   *
   * @return Maycur acceptanceDraftCode value.
   */
  public String getAcceptanceDraftCode() {
    return acceptanceDraftCode;
  }

  /**
   * Sets acceptanceDraftCode.
   *
   * @param value Maycur acceptanceDraftCode value.
   */
  public void setAcceptanceDraftCode(String value) {
    this.acceptanceDraftCode = value;
  }

  /** Maycur acceptanceIssueDate value. */
  @JsonProperty("acceptanceIssueDate")
  private String acceptanceIssueDate;

  /**
   * Returns acceptanceIssueDate.
   *
   * @return Maycur acceptanceIssueDate value.
   */
  public String getAcceptanceIssueDate() {
    return acceptanceIssueDate;
  }

  /**
   * Sets acceptanceIssueDate.
   *
   * @param value Maycur acceptanceIssueDate value.
   */
  public void setAcceptanceIssueDate(String value) {
    this.acceptanceIssueDate = value;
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
}
