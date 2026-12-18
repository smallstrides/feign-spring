package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * V2 employee result page.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeV2Page {
  /** List. */
  private List<EmployeeSummary> list;

  /** Has next page. */
  private Boolean hasNextPage;

  /**
   * @return List.
   */
  public List<EmployeeSummary> getList() {
    return list;
  }

  /**
   * @param value List.
   */
  public void setList(List<EmployeeSummary> value) {
    this.list = value;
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
