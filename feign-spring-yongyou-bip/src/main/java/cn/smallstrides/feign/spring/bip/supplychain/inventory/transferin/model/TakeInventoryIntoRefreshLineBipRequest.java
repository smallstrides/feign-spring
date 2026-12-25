package cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for TakeInventoryIntoRefreshLineBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TakeInventoryIntoRefreshLineBipRequest {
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

  /** Wire field ic_transin_b. */
  @JsonProperty("ic_transin_b")
  private List<TransInBody> icTransInB;

  /**
   * @return ic_transin_b
   */
  @JsonProperty("ic_transin_b")
  public List<TransInBody> getIcTransInB() {
    return icTransInB;
  }

  /**
   * @param value ic_transin_b
   */
  @JsonProperty("ic_transin_b")
  public void setIcTransInB(List<TransInBody> value) {
    this.icTransInB = value;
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
   * Wire model for TransInBody.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class TransInBody {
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
