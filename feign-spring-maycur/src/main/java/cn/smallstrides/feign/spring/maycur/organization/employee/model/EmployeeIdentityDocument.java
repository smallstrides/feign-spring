package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Identity document type and number; these fields can contain sensitive personal information.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeIdentityDocument {
  /** Id type. */
  private String idType;

  /** Id number. */
  private String idNumber;

  /**
   * @return Id type.
   */
  public String getIdType() {
    return idType;
  }

  /**
   * @param value Id type.
   */
  public void setIdType(String value) {
    this.idType = value;
  }

  /**
   * @return Id number.
   */
  public String getIdNumber() {
    return idNumber;
  }

  /**
   * @param value Id number.
   */
  public void setIdNumber(String value) {
    this.idNumber = value;
  }
}
