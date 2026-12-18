package cn.smallstrides.feign.spring.maycur.organization.role.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Assigned employee, group or department; includeChildDept preserves its explicit value.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoleAssignment {
  /** Biz code. */
  private String bizCode;

  /** Name. */
  private String name;

  /** Include child dept. */
  private Boolean includeChildDept;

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
}
