package cn.smallstrides.feign.spring.maycur.reimburse.model;

import com.fasterxml.jackson.annotation.*;
import java.util.*;

/**
 * Request model for the documented Maycur reimbursement import contract. Optional fields are
 * omitted when null.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TravelPartner {
  /** Maycur employeeId value. */
  @JsonProperty("employeeId")
  private String employeeId;

  /**
   * Returns employeeId.
   *
   * @return Maycur employeeId value.
   */
  public String getEmployeeId() {
    return employeeId;
  }

  /**
   * Sets employeeId.
   *
   * @param value Maycur employeeId value.
   */
  public void setEmployeeId(String value) {
    this.employeeId = value;
  }

  /** Maycur phoneNumber value. */
  @JsonProperty("phoneNumber")
  private String phoneNumber;

  /**
   * Returns phoneNumber.
   *
   * @return Maycur phoneNumber value.
   */
  public String getPhoneNumber() {
    return phoneNumber;
  }

  /**
   * Sets phoneNumber.
   *
   * @param value Maycur phoneNumber value.
   */
  public void setPhoneNumber(String value) {
    this.phoneNumber = value;
  }

  /** Maycur departmentBizCode value. */
  @JsonProperty("departmentBizCode")
  private String departmentBizCode;

  /**
   * Returns departmentBizCode.
   *
   * @return Maycur departmentBizCode value.
   */
  public String getDepartmentBizCode() {
    return departmentBizCode;
  }

  /**
   * Sets departmentBizCode.
   *
   * @param value Maycur departmentBizCode value.
   */
  public void setDepartmentBizCode(String value) {
    this.departmentBizCode = value;
  }

  /** Maycur classPositionBizCode value. */
  @JsonProperty("classPositionBizCode")
  private String classPositionBizCode;

  /**
   * Returns classPositionBizCode.
   *
   * @return Maycur classPositionBizCode value.
   */
  public String getClassPositionBizCode() {
    return classPositionBizCode;
  }

  /**
   * Sets classPositionBizCode.
   *
   * @param value Maycur classPositionBizCode value.
   */
  public void setClassPositionBizCode(String value) {
    this.classPositionBizCode = value;
  }

  /** Maycur gender value. */
  @JsonProperty("gender")
  private String gender;

  /**
   * Returns gender.
   *
   * @return Maycur gender value.
   */
  public String getGender() {
    return gender;
  }

  /**
   * Sets gender.
   *
   * @param value Maycur gender value.
   */
  public void setGender(String value) {
    this.gender = value;
  }

  /** Maycur name value. */
  @JsonProperty("name")
  private String name;

  /**
   * Returns name.
   *
   * @return Maycur name value.
   */
  public String getName() {
    return name;
  }

  /**
   * Sets name.
   *
   * @param value Maycur name value.
   */
  public void setName(String value) {
    this.name = value;
  }

  /** Maycur legalEntityBizCode value. */
  @JsonProperty("legalEntityBizCode")
  private String legalEntityBizCode;

  /**
   * Returns legalEntityBizCode.
   *
   * @return Maycur legalEntityBizCode value.
   */
  public String getLegalEntityBizCode() {
    return legalEntityBizCode;
  }

  /**
   * Sets legalEntityBizCode.
   *
   * @param value Maycur legalEntityBizCode value.
   */
  public void setLegalEntityBizCode(String value) {
    this.legalEntityBizCode = value;
  }

  /** Maycur peopleNum value. */
  @JsonProperty("peopleNum")
  private Integer peopleNum;

  /**
   * Returns peopleNum.
   *
   * @return Maycur peopleNum value.
   */
  public Integer getPeopleNum() {
    return peopleNum;
  }

  /**
   * Sets peopleNum.
   *
   * @param value Maycur peopleNum value.
   */
  public void setPeopleNum(Integer value) {
    this.peopleNum = value;
  }

  /** Maycur enName value. */
  @JsonProperty("enName")
  private EnName enName;

  /**
   * Returns enName.
   *
   * @return Maycur enName value.
   */
  public EnName getEnName() {
    return enName;
  }

  /**
   * Sets enName.
   *
   * @param value Maycur enName value.
   */
  public void setEnName(EnName value) {
    this.enName = value;
  }

  /** Maycur idInfo value. */
  @JsonProperty("idInfo")
  private IdInfo idInfo;

  /**
   * Returns idInfo.
   *
   * @return Maycur idInfo value.
   */
  public IdInfo getIdInfo() {
    return idInfo;
  }

  /**
   * Sets idInfo.
   *
   * @param value Maycur idInfo value.
   */
  public void setIdInfo(IdInfo value) {
    this.idInfo = value;
  }

  /** Maycur customObject value. */
  @JsonProperty("customObject")
  private Map<String, Object> customObject;

  /**
   * Returns customObject.
   *
   * @return Maycur customObject value.
   */
  public Map<String, Object> getCustomObject() {
    return customObject;
  }

  /**
   * Sets customObject.
   *
   * @param value Maycur customObject value.
   */
  public void setCustomObject(Map<String, Object> value) {
    this.customObject = value;
  }
}
