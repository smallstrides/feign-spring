package cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for TakeInventoryIntoUpdateStatusBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TakeInventoryIntoUpdateStatusBipRequest {
  /** Wire field ic_transin_h. */
  @JsonProperty("ic_transin_h")
  private TransInHeader icTransInH;

  /**
   * @return ic_transin_h
   */
  @JsonProperty("ic_transin_h")
  public TransInHeader getIcTransInH() {
    return icTransInH;
  }

  /**
   * @param value ic_transin_h
   */
  @JsonProperty("ic_transin_h")
  public void setIcTransInH(TransInHeader value) {
    this.icTransInH = value;
  }

  /**
   * Wire model for TransInHeader.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class TransInHeader {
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
