package cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for PutIntoStorageRefreshLineBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStorageRefreshLineBipRequest {
  /** Wire field ic_purchasein_h. */
  @JsonProperty("ic_purchasein_h")
  private PurchaseInHeader ic_purchasein_h;

  /**
   * @return ic_purchasein_h
   */
  @JsonProperty("ic_purchasein_h")
  public PurchaseInHeader getIc_purchasein_h() {
    return ic_purchasein_h;
  }

  /**
   * @param value ic_purchasein_h
   */
  @JsonProperty("ic_purchasein_h")
  public void setIc_purchasein_h(PurchaseInHeader value) {
    this.ic_purchasein_h = value;
  }

  /** Wire field ic_purchasein_b. */
  @JsonProperty("ic_purchasein_b")
  private List<PurchaseInBody> ic_purchasein_b;

  /**
   * @return ic_purchasein_b
   */
  @JsonProperty("ic_purchasein_b")
  public List<PurchaseInBody> getIc_purchasein_b() {
    return ic_purchasein_b;
  }

  /**
   * @param value ic_purchasein_b
   */
  @JsonProperty("ic_purchasein_b")
  public void setIc_purchasein_b(List<PurchaseInBody> value) {
    this.ic_purchasein_b = value;
  }

  /**
   * Wire model for PurchaseInHeader.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PurchaseInHeader {
    /** Wire field vtrantypecode. */
    @JsonProperty("vtrantypecode")
    private String vtrantypecode;

    /**
     * @return vtrantypecode
     */
    @JsonProperty("vtrantypecode")
    public String getVtrantypecode() {
      return vtrantypecode;
    }

    /**
     * @param value vtrantypecode
     */
    @JsonProperty("vtrantypecode")
    public void setVtrantypecode(String value) {
      this.vtrantypecode = value;
    }

    /** Wire field cwarehouseid. */
    @JsonProperty("cwarehouseid")
    private String cwarehouseid;

    /**
     * @return cwarehouseid
     */
    @JsonProperty("cwarehouseid")
    public String getCwarehouseid() {
      return cwarehouseid;
    }

    /**
     * @param value cwarehouseid
     */
    @JsonProperty("cwarehouseid")
    public void setCwarehouseid(String value) {
      this.cwarehouseid = value;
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
   * Wire model for PurchaseInBody.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PurchaseInBody {
    /** Wire field csourceid. */
    @JsonProperty("csourceid")
    private String csourceid;

    /**
     * @return csourceid
     */
    @JsonProperty("csourceid")
    public String getCsourceid() {
      return csourceid;
    }

    /**
     * @param value csourceid
     */
    @JsonProperty("csourceid")
    public void setCsourceid(String value) {
      this.csourceid = value;
    }

    /** Wire field csourcebid. */
    @JsonProperty("csourcebid")
    private String csourcebid;

    /**
     * @return csourcebid
     */
    @JsonProperty("csourcebid")
    public String getCsourcebid() {
      return csourcebid;
    }

    /**
     * @param value csourcebid
     */
    @JsonProperty("csourcebid")
    public void setCsourcebid(String value) {
      this.csourcebid = value;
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
