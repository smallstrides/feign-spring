package cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for PutIntoStoragePlanRefreshLineBipRequestV2.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStoragePlanRefreshLineBipRequestV2 {
  /** Wire field ic_purchasein_h. */
  @JsonProperty("ic_purchasein_h")
  private PurchaseInHeader icPurchaseInH;

  /**
   * @return ic_purchasein_h
   */
  @JsonProperty("ic_purchasein_h")
  public PurchaseInHeader getIcPurchaseInH() {
    return icPurchaseInH;
  }

  /**
   * @param value ic_purchasein_h
   */
  @JsonProperty("ic_purchasein_h")
  public void setIcPurchaseInH(PurchaseInHeader value) {
    this.icPurchaseInH = value;
  }

  /** Wire field ic_purchasein_b. */
  @JsonProperty("ic_purchasein_b")
  private List<PurchaseInBody> icPurchaseInB;

  /**
   * @return ic_purchasein_b
   */
  @JsonProperty("ic_purchasein_b")
  public List<PurchaseInBody> getIcPurchaseInB() {
    return icPurchaseInB;
  }

  /**
   * @param value ic_purchasein_b
   */
  @JsonProperty("ic_purchasein_b")
  public void setIcPurchaseInB(List<PurchaseInBody> value) {
    this.icPurchaseInB = value;
  }

  /**
   * Wire model for PurchaseInHeader.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PurchaseInHeader {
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
   * Wire model for PurchaseInBody.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PurchaseInBody {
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
