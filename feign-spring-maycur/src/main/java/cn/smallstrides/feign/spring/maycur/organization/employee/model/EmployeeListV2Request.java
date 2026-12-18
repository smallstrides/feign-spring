package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * V2 employee list using pageNo, optional size and update start timestamp.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeListV2Request {
  /** Page no. */
  private Integer pageNo;

  /** Page size. */
  private Integer pageSize;

  /** Update time. */
  private Long updateTime;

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
   * @return Update time.
   */
  public Long getUpdateTime() {
    return updateTime;
  }

  /**
   * @param value Update time.
   */
  public void setUpdateTime(Long value) {
    this.updateTime = value;
  }
}
