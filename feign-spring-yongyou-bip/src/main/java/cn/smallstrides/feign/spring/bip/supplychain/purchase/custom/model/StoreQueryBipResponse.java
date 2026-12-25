package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for StoreQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class StoreQueryBipResponse {
  /** Wire field pk_defdoc. */
  @JsonProperty("pk_defdoc")
  private String pk_defdoc;

  /**
   * @return pk_defdoc
   */
  @JsonProperty("pk_defdoc")
  public String getPk_defdoc() {
    return pk_defdoc;
  }

  /**
   * @param value pk_defdoc
   */
  @JsonProperty("pk_defdoc")
  public void setPk_defdoc(String value) {
    this.pk_defdoc = value;
  }

  /** Wire field code. */
  @JsonProperty("code")
  private String code;

  /**
   * @return code
   */
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  /**
   * @param value code
   */
  @JsonProperty("code")
  public void setCode(String value) {
    this.code = value;
  }

  /** Wire field name. */
  @JsonProperty("name")
  private String name;

  /**
   * @return name
   */
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  /**
   * @param value name
   */
  @JsonProperty("name")
  public void setName(String value) {
    this.name = value;
  }

  /** Wire field shortname. */
  @JsonProperty("shortname")
  private String shortname;

  /**
   * @return shortname
   */
  @JsonProperty("shortname")
  public String getShortname() {
    return shortname;
  }

  /**
   * @param value shortname
   */
  @JsonProperty("shortname")
  public void setShortname(String value) {
    this.shortname = value;
  }

  /** Wire field dr. */
  @JsonProperty("dr")
  private String dr;

  /**
   * @return dr
   */
  @JsonProperty("dr")
  public String getDr() {
    return dr;
  }

  /**
   * @param value dr
   */
  @JsonProperty("dr")
  public void setDr(String value) {
    this.dr = value;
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

  /** Wire field cropcode. */
  @JsonProperty("cropcode")
  private String cropcode;

  /**
   * @return cropcode
   */
  @JsonProperty("cropcode")
  public String getCropcode() {
    return cropcode;
  }

  /**
   * @param value cropcode
   */
  @JsonProperty("cropcode")
  public void setCropcode(String value) {
    this.cropcode = value;
  }

  /** Wire field corpname. */
  @JsonProperty("corpname")
  private String corpname;

  /**
   * @return corpname
   */
  @JsonProperty("corpname")
  public String getCorpname() {
    return corpname;
  }

  /**
   * @param value corpname
   */
  @JsonProperty("corpname")
  public void setCorpname(String value) {
    this.corpname = value;
  }

  /** Wire field salecorpcode. */
  @JsonProperty("salecorpcode")
  private String salecorpcode;

  /**
   * @return salecorpcode
   */
  @JsonProperty("salecorpcode")
  public String getSalecorpcode() {
    return salecorpcode;
  }

  /**
   * @param value salecorpcode
   */
  @JsonProperty("salecorpcode")
  public void setSalecorpcode(String value) {
    this.salecorpcode = value;
  }

  /** Wire field salecorpname. */
  @JsonProperty("salecorpname")
  private String salecorpname;

  /**
   * @return salecorpname
   */
  @JsonProperty("salecorpname")
  public String getSalecorpname() {
    return salecorpname;
  }

  /**
   * @param value salecorpname
   */
  @JsonProperty("salecorpname")
  public void setSalecorpname(String value) {
    this.salecorpname = value;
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

  /** Wire field pricesystem. */
  @JsonProperty("pricesystem")
  private String pricesystem;

  /**
   * @return pricesystem
   */
  @JsonProperty("pricesystem")
  public String getPricesystem() {
    return pricesystem;
  }

  /**
   * @param value pricesystem
   */
  @JsonProperty("pricesystem")
  public void setPricesystem(String value) {
    this.pricesystem = value;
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

  /** Wire field phone. */
  @JsonProperty("phone")
  private String phone;

  /**
   * @return phone
   */
  @JsonProperty("phone")
  public String getPhone() {
    return phone;
  }

  /**
   * @param value phone
   */
  @JsonProperty("phone")
  public void setPhone(String value) {
    this.phone = value;
  }

  /** Wire field taxpayer. */
  @JsonProperty("taxpayer")
  private String taxpayer;

  /**
   * @return taxpayer
   */
  @JsonProperty("taxpayer")
  public String getTaxpayer() {
    return taxpayer;
  }

  /**
   * @param value taxpayer
   */
  @JsonProperty("taxpayer")
  public void setTaxpayer(String value) {
    this.taxpayer = value;
  }

  /** Wire field storetype. */
  @JsonProperty("storetype")
  private String storetype;

  /**
   * @return storetype
   */
  @JsonProperty("storetype")
  public String getStoretype() {
    return storetype;
  }

  /**
   * @param value storetype
   */
  @JsonProperty("storetype")
  public void setStoretype(String value) {
    this.storetype = value;
  }

  /** Wire field ghcorpcode. */
  @JsonProperty("ghcorpcode")
  private String ghcorpcode;

  /**
   * @return ghcorpcode
   */
  @JsonProperty("ghcorpcode")
  public String getGhcorpcode() {
    return ghcorpcode;
  }

  /**
   * @param value ghcorpcode
   */
  @JsonProperty("ghcorpcode")
  public void setGhcorpcode(String value) {
    this.ghcorpcode = value;
  }

  /** Wire field ghcorpname. */
  @JsonProperty("ghcorpname")
  private String ghcorpname;

  /**
   * @return ghcorpname
   */
  @JsonProperty("ghcorpname")
  public String getGhcorpname() {
    return ghcorpname;
  }

  /**
   * @param value ghcorpname
   */
  @JsonProperty("ghcorpname")
  public void setGhcorpname(String value) {
    this.ghcorpname = value;
  }

  /** Wire field province. */
  @JsonProperty("province")
  private String province;

  /**
   * @return province
   */
  @JsonProperty("province")
  public String getProvince() {
    return province;
  }

  /**
   * @param value province
   */
  @JsonProperty("province")
  public void setProvince(String value) {
    this.province = value;
  }

  /** Wire field city. */
  @JsonProperty("city")
  private String city;

  /**
   * @return city
   */
  @JsonProperty("city")
  public String getCity() {
    return city;
  }

  /**
   * @param value city
   */
  @JsonProperty("city")
  public void setCity(String value) {
    this.city = value;
  }

  /** Wire field vsection. */
  @JsonProperty("vsection")
  private String vsection;

  /**
   * @return vsection
   */
  @JsonProperty("vsection")
  public String getVsection() {
    return vsection;
  }

  /**
   * @param value vsection
   */
  @JsonProperty("vsection")
  public void setVsection(String value) {
    this.vsection = value;
  }

  /** Wire field detailinfo. */
  @JsonProperty("detailinfo")
  private String detailinfo;

  /**
   * @return detailinfo
   */
  @JsonProperty("detailinfo")
  public String getDetailinfo() {
    return detailinfo;
  }

  /**
   * @param value detailinfo
   */
  @JsonProperty("detailinfo")
  public void setDetailinfo(String value) {
    this.detailinfo = value;
  }

  /** Wire field linkman. */
  @JsonProperty("linkman")
  private String linkman;

  /**
   * @return linkman
   */
  @JsonProperty("linkman")
  public String getLinkman() {
    return linkman;
  }

  /**
   * @param value linkman
   */
  @JsonProperty("linkman")
  public void setLinkman(String value) {
    this.linkman = value;
  }

  /** Wire field enablestate. */
  @JsonProperty("enablestate")
  private String enablestate;

  /**
   * @return enablestate
   */
  @JsonProperty("enablestate")
  public String getEnablestate() {
    return enablestate;
  }

  /**
   * @param value enablestate
   */
  @JsonProperty("enablestate")
  public void setEnablestate(String value) {
    this.enablestate = value;
  }
}
