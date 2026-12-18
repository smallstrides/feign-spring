package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Explicit membership removal and optional replacement departments. Replacement is required if no
 * department would remain.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeDepartmentChange {
  /** Employee id. */
  private String employeeId;

  /** Remove from department biz codes. */
  private List<String> removeFromDepartmentBizCodes;

  /** Add into department biz codes. */
  private List<String> addIntoDepartmentBizCodes;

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
   * @return Remove from department biz codes.
   */
  public List<String> getRemoveFromDepartmentBizCodes() {
    return removeFromDepartmentBizCodes;
  }

  /**
   * @param value Remove from department biz codes.
   */
  public void setRemoveFromDepartmentBizCodes(List<String> value) {
    this.removeFromDepartmentBizCodes = value;
  }

  /**
   * @return Add into department biz codes.
   */
  public List<String> getAddIntoDepartmentBizCodes() {
    return addIntoDepartmentBizCodes;
  }

  /**
   * @param value Add into department biz codes.
   */
  public void setAddIntoDepartmentBizCodes(List<String> value) {
    this.addIntoDepartmentBizCodes = value;
  }
}
