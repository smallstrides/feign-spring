package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import java.util.Map;

/**
 * One endpoint-specific employee record. Null, empty arrays and explicit false values have distinct
 * update semantics; batches are at most 200.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateEmployeeRequest {
  /** Employee id. */
  private String employeeId;

  /** Employee name. */
  private String employeeName;

  /** Email. */
  private String email;

  /** Phone no. */
  private String phoneNo;

  /** Employee nick name. */
  private String employeeNickName;

  /** Role names. */
  private List<String> roleNames;

  /** Departments. */
  private List<EmployeeDepartment> departments;

  /** Residences. */
  private List<EmployeeResidence> residences;

  /** Custom object. */
  private Map<String, JsonNode> customObject;

  /** Update custom object. */
  private Boolean updateCustomObject;

  /** Send invitation. */
  private Boolean sendInvitation;

  /** Status. */
  private String status;

  /** Hire date. */
  private String hireDate;

  /** Expected resignation date. */
  private String expectedResignationDate;

  /** Default legal entity biz code. */
  private String defaultLegalEntityBizCode;

  /** Class position biz code. */
  private String classPositionBizCode;

  /** Id info. */
  private List<EmployeeIdentityDocument> idInfo;

  /** En name. */
  private EmployeeEnglishName enName;

  /** Gender. */
  private String gender;

  /** Allow email and phone be null. */
  private Boolean allowEmailAndPhoneBeNull;

  /** Fill option default. */
  private Boolean fillOptionDefault;

  /** I18n name. */
  private Map<String, String> i18nName;

  /**
   * @return Employee id.
   */
  public String getEmployeeId() {
    return employeeId;
  }

  /**
   * @param value Employee id.
   */
  public void setEmployeeId(String value) {
    this.employeeId = value;
  }

  /**
   * @return Employee name.
   */
  public String getEmployeeName() {
    return employeeName;
  }

  /**
   * @param value Employee name.
   */
  public void setEmployeeName(String value) {
    this.employeeName = value;
  }

  /**
   * @return Email.
   */
  public String getEmail() {
    return email;
  }

  /**
   * @param value Email.
   */
  public void setEmail(String value) {
    this.email = value;
  }

  /**
   * @return Phone no.
   */
  public String getPhoneNo() {
    return phoneNo;
  }

  /**
   * @param value Phone no.
   */
  public void setPhoneNo(String value) {
    this.phoneNo = value;
  }

  /**
   * @return Employee nick name.
   */
  public String getEmployeeNickName() {
    return employeeNickName;
  }

  /**
   * @param value Employee nick name.
   */
  public void setEmployeeNickName(String value) {
    this.employeeNickName = value;
  }

  /**
   * @return Role names.
   */
  public List<String> getRoleNames() {
    return roleNames;
  }

  /**
   * @param value Role names.
   */
  public void setRoleNames(List<String> value) {
    this.roleNames = value;
  }

  /**
   * @return Departments.
   */
  public List<EmployeeDepartment> getDepartments() {
    return departments;
  }

  /**
   * @param value Departments.
   */
  public void setDepartments(List<EmployeeDepartment> value) {
    this.departments = value;
  }

  /**
   * @return Residences.
   */
  public List<EmployeeResidence> getResidences() {
    return residences;
  }

  /**
   * @param value Residences.
   */
  public void setResidences(List<EmployeeResidence> value) {
    this.residences = value;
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
   * @return Send invitation.
   */
  public Boolean getSendInvitation() {
    return sendInvitation;
  }

  /**
   * @param value Send invitation.
   */
  public void setSendInvitation(Boolean value) {
    this.sendInvitation = value;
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
   * @return Hire date.
   */
  public String getHireDate() {
    return hireDate;
  }

  /**
   * @param value Hire date.
   */
  public void setHireDate(String value) {
    this.hireDate = value;
  }

  /**
   * @return Expected resignation date.
   */
  public String getExpectedResignationDate() {
    return expectedResignationDate;
  }

  /**
   * @param value Expected resignation date.
   */
  public void setExpectedResignationDate(String value) {
    this.expectedResignationDate = value;
  }

  /**
   * @return Default legal entity biz code.
   */
  public String getDefaultLegalEntityBizCode() {
    return defaultLegalEntityBizCode;
  }

  /**
   * @param value Default legal entity biz code.
   */
  public void setDefaultLegalEntityBizCode(String value) {
    this.defaultLegalEntityBizCode = value;
  }

  /**
   * @return Class position biz code.
   */
  public String getClassPositionBizCode() {
    return classPositionBizCode;
  }

  /**
   * @param value Class position biz code.
   */
  public void setClassPositionBizCode(String value) {
    this.classPositionBizCode = value;
  }

  /**
   * @return Id info.
   */
  public List<EmployeeIdentityDocument> getIdInfo() {
    return idInfo;
  }

  /**
   * @param value Id info.
   */
  public void setIdInfo(List<EmployeeIdentityDocument> value) {
    this.idInfo = value;
  }

  /**
   * @return En name.
   */
  public EmployeeEnglishName getEnName() {
    return enName;
  }

  /**
   * @param value En name.
   */
  public void setEnName(EmployeeEnglishName value) {
    this.enName = value;
  }

  /**
   * @return Gender.
   */
  public String getGender() {
    return gender;
  }

  /**
   * @param value Gender.
   */
  public void setGender(String value) {
    this.gender = value;
  }

  /**
   * @return Allow email and phone be null.
   */
  public Boolean getAllowEmailAndPhoneBeNull() {
    return allowEmailAndPhoneBeNull;
  }

  /**
   * @param value Allow email and phone be null.
   */
  public void setAllowEmailAndPhoneBeNull(Boolean value) {
    this.allowEmailAndPhoneBeNull = value;
  }

  /**
   * @return Fill option default.
   */
  public Boolean getFillOptionDefault() {
    return fillOptionDefault;
  }

  /**
   * @param value Fill option default.
   */
  public void setFillOptionDefault(Boolean value) {
    this.fillOptionDefault = value;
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
