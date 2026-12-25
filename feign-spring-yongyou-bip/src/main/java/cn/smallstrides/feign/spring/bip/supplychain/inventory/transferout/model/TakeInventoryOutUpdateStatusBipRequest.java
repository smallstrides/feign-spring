package cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for TakeInventoryOutUpdateStatusBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TakeInventoryOutUpdateStatusBipRequest {
  /** Wire field ic_transout_h. */
  @JsonProperty("ic_transout_h")
  private TransOutHeader icTransOutH;

  /**
   * @return ic_transout_h
   */
  @JsonProperty("ic_transout_h")
  public TransOutHeader getIcTransOutH() {
    return icTransOutH;
  }

  /**
   * @param value ic_transout_h
   */
  @JsonProperty("ic_transout_h")
  public void setIcTransOutH(TransOutHeader value) {
    this.icTransOutH = value;
  }

  /**
   * Wire model for TransOutHeader.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class TransOutHeader {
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
