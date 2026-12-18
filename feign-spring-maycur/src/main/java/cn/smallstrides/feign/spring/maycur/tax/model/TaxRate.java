package cn.smallstrides.feign.spring.maycur.tax.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Tax rate fields. rate=10 means ten percent; dates are literal yyyy-MM-dd strings, including
 * clearing empty strings.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaxRate {
  /** Tax rate code. */
  private String taxRateCode;

  /** Rate. */
  private java.math.BigDecimal rate;

  /** Type. */
  private String type;

  /** Description. */
  private String description;

  /** Expire begin at. */
  private String expireBeginAt;

  /** Expire end at. */
  private String expireEndAt;

  /** Expense types. */
  private List<String> expenseTypes;

  /** Trading partners. */
  private List<String> tradingPartners;

  /** Enabled. */
  private Boolean enabled;

  /**
   * @return Tax rate code.
   */
  @JsonProperty("taxRateCode")
  public String getTaxRateCode() {
    return taxRateCode;
  }

  /**
   * @param value Tax rate code.
   */
  @JsonProperty("taxRateCode")
  public void setTaxRateCode(String value) {
    this.taxRateCode = value;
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

  /**
   * @return Type.
   */
  @JsonProperty("type")
  public String getType() {
    return type;
  }

  /**
   * @param value Type.
   */
  @JsonProperty("type")
  public void setType(String value) {
    this.type = value;
  }

  /**
   * @return Description.
   */
  @JsonProperty("description")
  public String getDescription() {
    return description;
  }

  /**
   * @param value Description.
   */
  @JsonProperty("description")
  public void setDescription(String value) {
    this.description = value;
  }

  /**
   * @return Expire begin at.
   */
  @JsonProperty("expireBeginAt")
  public String getExpireBeginAt() {
    return expireBeginAt;
  }

  /**
   * @param value Expire begin at.
   */
  @JsonProperty("expireBeginAt")
  public void setExpireBeginAt(String value) {
    this.expireBeginAt = value;
  }

  /**
   * @return Expire end at.
   */
  @JsonProperty("expireEndAt")
  public String getExpireEndAt() {
    return expireEndAt;
  }

  /**
   * @param value Expire end at.
   */
  @JsonProperty("expireEndAt")
  public void setExpireEndAt(String value) {
    this.expireEndAt = value;
  }

  /**
   * @return Expense types.
   */
  @JsonProperty("expenseTypes")
  public List<String> getExpenseTypes() {
    return expenseTypes;
  }

  /**
   * @param value Expense types.
   */
  @JsonProperty("expenseTypes")
  public void setExpenseTypes(List<String> value) {
    this.expenseTypes = value;
  }

  /**
   * @return Trading partners.
   */
  @JsonProperty("tradingPartners")
  public List<String> getTradingPartners() {
    return tradingPartners;
  }

  /**
   * @param value Trading partners.
   */
  @JsonProperty("tradingPartners")
  public void setTradingPartners(List<String> value) {
    this.tradingPartners = value;
  }

  /**
   * @return Enabled.
   */
  @JsonProperty("enabled")
  public Boolean getEnabled() {
    return enabled;
  }

  /**
   * @param value Enabled.
   */
  @JsonProperty("enabled")
  public void setEnabled(Boolean value) {
    this.enabled = value;
  }
}
