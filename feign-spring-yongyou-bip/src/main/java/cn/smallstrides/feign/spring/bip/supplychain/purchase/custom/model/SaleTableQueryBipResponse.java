package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for SaleTableQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SaleTableQueryBipResponse {
  /** Wire field pk_tariff. */
  @JsonProperty("pk_tariff")
  private String pk_tariff;

  /**
   * @return pk_tariff
   */
  @JsonProperty("pk_tariff")
  public String getPk_tariff() {
    return pk_tariff;
  }

  /**
   * @param value pk_tariff
   */
  @JsonProperty("pk_tariff")
  public void setPk_tariff(String value) {
    this.pk_tariff = value;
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

  /** Wire field tariffcode. */
  @JsonProperty("tariffcode")
  private String tariffcode;

  /**
   * @return tariffcode
   */
  @JsonProperty("tariffcode")
  public String getTariffcode() {
    return tariffcode;
  }

  /**
   * @param value tariffcode
   */
  @JsonProperty("tariffcode")
  public void setTariffcode(String value) {
    this.tariffcode = value;
  }

  /** Wire field tariffname. */
  @JsonProperty("tariffname")
  private String tariffname;

  /**
   * @return tariffname
   */
  @JsonProperty("tariffname")
  public String getTariffname() {
    return tariffname;
  }

  /**
   * @param value tariffname
   */
  @JsonProperty("tariffname")
  public void setTariffname(String value) {
    this.tariffname = value;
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

  /** Wire field customercode. */
  @JsonProperty("customercode")
  private String customercode;

  /**
   * @return customercode
   */
  @JsonProperty("customercode")
  public String getCustomercode() {
    return customercode;
  }

  /**
   * @param value customercode
   */
  @JsonProperty("customercode")
  public void setCustomercode(String value) {
    this.customercode = value;
  }

  /** Wire field customername. */
  @JsonProperty("customername")
  private String customername;

  /**
   * @return customername
   */
  @JsonProperty("customername")
  public String getCustomername() {
    return customername;
  }

  /**
   * @param value customername
   */
  @JsonProperty("customername")
  public void setCustomername(String value) {
    this.customername = value;
  }

  /** Wire field unitcode. */
  @JsonProperty("unitcode")
  private String unitcode;

  /**
   * @return unitcode
   */
  @JsonProperty("unitcode")
  public String getUnitcode() {
    return unitcode;
  }

  /**
   * @param value unitcode
   */
  @JsonProperty("unitcode")
  public void setUnitcode(String value) {
    this.unitcode = value;
  }

  /** Wire field unitname. */
  @JsonProperty("unitname")
  private String unitname;

  /**
   * @return unitname
   */
  @JsonProperty("unitname")
  public String getUnitname() {
    return unitname;
  }

  /**
   * @param value unitname
   */
  @JsonProperty("unitname")
  public void setUnitname(String value) {
    this.unitname = value;
  }

  /** Wire field areacode. */
  @JsonProperty("areacode")
  private String areacode;

  /**
   * @return areacode
   */
  @JsonProperty("areacode")
  public String getAreacode() {
    return areacode;
  }

  /**
   * @param value areacode
   */
  @JsonProperty("areacode")
  public void setAreacode(String value) {
    this.areacode = value;
  }

  /** Wire field areaname. */
  @JsonProperty("areaname")
  private String areaname;

  /**
   * @return areaname
   */
  @JsonProperty("areaname")
  public String getAreaname() {
    return areaname;
  }

  /**
   * @param value areaname
   */
  @JsonProperty("areaname")
  public void setAreaname(String value) {
    this.areaname = value;
  }

  /** Wire field taxrate. */
  @JsonProperty("taxrate")
  private String taxrate;

  /**
   * @return taxrate
   */
  @JsonProperty("taxrate")
  public String getTaxrate() {
    return taxrate;
  }

  /**
   * @param value taxrate
   */
  @JsonProperty("taxrate")
  public void setTaxrate(String value) {
    this.taxrate = value;
  }

  /** Wire field currtypecode. */
  @JsonProperty("currtypecode")
  private String currtypecode;

  /**
   * @return currtypecode
   */
  @JsonProperty("currtypecode")
  public String getCurrtypecode() {
    return currtypecode;
  }

  /**
   * @param value currtypecode
   */
  @JsonProperty("currtypecode")
  public void setCurrtypecode(String value) {
    this.currtypecode = value;
  }

  /** Wire field currtypename. */
  @JsonProperty("currtypename")
  private String currtypename;

  /**
   * @return currtypename
   */
  @JsonProperty("currtypename")
  public String getCurrtypename() {
    return currtypename;
  }

  /**
   * @param value currtypename
   */
  @JsonProperty("currtypename")
  public void setCurrtypename(String value) {
    this.currtypename = value;
  }

  /** Wire field price. */
  @JsonProperty("price")
  private String price;

  /**
   * @return price
   */
  @JsonProperty("price")
  public String getPrice() {
    return price;
  }

  /**
   * @param value price
   */
  @JsonProperty("price")
  public void setPrice(String value) {
    this.price = value;
  }

  /** Wire field tbegintime. */
  @JsonProperty("tbegintime")
  private String tbegintime;

  /**
   * @return tbegintime
   */
  @JsonProperty("tbegintime")
  public String getTbegintime() {
    return tbegintime;
  }

  /**
   * @param value tbegintime
   */
  @JsonProperty("tbegintime")
  public void setTbegintime(String value) {
    this.tbegintime = value;
  }

  /** Wire field tendtime. */
  @JsonProperty("tendtime")
  private String tendtime;

  /**
   * @return tendtime
   */
  @JsonProperty("tendtime")
  public String getTendtime() {
    return tendtime;
  }

  /**
   * @param value tendtime
   */
  @JsonProperty("tendtime")
  public void setTendtime(String value) {
    this.tendtime = value;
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
