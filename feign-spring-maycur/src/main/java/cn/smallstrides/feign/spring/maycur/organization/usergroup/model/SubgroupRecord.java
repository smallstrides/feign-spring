package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * User subgroup identity and explicit default subgroup flag.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubgroupRecord {
  /** User group biz code. */
  private String userGroupBizCode;

  /** Biz code. */
  private String bizCode;

  /** Is default. */
  private Boolean isDefault;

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
   * @return Is default.
   */
  @JsonProperty("isDefault")
  public Boolean getIsDefault() {
    return isDefault;
  }

  /**
   * @param value Is default.
   */
  @JsonProperty("isDefault")
  public void setIsDefault(Boolean value) {
    this.isDefault = value;
  }
}
