package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Subgroup input, distinct from the simpler default subgroup schema.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserSubgroupInput {
  /** Name. */
  private String name;

  /** Biz code. */
  private String bizCode;

  /** Affiliated company biz codes. */
  private List<String> affiliatedCompanyBizCodes;

  /** Employee ids. */
  private List<String> employeeIds;

  /** Responsible person ids. */
  private List<String> responsiblePersonIds;

  /** Conditions. */
  private List<UserGroupCondition> conditions;

  /**
   * @return Name.
   */
  public String getName() {
    return name;
  }

  /**
   * @param value Name.
   */
  public void setName(String value) {
    this.name = value;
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
   * @return Affiliated company biz codes.
   */
  public List<String> getAffiliatedCompanyBizCodes() {
    return affiliatedCompanyBizCodes;
  }

  /**
   * @param value Affiliated company biz codes.
   */
  public void setAffiliatedCompanyBizCodes(List<String> value) {
    this.affiliatedCompanyBizCodes = value;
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

  /**
   * @return Responsible person ids.
   */
  public List<String> getResponsiblePersonIds() {
    return responsiblePersonIds;
  }

  /**
   * @param value Responsible person ids.
   */
  public void setResponsiblePersonIds(List<String> value) {
    this.responsiblePersonIds = value;
  }

  /**
   * @return Conditions.
   */
  public List<UserGroupCondition> getConditions() {
    return conditions;
  }

  /**
   * @param value Conditions.
   */
  public void setConditions(List<UserGroupCondition> value) {
    this.conditions = value;
  }
}
