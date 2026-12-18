package cn.smallstrides.feign.spring.maycur.organization.department.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * First-level child result container.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepartmentChildren {
  /** First-level child departments, as wrapped by the source example. */
  private List<DepartmentChild> departments;

  /**
   * @return First-level child departments, as wrapped by the source example.
   */
  public List<DepartmentChild> getDepartments() {
    return departments;
  }

  /**
   * @param value First-level child departments, as wrapped by the source example.
   */
  public void setDepartments(List<DepartmentChild> value) {
    this.departments = value;
  }
}
