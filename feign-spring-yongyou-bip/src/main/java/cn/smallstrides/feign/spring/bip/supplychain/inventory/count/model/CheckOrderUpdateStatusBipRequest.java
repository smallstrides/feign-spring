package cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for CheckOrderUpdateStatusBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CheckOrderUpdateStatusBipRequest {
  /** Wire field ic_invcount_h. */
  @JsonProperty("ic_invcount_h")
  private InventoryCountHeader icInvcountH;

  /**
   * @return ic_invcount_h
   */
  @JsonProperty("ic_invcount_h")
  public InventoryCountHeader getIcInvcountH() {
    return icInvcountH;
  }

  /**
   * @param value ic_invcount_h
   */
  @JsonProperty("ic_invcount_h")
  public void setIcInvcountH(InventoryCountHeader value) {
    this.icInvcountH = value;
  }

  /**
   * Wire model for InventoryCountHeader.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class InventoryCountHeader {
    /** Wire field cspecialhid. */
    @JsonProperty("cspecialhid")
    private String cspecialhid;

    /**
     * @return cspecialhid
     */
    @JsonProperty("cspecialhid")
    public String getCspecialhid() {
      return cspecialhid;
    }

    /**
     * @param value cspecialhid
     */
    @JsonProperty("cspecialhid")
    public void setCspecialhid(String value) {
      this.cspecialhid = value;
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
