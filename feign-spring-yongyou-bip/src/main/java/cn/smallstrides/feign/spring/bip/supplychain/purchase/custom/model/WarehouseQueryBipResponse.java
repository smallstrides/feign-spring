package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for WarehouseQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class WarehouseQueryBipResponse {
  /** Wire field pk_stordoc. */
  @JsonProperty("pk_stordoc")
  private String pk_stordoc;

  /**
   * @return pk_stordoc
   */
  @JsonProperty("pk_stordoc")
  public String getPk_stordoc() {
    return pk_stordoc;
  }

  /**
   * @param value pk_stordoc
   */
  @JsonProperty("pk_stordoc")
  public void setPk_stordoc(String value) {
    this.pk_stordoc = value;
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

  /** Wire field csflag. */
  @JsonProperty("csflag")
  private String csflag;

  /**
   * @return csflag
   */
  @JsonProperty("csflag")
  public String getCsflag() {
    return csflag;
  }

  /**
   * @param value csflag
   */
  @JsonProperty("csflag")
  public void setCsflag(String value) {
    this.csflag = value;
  }

  /** Wire field gubflag. */
  @JsonProperty("gubflag")
  private String gubflag;

  /**
   * @return gubflag
   */
  @JsonProperty("gubflag")
  public String getGubflag() {
    return gubflag;
  }

  /**
   * @param value gubflag
   */
  @JsonProperty("gubflag")
  public void setGubflag(String value) {
    this.gubflag = value;
  }

  /** Wire field isagentstore. */
  @JsonProperty("isagentstore")
  private String isagentstore;

  /**
   * @return isagentstore
   */
  @JsonProperty("isagentstore")
  public String getIsagentstore() {
    return isagentstore;
  }

  /**
   * @param value isagentstore
   */
  @JsonProperty("isagentstore")
  public void setIsagentstore(String value) {
    this.isagentstore = value;
  }

  /** Wire field isatpaffected. */
  @JsonProperty("isatpaffected")
  private String isatpaffected;

  /**
   * @return isatpaffected
   */
  @JsonProperty("isatpaffected")
  public String getIsatpaffected() {
    return isatpaffected;
  }

  /**
   * @param value isatpaffected
   */
  @JsonProperty("isatpaffected")
  public void setIsatpaffected(String value) {
    this.isatpaffected = value;
  }

  /** Wire field iscalculatedinvcost. */
  @JsonProperty("iscalculatedinvcost")
  private String iscalculatedinvcost;

  /**
   * @return iscalculatedinvcost
   */
  @JsonProperty("iscalculatedinvcost")
  public String getIscalculatedinvcost() {
    return iscalculatedinvcost;
  }

  /**
   * @param value iscalculatedinvcost
   */
  @JsonProperty("iscalculatedinvcost")
  public void setIscalculatedinvcost(String value) {
    this.iscalculatedinvcost = value;
  }

  /** Wire field iscommissionout. */
  @JsonProperty("iscommissionout")
  private String iscommissionout;

  /**
   * @return iscommissionout
   */
  @JsonProperty("iscommissionout")
  public String getIscommissionout() {
    return iscommissionout;
  }

  /**
   * @param value iscommissionout
   */
  @JsonProperty("iscommissionout")
  public void setIscommissionout(String value) {
    this.iscommissionout = value;
  }

  /** Wire field isdirectstore. */
  @JsonProperty("isdirectstore")
  private String isdirectstore;

  /**
   * @return isdirectstore
   */
  @JsonProperty("isdirectstore")
  public String getIsdirectstore() {
    return isdirectstore;
  }

  /**
   * @param value isdirectstore
   */
  @JsonProperty("isdirectstore")
  public void setIsdirectstore(String value) {
    this.isdirectstore = value;
  }

  /** Wire field iskptaxstore. */
  @JsonProperty("iskptaxstore")
  private String iskptaxstore;

  /**
   * @return iskptaxstore
   */
  @JsonProperty("iskptaxstore")
  public String getIskptaxstore() {
    return iskptaxstore;
  }

  /**
   * @param value iskptaxstore
   */
  @JsonProperty("iskptaxstore")
  public void setIskptaxstore(String value) {
    this.iskptaxstore = value;
  }

  /** Wire field isobligate. */
  @JsonProperty("isobligate")
  private String isobligate;

  /**
   * @return isobligate
   */
  @JsonProperty("isobligate")
  public String getIsobligate() {
    return isobligate;
  }

  /**
   * @param value isobligate
   */
  @JsonProperty("isobligate")
  public void setIsobligate(String value) {
    this.isobligate = value;
  }

  /** Wire field isretail. */
  @JsonProperty("isretail")
  private String isretail;

  /**
   * @return isretail
   */
  @JsonProperty("isretail")
  public String getIsretail() {
    return isretail;
  }

  /**
   * @param value isretail
   */
  @JsonProperty("isretail")
  public void setIsretail(String value) {
    this.isretail = value;
  }

  /** Wire field isshopstore. */
  @JsonProperty("isshopstore")
  private String isshopstore;

  /**
   * @return isshopstore
   */
  @JsonProperty("isshopstore")
  public String getIsshopstore() {
    return isshopstore;
  }

  /**
   * @param value isshopstore
   */
  @JsonProperty("isshopstore")
  public void setIsshopstore(String value) {
    this.isshopstore = value;
  }

  /** Wire field isstoreontheway. */
  @JsonProperty("isstoreontheway")
  private String isstoreontheway;

  /**
   * @return isstoreontheway
   */
  @JsonProperty("isstoreontheway")
  public String getIsstoreontheway() {
    return isstoreontheway;
  }

  /**
   * @param value isstoreontheway
   */
  @JsonProperty("isstoreontheway")
  public void setIsstoreontheway(String value) {
    this.isstoreontheway = value;
  }

  /** Wire field areaclcode. */
  @JsonProperty("areaclcode")
  private String areaclcode;

  /**
   * @return areaclcode
   */
  @JsonProperty("areaclcode")
  public String getAreaclcode() {
    return areaclcode;
  }

  /**
   * @param value areaclcode
   */
  @JsonProperty("areaclcode")
  public void setAreaclcode(String value) {
    this.areaclcode = value;
  }

  /** Wire field areaclname. */
  @JsonProperty("areaclname")
  private String areaclname;

  /**
   * @return areaclname
   */
  @JsonProperty("areaclname")
  public String getAreaclname() {
    return areaclname;
  }

  /**
   * @param value areaclname
   */
  @JsonProperty("areaclname")
  public void setAreaclname(String value) {
    this.areaclname = value;
  }

  /** Wire field memo. */
  @JsonProperty("memo")
  private String memo;

  /**
   * @return memo
   */
  @JsonProperty("memo")
  public String getMemo() {
    return memo;
  }

  /**
   * @param value memo
   */
  @JsonProperty("memo")
  public void setMemo(String value) {
    this.memo = value;
  }

  /** Wire field principalcode. */
  @JsonProperty("principalcode")
  private String principalcode;

  /**
   * @return principalcode
   */
  @JsonProperty("principalcode")
  public String getPrincipalcode() {
    return principalcode;
  }

  /**
   * @param value principalcode
   */
  @JsonProperty("principalcode")
  public void setPrincipalcode(String value) {
    this.principalcode = value;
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

  /** Wire field def1. */
  @JsonProperty("def1")
  private String def1;

  /**
   * @return def1
   */
  @JsonProperty("def1")
  public String getDef1() {
    return def1;
  }

  /**
   * @param value def1
   */
  @JsonProperty("def1")
  public void setDef1(String value) {
    this.def1 = value;
  }

  /** Wire field iswms. */
  @JsonProperty("iswms")
  private String iswms;

  /**
   * @return iswms
   */
  @JsonProperty("iswms")
  public String getIswms() {
    return iswms;
  }

  /**
   * @param value iswms
   */
  @JsonProperty("iswms")
  public void setIswms(String value) {
    this.iswms = value;
  }

  /** Wire field wsm. */
  @JsonProperty("wsm")
  private String wsm;

  /**
   * @return wsm
   */
  @JsonProperty("wsm")
  public String getWsm() {
    return wsm;
  }

  /**
   * @param value wsm
   */
  @JsonProperty("wsm")
  public void setWsm(String value) {
    this.wsm = value;
  }

  /** Wire field wmscustomer. */
  @JsonProperty("wmscustomer")
  private String wmscustomer;

  /**
   * @return wmscustomer
   */
  @JsonProperty("wmscustomer")
  public String getWmscustomer() {
    return wmscustomer;
  }

  /**
   * @param value wmscustomer
   */
  @JsonProperty("wmscustomer")
  public void setWmscustomer(String value) {
    this.wmscustomer = value;
  }

  /** Wire field stordocattribute. */
  @JsonProperty("stordocattribute")
  private String stordocattribute;

  /**
   * @return stordocattribute
   */
  @JsonProperty("stordocattribute")
  public String getStordocattribute() {
    return stordocattribute;
  }

  /**
   * @param value stordocattribute
   */
  @JsonProperty("stordocattribute")
  public void setStordocattribute(String value) {
    this.stordocattribute = value;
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
}
