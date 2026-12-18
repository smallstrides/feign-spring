package cn.smallstrides.feign.spring.maycur.organization.department.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * One department category; an existing category can be updated by businessCode. At most 500 linked
 * departments per category.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SaveDepartmentGroupRequest {
  /** Name. */
  private String name;

  /** Name en. */
  private String nameEn;

  /** Business code. */
  private String businessCode;

  /** Group name. */
  private String groupName;

  /** Description. */
  private String description;

  /** Include child dept. */
  private String includeChildDept;

  /** Department business codes. */
  private List<String> departmentBusinessCodes;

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
   * @return Group name.
   */
  public String getGroupName() {
    return groupName;
  }

  /**
   * @param value Group name.
   */
  public void setGroupName(String value) {
    this.groupName = value;
  }

  /**
   * @return Description.
   */
  public String getDescription() {
    return description;
  }

  /**
   * @param value Description.
   */
  public void setDescription(String value) {
    this.description = value;
  }

  /**
   * @return Include child dept.
   */
  public String getIncludeChildDept() {
    return includeChildDept;
  }

  /**
   * @param value Include child dept.
   */
  public void setIncludeChildDept(String value) {
    this.includeChildDept = value;
  }

  /**
   * @return Department business codes.
   */
  public List<String> getDepartmentBusinessCodes() {
    return departmentBusinessCodes;
  }

  /**
   * @param value Department business codes.
   */
  public void setDepartmentBusinessCodes(List<String> value) {
    this.departmentBusinessCodes = value;
  }
}
