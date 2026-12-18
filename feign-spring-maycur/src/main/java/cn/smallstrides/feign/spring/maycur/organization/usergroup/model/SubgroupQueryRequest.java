package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Subgroup query; userGroupBizCode table and example disagree on integer versus string.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubgroupQueryRequest {
  /** Page no. */
  private Integer pageNo;

  /** Page size. */
  private Integer pageSize;

  /** User group biz code. */
  private JsonNode userGroupBizCode;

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
   * @return User group biz code.
   */
  public JsonNode getUserGroupBizCode() {
    return userGroupBizCode;
  }

  /**
   * @param value User group biz code.
   */
  public void setUserGroupBizCode(JsonNode value) {
    this.userGroupBizCode = value;
  }
}
