package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Department membership change wrapper, with at most 200 items.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChangeEmployeeDepartmentsRequest {
  /** Department change infos. */
  private List<EmployeeDepartmentChange> departmentChangeInfos;

  /**
   * @return Department change infos.
   */
  public List<EmployeeDepartmentChange> getDepartmentChangeInfos() {
    return departmentChangeInfos;
  }

  /**
   * @param value Department change infos.
   */
  public void setDepartmentChangeInfos(List<EmployeeDepartmentChange> value) {
    this.departmentChangeInfos = value;
  }
}
