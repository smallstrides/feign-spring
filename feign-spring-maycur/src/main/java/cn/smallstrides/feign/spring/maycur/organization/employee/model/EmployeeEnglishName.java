package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * First, middle and last English names.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeEnglishName {
  /** First name. */
  private String firstName;

  /** Middle name. */
  private String middleName;

  /** Last name. */
  private String lastName;

  /**
   * @return First name.
   */
  public String getFirstName() {
    return firstName;
  }

  /**
   * @param value First name.
   */
  public void setFirstName(String value) {
    this.firstName = value;
  }

  /**
   * @return Middle name.
   */
  public String getMiddleName() {
    return middleName;
  }

  /**
   * @param value Middle name.
   */
  public void setMiddleName(String value) {
    this.middleName = value;
  }

  /**
   * @return Last name.
   */
  public String getLastName() {
    return lastName;
  }

  /**
   * @param value Last name.
   */
  public void setLastName(String value) {
    this.lastName = value;
  }
}
