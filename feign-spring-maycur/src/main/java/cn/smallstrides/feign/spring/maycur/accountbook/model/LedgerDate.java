package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * DateInput supporting the linked single-time and interval examples.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LedgerDate {
  /** Single millisecond timestamp. */
  private Long currentTime;

  /** Explicit IANA timezone for the single time. */
  private String timeZoneId;

  /** Optional date interval. */
  private LedgerDateRange timeRange;

  /** Sample-only null display field; preserved without guessing a non-null type. */
  private JsonNode currentTimeStr;

  /**
   * @return Single millisecond timestamp.
   */
  @JsonProperty("currentTime")
  public Long getCurrentTime() {
    return currentTime;
  }

  /**
   * @param value Single millisecond timestamp.
   */
  @JsonProperty("currentTime")
  public void setCurrentTime(Long value) {
    this.currentTime = value;
  }

  /**
   * @return Explicit IANA timezone for the single time.
   */
  @JsonProperty("timeZoneId")
  public String getTimeZoneId() {
    return timeZoneId;
  }

  /**
   * @param value Explicit IANA timezone for the single time.
   */
  @JsonProperty("timeZoneId")
  public void setTimeZoneId(String value) {
    this.timeZoneId = value;
  }

  /**
   * @return Optional date interval.
   */
  @JsonProperty("timeRange")
  public LedgerDateRange getTimeRange() {
    return timeRange;
  }

  /**
   * @param value Optional date interval.
   */
  @JsonProperty("timeRange")
  public void setTimeRange(LedgerDateRange value) {
    this.timeRange = value;
  }

  /**
   * @return Sample-only null display field; preserved without guessing a non-null type.
   */
  @JsonProperty("currentTimeStr")
  public JsonNode getCurrentTimeStr() {
    return currentTimeStr;
  }

  /**
   * @param value Sample-only null display field; preserved without guessing a non-null type.
   */
  @JsonProperty("currentTimeStr")
  public void setCurrentTimeStr(JsonNode value) {
    this.currentTimeStr = value;
  }
}
