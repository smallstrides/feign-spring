package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * V1 employee list using offset, optional size and update start timestamp.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeListRequest {
  /** Offset. */
  private Integer offset;

  /** Page size. */
  private Integer pageSize;

  /** Update time. */
  private Long updateTime;

  /**
   * @return Offset.
   */
  public Integer getOffset() {
    return offset;
  }

  /**
   * @param value Offset.
   */
  public void setOffset(Integer value) {
    this.offset = value;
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
