package cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for PutIntoStoragePlanRefreshLineBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStoragePlanRefreshLineBipResponse {
  /** Wire field csourceid. */
  @JsonProperty("csourceid")
  private String csourceid;

  /**
   * @return csourceid
   */
  @JsonProperty("csourceid")
  public String getCsourceid() {
    return csourceid;
  }

  /**
   * @param value csourceid
   */
  @JsonProperty("csourceid")
  public void setCsourceid(String value) {
    this.csourceid = value;
  }

  /** Wire field cgeneralhid. */
  @JsonProperty("cgeneralhid")
  private String cgeneralhid;

  /**
   * @return cgeneralhid
   */
  @JsonProperty("cgeneralhid")
  public String getCgeneralhid() {
    return cgeneralhid;
  }

  /**
   * @param value cgeneralhid
   */
  @JsonProperty("cgeneralhid")
  public void setCgeneralhid(String value) {
    this.cgeneralhid = value;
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

  /** Wire field status. */
  @JsonProperty("status")
  private String status;

  /**
   * @return status
   */
  @JsonProperty("status")
  public String getStatus() {
    return status;
  }

  /**
   * @param value status
   */
  @JsonProperty("status")
  public void setStatus(String value) {
    this.status = value;
  }

  /** Wire field message. */
  @JsonProperty("message")
  private String message;

  /**
   * @return message
   */
  @JsonProperty("message")
  public String getMessage() {
    return message;
  }

  /**
   * @param value message
   */
  @JsonProperty("message")
  public void setMessage(String value) {
    this.message = value;
  }
}
