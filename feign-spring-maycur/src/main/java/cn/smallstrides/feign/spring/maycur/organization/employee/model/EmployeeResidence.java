package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Employee residence. includeChildPlace occurs in the detail response example only.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeResidence {
  /** Place code. */
  private String placeCode;

  /** Sample-only flag indicating descendant places are included. */
  private Boolean includeChildPlace;

  /**
   * @return Place code.
   */
  public String getPlaceCode() {
    return placeCode;
  }

  /**
   * @param value Place code.
   */
  public void setPlaceCode(String value) {
    this.placeCode = value;
  }

  /**
   * @return Sample-only flag indicating descendant places are included.
   */
  public Boolean getIncludeChildPlace() {
    return includeChildPlace;
  }

  /**
   * @param value Sample-only flag indicating descendant places are included.
   */
  public void setIncludeChildPlace(Boolean value) {
    this.includeChildPlace = value;
  }
}
