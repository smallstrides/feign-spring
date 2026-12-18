package cn.smallstrides.feign.spring.maycur.account.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Enterprise payment account import row, at most 100 per call. legalEntityAuthzs is a literal
 * string, not a list.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EnterpriseAccountInput {
  /** Payer payment type. */
  private String payerPaymentType;

  /** Bank acct name. */
  private String bankAcctName;

  /** Bank acct number. */
  private String bankAcctNumber;

  /** Bank name. */
  private String bankName;

  /** Bank location. */
  private String bankLocation;

  /** Bank branch name. */
  private String bankBranchName;

  /** Bank branch no. */
  private String bankBranchNo;

  /** Certificate type name. */
  private String certificateTypeName;

  /** Certificate code. */
  private String certificateCode;

  /** Account biz code. */
  private String accountBizCode;

  /** Bank country. */
  private String bankCountry;

  /** Swift code. */
  private String swiftCode;

  /** Remark. */
  private String remark;

  /** Legal entity authzs. */
  private String legalEntityAuthzs;

  /** Affiliated enterprise authz. */
  private String affiliatedEnterpriseAuthz;

  /** Abroad bank code en. */
  private String abroadBankCodeEN;

  /** Iban number. */
  private String ibanNumber;

  /** Aba number. */
  private String abaNumber;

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
   * @return Bank branch no.
   */
  @JsonProperty("bankBranchNo")
  public String getBankBranchNo() {
    return bankBranchNo;
  }

  /**
   * @param value Bank branch no.
   */
  @JsonProperty("bankBranchNo")
  public void setBankBranchNo(String value) {
    this.bankBranchNo = value;
  }

  /**
   * @return Certificate type name.
   */
  @JsonProperty("certificateTypeName")
  public String getCertificateTypeName() {
    return certificateTypeName;
  }

  /**
   * @param value Certificate type name.
   */
  @JsonProperty("certificateTypeName")
  public void setCertificateTypeName(String value) {
    this.certificateTypeName = value;
  }

  /**
   * @return Certificate code.
   */
  @JsonProperty("certificateCode")
  public String getCertificateCode() {
    return certificateCode;
  }

  /**
   * @param value Certificate code.
   */
  @JsonProperty("certificateCode")
  public void setCertificateCode(String value) {
    this.certificateCode = value;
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
   * @return Bank country.
   */
  @JsonProperty("bankCountry")
  public String getBankCountry() {
    return bankCountry;
  }

  /**
   * @param value Bank country.
   */
  @JsonProperty("bankCountry")
  public void setBankCountry(String value) {
    this.bankCountry = value;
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
   * @return Legal entity authzs.
   */
  @JsonProperty("legalEntityAuthzs")
  public String getLegalEntityAuthzs() {
    return legalEntityAuthzs;
  }

  /**
   * @param value Legal entity authzs.
   */
  @JsonProperty("legalEntityAuthzs")
  public void setLegalEntityAuthzs(String value) {
    this.legalEntityAuthzs = value;
  }

  /**
   * @return Affiliated enterprise authz.
   */
  @JsonProperty("affiliatedEnterpriseAuthz")
  public String getAffiliatedEnterpriseAuthz() {
    return affiliatedEnterpriseAuthz;
  }

  /**
   * @param value Affiliated enterprise authz.
   */
  @JsonProperty("affiliatedEnterpriseAuthz")
  public void setAffiliatedEnterpriseAuthz(String value) {
    this.affiliatedEnterpriseAuthz = value;
  }

  /**
   * @return Abroad bank code en.
   */
  @JsonProperty("abroadBankCodeEN")
  public String getAbroadBankCodeEN() {
    return abroadBankCodeEN;
  }

  /**
   * @param value Abroad bank code en.
   */
  @JsonProperty("abroadBankCodeEN")
  public void setAbroadBankCodeEN(String value) {
    this.abroadBankCodeEN = value;
  }

  /**
   * @return Iban number.
   */
  @JsonProperty("ibanNumber")
  public String getIbanNumber() {
    return ibanNumber;
  }

  /**
   * @param value Iban number.
   */
  @JsonProperty("ibanNumber")
  public void setIbanNumber(String value) {
    this.ibanNumber = value;
  }

  /**
   * @return Aba number.
   */
  @JsonProperty("abaNumber")
  public String getAbaNumber() {
    return abaNumber;
  }

  /**
   * @param value Aba number.
   */
  @JsonProperty("abaNumber")
  public void setAbaNumber(String value) {
    this.abaNumber = value;
  }
}
