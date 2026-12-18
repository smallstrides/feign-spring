package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Sample-defined group error item retained in the exception envelope on NACK.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserGroupBatchFailure {
  /** Failed group name. */
  private String userGroupName;

  /** Failed group English name, possibly null. */
  private String userGroupNameEn;

  /** Failed group business code when supplied. */
  private String userGroupBizCode;

  /** Per-group failure reason. */
  private String errorMsg;

  /**
   * @return Failed group name.
   */
  public String getUserGroupName() {
    return userGroupName;
  }

  /**
   * @param value Failed group name.
   */
  public void setUserGroupName(String value) {
    this.userGroupName = value;
  }

  /**
   * @return Failed group English name, possibly null.
   */
  public String getUserGroupNameEn() {
    return userGroupNameEn;
  }

  /**
   * @param value Failed group English name, possibly null.
   */
  public void setUserGroupNameEn(String value) {
    this.userGroupNameEn = value;
  }

  /**
   * @return Failed group business code when supplied.
   */
  public String getUserGroupBizCode() {
    return userGroupBizCode;
  }

  /**
   * @param value Failed group business code when supplied.
   */
  public void setUserGroupBizCode(String value) {
    this.userGroupBizCode = value;
  }

  /**
   * @return Per-group failure reason.
   */
  public String getErrorMsg() {
    return errorMsg;
  }

  /**
   * @param value Per-group failure reason.
   */
  public void setErrorMsg(String value) {
    this.errorMsg = value;
  }
}
