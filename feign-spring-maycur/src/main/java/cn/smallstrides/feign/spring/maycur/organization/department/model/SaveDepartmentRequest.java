package cn.smallstrides.feign.spring.maycur.organization.department.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import java.util.Map;

/**
 * One department to synchronize. Null fields preserve server values; explicit empty values retain
 * their documented clearing semantics.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SaveDepartmentRequest {
  /** Business code. */
  private String businessCode;

  /** New business code. */
  private String newBusinessCode;

  /** Name. */
  private String name;

  /** Sort number. */
  private Integer sortNumber;

  /** Manager employee ids. */
  private List<String> managerEmployeeIds;

  /** Parent biz code. */
  private String parentBizCode;

  /** Control properties. */
  private List<String> controlProperties;

  /** Enabled. */
  private Boolean enabled;

  /** Name en. */
  private String nameEn;

  /** Is company. */
  private Boolean isCompany;

  /** Dept visibility type. */
  private String deptVisibilityType;

  /** Specify dept and users. */
  private List<DepartmentVisibilityTarget> specifyDeptAndUsers;

  /** Custom object. */
  private Map<String, JsonNode> customObject;

  /** Update custom object. */
  private Boolean updateCustomObject;

  /** I18n name. */
  private Map<String, String> i18nName;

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
   * @return New business code.
   */
  public String getNewBusinessCode() {
    return newBusinessCode;
  }

  /**
   * @param value New business code.
   */
  public void setNewBusinessCode(String value) {
    this.newBusinessCode = value;
  }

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
   * @return Sort number.
   */
  public Integer getSortNumber() {
    return sortNumber;
  }

  /**
   * @param value Sort number.
   */
  public void setSortNumber(Integer value) {
    this.sortNumber = value;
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
   * @return Is company.
   */
  @JsonProperty("isCompany")
  public Boolean getIsCompany() {
    return isCompany;
  }

  /**
   * @param value Is company.
   */
  @JsonProperty("isCompany")
  public void setIsCompany(Boolean value) {
    this.isCompany = value;
  }

  /**
   * @return Dept visibility type.
   */
  public String getDeptVisibilityType() {
    return deptVisibilityType;
  }

  /**
   * @param value Dept visibility type.
   */
  public void setDeptVisibilityType(String value) {
    this.deptVisibilityType = value;
  }

  /**
   * @return Specify dept and users.
   */
  public List<DepartmentVisibilityTarget> getSpecifyDeptAndUsers() {
    return specifyDeptAndUsers;
  }

  /**
   * @param value Specify dept and users.
   */
  public void setSpecifyDeptAndUsers(List<DepartmentVisibilityTarget> value) {
    this.specifyDeptAndUsers = value;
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
   * @return Update custom object.
   */
  public Boolean getUpdateCustomObject() {
    return updateCustomObject;
  }

  /**
   * @param value Update custom object.
   */
  public void setUpdateCustomObject(Boolean value) {
    this.updateCustomObject = value;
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
