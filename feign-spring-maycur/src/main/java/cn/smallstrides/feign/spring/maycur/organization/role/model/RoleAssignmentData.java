package cn.smallstrides.feign.spring.maycur.organization.role.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * One permission group. Empty dataPermGroupCode means unrestricted data visibility.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoleAssignmentData {
  /** Sequence no. */
  private Integer sequenceNo;

  /** Data perm group code. */
  private String dataPermGroupCode;

  /** Role assignments. */
  private List<RoleAssignment> roleAssignments;

  /**
   * @return Sequence no.
   */
  public Integer getSequenceNo() {
    return sequenceNo;
  }

  /**
   * @param value Sequence no.
   */
  public void setSequenceNo(Integer value) {
    this.sequenceNo = value;
  }

  /**
   * @return Data perm group code.
   */
  public String getDataPermGroupCode() {
    return dataPermGroupCode;
  }

  /**
   * @param value Data perm group code.
   */
  public void setDataPermGroupCode(String value) {
    this.dataPermGroupCode = value;
  }

  /**
   * @return Role assignments.
   */
  public List<RoleAssignment> getRoleAssignments() {
    return roleAssignments;
  }

  /**
   * @param value Role assignments.
   */
  public void setRoleAssignments(List<RoleAssignment> value) {
    this.roleAssignments = value;
  }
}
