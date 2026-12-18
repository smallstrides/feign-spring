package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * V2 subgroup members with explicit next-page flag.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubgroupMembersV2Page {
  /** Name. */
  private String name;

  /** Employees. */
  private List<GroupEmployee> employees;

  /** Has next page. */
  private Boolean hasNextPage;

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
   * @return Employees.
   */
  public List<GroupEmployee> getEmployees() {
    return employees;
  }

  /**
   * @param value Employees.
   */
  public void setEmployees(List<GroupEmployee> value) {
    this.employees = value;
  }

  /**
   * @return Has next page.
   */
  public Boolean getHasNextPage() {
    return hasNextPage;
  }

  /**
   * @param value Has next page.
   */
  public void setHasNextPage(Boolean value) {
    this.hasNextPage = value;
  }
}
