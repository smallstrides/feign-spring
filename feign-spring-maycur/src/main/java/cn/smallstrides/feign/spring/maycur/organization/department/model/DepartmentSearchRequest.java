package cn.smallstrides.feign.spring.maycur.organization.department.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * V1 department search using an optional offset; page size defaults to 50 and is at most 100.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepartmentSearchRequest {
  /** Keyword. */
  private String keyword;

  /** Offset. */
  private Integer offset;

  /** Page size. */
  private Integer pageSize;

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
}
