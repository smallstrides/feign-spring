package cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication.model;

import cn.smallstrides.feign.spring.bip.BipBillQuery;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for TakeOutStorageQueryBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TakeOutStorageQueryBipRequest extends BipBillQuery {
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

  /** Wire field cbizid. */
  @JsonProperty("cbizid")
  private String cbizid;

  /**
   * @return cbizid
   */
  @JsonProperty("cbizid")
  public String getCbizid() {
    return cbizid;
  }

  /**
   * @param value cbizid
   */
  @JsonProperty("cbizid")
  public void setCbizid(String value) {
    this.cbizid = value;
  }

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

  /** Wire field cgeneralbid.cwarehouseid. */
  @JsonProperty("cgeneralbid.cwarehouseid")
  private String cgeneralbidCwarehouseid;

  /**
   * @return cgeneralbid.cwarehouseid
   */
  @JsonProperty("cgeneralbid.cwarehouseid")
  public String getCgeneralbidCwarehouseid() {
    return cgeneralbidCwarehouseid;
  }

  /**
   * @param value cgeneralbid.cwarehouseid
   */
  @JsonProperty("cgeneralbid.cwarehouseid")
  public void setCgeneralbidCwarehouseid(String value) {
    this.cgeneralbidCwarehouseid = value;
  }
}
