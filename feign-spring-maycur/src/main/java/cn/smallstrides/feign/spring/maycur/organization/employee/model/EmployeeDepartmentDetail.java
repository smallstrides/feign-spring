package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;

/**
 * Employee department details; fullName is a string on this endpoint, not the department search
 * list.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeDepartmentDetail {
  /** Business code. */
  private String businessCode;

  /** Code. */
  private String code;

  /** Name. */
  private String name;

  /** Heir code. */
  private String heirCode;

  /** Full name. */
  private String fullName;

  /** Name en. */
  private String nameEn;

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
   * @return Code.
   */
  public String getCode() {
    return code;
  }

  /**
   * @param value Code.
   */
  public void setCode(String value) {
    this.code = value;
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
   * @return Heir code.
   */
  public String getHeirCode() {
    return heirCode;
  }

  /**
   * @param value Heir code.
   */
  public void setHeirCode(String value) {
    this.heirCode = value;
  }

  /**
   * @return Full name.
   */
  public String getFullName() {
    return fullName;
  }

  /**
   * @param value Full name.
   */
  public void setFullName(String value) {
    this.fullName = value;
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
