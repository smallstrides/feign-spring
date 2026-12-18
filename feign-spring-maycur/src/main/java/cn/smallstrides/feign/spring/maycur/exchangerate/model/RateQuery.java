package cn.smallstrides.feign.spring.maycur.exchangerate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Requested currency pair and effective millisecond timestamp.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RateQuery {
  /** From. */
  private String from;

  /** To. */
  private String to;

  /** Effective date. */
  private Long effectiveDate;

  /**
   * @return From.
   */
  @JsonProperty("from")
  public String getFrom() {
    return from;
  }

  /**
   * @param value From.
   */
  @JsonProperty("from")
  public void setFrom(String value) {
    this.from = value;
  }

  /**
   * @return To.
   */
  @JsonProperty("to")
  public String getTo() {
    return to;
  }

  /**
   * @param value To.
   */
  @JsonProperty("to")
  public void setTo(String value) {
    this.to = value;
  }

  /**
   * @return Effective date.
   */
  @JsonProperty("effectiveDate")
  public Long getEffectiveDate() {
    return effectiveDate;
  }

  /**
   * @param value Effective date.
   */
  @JsonProperty("effectiveDate")
  public void setEffectiveDate(Long value) {
    this.effectiveDate = value;
  }
}
