package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for UapbdGeneralnabPriceQueryPriceBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UapbdGeneralnabPriceQueryPriceBipResponse {
  /** Wire field cgeneralnabid. */
  @JsonProperty("cgeneralnabid")
  private String cgeneralnabid;

  /**
   * @return cgeneralnabid
   */
  @JsonProperty("cgeneralnabid")
  public String getCgeneralnabid() {
    return cgeneralnabid;
  }

  /**
   * @param value cgeneralnabid
   */
  @JsonProperty("cgeneralnabid")
  public void setCgeneralnabid(String value) {
    this.cgeneralnabid = value;
  }

  /** Wire field costregioncode. */
  @JsonProperty("costregioncode")
  private String costregioncode;

  /**
   * @return costregioncode
   */
  @JsonProperty("costregioncode")
  public String getCostregioncode() {
    return costregioncode;
  }

  /**
   * @param value costregioncode
   */
  @JsonProperty("costregioncode")
  public void setCostregioncode(String value) {
    this.costregioncode = value;
  }

  /** Wire field costregionname. */
  @JsonProperty("costregionname")
  private String costregionname;

  /**
   * @return costregionname
   */
  @JsonProperty("costregionname")
  public String getCostregionname() {
    return costregionname;
  }

  /**
   * @param value costregionname
   */
  @JsonProperty("costregionname")
  public void setCostregionname(String value) {
    this.costregionname = value;
  }

  /** Wire field bookcode. */
  @JsonProperty("bookcode")
  private String bookcode;

  /**
   * @return bookcode
   */
  @JsonProperty("bookcode")
  public String getBookcode() {
    return bookcode;
  }

  /**
   * @param value bookcode
   */
  @JsonProperty("bookcode")
  public void setBookcode(String value) {
    this.bookcode = value;
  }

  /** Wire field bookname. */
  @JsonProperty("bookname")
  private String bookname;

  /**
   * @return bookname
   */
  @JsonProperty("bookname")
  public String getBookname() {
    return bookname;
  }

  /**
   * @param value bookname
   */
  @JsonProperty("bookname")
  public void setBookname(String value) {
    this.bookname = value;
  }

  /** Wire field orgcode. */
  @JsonProperty("orgcode")
  private String orgcode;

  /**
   * @return orgcode
   */
  @JsonProperty("orgcode")
  public String getOrgcode() {
    return orgcode;
  }

  /**
   * @param value orgcode
   */
  @JsonProperty("orgcode")
  public void setOrgcode(String value) {
    this.orgcode = value;
  }

  /** Wire field orgname. */
  @JsonProperty("orgname")
  private String orgname;

  /**
   * @return orgname
   */
  @JsonProperty("orgname")
  public String getOrgname() {
    return orgname;
  }

  /**
   * @param value orgname
   */
  @JsonProperty("orgname")
  public void setOrgname(String value) {
    this.orgname = value;
  }

  /** Wire field materialcode. */
  @JsonProperty("materialcode")
  private String materialcode;

  /**
   * @return materialcode
   */
  @JsonProperty("materialcode")
  public String getMaterialcode() {
    return materialcode;
  }

  /**
   * @param value materialcode
   */
  @JsonProperty("materialcode")
  public void setMaterialcode(String value) {
    this.materialcode = value;
  }

  /** Wire field materialname. */
  @JsonProperty("materialname")
  private String materialname;

  /**
   * @return materialname
   */
  @JsonProperty("materialname")
  public String getMaterialname() {
    return materialname;
  }

  /**
   * @param value materialname
   */
  @JsonProperty("materialname")
  public void setMaterialname(String value) {
    this.materialname = value;
  }

  /** Wire field nabprice. */
  @JsonProperty("nabprice")
  private String nabprice;

  /**
   * @return nabprice
   */
  @JsonProperty("nabprice")
  public String getNabprice() {
    return nabprice;
  }

  /**
   * @param value nabprice
   */
  @JsonProperty("nabprice")
  public void setNabprice(String value) {
    this.nabprice = value;
  }

  /** Wire field nmonthprice. */
  @JsonProperty("nmonthprice")
  private String nmonthprice;

  /**
   * @return nmonthprice
   */
  @JsonProperty("nmonthprice")
  public String getNmonthprice() {
    return nmonthprice;
  }

  /**
   * @param value nmonthprice
   */
  @JsonProperty("nmonthprice")
  public void setNmonthprice(String value) {
    this.nmonthprice = value;
  }

  /** Wire field ts. */
  @JsonProperty("ts")
  private String ts;

  /**
   * @return ts
   */
  @JsonProperty("ts")
  public String getTs() {
    return ts;
  }

  /**
   * @param value ts
   */
  @JsonProperty("ts")
  public void setTs(String value) {
    this.ts = value;
  }
}
