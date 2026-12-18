package cn.smallstrides.feign.spring.maycur.exchangerate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Effective system or custom rate. endAt=0 means not expired; decimals are exact BigDecimal values.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExchangeRate {
  /** From currency. */
  private String fromCurrency;

  /** To currency. */
  private String toCurrency;

  /** Exchange rate. */
  private java.math.BigDecimal exchangeRate;

  /** Rate type. */
  private String rateType;

  /** Started at. */
  private Long startedAt;

  /** End at. */
  private Long endAt;

  /**
   * @return From currency.
   */
  @JsonProperty("fromCurrency")
  public String getFromCurrency() {
    return fromCurrency;
  }

  /**
   * @param value From currency.
   */
  @JsonProperty("fromCurrency")
  public void setFromCurrency(String value) {
    this.fromCurrency = value;
  }

  /**
   * @return To currency.
   */
  @JsonProperty("toCurrency")
  public String getToCurrency() {
    return toCurrency;
  }

  /**
   * @param value To currency.
   */
  @JsonProperty("toCurrency")
  public void setToCurrency(String value) {
    this.toCurrency = value;
  }

  /**
   * @return Exchange rate.
   */
  @JsonProperty("exchangeRate")
  public java.math.BigDecimal getExchangeRate() {
    return exchangeRate;
  }

  /**
   * @param value Exchange rate.
   */
  @JsonProperty("exchangeRate")
  public void setExchangeRate(java.math.BigDecimal value) {
    this.exchangeRate = value;
  }

  /**
   * @return Rate type.
   */
  @JsonProperty("rateType")
  public String getRateType() {
    return rateType;
  }

  /**
   * @param value Rate type.
   */
  @JsonProperty("rateType")
  public void setRateType(String value) {
    this.rateType = value;
  }

  /**
   * @return Started at.
   */
  @JsonProperty("startedAt")
  public Long getStartedAt() {
    return startedAt;
  }

  /**
   * @param value Started at.
   */
  @JsonProperty("startedAt")
  public void setStartedAt(Long value) {
    this.startedAt = value;
  }

  /**
   * @return End at.
   */
  @JsonProperty("endAt")
  public Long getEndAt() {
    return endAt;
  }

  /**
   * @param value End at.
   */
  @JsonProperty("endAt")
  public void setEndAt(Long value) {
    this.endAt = value;
  }
}
