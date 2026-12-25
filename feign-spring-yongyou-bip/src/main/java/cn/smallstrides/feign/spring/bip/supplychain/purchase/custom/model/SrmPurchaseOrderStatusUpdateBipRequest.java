package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for SrmPurchaseOrderStatusUpdateBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SrmPurchaseOrderStatusUpdateBipRequest {
  /** Wire field pk_order. */
  @JsonProperty("pk_order")
  private String pk_order;

  /**
   * @return pk_order
   */
  @JsonProperty("pk_order")
  public String getPk_order() {
    return pk_order;
  }

  /**
   * @param value pk_order
   */
  @JsonProperty("pk_order")
  public void setPk_order(String value) {
    this.pk_order = value;
  }

  /** Wire field billstatus. */
  @JsonProperty("billstatus")
  private String billstatus;

  /**
   * @return billstatus
   */
  @JsonProperty("billstatus")
  public String getBillstatus() {
    return billstatus;
  }

  /**
   * @param value billstatus
   */
  @JsonProperty("billstatus")
  public void setBillstatus(String value) {
    this.billstatus = value;
  }

  /** Wire field srmbillno. */
  @JsonProperty("srmbillno")
  private String srmbillno;

  /**
   * @return srmbillno
   */
  @JsonProperty("srmbillno")
  public String getSrmbillno() {
    return srmbillno;
  }

  /**
   * @param value srmbillno
   */
  @JsonProperty("srmbillno")
  public void setSrmbillno(String value) {
    this.srmbillno = value;
  }
}
