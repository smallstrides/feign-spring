package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import java.util.Map;

/**
 * One company title to import, at most 100 per request. Millisecond alternateFailureTime is not
 * converted to a timezone.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LegalEntityInput {
  /** Invoice title. */
  private String invoiceTitle;

  /** Invoice title zh. */
  private String invoiceTitleZh;

  /** Invoice title en. */
  private String invoiceTitleEn;

  /** Biz code. */
  private String bizCode;

  /** Duty paragraph. */
  private String dutyParagraph;

  /** Address. */
  private String address;

  /** Phone. */
  private String phone;

  /** Account. */
  private String account;

  /** Bank branch name. */
  private String bankBranchName;

  /** Base currency code. */
  private String baseCurrencyCode;

  /** Alternate invoice title. */
  private String alternateInvoiceTitle;

  /** Alternate invoice title zh. */
  private String alternateInvoiceTitleZh;

  /** Alternate invoice title en. */
  private String alternateInvoiceTitleEn;

  /** Alternate failure time. */
  private Long alternateFailureTime;

  /** Include child dept. */
  private Boolean includeChildDept;

  /** Data authz. */
  private List<VisibilitySubject> dataAuthz;

  /** Affiliated company list. */
  private List<LegalEntityCompanyInput> affiliatedCompanyList;

  /** Accept ccys. */
  private List<String> acceptCcys;

  /** I18n invoice title. */
  private Map<String, String> i18nInvoiceTitle;

  /** I18n alternate invoice title. */
  private Map<String, String> i18nAlternateInvoiceTitle;

  /** Dynamic sample-only extension fields retained without fixed configuration-specific keys. */
  private Map<String, JsonNode> extraProperties;

  /**
   * @return Invoice title.
   */
  public String getInvoiceTitle() {
    return invoiceTitle;
  }

  /**
   * @param value Invoice title.
   */
  public void setInvoiceTitle(String value) {
    this.invoiceTitle = value;
  }

  /**
   * @return Invoice title zh.
   */
  public String getInvoiceTitleZh() {
    return invoiceTitleZh;
  }

  /**
   * @param value Invoice title zh.
   */
  public void setInvoiceTitleZh(String value) {
    this.invoiceTitleZh = value;
  }

  /**
   * @return Invoice title en.
   */
  public String getInvoiceTitleEn() {
    return invoiceTitleEn;
  }

  /**
   * @param value Invoice title en.
   */
  public void setInvoiceTitleEn(String value) {
    this.invoiceTitleEn = value;
  }

  /**
   * @return Biz code.
   */
  public String getBizCode() {
    return bizCode;
  }

  /**
   * @param value Biz code.
   */
  public void setBizCode(String value) {
    this.bizCode = value;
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
   * @return Address.
   */
  public String getAddress() {
    return address;
  }

  /**
   * @param value Address.
   */
  public void setAddress(String value) {
    this.address = value;
  }

  /**
   * @return Phone.
   */
  public String getPhone() {
    return phone;
  }

  /**
   * @param value Phone.
   */
  public void setPhone(String value) {
    this.phone = value;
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
   * @return Base currency code.
   */
  public String getBaseCurrencyCode() {
    return baseCurrencyCode;
  }

  /**
   * @param value Base currency code.
   */
  public void setBaseCurrencyCode(String value) {
    this.baseCurrencyCode = value;
  }

  /**
   * @return Alternate invoice title.
   */
  public String getAlternateInvoiceTitle() {
    return alternateInvoiceTitle;
  }

  /**
   * @param value Alternate invoice title.
   */
  public void setAlternateInvoiceTitle(String value) {
    this.alternateInvoiceTitle = value;
  }

  /**
   * @return Alternate invoice title zh.
   */
  public String getAlternateInvoiceTitleZh() {
    return alternateInvoiceTitleZh;
  }

  /**
   * @param value Alternate invoice title zh.
   */
  public void setAlternateInvoiceTitleZh(String value) {
    this.alternateInvoiceTitleZh = value;
  }

  /**
   * @return Alternate invoice title en.
   */
  public String getAlternateInvoiceTitleEn() {
    return alternateInvoiceTitleEn;
  }

  /**
   * @param value Alternate invoice title en.
   */
  public void setAlternateInvoiceTitleEn(String value) {
    this.alternateInvoiceTitleEn = value;
  }

  /**
   * @return Alternate failure time.
   */
  public Long getAlternateFailureTime() {
    return alternateFailureTime;
  }

  /**
   * @param value Alternate failure time.
   */
  public void setAlternateFailureTime(Long value) {
    this.alternateFailureTime = value;
  }

  /**
   * @return Include child dept.
   */
  public Boolean getIncludeChildDept() {
    return includeChildDept;
  }

  /**
   * @param value Include child dept.
   */
  public void setIncludeChildDept(Boolean value) {
    this.includeChildDept = value;
  }

  /**
   * @return Data authz.
   */
  public List<VisibilitySubject> getDataAuthz() {
    return dataAuthz;
  }

  /**
   * @param value Data authz.
   */
  public void setDataAuthz(List<VisibilitySubject> value) {
    this.dataAuthz = value;
  }

  /**
   * @return Affiliated company list.
   */
  public List<LegalEntityCompanyInput> getAffiliatedCompanyList() {
    return affiliatedCompanyList;
  }

  /**
   * @param value Affiliated company list.
   */
  public void setAffiliatedCompanyList(List<LegalEntityCompanyInput> value) {
    this.affiliatedCompanyList = value;
  }

  /**
   * @return Accept ccys.
   */
  public List<String> getAcceptCcys() {
    return acceptCcys;
  }

  /**
   * @param value Accept ccys.
   */
  public void setAcceptCcys(List<String> value) {
    this.acceptCcys = value;
  }

  /**
   * @return I18n invoice title.
   */
  public Map<String, String> getI18nInvoiceTitle() {
    return i18nInvoiceTitle;
  }

  /**
   * @param value I18n invoice title.
   */
  public void setI18nInvoiceTitle(Map<String, String> value) {
    this.i18nInvoiceTitle = value;
  }

  /**
   * @return I18n alternate invoice title.
   */
  public Map<String, String> getI18nAlternateInvoiceTitle() {
    return i18nAlternateInvoiceTitle;
  }

  /**
   * @param value I18n alternate invoice title.
   */
  public void setI18nAlternateInvoiceTitle(Map<String, String> value) {
    this.i18nAlternateInvoiceTitle = value;
  }

  /**
   * @return Dynamic sample-only extension fields retained without fixed configuration-specific
   *     keys.
   */
  public Map<String, JsonNode> getExtraProperties() {
    return extraProperties;
  }

  /**
   * @param value Dynamic sample-only extension fields retained without fixed configuration-specific
   *     keys.
   */
  public void setExtraProperties(Map<String, JsonNode> value) {
    this.extraProperties = value;
  }
}
