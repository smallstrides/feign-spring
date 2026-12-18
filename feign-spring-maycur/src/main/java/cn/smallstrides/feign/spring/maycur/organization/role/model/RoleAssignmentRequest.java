package cn.smallstrides.feign.spring.maycur.organization.role.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Role assignment query; type is USER, GROUP or DEPARTMENT and pageSize is at most 100.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoleAssignmentRequest {
  /** Page size. */
  private Integer pageSize;

  /** Page no. */
  private Integer pageNo;

  /** Role biz code. */
  private String roleBizCode;

  /** Type. */
  private String type;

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
   * @return Type.
   */
  public String getType() {
    return type;
  }

  /**
   * @param value Type.
   */
  public void setType(String value) {
    this.type = value;
  }
}
