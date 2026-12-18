package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Member query with numeric pageNo/pageSize per table; examples use strings inconsistently.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubgroupMembersRequest {
  /** User group biz code. */
  private String userGroupBizCode;

  /** Sub user group biz code. */
  private String subUserGroupBizCode;

  /** Page no. */
  private Integer pageNo;

  /** Page size. */
  private Integer pageSize;

  /**
   * @return User group biz code.
   */
  public String getUserGroupBizCode() {
    return userGroupBizCode;
  }

  /**
   * @param value User group biz code.
   */
  public void setUserGroupBizCode(String value) {
    this.userGroupBizCode = value;
  }

  /**
   * @return Sub user group biz code.
   */
  public String getSubUserGroupBizCode() {
    return subUserGroupBizCode;
  }

  /**
   * @param value Sub user group biz code.
   */
  public void setSubUserGroupBizCode(String value) {
    this.subUserGroupBizCode = value;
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
}
