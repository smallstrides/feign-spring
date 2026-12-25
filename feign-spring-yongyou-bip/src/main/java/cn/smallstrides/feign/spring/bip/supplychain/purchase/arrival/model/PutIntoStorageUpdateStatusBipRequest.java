package cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for PutIntoStorageUpdateStatusBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStorageUpdateStatusBipRequest {
  /** Wire field po_arriveorder. */
  @JsonProperty("po_arriveorder")
  private po_arriveorder po_arriveorder;

  /**
   * @return po_arriveorder
   */
  @JsonProperty("po_arriveorder")
  public po_arriveorder getPo_arriveorder() {
    return po_arriveorder;
  }

  /**
   * @param value po_arriveorder
   */
  @JsonProperty("po_arriveorder")
  public void setPo_arriveorder(po_arriveorder value) {
    this.po_arriveorder = value;
  }

  /**
   * Wire model for po_arriveorder.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class po_arriveorder {
    /** Wire field pk_arriveorder. */
    @JsonProperty("pk_arriveorder")
    private String pk_arriveorder;

    /**
     * @return pk_arriveorder
     */
    @JsonProperty("pk_arriveorder")
    public String getPk_arriveorder() {
      return pk_arriveorder;
    }

    /**
     * @param value pk_arriveorder
     */
    @JsonProperty("pk_arriveorder")
    public void setPk_arriveorder(String value) {
      this.pk_arriveorder = value;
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
