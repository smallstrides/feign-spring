package cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for TakeOutStorageOtherUpdateStatusBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TakeOutStorageOtherUpdateStatusBipRequest {
  /** Wire field ic_generalout_h. */
  @JsonProperty("ic_generalout_h")
  private GeneralOutHeadInfo icGeneraloutH;

  /**
   * @return ic_generalout_h
   */
  @JsonProperty("ic_generalout_h")
  public GeneralOutHeadInfo getIcGeneraloutH() {
    return icGeneraloutH;
  }

  /**
   * @param value ic_generalout_h
   */
  @JsonProperty("ic_generalout_h")
  public void setIcGeneraloutH(GeneralOutHeadInfo value) {
    this.icGeneraloutH = value;
  }

  /**
   * Wire model for GeneralOutHeadInfo.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class GeneralOutHeadInfo {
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
