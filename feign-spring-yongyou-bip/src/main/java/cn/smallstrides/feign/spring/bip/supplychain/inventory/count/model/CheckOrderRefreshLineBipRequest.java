package cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for CheckOrderRefreshLineBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CheckOrderRefreshLineBipRequest {
  /** Wire field ic_invcount_h. */
  @JsonProperty("ic_invcount_h")
  private InventoryCountHeader header;

  /**
   * @return ic_invcount_h
   */
  @JsonProperty("ic_invcount_h")
  public InventoryCountHeader getHeader() {
    return header;
  }

  /**
   * @param value ic_invcount_h
   */
  @JsonProperty("ic_invcount_h")
  public void setHeader(InventoryCountHeader value) {
    this.header = value;
  }

  /** Wire field ic_invcount_b. */
  @JsonProperty("ic_invcount_b")
  private List<InventoryCountBody> bodyList;

  /**
   * @return ic_invcount_b
   */
  @JsonProperty("ic_invcount_b")
  public List<InventoryCountBody> getBodyList() {
    return bodyList;
  }

  /**
   * @param value ic_invcount_b
   */
  @JsonProperty("ic_invcount_b")
  public void setBodyList(List<InventoryCountBody> value) {
    this.bodyList = value;
  }

  /**
   * Wire model for InventoryCountHeader.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class InventoryCountHeader {
    /** Wire field cspecialhid. */
    @JsonProperty("cspecialhid")
    private String cspecialhid;

    /**
     * @return cspecialhid
     */
    @JsonProperty("cspecialhid")
    public String getCspecialhid() {
      return cspecialhid;
    }

    /**
     * @param value cspecialhid
     */
    @JsonProperty("cspecialhid")
    public void setCspecialhid(String value) {
      this.cspecialhid = value;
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

    /** Wire field type. */
    @JsonProperty("type")
    private String type;

    /**
     * @return type
     */
    @JsonProperty("type")
    public String getType() {
      return type;
    }

    /**
     * @param value type
     */
    @JsonProperty("type")
    public void setType(String value) {
      this.type = value;
    }
  }

  /**
   * Wire model for InventoryCountBody.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class InventoryCountBody {
    /** Wire field cspecialbid. */
    @JsonProperty("cspecialbid")
    private String cspecialbid;

    /**
     * @return cspecialbid
     */
    @JsonProperty("cspecialbid")
    public String getCspecialbid() {
      return cspecialbid;
    }

    /**
     * @param value cspecialbid
     */
    @JsonProperty("cspecialbid")
    public void setCspecialbid(String value) {
      this.cspecialbid = value;
    }

    /** Wire field nonhandastnum. */
    @JsonProperty("nonhandastnum")
    private String nonhandastnum;

    /**
     * @return nonhandastnum
     */
    @JsonProperty("nonhandastnum")
    public String getNonhandastnum() {
      return nonhandastnum;
    }

    /**
     * @param value nonhandastnum
     */
    @JsonProperty("nonhandastnum")
    public void setNonhandastnum(String value) {
      this.nonhandastnum = value;
    }

    /** Wire field realitynum. */
    @JsonProperty("realitynum")
    private String realitynum;

    /**
     * @return realitynum
     */
    @JsonProperty("realitynum")
    public String getRealitynum() {
      return realitynum;
    }

    /**
     * @param value realitynum
     */
    @JsonProperty("realitynum")
    public void setRealitynum(String value) {
      this.realitynum = value;
    }

    /** Wire field vbatchcode. */
    @JsonProperty("vbatchcode")
    private List<Batch> vbatchcode;

    /**
     * @return vbatchcode
     */
    @JsonProperty("vbatchcode")
    public List<Batch> getVbatchcode() {
      return vbatchcode;
    }

    /**
     * @param value vbatchcode
     */
    @JsonProperty("vbatchcode")
    public void setVbatchcode(List<Batch> value) {
      this.vbatchcode = value;
    }
  }

  /**
   * Wire model for Batch.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Batch {
    /** Wire field code. */
    @JsonProperty("code")
    private String code;

    /**
     * @return code
     */
    @JsonProperty("code")
    public String getCode() {
      return code;
    }

    /**
     * @param value code
     */
    @JsonProperty("code")
    public void setCode(String value) {
      this.code = value;
    }

    /** Wire field num. */
    @JsonProperty("num")
    private String num;

    /**
     * @return num
     */
    @JsonProperty("num")
    public String getNum() {
      return num;
    }

    /**
     * @param value num
     */
    @JsonProperty("num")
    public void setNum(String value) {
      this.num = value;
    }

    /** Wire field date. */
    @JsonProperty("date")
    private String date;

    /**
     * @return date
     */
    @JsonProperty("date")
    public String getDate() {
      return date;
    }

    /**
     * @param value date
     */
    @JsonProperty("date")
    public void setDate(String value) {
      this.date = value;
    }
  }
}
