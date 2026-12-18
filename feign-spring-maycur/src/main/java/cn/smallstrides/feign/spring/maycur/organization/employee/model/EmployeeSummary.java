package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;

/**
 * Employee list entry. updatedBy is the documented update timestamp, not a user identifier.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeSummary {
  /** Employee id. */
  private String employeeId;

  /** Employee name. */
  private String employeeName;

  /** Email. */
  private String email;

  /** Phone no. */
  private String phoneNo;

  /** Status. */
  private String status;

  /** Updated by. */
  private Long updatedBy;

  /** I18n name. */
  private Map<String, String> i18nName;

  /**
   * @return Employee id.
   */
  public String getEmployeeId() {
    return employeeId;
  }

  /**
   * @param value Employee id.
   */
  public void setEmployeeId(String value) {
    this.employeeId = value;
  }

  /**
   * @return Employee name.
   */
  public String getEmployeeName() {
    return employeeName;
  }

  /**
   * @param value Employee name.
   */
  public void setEmployeeName(String value) {
    this.employeeName = value;
  }

  /**
   * @return Email.
   */
  public String getEmail() {
    return email;
  }

  /**
   * @param value Email.
   */
  public void setEmail(String value) {
    this.email = value;
  }

  /**
   * @return Phone no.
   */
  public String getPhoneNo() {
    return phoneNo;
  }

  /**
   * @param value Phone no.
   */
  public void setPhoneNo(String value) {
    this.phoneNo = value;
  }

  /**
   * @return Status.
   */
  public String getStatus() {
    return status;
  }

  /**
   * @param value Status.
   */
  public void setStatus(String value) {
    this.status = value;
  }

  /**
   * @return Updated by.
   */
  public Long getUpdatedBy() {
    return updatedBy;
  }

  /**
   * @param value Updated by.
   */
  public void setUpdatedBy(Long value) {
    this.updatedBy = value;
  }

  /**
   * @return I18n name.
   */
  public Map<String, String> getI18nName() {
    return i18nName;
  }

  /**
   * @param value I18n name.
   */
  public void setI18nName(Map<String, String> value) {
    this.i18nName = value;
  }
}
