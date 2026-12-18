package cn.smallstrides.feign.spring.maycur.credit.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Employee credit query. Omitted time bounds mean adjustment details need not be returned.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreditDetailRequest {
  /** User code. */
  private String userCode;

  /** Credit adjust detail query time. */
  private CreditQueryTime creditAdjustDetailQueryTime;

  /**
   * @return User code.
   */
  @JsonProperty("userCode")
  public String getUserCode() {
    return userCode;
  }

  /**
   * @param value User code.
   */
  @JsonProperty("userCode")
  public void setUserCode(String value) {
    this.userCode = value;
  }

  /**
   * @return Credit adjust detail query time.
   */
  @JsonProperty("creditAdjustDetailQueryTime")
  public CreditQueryTime getCreditAdjustDetailQueryTime() {
    return creditAdjustDetailQueryTime;
  }

  /**
   * @param value Credit adjust detail query time.
   */
  @JsonProperty("creditAdjustDetailQueryTime")
  public void setCreditAdjustDetailQueryTime(CreditQueryTime value) {
    this.creditAdjustDetailQueryTime = value;
  }
}
