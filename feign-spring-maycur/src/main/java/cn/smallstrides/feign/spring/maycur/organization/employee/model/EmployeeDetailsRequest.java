package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Requests up to 100 employee IDs; detailedAccountInfo controls payment detail inclusion.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeDetailsRequest {
  /** Employee ids. */
  private List<String> employeeIds;

  /** Detailed account info. */
  private Boolean detailedAccountInfo;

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
   * @return Detailed account info.
   */
  public Boolean getDetailedAccountInfo() {
    return detailedAccountInfo;
  }

  /**
   * @param value Detailed account info.
   */
  public void setDetailedAccountInfo(Boolean value) {
    this.detailedAccountInfo = value;
  }
}
