package cn.smallstrides.feign.spring.maycur.organization.department.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * One department business code in the top-level deletion array; batches are at most 200 items.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteDepartmentRequest {
  /** Business code. */
  private String businessCode;

  /**
   * @return Business code.
   */
  public String getBusinessCode() {
    return businessCode;
  }

  /**
   * @param value Business code.
   */
  public void setBusinessCode(String value) {
    this.businessCode = value;
  }
}
