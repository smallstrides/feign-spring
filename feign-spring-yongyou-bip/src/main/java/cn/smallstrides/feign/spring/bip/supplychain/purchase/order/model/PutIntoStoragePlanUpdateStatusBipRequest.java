package cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for PutIntoStoragePlanUpdateStatusBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStoragePlanUpdateStatusBipRequest {
  /** Wire field po_order. */
  @JsonProperty("po_order")
  private PoOrder po_order;

  /**
   * @return po_order
   */
  @JsonProperty("po_order")
  public PoOrder getPo_order() {
    return po_order;
  }

  /**
   * @param value po_order
   */
  @JsonProperty("po_order")
  public void setPo_order(PoOrder value) {
    this.po_order = value;
  }

  /**
   * Wire model for PoOrder.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PoOrder {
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
  }
}
