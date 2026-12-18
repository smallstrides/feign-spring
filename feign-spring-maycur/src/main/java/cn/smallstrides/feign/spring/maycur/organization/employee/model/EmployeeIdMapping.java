package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Existing employee job number and corresponding DingTalk user ID.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeIdMapping {
  /** Employee id. */
  private String employeeId;

  /** User id. */
  private String userId;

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
   * @return User id.
   */
  public String getUserId() {
    return userId;
  }

  /**
   * @param value User id.
   */
  public void setUserId(String value) {
    this.userId = value;
  }
}
