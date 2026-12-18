package cn.smallstrides.feign.spring.maycur.organization.role.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Enterprise role business code and display name.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoleRecord {
  /** Role biz code. */
  private String roleBizCode;

  /** Role name. */
  private String roleName;

  /**
   * @return Role biz code.
   */
  public String getRoleBizCode() {
    return roleBizCode;
  }

  /**
   * @param value Role biz code.
   */
  public void setRoleBizCode(String value) {
    this.roleBizCode = value;
  }

  /**
   * @return Role name.
   */
  public String getRoleName() {
    return roleName;
  }

  /**
   * @param value Role name.
   */
  public void setRoleName(String value) {
    this.roleName = value;
  }
}
