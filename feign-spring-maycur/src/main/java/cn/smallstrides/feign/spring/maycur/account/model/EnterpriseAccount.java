package cn.smallstrides.feign.spring.maycur.account.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Enterprise payment account listing, distinct from the import row schema.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EnterpriseAccount {
  /** Payer payment type. */
  private String payerPaymentType;

  /** Bank branch name. */
  private String bankBranchName;

  /** Bank acct name. */
  private String bankAcctName;

  /** Bank acct number. */
  private String bankAcctNumber;

  /** Bank code. */
  private String bankCode;

  /** Bank name. */
  private String bankName;

  /** Bank location. */
  private String bankLocation;

  /** Bank province place code. */
  private String bankProvincePlaceCode;

  /** Bank city place code. */
  private String bankCityPlaceCode;

  /** Bank city name. */
  private String bankCityName;

  /** Bank province name. */
  private String bankProvinceName;

  /** Account biz code. */
  private String accountBizCode;

  /** Authz legal entity biz codes. */
  private List<String> authzLegalEntityBizCodes;

  /** Bank automatic enable. */
  private Boolean bankAutomaticEnable;

  /** Swift code. */
  private String swiftCode;

  /** Remark. */
  private String remark;

  /** Invoice title zh. */
  private String invoiceTitleZh;

  /** Invoice title en. */
  private String invoiceTitleEn;

  /** Biz code. */
  private String bizCode;

  /** Bank code en. */
  private String bankCodeEN;

  /** Branch number supplied by the response example but omitted from the table. */
  private String bankBranchNo;

  /**
   * @return Payer payment type.
   */
  @JsonProperty("payerPaymentType")
  public String getPayerPaymentType() {
    return payerPaymentType;
  }

  /**
   * @param value Payer payment type.
   */
  @JsonProperty("payerPaymentType")
  public void setPayerPaymentType(String value) {
    this.payerPaymentType = value;
  }

  /**
   * @return Bank branch name.
   */
  @JsonProperty("bankBranchName")
  public String getBankBranchName() {
    return bankBranchName;
  }

  /**
   * @param value Bank branch name.
   */
  @JsonProperty("bankBranchName")
  public void setBankBranchName(String value) {
    this.bankBranchName = value;
  }

  /**
   * @return Bank acct name.
   */
  @JsonProperty("bankAcctName")
  public String getBankAcctName() {
    return bankAcctName;
  }

  /**
   * @param value Bank acct name.
   */
  @JsonProperty("bankAcctName")
  public void setBankAcctName(String value) {
    this.bankAcctName = value;
  }

  /**
   * @return Bank acct number.
   */
  @JsonProperty("bankAcctNumber")
  public String getBankAcctNumber() {
    return bankAcctNumber;
  }

  /**
   * @param value Bank acct number.
   */
  @JsonProperty("bankAcctNumber")
  public void setBankAcctNumber(String value) {
    this.bankAcctNumber = value;
  }

  /**
   * @return Bank code.
   */
  @JsonProperty("bankCode")
  public String getBankCode() {
    return bankCode;
  }

  /**
   * @param value Bank code.
   */
  @JsonProperty("bankCode")
  public void setBankCode(String value) {
    this.bankCode = value;
  }

  /**
   * @return Bank name.
   */
  @JsonProperty("bankName")
  public String getBankName() {
    return bankName;
  }

  /**
   * @param value Bank name.
   */
  @JsonProperty("bankName")
  public void setBankName(String value) {
    this.bankName = value;
  }

  /**
   * @return Bank location.
   */
  @JsonProperty("bankLocation")
  public String getBankLocation() {
    return bankLocation;
  }

  /**
   * @param value Bank location.
   */
  @JsonProperty("bankLocation")
  public void setBankLocation(String value) {
    this.bankLocation = value;
  }

  /**
   * @return Bank province place code.
   */
  @JsonProperty("bankProvincePlaceCode")
  public String getBankProvincePlaceCode() {
    return bankProvincePlaceCode;
  }

  /**
   * @param value Bank province place code.
   */
  @JsonProperty("bankProvincePlaceCode")
  public void setBankProvincePlaceCode(String value) {
    this.bankProvincePlaceCode = value;
  }

  /**
   * @return Bank city place code.
   */
  @JsonProperty("bankCityPlaceCode")
  public String getBankCityPlaceCode() {
    return bankCityPlaceCode;
  }

  /**
   * @param value Bank city place code.
   */
  @JsonProperty("bankCityPlaceCode")
  public void setBankCityPlaceCode(String value) {
    this.bankCityPlaceCode = value;
  }

  /**
   * @return Bank city name.
   */
  @JsonProperty("bankCityName")
  public String getBankCityName() {
    return bankCityName;
  }

  /**
   * @param value Bank city name.
   */
  @JsonProperty("bankCityName")
  public void setBankCityName(String value) {
    this.bankCityName = value;
  }

  /**
   * @return Bank province name.
   */
  @JsonProperty("bankProvinceName")
  public String getBankProvinceName() {
    return bankProvinceName;
  }

  /**
   * @param value Bank province name.
   */
  @JsonProperty("bankProvinceName")
  public void setBankProvinceName(String value) {
    this.bankProvinceName = value;
  }

  /**
   * @return Account biz code.
   */
  @JsonProperty("accountBizCode")
  public String getAccountBizCode() {
    return accountBizCode;
  }

  /**
   * @param value Account biz code.
   */
  @JsonProperty("accountBizCode")
  public void setAccountBizCode(String value) {
    this.accountBizCode = value;
  }

  /**
   * @return Authz legal entity biz codes.
   */
  @JsonProperty("authzLegalEntityBizCodes")
  public List<String> getAuthzLegalEntityBizCodes() {
    return authzLegalEntityBizCodes;
  }

  /**
   * @param value Authz legal entity biz codes.
   */
  @JsonProperty("authzLegalEntityBizCodes")
  public void setAuthzLegalEntityBizCodes(List<String> value) {
    this.authzLegalEntityBizCodes = value;
  }

  /**
   * @return Bank automatic enable.
   */
  @JsonProperty("bankAutomaticEnable")
  public Boolean getBankAutomaticEnable() {
    return bankAutomaticEnable;
  }

  /**
   * @param value Bank automatic enable.
   */
  @JsonProperty("bankAutomaticEnable")
  public void setBankAutomaticEnable(Boolean value) {
    this.bankAutomaticEnable = value;
  }

  /**
   * @return Swift code.
   */
  @JsonProperty("swiftCode")
  public String getSwiftCode() {
    return swiftCode;
  }

  /**
   * @param value Swift code.
   */
  @JsonProperty("swiftCode")
  public void setSwiftCode(String value) {
    this.swiftCode = value;
  }

  /**
   * @return Remark.
   */
  @JsonProperty("remark")
  public String getRemark() {
    return remark;
  }

  /**
   * @param value Remark.
   */
  @JsonProperty("remark")
  public void setRemark(String value) {
    this.remark = value;
  }

  /**
   * @return Invoice title zh.
   */
  @JsonProperty("invoiceTitleZh")
  public String getInvoiceTitleZh() {
    return invoiceTitleZh;
  }

  /**
   * @param value Invoice title zh.
   */
  @JsonProperty("invoiceTitleZh")
  public void setInvoiceTitleZh(String value) {
    this.invoiceTitleZh = value;
  }

  /**
   * @return Invoice title en.
   */
  @JsonProperty("invoiceTitleEn")
  public String getInvoiceTitleEn() {
    return invoiceTitleEn;
  }

  /**
   * @param value Invoice title en.
   */
  @JsonProperty("invoiceTitleEn")
  public void setInvoiceTitleEn(String value) {
    this.invoiceTitleEn = value;
  }

  /**
   * @return Biz code.
   */
  @JsonProperty("bizCode")
  public String getBizCode() {
    return bizCode;
  }

  /**
   * @param value Biz code.
   */
  @JsonProperty("bizCode")
  public void setBizCode(String value) {
    this.bizCode = value;
  }

  /**
   * @return Bank code en.
   */
  @JsonProperty("bankCodeEN")
  public String getBankCodeEN() {
    return bankCodeEN;
  }

  /**
   * @param value Bank code en.
   */
  @JsonProperty("bankCodeEN")
  public void setBankCodeEN(String value) {
    this.bankCodeEN = value;
  }

  /**
   * @return Branch number supplied by the response example but omitted from the table.
   */
  @JsonProperty("bankBranchNo")
  public String getBankBranchNo() {
    return bankBranchNo;
  }

  /**
   * @param value Branch number supplied by the response example but omitted from the table.
   */
  @JsonProperty("bankBranchNo")
  public void setBankBranchNo(String value) {
    this.bankBranchNo = value;
  }
}
