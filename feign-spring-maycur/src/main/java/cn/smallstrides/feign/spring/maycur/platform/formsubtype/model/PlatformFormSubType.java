package cn.smallstrides.feign.spring.maycur.platform.formsubtype.model;

import com.fasterxml.jackson.annotation.*;

/**
 * Enabled form subtype visible to the requested employee.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PlatformFormSubType {
  /** Internal form subtype code. */
  @JsonProperty("code")
  private String code;

  /**
   * @return Internal form subtype code.
   */
  public String getCode() {
    return code;
  }

  /**
   * @param value Internal form subtype code.
   */
  public void setCode(String value) {
    code = value;
  }

  /** Business form subtype code. */
  @JsonProperty("bizCode")
  private String bizCode;

  /**
   * @return Business form subtype code.
   */
  public String getBizCode() {
    return bizCode;
  }

  /**
   * @param value Business form subtype code.
   */
  public void setBizCode(String value) {
    bizCode = value;
  }

  /** Current form business code, or an empty string if unassociated. */
  @JsonProperty("referenceFormCode")
  private String referenceFormCode;

  /**
   * @return Current form business code, or an empty string if unassociated.
   */
  public String getReferenceFormCode() {
    return referenceFormCode;
  }

  /**
   * @param value Current form business code, or an empty string if unassociated.
   */
  public void setReferenceFormCode(String value) {
    referenceFormCode = value;
  }

  /** Chinese display name. */
  @JsonProperty("nameZh")
  private String nameZh;

  /**
   * @return Chinese display name.
   */
  public String getNameZh() {
    return nameZh;
  }

  /**
   * @param value Chinese display name.
   */
  public void setNameZh(String value) {
    nameZh = value;
  }

  /** English display name. */
  @JsonProperty("nameEn")
  private String nameEn;

  /**
   * @return English display name.
   */
  public String getNameEn() {
    return nameEn;
  }

  /**
   * @param value English display name.
   */
  public void setNameEn(String value) {
    nameEn = value;
  }

  /** Document category. */
  @JsonProperty("formType")
  private String formType;

  /**
   * @return Document category.
   */
  public String getFormType() {
    return formType;
  }

  /**
   * @param value Document category.
   */
  public void setFormType(String value) {
    formType = value;
  }

  /** Localized subtype category name. */
  @JsonProperty("categoryName")
  private String categoryName;

  /**
   * @return Localized subtype category name.
   */
  public String getCategoryName() {
    return categoryName;
  }

  /**
   * @param value Localized subtype category name.
   */
  public void setCategoryName(String value) {
    categoryName = value;
  }
}
