package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Resignation delegation; expireDate is a literal yyyy-MM-dd HH:mm:ss string without inferred
 * timezone.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResignationDelegationRequest {
  /** Code. */
  private String code;

  /** Delegator user. */
  private DelegationEmployee delegatorUser;

  /** Delegatee user. */
  private DelegationEmployee delegateeUser;

  /** Expire date. */
  private String expireDate;

  /**
   * @return Code.
   */
  public String getCode() {
    return code;
  }

  /**
   * @param value Code.
   */
  public void setCode(String value) {
    this.code = value;
  }

  /**
   * @return Delegator user.
   */
  public DelegationEmployee getDelegatorUser() {
    return delegatorUser;
  }

  /**
   * @param value Delegator user.
   */
  public void setDelegatorUser(DelegationEmployee value) {
    this.delegatorUser = value;
  }

  /**
   * @return Delegatee user.
   */
  public DelegationEmployee getDelegateeUser() {
    return delegateeUser;
  }

  /**
   * @param value Delegatee user.
   */
  public void setDelegateeUser(DelegationEmployee value) {
    this.delegateeUser = value;
  }

  /**
   * @return Expire date.
   */
  public String getExpireDate() {
    return expireDate;
  }

  /**
   * @param value Expire date.
   */
  public void setExpireDate(String value) {
    this.expireDate = value;
  }
}
