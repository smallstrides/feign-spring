package cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for PutIntoStorageOtherUpdateStatusBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStorageOtherUpdateStatusBipRequest {
  /** Wire field ic_generalin_h. */
  @JsonProperty("ic_generalin_h")
  private GeneralInHeadVO icGeneralInHeadVO;

  /**
   * @return ic_generalin_h
   */
  @JsonProperty("ic_generalin_h")
  public GeneralInHeadVO getIcGeneralInHeadVO() {
    return icGeneralInHeadVO;
  }

  /**
   * @param value ic_generalin_h
   */
  @JsonProperty("ic_generalin_h")
  public void setIcGeneralInHeadVO(GeneralInHeadVO value) {
    this.icGeneralInHeadVO = value;
  }

  /**
   * Wire model for GeneralInHeadVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class GeneralInHeadVO {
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
