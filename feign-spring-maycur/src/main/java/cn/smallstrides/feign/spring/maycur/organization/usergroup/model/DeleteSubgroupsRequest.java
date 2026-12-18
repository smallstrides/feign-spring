package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Explicit subgroup deletion; omitted subgroup list does not imply delete-all behavior.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteSubgroupsRequest {
  /** User group biz code. */
  private String userGroupBizCode;

  /** Sub user group biz codes. */
  private List<String> subUserGroupBizCodes;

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
   * @return Sub user group biz codes.
   */
  public List<String> getSubUserGroupBizCodes() {
    return subUserGroupBizCodes;
  }

  /**
   * @param value Sub user group biz codes.
   */
  public void setSubUserGroupBizCodes(List<String> value) {
    this.subUserGroupBizCodes = value;
  }
}
