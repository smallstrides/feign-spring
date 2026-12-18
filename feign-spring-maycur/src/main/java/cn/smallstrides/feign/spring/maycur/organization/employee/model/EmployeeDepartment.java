package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Employee department, position, direct supervisor and default department flag.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeDepartment {
  /** Business code. */
  private String businessCode;

  /** Position biz code. */
  private String positionBizCode;

  /** Supervisor employee id. */
  private String supervisorEmployeeId;

  /** Default department. */
  private Boolean defaultDepartment;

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
   * @return Position biz code.
   */
  public String getPositionBizCode() {
    return positionBizCode;
  }

  /**
   * @param value Position biz code.
   */
  public void setPositionBizCode(String value) {
    this.positionBizCode = value;
  }

  /**
   * @return Supervisor employee id.
   */
  public String getSupervisorEmployeeId() {
    return supervisorEmployeeId;
  }

  /**
   * @param value Supervisor employee id.
   */
  public void setSupervisorEmployeeId(String value) {
    this.supervisorEmployeeId = value;
  }

  /**
   * @return Default department.
   */
  public Boolean getDefaultDepartment() {
    return defaultDepartment;
  }

  /**
   * @param value Default department.
   */
  public void setDefaultDepartment(Boolean value) {
    this.defaultDepartment = value;
  }
}
