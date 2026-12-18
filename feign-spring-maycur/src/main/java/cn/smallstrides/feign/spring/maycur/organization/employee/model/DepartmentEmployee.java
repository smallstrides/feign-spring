package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Employee identifier, employment status and matching department business codes.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepartmentEmployee {
  /** Employee id. */
  private String employeeId;

  /** Status. */
  private String status;

  /** Department biz codes. */
  private List<String> departmentBizCodes;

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
   * @return Department biz codes.
   */
  public List<String> getDepartmentBizCodes() {
    return departmentBizCodes;
  }

  /**
   * @param value Department biz codes.
   */
  public void setDepartmentBizCodes(List<String> value) {
    this.departmentBizCodes = value;
  }
}
