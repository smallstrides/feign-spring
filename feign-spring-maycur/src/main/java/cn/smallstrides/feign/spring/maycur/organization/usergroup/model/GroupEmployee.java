package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Member employee job number and display name.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GroupEmployee {
  /** Employee id. */
  private String employeeId;

  /** Employee name. */
  private String employeeName;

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
}
