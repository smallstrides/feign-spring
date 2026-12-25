package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for SrmPurchaseOrderQueryBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SrmPurchaseOrderQueryBipRequest {
  /** Wire field starttime. */
  @JsonProperty("starttime")
  private String starttime;

  /**
   * @return starttime
   */
  @JsonProperty("starttime")
  public String getStarttime() {
    return starttime;
  }

  /**
   * @param value starttime
   */
  @JsonProperty("starttime")
  public void setStarttime(String value) {
    this.starttime = value;
  }

  /** Wire field endtime. */
  @JsonProperty("endtime")
  private String endtime;

  /**
   * @return endtime
   */
  @JsonProperty("endtime")
  public String getEndtime() {
    return endtime;
  }

  /**
   * @param value endtime
   */
  @JsonProperty("endtime")
  public void setEndtime(String value) {
    this.endtime = value;
  }

  /** Wire field srmstatus. */
  @JsonProperty("srmstatus")
  private String srmstatus;

  /**
   * @return srmstatus
   */
  @JsonProperty("srmstatus")
  public String getSrmstatus() {
    return srmstatus;
  }

  /**
   * @param value srmstatus
   */
  @JsonProperty("srmstatus")
  public void setSrmstatus(String value) {
    this.srmstatus = value;
  }

  /** Wire field pageIndex. */
  @JsonProperty("pageIndex")
  private String pageIndex;

  /**
   * @return pageIndex
   */
  @JsonProperty("pageIndex")
  public String getPageIndex() {
    return pageIndex;
  }

  /**
   * @param value pageIndex
   */
  @JsonProperty("pageIndex")
  public void setPageIndex(String value) {
    this.pageIndex = value;
  }

  /** Wire field pageSize. */
  @JsonProperty("pageSize")
  private String pageSize;

  /**
   * @return pageSize
   */
  @JsonProperty("pageSize")
  public String getPageSize() {
    return pageSize;
  }

  /**
   * @param value pageSize
   */
  @JsonProperty("pageSize")
  public void setPageSize(String value) {
    this.pageSize = value;
  }
}
