package cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for TakeOutStorageRefreshLineBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TakeOutStorageRefreshLineBipRequest {
  /** Wire field ic_generalout_h. */
  @JsonProperty("ic_generalout_h")
  private GeneralOutHeader icGeneralOutH;

  /**
   * @return ic_generalout_h
   */
  @JsonProperty("ic_generalout_h")
  public GeneralOutHeader getIcGeneralOutH() {
    return icGeneralOutH;
  }

  /**
   * @param value ic_generalout_h
   */
  @JsonProperty("ic_generalout_h")
  public void setIcGeneralOutH(GeneralOutHeader value) {
    this.icGeneralOutH = value;
  }

  /** Wire field ic_generalout_b. */
  @JsonProperty("ic_generalout_b")
  private List<GeneralOutBody> icGeneralOutB;

  /**
   * @return ic_generalout_b
   */
  @JsonProperty("ic_generalout_b")
  public List<GeneralOutBody> getIcGeneralOutB() {
    return icGeneralOutB;
  }

  /**
   * @param value ic_generalout_b
   */
  @JsonProperty("ic_generalout_b")
  public void setIcGeneralOutB(List<GeneralOutBody> value) {
    this.icGeneralOutB = value;
  }

  /**
   * Wire model for GeneralOutHeader.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class GeneralOutHeader {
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
   * Wire model for GeneralOutBody.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class GeneralOutBody {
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
