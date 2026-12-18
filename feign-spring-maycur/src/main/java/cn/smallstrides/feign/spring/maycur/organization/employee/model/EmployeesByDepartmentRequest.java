package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Queries employees in a selected department and its descendants.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeesByDepartmentRequest {
  /** Page no. */
  private Integer pageNo;

  /** Page size. */
  private Integer pageSize;

  /** Department biz code. */
  private String departmentBizCode;

  /**
   * @return Page no.
   */
  public Integer getPageNo() {
    return pageNo;
  }

  /**
   * @param value Page no.
   */
  public void setPageNo(Integer value) {
    this.pageNo = value;
  }

  /**
   * @return Page size.
   */
  public Integer getPageSize() {
    return pageSize;
  }

  /**
   * @param value Page size.
   */
  public void setPageSize(Integer value) {
    this.pageSize = value;
  }

  /**
   * @return Department biz code.
   */
  public String getDepartmentBizCode() {
    return departmentBizCode;
  }

  /**
   * @param value Department biz code.
   */
  public void setDepartmentBizCode(String value) {
    this.departmentBizCode = value;
  }
}
