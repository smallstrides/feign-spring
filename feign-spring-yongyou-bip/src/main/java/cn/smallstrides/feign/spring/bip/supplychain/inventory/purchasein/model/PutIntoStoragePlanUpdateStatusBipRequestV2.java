package cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for PutIntoStoragePlanUpdateStatusBipRequestV2.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStoragePlanUpdateStatusBipRequestV2 {
  /** Wire field ic_purchasein_h. */
  @JsonProperty("ic_purchasein_h")
  private IcPurchaseinH ic_purchasein_h;

  /**
   * @return ic_purchasein_h
   */
  @JsonProperty("ic_purchasein_h")
  public IcPurchaseinH getIc_purchasein_h() {
    return ic_purchasein_h;
  }

  /**
   * @param value ic_purchasein_h
   */
  @JsonProperty("ic_purchasein_h")
  public void setIc_purchasein_h(IcPurchaseinH value) {
    this.ic_purchasein_h = value;
  }

  /**
   * Wire model for IcPurchaseinH.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class IcPurchaseinH {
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
