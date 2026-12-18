package cn.smallstrides.feign.spring.maycur.exchangerate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One custom rate. Optional effectiveDate is milliseconds; omitted means the server default
 * tomorrow.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RateInput {
  /** From. */
  private String from;

  /** To. */
  private String to;

  /** Effective date. */
  private Long effectiveDate;

  /** Rate. */
  private java.math.BigDecimal rate;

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

  /**
   * @return Rate.
   */
  @JsonProperty("rate")
  public java.math.BigDecimal getRate() {
    return rate;
  }

  /**
   * @param value Rate.
   */
  @JsonProperty("rate")
  public void setRate(java.math.BigDecimal value) {
    this.rate = value;
  }
}
