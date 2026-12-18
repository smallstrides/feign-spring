package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Generated or updated delegation code wrapped in the response data object.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResignationDelegationResult {
  /** Code. */
  private String code;

  /**
   * @return Code.
   */
  public String getCode() {
    return code;
  }

  /**
   * @param value Code.
   */
  public void setCode(String value) {
    this.code = value;
  }
}
