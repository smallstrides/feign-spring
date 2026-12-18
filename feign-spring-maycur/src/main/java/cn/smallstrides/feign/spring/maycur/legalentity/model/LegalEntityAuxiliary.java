package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;

/**
 * One auxiliary company title; localized names and tax identifiers remain independent.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LegalEntityAuxiliary {
  /** Biz code. */
  private String bizCode;

  /** Invoice title zh. */
  private String invoiceTitleZh;

  /** Invoice title en. */
  private String invoiceTitleEn;

  /** I18n invoice title. */
  private Map<String, String> i18nInvoiceTitle;

  /** Duty paragraph. */
  private String dutyParagraph;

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
}
