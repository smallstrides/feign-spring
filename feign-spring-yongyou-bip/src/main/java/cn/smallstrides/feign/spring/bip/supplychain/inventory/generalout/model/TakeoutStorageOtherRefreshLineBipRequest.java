package cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for TakeoutStorageOtherRefreshLineBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TakeoutStorageOtherRefreshLineBipRequest {
  /** Wire field ic_generalout_h. */
  @JsonProperty("ic_generalout_h")
  private GeneralOutHeadVO icGeneralOutHeadVO;

  /**
   * @return ic_generalout_h
   */
  @JsonProperty("ic_generalout_h")
  public GeneralOutHeadVO getIcGeneralOutHeadVO() {
    return icGeneralOutHeadVO;
  }

  /**
   * @param value ic_generalout_h
   */
  @JsonProperty("ic_generalout_h")
  public void setIcGeneralOutHeadVO(GeneralOutHeadVO value) {
    this.icGeneralOutHeadVO = value;
  }

  /** Wire field ic_generalout_b. */
  @JsonProperty("ic_generalout_b")
  private List<GeneralOutBodyVO> icGeneralOutBodyVO;

  /**
   * @return ic_generalout_b
   */
  @JsonProperty("ic_generalout_b")
  public List<GeneralOutBodyVO> getIcGeneralOutBodyVO() {
    return icGeneralOutBodyVO;
  }

  /**
   * @param value ic_generalout_b
   */
  @JsonProperty("ic_generalout_b")
  public void setIcGeneralOutBodyVO(List<GeneralOutBodyVO> value) {
    this.icGeneralOutBodyVO = value;
  }

  /**
   * Wire model for GeneralOutHeadVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class GeneralOutHeadVO {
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

    /** Wire field dbilldate. */
    @JsonProperty("dbilldate")
    private String dbilldate;

    /**
     * @return dbilldate
     */
    @JsonProperty("dbilldate")
    public String getDbilldate() {
      return dbilldate;
    }

    /**
     * @param value dbilldate
     */
    @JsonProperty("dbilldate")
    public void setDbilldate(String value) {
      this.dbilldate = value;
    }
  }

  /**
   * Wire model for GeneralOutBodyVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class GeneralOutBodyVO {
    /** Wire field cgeneralbid. */
    @JsonProperty("cgeneralbid")
    private String cgeneralbid;

    /**
     * @return cgeneralbid
     */
    @JsonProperty("cgeneralbid")
    public String getCgeneralbid() {
      return cgeneralbid;
    }

    /**
     * @param value cgeneralbid
     */
    @JsonProperty("cgeneralbid")
    public void setCgeneralbid(String value) {
      this.cgeneralbid = value;
    }

    /** Wire field nnum. */
    @JsonProperty("nnum")
    private String nnum;

    /**
     * @return nnum
     */
    @JsonProperty("nnum")
    public String getNnum() {
      return nnum;
    }

    /**
     * @param value nnum
     */
    @JsonProperty("nnum")
    public void setNnum(String value) {
      this.nnum = value;
    }

    /** Wire field vnote. */
    @JsonProperty("vnote")
    private String vnote;

    /**
     * @return vnote
     */
    @JsonProperty("vnote")
    public String getVnote() {
      return vnote;
    }

    /**
     * @param value vnote
     */
    @JsonProperty("vnote")
    public void setVnote(String value) {
      this.vnote = value;
    }
  }
}
