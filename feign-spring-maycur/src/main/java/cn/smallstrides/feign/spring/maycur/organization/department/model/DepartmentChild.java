package cn.smallstrides.feign.spring.maycur.organization.department.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;

/**
 * First-level child. hasDepartments preserves the table string versus example boolean discrepancy.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepartmentChild {
  /** Biz code. */
  private String bizCode;

  /** Name. */
  private String name;

  /** Has departments. */
  private JsonNode hasDepartments;

  /** User count. */
  private Integer userCount;

  /** Name en. */
  private String nameEn;

  /** I18n name. */
  private Map<String, String> i18nName;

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
   * @return Has departments.
   */
  public JsonNode getHasDepartments() {
    return hasDepartments;
  }

  /**
   * @param value Has departments.
   */
  public void setHasDepartments(JsonNode value) {
    this.hasDepartments = value;
  }

  /**
   * @return User count.
   */
  public Integer getUserCount() {
    return userCount;
  }

  /**
   * @param value User count.
   */
  public void setUserCount(Integer value) {
    this.userCount = value;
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
