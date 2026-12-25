package cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for TakeInventoryOutRefreshLineBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TakeInventoryOutRefreshLineBipRequest {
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

  /** Wire field ic_transout_b. */
  @JsonProperty("ic_transout_b")
  private List<TransOutBody> icTransOutB;

  /**
   * @return ic_transout_b
   */
  @JsonProperty("ic_transout_b")
  public List<TransOutBody> getIcTransOutB() {
    return icTransOutB;
  }

  /**
   * @param value ic_transout_b
   */
  @JsonProperty("ic_transout_b")
  public void setIcTransOutB(List<TransOutBody> value) {
    this.icTransOutB = value;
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
   * Wire model for TransOutBody.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class TransOutBody {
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

    /** Wire field vbdef3. */
    @JsonProperty("vbdef3")
    private String vbdef3;

    /**
     * @return vbdef3
     */
    @JsonProperty("vbdef3")
    public String getVbdef3() {
      return vbdef3;
    }

    /**
     * @param value vbdef3
     */
    @JsonProperty("vbdef3")
    public void setVbdef3(String value) {
      this.vbdef3 = value;
    }
  }
}
