package cn.smallstrides.feign.spring.bip.finance.inventoryaccounting.report.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

/**
 * Wire model for SumGatherCommonQueryResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SumGatherCommonQueryResponse {
  /** Wire field cinventoryid. */
  @JsonProperty("cinventoryid")
  private String cinventoryid;

  /**
   * @return cinventoryid
   */
  @JsonProperty("cinventoryid")
  public String getCinventoryid() {
    return cinventoryid;
  }

  /**
   * @param value cinventoryid
   */
  @JsonProperty("cinventoryid")
  public void setCinventoryid(String value) {
    this.cinventoryid = value;
  }

  /** Wire field cunitid. */
  @JsonProperty("cunitid")
  private String cunitid;

  /**
   * @return cunitid
   */
  @JsonProperty("cunitid")
  public String getCunitid() {
    return cunitid;
  }

  /**
   * @param value cunitid
   */
  @JsonProperty("cunitid")
  public void setCunitid(String value) {
    this.cunitid = value;
  }

  /** Wire field ccurrencyid. */
  @JsonProperty("ccurrencyid")
  private String ccurrencyid;

  /**
   * @return ccurrencyid
   */
  @JsonProperty("ccurrencyid")
  public String getCcurrencyid() {
    return ccurrencyid;
  }

  /**
   * @param value ccurrencyid
   */
  @JsonProperty("ccurrencyid")
  public void setCcurrencyid(String value) {
    this.ccurrencyid = value;
  }

  /** Wire field nbeginnum. */
  @JsonProperty("nbeginnum")
  private BigDecimal nbeginnum;

  /**
   * @return nbeginnum
   */
  @JsonProperty("nbeginnum")
  public BigDecimal getNbeginnum() {
    return nbeginnum;
  }

  /**
   * @param value nbeginnum
   */
  @JsonProperty("nbeginnum")
  public void setNbeginnum(BigDecimal value) {
    this.nbeginnum = value;
  }

  /** Wire field nbeginmny. */
  @JsonProperty("nbeginmny")
  private BigDecimal nbeginmny;

  /**
   * @return nbeginmny
   */
  @JsonProperty("nbeginmny")
  public BigDecimal getNbeginmny() {
    return nbeginmny;
  }

  /**
   * @param value nbeginmny
   */
  @JsonProperty("nbeginmny")
  public void setNbeginmny(BigDecimal value) {
    this.nbeginmny = value;
  }

  /** Wire field nbeginplanedmny. */
  @JsonProperty("nbeginplanedmny")
  private BigDecimal nbeginplanedmny;

  /**
   * @return nbeginplanedmny
   */
  @JsonProperty("nbeginplanedmny")
  public BigDecimal getNbeginplanedmny() {
    return nbeginplanedmny;
  }

  /**
   * @param value nbeginplanedmny
   */
  @JsonProperty("nbeginplanedmny")
  public void setNbeginplanedmny(BigDecimal value) {
    this.nbeginplanedmny = value;
  }

  /** Wire field nbeginvarymny. */
  @JsonProperty("nbeginvarymny")
  private BigDecimal nbeginvarymny;

  /**
   * @return nbeginvarymny
   */
  @JsonProperty("nbeginvarymny")
  public BigDecimal getNbeginvarymny() {
    return nbeginvarymny;
  }

  /**
   * @param value nbeginvarymny
   */
  @JsonProperty("nbeginvarymny")
  public void setNbeginvarymny(BigDecimal value) {
    this.nbeginvarymny = value;
  }

  /** Wire field ninnum. */
  @JsonProperty("ninnum")
  private BigDecimal ninnum;

  /**
   * @return ninnum
   */
  @JsonProperty("ninnum")
  public BigDecimal getNinnum() {
    return ninnum;
  }

  /**
   * @param value ninnum
   */
  @JsonProperty("ninnum")
  public void setNinnum(BigDecimal value) {
    this.ninnum = value;
  }

  /** Wire field ninmny. */
  @JsonProperty("ninmny")
  private BigDecimal ninmny;

  /**
   * @return ninmny
   */
  @JsonProperty("ninmny")
  public BigDecimal getNinmny() {
    return ninmny;
  }

  /**
   * @param value ninmny
   */
  @JsonProperty("ninmny")
  public void setNinmny(BigDecimal value) {
    this.ninmny = value;
  }

  /** Wire field ninplanedmny. */
  @JsonProperty("ninplanedmny")
  private BigDecimal ninplanedmny;

  /**
   * @return ninplanedmny
   */
  @JsonProperty("ninplanedmny")
  public BigDecimal getNinplanedmny() {
    return ninplanedmny;
  }

  /**
   * @param value ninplanedmny
   */
  @JsonProperty("ninplanedmny")
  public void setNinplanedmny(BigDecimal value) {
    this.ninplanedmny = value;
  }

  /** Wire field ninvarymny. */
  @JsonProperty("ninvarymny")
  private BigDecimal ninvarymny;

  /**
   * @return ninvarymny
   */
  @JsonProperty("ninvarymny")
  public BigDecimal getNinvarymny() {
    return ninvarymny;
  }

  /**
   * @param value ninvarymny
   */
  @JsonProperty("ninvarymny")
  public void setNinvarymny(BigDecimal value) {
    this.ninvarymny = value;
  }

  /** Wire field noutnum. */
  @JsonProperty("noutnum")
  private BigDecimal noutnum;

  /**
   * @return noutnum
   */
  @JsonProperty("noutnum")
  public BigDecimal getNoutnum() {
    return noutnum;
  }

  /**
   * @param value noutnum
   */
  @JsonProperty("noutnum")
  public void setNoutnum(BigDecimal value) {
    this.noutnum = value;
  }

  /** Wire field noutmny. */
  @JsonProperty("noutmny")
  private BigDecimal noutmny;

  /**
   * @return noutmny
   */
  @JsonProperty("noutmny")
  public BigDecimal getNoutmny() {
    return noutmny;
  }

  /**
   * @param value noutmny
   */
  @JsonProperty("noutmny")
  public void setNoutmny(BigDecimal value) {
    this.noutmny = value;
  }

  /** Wire field noutplanedmny. */
  @JsonProperty("noutplanedmny")
  private BigDecimal noutplanedmny;

  /**
   * @return noutplanedmny
   */
  @JsonProperty("noutplanedmny")
  public BigDecimal getNoutplanedmny() {
    return noutplanedmny;
  }

  /**
   * @param value noutplanedmny
   */
  @JsonProperty("noutplanedmny")
  public void setNoutplanedmny(BigDecimal value) {
    this.noutplanedmny = value;
  }

  /** Wire field noutvarymny. */
  @JsonProperty("noutvarymny")
  private BigDecimal noutvarymny;

  /**
   * @return noutvarymny
   */
  @JsonProperty("noutvarymny")
  public BigDecimal getNoutvarymny() {
    return noutvarymny;
  }

  /**
   * @param value noutvarymny
   */
  @JsonProperty("noutvarymny")
  public void setNoutvarymny(BigDecimal value) {
    this.noutvarymny = value;
  }

  /** Wire field nabnum. */
  @JsonProperty("nabnum")
  private BigDecimal nabnum;

  /**
   * @return nabnum
   */
  @JsonProperty("nabnum")
  public BigDecimal getNabnum() {
    return nabnum;
  }

  /**
   * @param value nabnum
   */
  @JsonProperty("nabnum")
  public void setNabnum(BigDecimal value) {
    this.nabnum = value;
  }

  /** Wire field nabmny. */
  @JsonProperty("nabmny")
  private BigDecimal nabmny;

  /**
   * @return nabmny
   */
  @JsonProperty("nabmny")
  public BigDecimal getNabmny() {
    return nabmny;
  }

  /**
   * @param value nabmny
   */
  @JsonProperty("nabmny")
  public void setNabmny(BigDecimal value) {
    this.nabmny = value;
  }

  /** Wire field nabplanedmny. */
  @JsonProperty("nabplanedmny")
  private BigDecimal nabplanedmny;

  /**
   * @return nabplanedmny
   */
  @JsonProperty("nabplanedmny")
  public BigDecimal getNabplanedmny() {
    return nabplanedmny;
  }

  /**
   * @param value nabplanedmny
   */
  @JsonProperty("nabplanedmny")
  public void setNabplanedmny(BigDecimal value) {
    this.nabplanedmny = value;
  }

  /** Wire field nabvarymny. */
  @JsonProperty("nabvarymny")
  private BigDecimal nabvarymny;

  /**
   * @return nabvarymny
   */
  @JsonProperty("nabvarymny")
  public BigDecimal getNabvarymny() {
    return nabvarymny;
  }

  /**
   * @param value nabvarymny
   */
  @JsonProperty("nabvarymny")
  public void setNabvarymny(BigDecimal value) {
    this.nabvarymny = value;
  }

  /** Wire field nbeginprice. */
  @JsonProperty("nbeginprice")
  private BigDecimal nbeginprice;

  /**
   * @return nbeginprice
   */
  @JsonProperty("nbeginprice")
  public BigDecimal getNbeginprice() {
    return nbeginprice;
  }

  /**
   * @param value nbeginprice
   */
  @JsonProperty("nbeginprice")
  public void setNbeginprice(BigDecimal value) {
    this.nbeginprice = value;
  }

  /** Wire field nbeginplanedprice. */
  @JsonProperty("nbeginplanedprice")
  private BigDecimal nbeginplanedprice;

  /**
   * @return nbeginplanedprice
   */
  @JsonProperty("nbeginplanedprice")
  public BigDecimal getNbeginplanedprice() {
    return nbeginplanedprice;
  }

  /**
   * @param value nbeginplanedprice
   */
  @JsonProperty("nbeginplanedprice")
  public void setNbeginplanedprice(BigDecimal value) {
    this.nbeginplanedprice = value;
  }

  /** Wire field nabprice. */
  @JsonProperty("nabprice")
  private BigDecimal nabprice;

  /**
   * @return nabprice
   */
  @JsonProperty("nabprice")
  public BigDecimal getNabprice() {
    return nabprice;
  }

  /**
   * @param value nabprice
   */
  @JsonProperty("nabprice")
  public void setNabprice(BigDecimal value) {
    this.nabprice = value;
  }

  /** Wire field nabplanedprice. */
  @JsonProperty("nabplanedprice")
  private BigDecimal nabplanedprice;

  /**
   * @return nabplanedprice
   */
  @JsonProperty("nabplanedprice")
  public BigDecimal getNabplanedprice() {
    return nabplanedprice;
  }

  /**
   * @param value nabplanedprice
   */
  @JsonProperty("nabplanedprice")
  public void setNabplanedprice(BigDecimal value) {
    this.nabplanedprice = value;
  }
}
