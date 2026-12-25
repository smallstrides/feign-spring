package cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for PutIntoStorageOtherRefreshLineBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStorageOtherRefreshLineBipRequest {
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

  /** Wire field ic_generalin_b. */
  @JsonProperty("ic_generalin_b")
  private List<GeneralInBodyVO> icGeneralInBodyVO;

  /**
   * @return ic_generalin_b
   */
  @JsonProperty("ic_generalin_b")
  public List<GeneralInBodyVO> getIcGeneralInBodyVO() {
    return icGeneralInBodyVO;
  }

  /**
   * @param value ic_generalin_b
   */
  @JsonProperty("ic_generalin_b")
  public void setIcGeneralInBodyVO(List<GeneralInBodyVO> value) {
    this.icGeneralInBodyVO = value;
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
   * Wire model for GeneralInBodyVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class GeneralInBodyVO {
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
