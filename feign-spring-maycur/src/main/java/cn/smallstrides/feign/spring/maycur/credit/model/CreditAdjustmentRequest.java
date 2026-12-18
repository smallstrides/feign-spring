package cn.smallstrides.feign.spring.maycur.credit.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Required credit adjustment wrapper from the official request example.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreditAdjustmentRequest {
  /** Employee credit score dto list. */
  private List<CreditAdjustment> employeeCreditScoreDtoList;

  /**
   * @return Employee credit score dto list.
   */
  @JsonProperty("employeeCreditScoreDtoList")
  public List<CreditAdjustment> getEmployeeCreditScoreDtoList() {
    return employeeCreditScoreDtoList;
  }

  /**
   * @param value Employee credit score dto list.
   */
  @JsonProperty("employeeCreditScoreDtoList")
  public void setEmployeeCreditScoreDtoList(List<CreditAdjustment> value) {
    this.employeeCreditScoreDtoList = value;
  }
}
