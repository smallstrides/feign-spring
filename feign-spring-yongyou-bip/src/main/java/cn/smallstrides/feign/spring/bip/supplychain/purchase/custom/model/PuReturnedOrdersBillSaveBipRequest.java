package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for PuReturnedOrdersBillSaveBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PuReturnedOrdersBillSaveBipRequest {
  /** Wire field ordercode. */
  @JsonProperty("ordercode")
  private String ordercode;

  /**
   * @return ordercode
   */
  @JsonProperty("ordercode")
  public String getOrdercode() {
    return ordercode;
  }

  /**
   * @param value ordercode
   */
  @JsonProperty("ordercode")
  public void setOrdercode(String value) {
    this.ordercode = value;
  }

  /** Wire field yordercode. */
  @JsonProperty("yordercode")
  private String yordercode;

  /**
   * @return yordercode
   */
  @JsonProperty("yordercode")
  public String getYordercode() {
    return yordercode;
  }

  /**
   * @param value yordercode
   */
  @JsonProperty("yordercode")
  public void setYordercode(String value) {
    this.yordercode = value;
  }

  /** Wire field returndata. */
  @JsonProperty("returndata")
  private ReturnData returndata;

  /**
   * @return returndata
   */
  @JsonProperty("returndata")
  public ReturnData getReturndata() {
    return returndata;
  }

  /**
   * @param value returndata
   */
  @JsonProperty("returndata")
  public void setReturndata(ReturnData value) {
    this.returndata = value;
  }

  /**
   * Wire model for ReturnData.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class ReturnData {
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

    /** Wire field ordertype. */
    @JsonProperty("ordertype")
    private String ordertype;

    /**
     * @return ordertype
     */
    @JsonProperty("ordertype")
    public String getOrdertype() {
      return ordertype;
    }

    /**
     * @param value ordertype
     */
    @JsonProperty("ordertype")
    public void setOrdertype(String value) {
      this.ordertype = value;
    }

    /** Wire field saletype. */
    @JsonProperty("saletype")
    private String saletype;

    /**
     * @return saletype
     */
    @JsonProperty("saletype")
    public String getSaletype() {
      return saletype;
    }

    /**
     * @param value saletype
     */
    @JsonProperty("saletype")
    public void setSaletype(String value) {
      this.saletype = value;
    }

    /** Wire field beartype. */
    @JsonProperty("beartype")
    private String beartype;

    /**
     * @return beartype
     */
    @JsonProperty("beartype")
    public String getBeartype() {
      return beartype;
    }

    /**
     * @param value beartype
     */
    @JsonProperty("beartype")
    public void setBeartype(String value) {
      this.beartype = value;
    }

    /** Wire field logisticstype. */
    @JsonProperty("logisticstype")
    private String logisticstype;

    /**
     * @return logisticstype
     */
    @JsonProperty("logisticstype")
    public String getLogisticstype() {
      return logisticstype;
    }

    /**
     * @param value logisticstype
     */
    @JsonProperty("logisticstype")
    public void setLogisticstype(String value) {
      this.logisticstype = value;
    }

    /** Wire field isinventory. */
    @JsonProperty("isinventory")
    private String isinventory;

    /**
     * @return isinventory
     */
    @JsonProperty("isinventory")
    public String getIsinventory() {
      return isinventory;
    }

    /**
     * @param value isinventory
     */
    @JsonProperty("isinventory")
    public void setIsinventory(String value) {
      this.isinventory = value;
    }

    /** Wire field customer. */
    @JsonProperty("customer")
    private String customer;

    /**
     * @return customer
     */
    @JsonProperty("customer")
    public String getCustomer() {
      return customer;
    }

    /**
     * @param value customer
     */
    @JsonProperty("customer")
    public void setCustomer(String value) {
      this.customer = value;
    }

    /** Wire field store. */
    @JsonProperty("store")
    private String store;

    /**
     * @return store
     */
    @JsonProperty("store")
    public String getStore() {
      return store;
    }

    /**
     * @param value store
     */
    @JsonProperty("store")
    public void setStore(String value) {
      this.store = value;
    }

    /** Wire field instore. */
    @JsonProperty("instore")
    private String instore;

    /**
     * @return instore
     */
    @JsonProperty("instore")
    public String getInstore() {
      return instore;
    }

    /**
     * @param value instore
     */
    @JsonProperty("instore")
    public void setInstore(String value) {
      this.instore = value;
    }

    /** Wire field suppliercode. */
    @JsonProperty("suppliercode")
    private String suppliercode;

    /**
     * @return suppliercode
     */
    @JsonProperty("suppliercode")
    public String getSuppliercode() {
      return suppliercode;
    }

    /**
     * @param value suppliercode
     */
    @JsonProperty("suppliercode")
    public void setSuppliercode(String value) {
      this.suppliercode = value;
    }

    /** Wire field currcode. */
    @JsonProperty("currcode")
    private String currcode;

    /**
     * @return currcode
     */
    @JsonProperty("currcode")
    public String getCurrcode() {
      return currcode;
    }

    /**
     * @param value currcode
     */
    @JsonProperty("currcode")
    public void setCurrcode(String value) {
      this.currcode = value;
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

    /** Wire field signdate. */
    @JsonProperty("signdate")
    private String signdate;

    /**
     * @return signdate
     */
    @JsonProperty("signdate")
    public String getSigndate() {
      return signdate;
    }

    /**
     * @param value signdate
     */
    @JsonProperty("signdate")
    public void setSigndate(String value) {
      this.signdate = value;
    }

    /** Wire field outinstorecode. */
    @JsonProperty("outinstorecode")
    private String outinstorecode;

    /**
     * @return outinstorecode
     */
    @JsonProperty("outinstorecode")
    public String getOutinstorecode() {
      return outinstorecode;
    }

    /**
     * @param value outinstorecode
     */
    @JsonProperty("outinstorecode")
    public void setOutinstorecode(String value) {
      this.outinstorecode = value;
    }

    /** Wire field body. */
    @JsonProperty("body")
    private List<Body> body;

    /**
     * @return body
     */
    @JsonProperty("body")
    public List<Body> getBody() {
      return body;
    }

    /**
     * @param value body
     */
    @JsonProperty("body")
    public void setBody(List<Body> value) {
      this.body = value;
    }
  }

  /**
   * Wire model for Body.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Body {
    /** Wire field id. */
    @JsonProperty("id")
    private String id;

    /**
     * @return id
     */
    @JsonProperty("id")
    public String getId() {
      return id;
    }

    /**
     * @param value id
     */
    @JsonProperty("id")
    public void setId(String value) {
      this.id = value;
    }

    /** Wire field yid. */
    @JsonProperty("yid")
    private String yid;

    /**
     * @return yid
     */
    @JsonProperty("yid")
    public String getYid() {
      return yid;
    }

    /**
     * @param value yid
     */
    @JsonProperty("yid")
    public void setYid(String value) {
      this.yid = value;
    }

    /** Wire field blargessflag. */
    @JsonProperty("blargessflag")
    private String blargessflag;

    /**
     * @return blargessflag
     */
    @JsonProperty("blargessflag")
    public String getBlargessflag() {
      return blargessflag;
    }

    /**
     * @param value blargessflag
     */
    @JsonProperty("blargessflag")
    public void setBlargessflag(String value) {
      this.blargessflag = value;
    }

    /** Wire field materialcode. */
    @JsonProperty("materialcode")
    private String materialcode;

    /**
     * @return materialcode
     */
    @JsonProperty("materialcode")
    public String getMaterialcode() {
      return materialcode;
    }

    /**
     * @param value materialcode
     */
    @JsonProperty("materialcode")
    public void setMaterialcode(String value) {
      this.materialcode = value;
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

    /** Wire field norigtaxprice. */
    @JsonProperty("norigtaxprice")
    private String norigtaxprice;

    /**
     * @return norigtaxprice
     */
    @JsonProperty("norigtaxprice")
    public String getNorigtaxprice() {
      return norigtaxprice;
    }

    /**
     * @param value norigtaxprice
     */
    @JsonProperty("norigtaxprice")
    public void setNorigtaxprice(String value) {
      this.norigtaxprice = value;
    }

    /** Wire field norigtaxmny. */
    @JsonProperty("norigtaxmny")
    private String norigtaxmny;

    /**
     * @return norigtaxmny
     */
    @JsonProperty("norigtaxmny")
    public String getNorigtaxmny() {
      return norigtaxmny;
    }

    /**
     * @param value norigtaxmny
     */
    @JsonProperty("norigtaxmny")
    public void setNorigtaxmny(String value) {
      this.norigtaxmny = value;
    }

    /** Wire field ntaxrate. */
    @JsonProperty("ntaxrate")
    private String ntaxrate;

    /**
     * @return ntaxrate
     */
    @JsonProperty("ntaxrate")
    public String getNtaxrate() {
      return ntaxrate;
    }

    /**
     * @param value ntaxrate
     */
    @JsonProperty("ntaxrate")
    public void setNtaxrate(String value) {
      this.ntaxrate = value;
    }

    /** Wire field cdevareaid. */
    @JsonProperty("cdevareaid")
    private String cdevareaid;

    /**
     * @return cdevareaid
     */
    @JsonProperty("cdevareaid")
    public String getCdevareaid() {
      return cdevareaid;
    }

    /**
     * @param value cdevareaid
     */
    @JsonProperty("cdevareaid")
    public void setCdevareaid(String value) {
      this.cdevareaid = value;
    }

    /** Wire field batchcode. */
    @JsonProperty("batchcode")
    private String batchcode;

    /**
     * @return batchcode
     */
    @JsonProperty("batchcode")
    public String getBatchcode() {
      return batchcode;
    }

    /**
     * @param value batchcode
     */
    @JsonProperty("batchcode")
    public void setBatchcode(String value) {
      this.batchcode = value;
    }
  }
}
