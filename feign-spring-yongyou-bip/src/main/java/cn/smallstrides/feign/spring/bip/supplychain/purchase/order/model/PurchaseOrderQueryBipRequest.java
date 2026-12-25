package cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for PurchaseOrderQueryBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderQueryBipRequest {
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

  /** Wire field taudittime. */
  @JsonProperty("taudittime")
  private String taudittime;

  /**
   * @return taudittime
   */
  @JsonProperty("taudittime")
  public String getTaudittime() {
    return taudittime;
  }

  /**
   * @param value taudittime
   */
  @JsonProperty("taudittime")
  public void setTaudittime(String value) {
    this.taudittime = value;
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

  /** Wire field fbillstatus. */
  @JsonProperty("fbillstatus")
  private String fbillstatus;

  /**
   * @return fbillstatus
   */
  @JsonProperty("fbillstatus")
  public String getFbillstatus() {
    return fbillstatus;
  }

  /**
   * @param value fbillstatus
   */
  @JsonProperty("fbillstatus")
  public void setFbillstatus(String value) {
    this.fbillstatus = value;
  }
}
