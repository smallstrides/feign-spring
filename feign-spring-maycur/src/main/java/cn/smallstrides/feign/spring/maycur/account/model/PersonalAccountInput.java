package cn.smallstrides.feign.spring.maycur.account.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Personal payment account input; exact capitalized country-specific wire names are preserved with
 * JsonProperty.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PersonalAccountInput {
  /** Payment type. */
  private String paymentType;

  /** Account name. */
  private String accountName;

  /** Account number. */
  private String accountNumber;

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

  /** Identification. */
  private String identification;

  /** Default account. */
  private Boolean defaultAccount;

  /** Remark. */
  private String remark;

  /** Bank card type. */
  private String bankCardType;

  /** Country. */
  private String country;

  /** Swift code. */
  private String swiftCode;

  /** Abroad payee address. */
  private String abroadPayeeAddress;

  /** Abroad payee city. */
  private String abroadPayeeCity;

  /** Abroad payee province code. */
  private String abroadPayeeProvinceCode;

  /** Abroad payee postal code. */
  private String abroadPayeePostalCode;

  /** Mx abm code. */
  private String mxAbmCode;

  /** Abroad bank address. */
  private String abroadBankAddress;

  /** Accept ccy. */
  private String acceptCcy;

  /** Iban. */
  private String iban;

  /** Bank identification number. */
  private String bankIdentificationNumber;

  /** Abroad bank branch no. */
  private String abroadBankBranchNo;

  /** Abroad payee account type. */
  private String abroadPayeeAccountType;

  /** Payee duty paragraph. */
  private String payeeDutyParagraph;

  /** Cci. */
  private String CCI;

  /** Routing number. */
  private String routingNumber;

  /** Payee phone no. */
  private String payeePhoneNo;

  /** Bank id. */
  private String bankID;

  /** Branch transit number. */
  private String branchTransitNumber;

  /** Cuitno. */
  private String CUITNo;

  /** Cbuno. */
  private String CBUNo;

  /** Dni_passport. */
  private String DNI_PASSPORT;

  /** Ifsc. */
  private String IFSC;

  /** Duty paragraph. */
  private String dutyParagraph;

  /** Bsbnumber. */
  private String BSBNumber;

  /** Abroad bank biz code. */
  private String abroadBankBizCode;

  /** Abroad payee type. */
  private String abroadPayeeType;

  /** Abroad bank number. */
  private String abroadBankNumber;

  /** Payment type biz code. */
  private String paymentTypeBizCode;

  /** Abroad bank code. */
  private String abroadBankCode;

  /** Abroad bank code en. */
  private String abroadBankCodeEN;

  /** Payment purpose code. */
  private String paymentPurposeCode;

  /** Business structure of beneficiary company. */
  private String businessStructureOfBeneficiaryCompany;

  /** Rnn. */
  private String RNN;

  /** Abroad bank branch code. */
  private String abroadBankBranchCode;

  /** Edrpou. */
  private String EDRPOU;

  /** Bank name en. */
  private String bankNameEn;

  /** Used for cross border remittance. */
  private Boolean usedForCrossBorderRemittance;

  /** Sample-only field; distinct from the documented abroadPayeeAccountType. */
  private String payeeAccountType;

  /**
   * @return Payment type.
   */
  @JsonProperty("paymentType")
  public String getPaymentType() {
    return paymentType;
  }

  /**
   * @param value Payment type.
   */
  @JsonProperty("paymentType")
  public void setPaymentType(String value) {
    this.paymentType = value;
  }

  /**
   * @return Account name.
   */
  @JsonProperty("accountName")
  public String getAccountName() {
    return accountName;
  }

  /**
   * @param value Account name.
   */
  @JsonProperty("accountName")
  public void setAccountName(String value) {
    this.accountName = value;
  }

  /**
   * @return Account number.
   */
  @JsonProperty("accountNumber")
  public String getAccountNumber() {
    return accountNumber;
  }

  /**
   * @param value Account number.
   */
  @JsonProperty("accountNumber")
  public void setAccountNumber(String value) {
    this.accountNumber = value;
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
   * @return Identification.
   */
  @JsonProperty("identification")
  public String getIdentification() {
    return identification;
  }

  /**
   * @param value Identification.
   */
  @JsonProperty("identification")
  public void setIdentification(String value) {
    this.identification = value;
  }

  /**
   * @return Default account.
   */
  @JsonProperty("defaultAccount")
  public Boolean getDefaultAccount() {
    return defaultAccount;
  }

  /**
   * @param value Default account.
   */
  @JsonProperty("defaultAccount")
  public void setDefaultAccount(Boolean value) {
    this.defaultAccount = value;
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
   * @return Bank card type.
   */
  @JsonProperty("bankCardType")
  public String getBankCardType() {
    return bankCardType;
  }

  /**
   * @param value Bank card type.
   */
  @JsonProperty("bankCardType")
  public void setBankCardType(String value) {
    this.bankCardType = value;
  }

  /**
   * @return Country.
   */
  @JsonProperty("country")
  public String getCountry() {
    return country;
  }

  /**
   * @param value Country.
   */
  @JsonProperty("country")
  public void setCountry(String value) {
    this.country = value;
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
   * @return Abroad payee address.
   */
  @JsonProperty("abroadPayeeAddress")
  public String getAbroadPayeeAddress() {
    return abroadPayeeAddress;
  }

  /**
   * @param value Abroad payee address.
   */
  @JsonProperty("abroadPayeeAddress")
  public void setAbroadPayeeAddress(String value) {
    this.abroadPayeeAddress = value;
  }

  /**
   * @return Abroad payee city.
   */
  @JsonProperty("abroadPayeeCity")
  public String getAbroadPayeeCity() {
    return abroadPayeeCity;
  }

  /**
   * @param value Abroad payee city.
   */
  @JsonProperty("abroadPayeeCity")
  public void setAbroadPayeeCity(String value) {
    this.abroadPayeeCity = value;
  }

  /**
   * @return Abroad payee province code.
   */
  @JsonProperty("abroadPayeeProvinceCode")
  public String getAbroadPayeeProvinceCode() {
    return abroadPayeeProvinceCode;
  }

  /**
   * @param value Abroad payee province code.
   */
  @JsonProperty("abroadPayeeProvinceCode")
  public void setAbroadPayeeProvinceCode(String value) {
    this.abroadPayeeProvinceCode = value;
  }

  /**
   * @return Abroad payee postal code.
   */
  @JsonProperty("abroadPayeePostalCode")
  public String getAbroadPayeePostalCode() {
    return abroadPayeePostalCode;
  }

  /**
   * @param value Abroad payee postal code.
   */
  @JsonProperty("abroadPayeePostalCode")
  public void setAbroadPayeePostalCode(String value) {
    this.abroadPayeePostalCode = value;
  }

  /**
   * @return Mx abm code.
   */
  @JsonProperty("mxAbmCode")
  public String getMxAbmCode() {
    return mxAbmCode;
  }

  /**
   * @param value Mx abm code.
   */
  @JsonProperty("mxAbmCode")
  public void setMxAbmCode(String value) {
    this.mxAbmCode = value;
  }

  /**
   * @return Abroad bank address.
   */
  @JsonProperty("abroadBankAddress")
  public String getAbroadBankAddress() {
    return abroadBankAddress;
  }

  /**
   * @param value Abroad bank address.
   */
  @JsonProperty("abroadBankAddress")
  public void setAbroadBankAddress(String value) {
    this.abroadBankAddress = value;
  }

  /**
   * @return Accept ccy.
   */
  @JsonProperty("acceptCcy")
  public String getAcceptCcy() {
    return acceptCcy;
  }

  /**
   * @param value Accept ccy.
   */
  @JsonProperty("acceptCcy")
  public void setAcceptCcy(String value) {
    this.acceptCcy = value;
  }

  /**
   * @return Iban.
   */
  @JsonProperty("iban")
  public String getIban() {
    return iban;
  }

  /**
   * @param value Iban.
   */
  @JsonProperty("iban")
  public void setIban(String value) {
    this.iban = value;
  }

  /**
   * @return Bank identification number.
   */
  @JsonProperty("bankIdentificationNumber")
  public String getBankIdentificationNumber() {
    return bankIdentificationNumber;
  }

  /**
   * @param value Bank identification number.
   */
  @JsonProperty("bankIdentificationNumber")
  public void setBankIdentificationNumber(String value) {
    this.bankIdentificationNumber = value;
  }

  /**
   * @return Abroad bank branch no.
   */
  @JsonProperty("abroadBankBranchNo")
  public String getAbroadBankBranchNo() {
    return abroadBankBranchNo;
  }

  /**
   * @param value Abroad bank branch no.
   */
  @JsonProperty("abroadBankBranchNo")
  public void setAbroadBankBranchNo(String value) {
    this.abroadBankBranchNo = value;
  }

  /**
   * @return Abroad payee account type.
   */
  @JsonProperty("abroadPayeeAccountType")
  public String getAbroadPayeeAccountType() {
    return abroadPayeeAccountType;
  }

  /**
   * @param value Abroad payee account type.
   */
  @JsonProperty("abroadPayeeAccountType")
  public void setAbroadPayeeAccountType(String value) {
    this.abroadPayeeAccountType = value;
  }

  /**
   * @return Payee duty paragraph.
   */
  @JsonProperty("payeeDutyParagraph")
  public String getPayeeDutyParagraph() {
    return payeeDutyParagraph;
  }

  /**
   * @param value Payee duty paragraph.
   */
  @JsonProperty("payeeDutyParagraph")
  public void setPayeeDutyParagraph(String value) {
    this.payeeDutyParagraph = value;
  }

  /**
   * @return Cci.
   */
  @JsonProperty("CCI")
  public String getCCI() {
    return CCI;
  }

  /**
   * @param value Cci.
   */
  @JsonProperty("CCI")
  public void setCCI(String value) {
    this.CCI = value;
  }

  /**
   * @return Routing number.
   */
  @JsonProperty("routingNumber")
  public String getRoutingNumber() {
    return routingNumber;
  }

  /**
   * @param value Routing number.
   */
  @JsonProperty("routingNumber")
  public void setRoutingNumber(String value) {
    this.routingNumber = value;
  }

  /**
   * @return Payee phone no.
   */
  @JsonProperty("payeePhoneNo")
  public String getPayeePhoneNo() {
    return payeePhoneNo;
  }

  /**
   * @param value Payee phone no.
   */
  @JsonProperty("payeePhoneNo")
  public void setPayeePhoneNo(String value) {
    this.payeePhoneNo = value;
  }

  /**
   * @return Bank id.
   */
  @JsonProperty("bankID")
  public String getBankID() {
    return bankID;
  }

  /**
   * @param value Bank id.
   */
  @JsonProperty("bankID")
  public void setBankID(String value) {
    this.bankID = value;
  }

  /**
   * @return Branch transit number.
   */
  @JsonProperty("branchTransitNumber")
  public String getBranchTransitNumber() {
    return branchTransitNumber;
  }

  /**
   * @param value Branch transit number.
   */
  @JsonProperty("branchTransitNumber")
  public void setBranchTransitNumber(String value) {
    this.branchTransitNumber = value;
  }

  /**
   * @return Cuitno.
   */
  @JsonProperty("CUITNo")
  public String getCUITNo() {
    return CUITNo;
  }

  /**
   * @param value Cuitno.
   */
  @JsonProperty("CUITNo")
  public void setCUITNo(String value) {
    this.CUITNo = value;
  }

  /**
   * @return Cbuno.
   */
  @JsonProperty("CBUNo")
  public String getCBUNo() {
    return CBUNo;
  }

  /**
   * @param value Cbuno.
   */
  @JsonProperty("CBUNo")
  public void setCBUNo(String value) {
    this.CBUNo = value;
  }

  /**
   * @return Dni_passport.
   */
  @JsonProperty("DNI_PASSPORT")
  public String getDNI_PASSPORT() {
    return DNI_PASSPORT;
  }

  /**
   * @param value Dni_passport.
   */
  @JsonProperty("DNI_PASSPORT")
  public void setDNI_PASSPORT(String value) {
    this.DNI_PASSPORT = value;
  }

  /**
   * @return Ifsc.
   */
  @JsonProperty("IFSC")
  public String getIFSC() {
    return IFSC;
  }

  /**
   * @param value Ifsc.
   */
  @JsonProperty("IFSC")
  public void setIFSC(String value) {
    this.IFSC = value;
  }

  /**
   * @return Duty paragraph.
   */
  @JsonProperty("dutyParagraph")
  public String getDutyParagraph() {
    return dutyParagraph;
  }

  /**
   * @param value Duty paragraph.
   */
  @JsonProperty("dutyParagraph")
  public void setDutyParagraph(String value) {
    this.dutyParagraph = value;
  }

  /**
   * @return Bsbnumber.
   */
  @JsonProperty("BSBNumber")
  public String getBSBNumber() {
    return BSBNumber;
  }

  /**
   * @param value Bsbnumber.
   */
  @JsonProperty("BSBNumber")
  public void setBSBNumber(String value) {
    this.BSBNumber = value;
  }

  /**
   * @return Abroad bank biz code.
   */
  @JsonProperty("abroadBankBizCode")
  public String getAbroadBankBizCode() {
    return abroadBankBizCode;
  }

  /**
   * @param value Abroad bank biz code.
   */
  @JsonProperty("abroadBankBizCode")
  public void setAbroadBankBizCode(String value) {
    this.abroadBankBizCode = value;
  }

  /**
   * @return Abroad payee type.
   */
  @JsonProperty("abroadPayeeType")
  public String getAbroadPayeeType() {
    return abroadPayeeType;
  }

  /**
   * @param value Abroad payee type.
   */
  @JsonProperty("abroadPayeeType")
  public void setAbroadPayeeType(String value) {
    this.abroadPayeeType = value;
  }

  /**
   * @return Abroad bank number.
   */
  @JsonProperty("abroadBankNumber")
  public String getAbroadBankNumber() {
    return abroadBankNumber;
  }

  /**
   * @param value Abroad bank number.
   */
  @JsonProperty("abroadBankNumber")
  public void setAbroadBankNumber(String value) {
    this.abroadBankNumber = value;
  }

  /**
   * @return Payment type biz code.
   */
  @JsonProperty("paymentTypeBizCode")
  public String getPaymentTypeBizCode() {
    return paymentTypeBizCode;
  }

  /**
   * @param value Payment type biz code.
   */
  @JsonProperty("paymentTypeBizCode")
  public void setPaymentTypeBizCode(String value) {
    this.paymentTypeBizCode = value;
  }

  /**
   * @return Abroad bank code.
   */
  @JsonProperty("abroadBankCode")
  public String getAbroadBankCode() {
    return abroadBankCode;
  }

  /**
   * @param value Abroad bank code.
   */
  @JsonProperty("abroadBankCode")
  public void setAbroadBankCode(String value) {
    this.abroadBankCode = value;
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
   * @return Payment purpose code.
   */
  @JsonProperty("paymentPurposeCode")
  public String getPaymentPurposeCode() {
    return paymentPurposeCode;
  }

  /**
   * @param value Payment purpose code.
   */
  @JsonProperty("paymentPurposeCode")
  public void setPaymentPurposeCode(String value) {
    this.paymentPurposeCode = value;
  }

  /**
   * @return Business structure of beneficiary company.
   */
  @JsonProperty("businessStructureOfBeneficiaryCompany")
  public String getBusinessStructureOfBeneficiaryCompany() {
    return businessStructureOfBeneficiaryCompany;
  }

  /**
   * @param value Business structure of beneficiary company.
   */
  @JsonProperty("businessStructureOfBeneficiaryCompany")
  public void setBusinessStructureOfBeneficiaryCompany(String value) {
    this.businessStructureOfBeneficiaryCompany = value;
  }

  /**
   * @return Rnn.
   */
  @JsonProperty("RNN")
  public String getRNN() {
    return RNN;
  }

  /**
   * @param value Rnn.
   */
  @JsonProperty("RNN")
  public void setRNN(String value) {
    this.RNN = value;
  }

  /**
   * @return Abroad bank branch code.
   */
  @JsonProperty("abroadBankBranchCode")
  public String getAbroadBankBranchCode() {
    return abroadBankBranchCode;
  }

  /**
   * @param value Abroad bank branch code.
   */
  @JsonProperty("abroadBankBranchCode")
  public void setAbroadBankBranchCode(String value) {
    this.abroadBankBranchCode = value;
  }

  /**
   * @return Edrpou.
   */
  @JsonProperty("EDRPOU")
  public String getEDRPOU() {
    return EDRPOU;
  }

  /**
   * @param value Edrpou.
   */
  @JsonProperty("EDRPOU")
  public void setEDRPOU(String value) {
    this.EDRPOU = value;
  }

  /**
   * @return Bank name en.
   */
  @JsonProperty("bankNameEn")
  public String getBankNameEn() {
    return bankNameEn;
  }

  /**
   * @param value Bank name en.
   */
  @JsonProperty("bankNameEn")
  public void setBankNameEn(String value) {
    this.bankNameEn = value;
  }

  /**
   * @return Used for cross border remittance.
   */
  @JsonProperty("usedForCrossBorderRemittance")
  public Boolean getUsedForCrossBorderRemittance() {
    return usedForCrossBorderRemittance;
  }

  /**
   * @param value Used for cross border remittance.
   */
  @JsonProperty("usedForCrossBorderRemittance")
  public void setUsedForCrossBorderRemittance(Boolean value) {
    this.usedForCrossBorderRemittance = value;
  }

  /**
   * @return Sample-only field; distinct from the documented abroadPayeeAccountType.
   */
  @JsonProperty("payeeAccountType")
  public String getPayeeAccountType() {
    return payeeAccountType;
  }

  /**
   * @param value Sample-only field; distinct from the documented abroadPayeeAccountType.
   */
  @JsonProperty("payeeAccountType")
  public void setPayeeAccountType(String value) {
    this.payeeAccountType = value;
  }
}
