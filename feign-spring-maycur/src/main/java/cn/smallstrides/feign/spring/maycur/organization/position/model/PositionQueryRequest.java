package cn.smallstrides.feign.spring.maycur.organization.position.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Optional query filters with page size at most 100 and ordered inclusive update bounds.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PositionQueryRequest {
  /** Biz code. */
  private String bizCode;

  /** Keyword. */
  private String keyword;

  /** Page no. */
  private Integer pageNo;

  /** Page size. */
  private Integer pageSize;

  /** Updated start at. */
  private Long updatedStartAt;

  /** Updated end at. */
  private Long updatedEndAt;

  /**
   * @return Biz code.
   */
  public String getBizCode() {
    return bizCode;
  }

  /**
   * @param value Biz code.
   */
  public void setBizCode(String value) {
    this.bizCode = value;
  }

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
   * @return Updated start at.
   */
  public Long getUpdatedStartAt() {
    return updatedStartAt;
  }

  /**
   * @param value Updated start at.
   */
  public void setUpdatedStartAt(Long value) {
    this.updatedStartAt = value;
  }

  /**
   * @return Updated end at.
   */
  public Long getUpdatedEndAt() {
    return updatedEndAt;
  }

  /**
   * @param value Updated end at.
   */
  public void setUpdatedEndAt(Long value) {
    this.updatedEndAt = value;
  }
}
