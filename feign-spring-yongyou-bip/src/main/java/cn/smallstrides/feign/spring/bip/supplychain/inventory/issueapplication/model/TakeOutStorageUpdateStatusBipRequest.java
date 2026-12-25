package cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for TakeOutStorageUpdateStatusBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TakeOutStorageUpdateStatusBipRequest {
  /** Wire field ic_sapply_h. */
  @JsonProperty("ic_sapply_h")
  private IcSapplyH ic_sapply_h;

  /**
   * @return ic_sapply_h
   */
  @JsonProperty("ic_sapply_h")
  public IcSapplyH getIc_sapply_h() {
    return ic_sapply_h;
  }

  /**
   * @param value ic_sapply_h
   */
  @JsonProperty("ic_sapply_h")
  public void setIc_sapply_h(IcSapplyH value) {
    this.ic_sapply_h = value;
  }

  /**
   * Wire model for IcSapplyH.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class IcSapplyH {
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
