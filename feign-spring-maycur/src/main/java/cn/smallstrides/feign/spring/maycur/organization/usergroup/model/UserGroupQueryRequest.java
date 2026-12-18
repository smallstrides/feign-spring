package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Category query with offset. bizCode preserves the table integer versus example string ambiguity.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserGroupQueryRequest {
  /** Offset. */
  private Integer offset;

  /** Page size. */
  private Integer pageSize;

  /** Biz code. */
  private JsonNode bizCode;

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
   * @return Biz code.
   */
  public JsonNode getBizCode() {
    return bizCode;
  }

  /**
   * @param value Biz code.
   */
  public void setBizCode(JsonNode value) {
    this.bizCode = value;
  }
}
