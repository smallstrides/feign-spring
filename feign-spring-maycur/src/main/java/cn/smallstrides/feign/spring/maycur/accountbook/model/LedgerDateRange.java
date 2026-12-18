package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Date interval from the linked DateInput schema; no timezone is inferred.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LedgerDateRange {
  /** Start millisecond timestamp. */
  private Long startDate;

  /** Explicit IANA start timezone. */
  private String startDateZoneId;

  /** End millisecond timestamp. */
  private Long endDate;

  /** Explicit IANA end timezone. */
  private String endDateZoneId;

  /**
   * @return Start millisecond timestamp.
   */
  @JsonProperty("startDate")
  public Long getStartDate() {
    return startDate;
  }

  /**
   * @param value Start millisecond timestamp.
   */
  @JsonProperty("startDate")
  public void setStartDate(Long value) {
    this.startDate = value;
  }

  /**
   * @return Explicit IANA start timezone.
   */
  @JsonProperty("startDateZoneId")
  public String getStartDateZoneId() {
    return startDateZoneId;
  }

  /**
   * @param value Explicit IANA start timezone.
   */
  @JsonProperty("startDateZoneId")
  public void setStartDateZoneId(String value) {
    this.startDateZoneId = value;
  }

  /**
   * @return End millisecond timestamp.
   */
  @JsonProperty("endDate")
  public Long getEndDate() {
    return endDate;
  }

  /**
   * @param value End millisecond timestamp.
   */
  @JsonProperty("endDate")
  public void setEndDate(Long value) {
    this.endDate = value;
  }

  /**
   * @return Explicit IANA end timezone.
   */
  @JsonProperty("endDateZoneId")
  public String getEndDateZoneId() {
    return endDateZoneId;
  }

  /**
   * @param value Explicit IANA end timezone.
   */
  @JsonProperty("endDateZoneId")
  public void setEndDateZoneId(String value) {
    this.endDateZoneId = value;
  }
}
