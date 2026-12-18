package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Full employee payment account details. The documented persoanal spelling is preserved; do not log
 * this payload by default.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeAccount {
  /** Bank acct name. */
  private String bankAcctName;

  /** Bank acct number. */
  private String bankAcctNumber;

  /** Payment type. */
  private String paymentType;

  /** Bank country. */
  private String bankCountry;

  /** Bank name. */
  private String bankName;

  /** Bank location. */
  private String bankLocation;

  /** Bank branch no. */
  private String bankBranchNo;

  /** Bank branch name. */
  private String bankBranchName;

  /** Certification type name. */
  private String certificationTypeName;

  /** Identification. */
  private String identification;

  /** Default account. */
  private Boolean defaultAccount;

  /** Accept ccy detail. */
  private List<String> acceptCcyDetail;

  /** Remark. */
  private String remark;

  /** Abroad bank code en. */
  private String abroadBankCodeEN;

  /** Ifsc. */
  private String ifsc;

  /** Abroad bank number. */
  private String abroadBankNumber;

  /** Bsb. */
  private String bsb;

  /** Abroad bank branch no. */
  private String abroadBankBranchNo;

  /** Payee duty paragraph. */
  private String payeeDutyParagraph;

  /** Cbu. */
  private String cbu;

  /** Business structure of beneficiary company. */
  private String businessStructureOfBeneficiaryCompany;

  /** Abroad bank code. */
  private String abroadBankCode;

  /** Abroad bank address. */
  private String abroadBankAddress;

  /** Abroad payee address. */
  private String abroadPayeeAddress;

  /** Edrpou. */
  private String edrpou;

  /** Bank code. */
  private String bankCode;

  /** Bank id. */
  private String bankId;

  /** Cuit. */
  private String cuit;

  /** Abroad payee account type. */
  private String abroadPayeeAccountType;

  /** Dni passport. */
  private String dniPassport;

  /** Iban. */
  private String iban;

  /** Custom branch flag. */
  private String customBranchFlag;

  /** Routing number. */
  private String routingNumber;

  /** Branch transit number. */
  private String branchTransitNumber;

  /** Abroad bank biz code. */
  private String abroadBankBizCode;

  /** Abroad payee type. */
  private String abroadPayeeType;

  /** Abroad bank branch code. */
  private String abroadBankBranchCode;

  /** Swift code. */
  private String swiftCode;

  /** Payment type biz code. */
  private String paymentTypeBizCode;

  /** Payment purpose code. */
  private String paymentPurposeCode;

  /** Certification type code. */
  private String certificationTypeCode;

  /** Rnn. */
  private String rnn;

  /** Cci. */
  private String cci;

  /** Bank identification number. */
  private String bankIdentificationNumber;

  /** Duty paragraph. */
  private String dutyParagraph;

  /** Payee phone number. */
  private String payeePhoneNumber;

  /** Account biz code. */
  private String accountBizCode;

  /** Persoanal. */
  private Boolean persoanal;

  /** Sample-only account type; the reference does not define its enum. */
  private String accountType;

  /**
   * @return Bank acct name.
   */
  public String getBankAcctName() {
    return bankAcctName;
  }

  /**
   * @param value Bank acct name.
   */
  public void setBankAcctName(String value) {
    this.bankAcctName = value;
  }

  /**
   * @return Bank acct number.
   */
  public String getBankAcctNumber() {
    return bankAcctNumber;
  }

  /**
   * @param value Bank acct number.
   */
  public void setBankAcctNumber(String value) {
    this.bankAcctNumber = value;
  }

  /**
   * @return Payment type.
   */
  public String getPaymentType() {
    return paymentType;
  }

  /**
   * @param value Payment type.
   */
  public void setPaymentType(String value) {
    this.paymentType = value;
  }

  /**
   * @return Bank country.
   */
  public String getBankCountry() {
    return bankCountry;
  }

  /**
   * @param value Bank country.
   */
  public void setBankCountry(String value) {
    this.bankCountry = value;
  }

  /**
   * @return Bank name.
   */
  public String getBankName() {
    return bankName;
  }

  /**
   * @param value Bank name.
   */
  public void setBankName(String value) {
    this.bankName = value;
  }

  /**
   * @return Bank location.
   */
  public String getBankLocation() {
    return bankLocation;
  }

  /**
   * @param value Bank location.
   */
  public void setBankLocation(String value) {
    this.bankLocation = value;
  }

  /**
   * @return Bank branch no.
   */
  public String getBankBranchNo() {
    return bankBranchNo;
  }

  /**
   * @param value Bank branch no.
   */
  public void setBankBranchNo(String value) {
    this.bankBranchNo = value;
  }

  /**
   * @return Bank branch name.
   */
  public String getBankBranchName() {
    return bankBranchName;
  }

  /**
   * @param value Bank branch name.
   */
  public void setBankBranchName(String value) {
    this.bankBranchName = value;
  }

  /**
   * @return Certification type name.
   */
  public String getCertificationTypeName() {
    return certificationTypeName;
  }

  /**
   * @param value Certification type name.
   */
  public void setCertificationTypeName(String value) {
    this.certificationTypeName = value;
  }

  /**
   * @return Identification.
   */
  public String getIdentification() {
    return identification;
  }

  /**
   * @param value Identification.
   */
  public void setIdentification(String value) {
    this.identification = value;
  }

  /**
   * @return Default account.
   */
  public Boolean getDefaultAccount() {
    return defaultAccount;
  }

  /**
   * @param value Default account.
   */
  public void setDefaultAccount(Boolean value) {
    this.defaultAccount = value;
  }

  /**
   * @return Accept ccy detail.
   */
  public List<String> getAcceptCcyDetail() {
    return acceptCcyDetail;
  }

  /**
   * @param value Accept ccy detail.
   */
  public void setAcceptCcyDetail(List<String> value) {
    this.acceptCcyDetail = value;
  }

  /**
   * @return Remark.
   */
  public String getRemark() {
    return remark;
  }

  /**
   * @param value Remark.
   */
  public void setRemark(String value) {
    this.remark = value;
  }

  /**
   * @return Abroad bank code en.
   */
  public String getAbroadBankCodeEN() {
    return abroadBankCodeEN;
  }

  /**
   * @param value Abroad bank code en.
   */
  public void setAbroadBankCodeEN(String value) {
    this.abroadBankCodeEN = value;
  }

  /**
   * @return Ifsc.
   */
  public String getIfsc() {
    return ifsc;
  }

  /**
   * @param value Ifsc.
   */
  public void setIfsc(String value) {
    this.ifsc = value;
  }

  /**
   * @return Abroad bank number.
   */
  public String getAbroadBankNumber() {
    return abroadBankNumber;
  }

  /**
   * @param value Abroad bank number.
   */
  public void setAbroadBankNumber(String value) {
    this.abroadBankNumber = value;
  }

  /**
   * @return Bsb.
   */
  public String getBsb() {
    return bsb;
  }

  /**
   * @param value Bsb.
   */
  public void setBsb(String value) {
    this.bsb = value;
  }

  /**
   * @return Abroad bank branch no.
   */
  public String getAbroadBankBranchNo() {
    return abroadBankBranchNo;
  }

  /**
   * @param value Abroad bank branch no.
   */
  public void setAbroadBankBranchNo(String value) {
    this.abroadBankBranchNo = value;
  }

  /**
   * @return Payee duty paragraph.
   */
  public String getPayeeDutyParagraph() {
    return payeeDutyParagraph;
  }

  /**
   * @param value Payee duty paragraph.
   */
  public void setPayeeDutyParagraph(String value) {
    this.payeeDutyParagraph = value;
  }

  /**
   * @return Cbu.
   */
  public String getCbu() {
    return cbu;
  }

  /**
   * @param value Cbu.
   */
  public void setCbu(String value) {
    this.cbu = value;
  }

  /**
   * @return Business structure of beneficiary company.
   */
  public String getBusinessStructureOfBeneficiaryCompany() {
    return businessStructureOfBeneficiaryCompany;
  }

  /**
   * @param value Business structure of beneficiary company.
   */
  public void setBusinessStructureOfBeneficiaryCompany(String value) {
    this.businessStructureOfBeneficiaryCompany = value;
  }

  /**
   * @return Abroad bank code.
   */
  public String getAbroadBankCode() {
    return abroadBankCode;
  }

  /**
   * @param value Abroad bank code.
   */
  public void setAbroadBankCode(String value) {
    this.abroadBankCode = value;
  }

  /**
   * @return Abroad bank address.
   */
  public String getAbroadBankAddress() {
    return abroadBankAddress;
  }

  /**
   * @param value Abroad bank address.
   */
  public void setAbroadBankAddress(String value) {
    this.abroadBankAddress = value;
  }

  /**
   * @return Abroad payee address.
   */
  public String getAbroadPayeeAddress() {
    return abroadPayeeAddress;
  }

  /**
   * @param value Abroad payee address.
   */
  public void setAbroadPayeeAddress(String value) {
    this.abroadPayeeAddress = value;
  }

  /**
   * @return Edrpou.
   */
  public String getEdrpou() {
    return edrpou;
  }

  /**
   * @param value Edrpou.
   */
  public void setEdrpou(String value) {
    this.edrpou = value;
  }

  /**
   * @return Bank code.
   */
  public String getBankCode() {
    return bankCode;
  }

  /**
   * @param value Bank code.
   */
  public void setBankCode(String value) {
    this.bankCode = value;
  }

  /**
   * @return Bank id.
   */
  public String getBankId() {
    return bankId;
  }

  /**
   * @param value Bank id.
   */
  public void setBankId(String value) {
    this.bankId = value;
  }

  /**
   * @return Cuit.
   */
  public String getCuit() {
    return cuit;
  }

  /**
   * @param value Cuit.
   */
  public void setCuit(String value) {
    this.cuit = value;
  }

  /**
   * @return Abroad payee account type.
   */
  public String getAbroadPayeeAccountType() {
    return abroadPayeeAccountType;
  }

  /**
   * @param value Abroad payee account type.
   */
  public void setAbroadPayeeAccountType(String value) {
    this.abroadPayeeAccountType = value;
  }

  /**
   * @return Dni passport.
   */
  public String getDniPassport() {
    return dniPassport;
  }

  /**
   * @param value Dni passport.
   */
  public void setDniPassport(String value) {
    this.dniPassport = value;
  }

  /**
   * @return Iban.
   */
  public String getIban() {
    return iban;
  }

  /**
   * @param value Iban.
   */
  public void setIban(String value) {
    this.iban = value;
  }

  /**
   * @return Custom branch flag.
   */
  public String getCustomBranchFlag() {
    return customBranchFlag;
  }

  /**
   * @param value Custom branch flag.
   */
  public void setCustomBranchFlag(String value) {
    this.customBranchFlag = value;
  }

  /**
   * @return Routing number.
   */
  public String getRoutingNumber() {
    return routingNumber;
  }

  /**
   * @param value Routing number.
   */
  public void setRoutingNumber(String value) {
    this.routingNumber = value;
  }

  /**
   * @return Branch transit number.
   */
  public String getBranchTransitNumber() {
    return branchTransitNumber;
  }

  /**
   * @param value Branch transit number.
   */
  public void setBranchTransitNumber(String value) {
    this.branchTransitNumber = value;
  }

  /**
   * @return Abroad bank biz code.
   */
  public String getAbroadBankBizCode() {
    return abroadBankBizCode;
  }

  /**
   * @param value Abroad bank biz code.
   */
  public void setAbroadBankBizCode(String value) {
    this.abroadBankBizCode = value;
  }

  /**
   * @return Abroad payee type.
   */
  public String getAbroadPayeeType() {
    return abroadPayeeType;
  }

  /**
   * @param value Abroad payee type.
   */
  public void setAbroadPayeeType(String value) {
    this.abroadPayeeType = value;
  }

  /**
   * @return Abroad bank branch code.
   */
  public String getAbroadBankBranchCode() {
    return abroadBankBranchCode;
  }

  /**
   * @param value Abroad bank branch code.
   */
  public void setAbroadBankBranchCode(String value) {
    this.abroadBankBranchCode = value;
  }

  /**
   * @return Swift code.
   */
  public String getSwiftCode() {
    return swiftCode;
  }

  /**
   * @param value Swift code.
   */
  public void setSwiftCode(String value) {
    this.swiftCode = value;
  }

  /**
   * @return Payment type biz code.
   */
  public String getPaymentTypeBizCode() {
    return paymentTypeBizCode;
  }

  /**
   * @param value Payment type biz code.
   */
  public void setPaymentTypeBizCode(String value) {
    this.paymentTypeBizCode = value;
  }

  /**
   * @return Payment purpose code.
   */
  public String getPaymentPurposeCode() {
    return paymentPurposeCode;
  }

  /**
   * @param value Payment purpose code.
   */
  public void setPaymentPurposeCode(String value) {
    this.paymentPurposeCode = value;
  }

  /**
   * @return Certification type code.
   */
  public String getCertificationTypeCode() {
    return certificationTypeCode;
  }

  /**
   * @param value Certification type code.
   */
  public void setCertificationTypeCode(String value) {
    this.certificationTypeCode = value;
  }

  /**
   * @return Rnn.
   */
  public String getRnn() {
    return rnn;
  }

  /**
   * @param value Rnn.
   */
  public void setRnn(String value) {
    this.rnn = value;
  }

  /**
   * @return Cci.
   */
  public String getCci() {
    return cci;
  }

  /**
   * @param value Cci.
   */
  public void setCci(String value) {
    this.cci = value;
  }

  /**
   * @return Bank identification number.
   */
  public String getBankIdentificationNumber() {
    return bankIdentificationNumber;
  }

  /**
   * @param value Bank identification number.
   */
  public void setBankIdentificationNumber(String value) {
    this.bankIdentificationNumber = value;
  }

  /**
   * @return Duty paragraph.
   */
  public String getDutyParagraph() {
    return dutyParagraph;
  }

  /**
   * @param value Duty paragraph.
   */
  public void setDutyParagraph(String value) {
    this.dutyParagraph = value;
  }

  /**
   * @return Payee phone number.
   */
  public String getPayeePhoneNumber() {
    return payeePhoneNumber;
  }

  /**
   * @param value Payee phone number.
   */
  public void setPayeePhoneNumber(String value) {
    this.payeePhoneNumber = value;
  }

  /**
   * @return Account biz code.
   */
  public String getAccountBizCode() {
    return accountBizCode;
  }

  /**
   * @param value Account biz code.
   */
  public void setAccountBizCode(String value) {
    this.accountBizCode = value;
  }

  /**
   * @return Persoanal.
   */
  public Boolean getPersoanal() {
    return persoanal;
  }

  /**
   * @param value Persoanal.
   */
  public void setPersoanal(Boolean value) {
    this.persoanal = value;
  }

  /**
   * @return Sample-only account type; the reference does not define its enum.
   */
  public String getAccountType() {
    return accountType;
  }

  /**
   * @param value Sample-only account type; the reference does not define its enum.
   */
  public void setAccountType(String value) {
    this.accountType = value;
  }
}
