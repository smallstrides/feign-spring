package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Rule time interval using literal millisecond timestamps.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CostRuleDate {
  /** Start time. */
  private Long startTime;

  /** End time. */
  private Long endTime;

  /**
   * @return Start time.
   */
  @JsonProperty("startTime")
  public Long getStartTime() {
    return startTime;
  }

  /**
   * @param value Start time.
   */
  @JsonProperty("startTime")
  public void setStartTime(Long value) {
    this.startTime = value;
  }

  /**
   * @return End time.
   */
  @JsonProperty("endTime")
  public Long getEndTime() {
    return endTime;
  }

  /**
   * @param value End time.
   */
  @JsonProperty("endTime")
  public void setEndTime(Long value) {
    this.endTime = value;
  }
}
