package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Rule amount result. dateList preserves the table string versus example timestamp-array conflict.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CostRuleAmount {
  /** Amount. */
  private java.math.BigDecimal amount;

  /** Currency. */
  private String currency;

  /** Date list. */
  private JsonNode dateList;

  /** Duration. */
  private String duration;

  /**
   * @return Amount.
   */
  @JsonProperty("amount")
  public java.math.BigDecimal getAmount() {
    return amount;
  }

  /**
   * @param value Amount.
   */
  @JsonProperty("amount")
  public void setAmount(java.math.BigDecimal value) {
    this.amount = value;
  }

  /**
   * @return Currency.
   */
  @JsonProperty("currency")
  public String getCurrency() {
    return currency;
  }

  /**
   * @param value Currency.
   */
  @JsonProperty("currency")
  public void setCurrency(String value) {
    this.currency = value;
  }

  /**
   * @return Date list.
   */
  @JsonProperty("dateList")
  public JsonNode getDateList() {
    return dateList;
  }

  /**
   * @param value Date list.
   */
  @JsonProperty("dateList")
  public void setDateList(JsonNode value) {
    this.dateList = value;
  }

  /**
   * @return Duration.
   */
  @JsonProperty("duration")
  public String getDuration() {
    return duration;
  }

  /**
   * @param value Duration.
   */
  @JsonProperty("duration")
  public void setDuration(String value) {
    this.duration = value;
  }
}
