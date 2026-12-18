package cn.smallstrides.feign.spring.maycur.organization.department.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import java.util.Map;

/**
 * Department query details; updatedBy is the documented update timestamp despite its name.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepartmentRecord {
  /** Name. */
  private String name;

  /** Business code. */
  private String businessCode;

  /** Manager employee ids. */
  private List<String> managerEmployeeIds;

  /** Parent biz code. */
  private String parentBizCode;

  /** Full name. */
  private List<String> fullName;

  /** Full name en. */
  private List<String> fullNameEn;

  /** Enabled. */
  private Boolean enabled;

  /** Control properties. */
  private List<String> controlProperties;

  /** Name zh. */
  private String nameZh;

  /** Name en. */
  private String nameEn;

  /** Updated by. */
  private Long updatedBy;

  /** Custom object. */
  private Map<String, JsonNode> customObject;

  /** I18n name. */
  private Map<String, String> i18nName;

  /**
   * @return Name.
   */
  public String getName() {
    return name;
  }

  /**
   * @param value Name.
   */
  public void setName(String value) {
    this.name = value;
  }

  /**
   * @return Business code.
   */
  public String getBusinessCode() {
    return businessCode;
  }

  /**
   * @param value Business code.
   */
  public void setBusinessCode(String value) {
    this.businessCode = value;
  }

  /**
   * @return Manager employee ids.
   */
  public List<String> getManagerEmployeeIds() {
    return managerEmployeeIds;
  }

  /**
   * @param value Manager employee ids.
   */
  public void setManagerEmployeeIds(List<String> value) {
    this.managerEmployeeIds = value;
  }

  /**
   * @return Parent biz code.
   */
  public String getParentBizCode() {
    return parentBizCode;
  }

  /**
   * @param value Parent biz code.
   */
  public void setParentBizCode(String value) {
    this.parentBizCode = value;
  }

  /**
   * @return Full name.
   */
  public List<String> getFullName() {
    return fullName;
  }

  /**
   * @param value Full name.
   */
  public void setFullName(List<String> value) {
    this.fullName = value;
  }

  /**
   * @return Full name en.
   */
  public List<String> getFullNameEn() {
    return fullNameEn;
  }

  /**
   * @param value Full name en.
   */
  public void setFullNameEn(List<String> value) {
    this.fullNameEn = value;
  }

  /**
   * @return Enabled.
   */
  public Boolean getEnabled() {
    return enabled;
  }

  /**
   * @param value Enabled.
   */
  public void setEnabled(Boolean value) {
    this.enabled = value;
  }

  /**
   * @return Control properties.
   */
  public List<String> getControlProperties() {
    return controlProperties;
  }

  /**
   * @param value Control properties.
   */
  public void setControlProperties(List<String> value) {
    this.controlProperties = value;
  }

  /**
   * @return Name zh.
   */
  public String getNameZh() {
    return nameZh;
  }

  /**
   * @param value Name zh.
   */
  public void setNameZh(String value) {
    this.nameZh = value;
  }

  /**
   * @return Name en.
   */
  public String getNameEn() {
    return nameEn;
  }

  /**
   * @param value Name en.
   */
  public void setNameEn(String value) {
    this.nameEn = value;
  }

  /**
   * @return Updated by.
   */
  public Long getUpdatedBy() {
    return updatedBy;
  }

  /**
   * @param value Updated by.
   */
  public void setUpdatedBy(Long value) {
    this.updatedBy = value;
  }

  /**
   * @return Custom object.
   */
  public Map<String, JsonNode> getCustomObject() {
    return customObject;
  }

  /**
   * @param value Custom object.
   */
  public void setCustomObject(Map<String, JsonNode> value) {
    this.customObject = value;
  }

  /**
   * @return I18n name.
   */
  public Map<String, String> getI18nName() {
    return i18nName;
  }

  /**
   * @param value I18n name.
   */
  public void setI18nName(Map<String, String> value) {
    this.i18nName = value;
  }
}
