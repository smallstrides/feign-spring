package cn.smallstrides.feign.spring.maycur.organization.department.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * V2 department search using a one-based page number and optional millisecond update bounds.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepartmentSearchV2Request {
  /** Keyword. */
  private String keyword;

  /** Page no. */
  private Integer pageNo;

  /** Page size. */
  private Integer pageSize;

  /** Update start at. */
  private Long updateStartAt;

  /** Update end at. */
  private Long updateEndAt;

  /**
   * @return Keyword.
   */
  public String getKeyword() {
    return keyword;
  }

  /**
   * @param value Keyword.
   */
  public void setKeyword(String value) {
    this.keyword = value;
  }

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
   * @return Update start at.
   */
  public Long getUpdateStartAt() {
    return updateStartAt;
  }

  /**
   * @param value Update start at.
   */
  public void setUpdateStartAt(Long value) {
    this.updateStartAt = value;
  }

  /**
   * @return Update end at.
   */
  public Long getUpdateEndAt() {
    return updateEndAt;
  }

  /**
   * @param value Update end at.
   */
  public void setUpdateEndAt(Long value) {
    this.updateEndAt = value;
  }
}
