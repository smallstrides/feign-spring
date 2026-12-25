package cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for PutIntoStoragePlanQueryBipRequestV2.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStoragePlanQueryBipRequestV2 {
  /** Wire field vbillcode. */
  @JsonProperty("vbillcode")
  private String vbillcode;

  /**
   * @return vbillcode
   */
  @JsonProperty("vbillcode")
  public String getVbillcode() {
    return vbillcode;
  }

  /**
   * @param value vbillcode
   */
  @JsonProperty("vbillcode")
  public void setVbillcode(String value) {
    this.vbillcode = value;
  }

  /** Wire field pk_org. */
  @JsonProperty("pk_org")
  private String pk_org;

  /**
   * @return pk_org
   */
  @JsonProperty("pk_org")
  public String getPk_org() {
    return pk_org;
  }

  /**
   * @param value pk_org
   */
  @JsonProperty("pk_org")
  public void setPk_org(String value) {
    this.pk_org = value;
  }

  /** Wire field freplenishflag. */
  @JsonProperty("freplenishflag")
  private String freplenishflag;

  /**
   * @return freplenishflag
   */
  @JsonProperty("freplenishflag")
  public String getFreplenishflag() {
    return freplenishflag;
  }

  /**
   * @param value freplenishflag
   */
  @JsonProperty("freplenishflag")
  public void setFreplenishflag(String value) {
    this.freplenishflag = value;
  }

  /** Wire field cwarehouseid. */
  @JsonProperty("cwarehouseid")
  private String cwarehouseid;

  /**
   * @return cwarehouseid
   */
  @JsonProperty("cwarehouseid")
  public String getCwarehouseid() {
    return cwarehouseid;
  }

  /**
   * @param value cwarehouseid
   */
  @JsonProperty("cwarehouseid")
  public void setCwarehouseid(String value) {
    this.cwarehouseid = value;
  }

  /** Wire field vdef10. */
  @JsonProperty("vdef10")
  private String vdef10;

  /**
   * @return vdef10
   */
  @JsonProperty("vdef10")
  public String getVdef10() {
    return vdef10;
  }

  /**
   * @param value vdef10
   */
  @JsonProperty("vdef10")
  public void setVdef10(String value) {
    this.vdef10 = value;
  }

  /** Wire field dbilldate. */
  @JsonProperty("dbilldate")
  private String dbilldate;

  /**
   * @return dbilldate
   */
  @JsonProperty("dbilldate")
  public String getDbilldate() {
    return dbilldate;
  }

  /**
   * @param value dbilldate
   */
  @JsonProperty("dbilldate")
  public void setDbilldate(String value) {
    this.dbilldate = value;
  }
}
