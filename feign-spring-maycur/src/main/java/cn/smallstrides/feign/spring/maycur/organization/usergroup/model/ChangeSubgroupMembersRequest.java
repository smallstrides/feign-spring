package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Incremental subgroup membership change; omitted subgroup selects the default subgroup.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChangeSubgroupMembersRequest {
  /** User group biz code. */
  private String userGroupBizCode;

  /** Sub user group biz code. */
  private String subUserGroupBizCode;

  /** Employee ids. */
  private List<String> employeeIds;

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
   * @return Employee ids.
   */
  public List<String> getEmployeeIds() {
    return employeeIds;
  }

  /**
   * @param value Employee ids.
   */
  public void setEmployeeIds(List<String> value) {
    this.employeeIds = value;
  }
}
