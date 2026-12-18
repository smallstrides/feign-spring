package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;

/**
 * Detailed default payment account. CurrencyStatic and ReferenceAuthz have no linked schemas here
 * and are preserved as raw JSON; paymentScope is string in the table and array in the example.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DefaultPaymentAccount {
  /** Payment type. */
  private String paymentType;

  /** Third pay type. */
  private String thirdPayType;

  /** Payer name. */
  private String payerName;

  /** Account. */
  private String account;

  /** Bank branch name. */
  private String bankBranchName;

  /** Bank branch no. */
  private String bankBranchNo;

  /** Bank code. */
  private String bankCode;

  /** Bank name. */
  private String bankName;

  /** Bank location. */
  private String bankLocation;

  /** Payment scope. */
  private JsonNode paymentScope;

  /** Subsidiary biz code. */
  private String subsidiaryBizCode;

  /** Subsidiary name. */
  private String subsidiaryName;

  /** Accept ccy. */
  private String acceptCcy;

  /** Accept ccy detail. */
  private JsonNode acceptCcyDetail;

  /** Affiliated enterprise code. */
  private String affiliatedEnterpriseCode;

  /** Affiliated enterprise authz. */
  private JsonNode affiliatedEnterpriseAuthz;

  /** Bank branch biz code. */
  private String bankBranchBizCode;

  /** Payment account code. */
  private String paymentAccountCode;

  /** Remark. */
  private String remark;

  /** Has bank branch. */
  private Boolean hasBankBranch;

  /** Status. */
  private String status;

  /** Bank automatic enable. */
  private Boolean bankAutomaticEnable;

  /** Agency biz code. */
  private String agencyBizCode;

  /** Sample-only Ent code. */
  private String entCode;

  /** Sample-only Payment code. */
  private String paymentCode;

  /** Sample-only Bank city code. */
  private String bankCityCode;

  /** Sample-only Subsidiary code. */
  private String subsidiaryCode;

  /** Sample-only Bank country. */
  private String bankCountry;

  /** Sample-only Iban. */
  private String iban;

  /** Sample-only Swift code. */
  private String swiftCode;

  /** Sample-only Account biz code. */
  private String accountBizCode;

  /** Sample-only authorization array with no documented element shape. */
  private List<JsonNode> legalEntityAuthzs;

  /** Sample-only active account flag. */
  private Boolean active;

  /** Affiliated company scope described in the standalone table. */
  private List<PaymentAccountCompany> affiliatedCompanyList;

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
   * @return Third pay type.
   */
  public String getThirdPayType() {
    return thirdPayType;
  }

  /**
   * @param value Third pay type.
   */
  public void setThirdPayType(String value) {
    this.thirdPayType = value;
  }

  /**
   * @return Payer name.
   */
  public String getPayerName() {
    return payerName;
  }

  /**
   * @param value Payer name.
   */
  public void setPayerName(String value) {
    this.payerName = value;
  }

  /**
   * @return Account.
   */
  public String getAccount() {
    return account;
  }

  /**
   * @param value Account.
   */
  public void setAccount(String value) {
    this.account = value;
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
   * @return Payment scope.
   */
  public JsonNode getPaymentScope() {
    return paymentScope;
  }

  /**
   * @param value Payment scope.
   */
  public void setPaymentScope(JsonNode value) {
    this.paymentScope = value;
  }

  /**
   * @return Subsidiary biz code.
   */
  public String getSubsidiaryBizCode() {
    return subsidiaryBizCode;
  }

  /**
   * @param value Subsidiary biz code.
   */
  public void setSubsidiaryBizCode(String value) {
    this.subsidiaryBizCode = value;
  }

  /**
   * @return Subsidiary name.
   */
  public String getSubsidiaryName() {
    return subsidiaryName;
  }

  /**
   * @param value Subsidiary name.
   */
  public void setSubsidiaryName(String value) {
    this.subsidiaryName = value;
  }

  /**
   * @return Accept ccy.
   */
  public String getAcceptCcy() {
    return acceptCcy;
  }

  /**
   * @param value Accept ccy.
   */
  public void setAcceptCcy(String value) {
    this.acceptCcy = value;
  }

  /**
   * @return Accept ccy detail.
   */
  public JsonNode getAcceptCcyDetail() {
    return acceptCcyDetail;
  }

  /**
   * @param value Accept ccy detail.
   */
  public void setAcceptCcyDetail(JsonNode value) {
    this.acceptCcyDetail = value;
  }

  /**
   * @return Affiliated enterprise code.
   */
  public String getAffiliatedEnterpriseCode() {
    return affiliatedEnterpriseCode;
  }

  /**
   * @param value Affiliated enterprise code.
   */
  public void setAffiliatedEnterpriseCode(String value) {
    this.affiliatedEnterpriseCode = value;
  }

  /**
   * @return Affiliated enterprise authz.
   */
  public JsonNode getAffiliatedEnterpriseAuthz() {
    return affiliatedEnterpriseAuthz;
  }

  /**
   * @param value Affiliated enterprise authz.
   */
  public void setAffiliatedEnterpriseAuthz(JsonNode value) {
    this.affiliatedEnterpriseAuthz = value;
  }

  /**
   * @return Bank branch biz code.
   */
  public String getBankBranchBizCode() {
    return bankBranchBizCode;
  }

  /**
   * @param value Bank branch biz code.
   */
  public void setBankBranchBizCode(String value) {
    this.bankBranchBizCode = value;
  }

  /**
   * @return Payment account code.
   */
  public String getPaymentAccountCode() {
    return paymentAccountCode;
  }

  /**
   * @param value Payment account code.
   */
  public void setPaymentAccountCode(String value) {
    this.paymentAccountCode = value;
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
   * @return Has bank branch.
   */
  public Boolean getHasBankBranch() {
    return hasBankBranch;
  }

  /**
   * @param value Has bank branch.
   */
  public void setHasBankBranch(Boolean value) {
    this.hasBankBranch = value;
  }

  /**
   * @return Status.
   */
  public String getStatus() {
    return status;
  }

  /**
   * @param value Status.
   */
  public void setStatus(String value) {
    this.status = value;
  }

  /**
   * @return Bank automatic enable.
   */
  public Boolean getBankAutomaticEnable() {
    return bankAutomaticEnable;
  }

  /**
   * @param value Bank automatic enable.
   */
  public void setBankAutomaticEnable(Boolean value) {
    this.bankAutomaticEnable = value;
  }

  /**
   * @return Agency biz code.
   */
  public String getAgencyBizCode() {
    return agencyBizCode;
  }

  /**
   * @param value Agency biz code.
   */
  public void setAgencyBizCode(String value) {
    this.agencyBizCode = value;
  }

  /**
   * @return Sample-only Ent code.
   */
  public String getEntCode() {
    return entCode;
  }

  /**
   * @param value Sample-only Ent code.
   */
  public void setEntCode(String value) {
    this.entCode = value;
  }

  /**
   * @return Sample-only Payment code.
   */
  public String getPaymentCode() {
    return paymentCode;
  }

  /**
   * @param value Sample-only Payment code.
   */
  public void setPaymentCode(String value) {
    this.paymentCode = value;
  }

  /**
   * @return Sample-only Bank city code.
   */
  public String getBankCityCode() {
    return bankCityCode;
  }

  /**
   * @param value Sample-only Bank city code.
   */
  public void setBankCityCode(String value) {
    this.bankCityCode = value;
  }

  /**
   * @return Sample-only Subsidiary code.
   */
  public String getSubsidiaryCode() {
    return subsidiaryCode;
  }

  /**
   * @param value Sample-only Subsidiary code.
   */
  public void setSubsidiaryCode(String value) {
    this.subsidiaryCode = value;
  }

  /**
   * @return Sample-only Bank country.
   */
  public String getBankCountry() {
    return bankCountry;
  }

  /**
   * @param value Sample-only Bank country.
   */
  public void setBankCountry(String value) {
    this.bankCountry = value;
  }

  /**
   * @return Sample-only Iban.
   */
  public String getIban() {
    return iban;
  }

  /**
   * @param value Sample-only Iban.
   */
  public void setIban(String value) {
    this.iban = value;
  }

  /**
   * @return Sample-only Swift code.
   */
  public String getSwiftCode() {
    return swiftCode;
  }

  /**
   * @param value Sample-only Swift code.
   */
  public void setSwiftCode(String value) {
    this.swiftCode = value;
  }

  /**
   * @return Sample-only Account biz code.
   */
  public String getAccountBizCode() {
    return accountBizCode;
  }

  /**
   * @param value Sample-only Account biz code.
   */
  public void setAccountBizCode(String value) {
    this.accountBizCode = value;
  }

  /**
   * @return Sample-only authorization array with no documented element shape.
   */
  public List<JsonNode> getLegalEntityAuthzs() {
    return legalEntityAuthzs;
  }

  /**
   * @param value Sample-only authorization array with no documented element shape.
   */
  public void setLegalEntityAuthzs(List<JsonNode> value) {
    this.legalEntityAuthzs = value;
  }

  /**
   * @return Sample-only active account flag.
   */
  public Boolean getActive() {
    return active;
  }

  /**
   * @param value Sample-only active account flag.
   */
  public void setActive(Boolean value) {
    this.active = value;
  }

  /**
   * @return Affiliated company scope described in the standalone table.
   */
  public List<PaymentAccountCompany> getAffiliatedCompanyList() {
    return affiliatedCompanyList;
  }

  /**
   * @param value Affiliated company scope described in the standalone table.
   */
  public void setAffiliatedCompanyList(List<PaymentAccountCompany> value) {
    this.affiliatedCompanyList = value;
  }
}
