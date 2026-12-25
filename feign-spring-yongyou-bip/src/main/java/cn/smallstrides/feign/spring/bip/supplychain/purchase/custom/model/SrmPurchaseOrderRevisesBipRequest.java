package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for SrmPurchaseOrderRevisesBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SrmPurchaseOrderRevisesBipRequest {
  /** Wire field po_order. */
  @JsonProperty("po_order")
  private PoOrder po_order;

  /**
   * @return po_order
   */
  @JsonProperty("po_order")
  public PoOrder getPo_order() {
    return po_order;
  }

  /**
   * @param value po_order
   */
  @JsonProperty("po_order")
  public void setPo_order(PoOrder value) {
    this.po_order = value;
  }

  /** Wire field po_order_b. */
  @JsonProperty("po_order_b")
  private List<PoOrderB> po_order_b;

  /**
   * @return po_order_b
   */
  @JsonProperty("po_order_b")
  public List<PoOrderB> getPo_order_b() {
    return po_order_b;
  }

  /**
   * @param value po_order_b
   */
  @JsonProperty("po_order_b")
  public void setPo_order_b(List<PoOrderB> value) {
    this.po_order_b = value;
  }

  /**
   * Wire model for PoOrder.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PoOrder {
    /** Wire field pk_order. */
    @JsonProperty("pk_order")
    private String pk_order;

    /**
     * @return pk_order
     */
    @JsonProperty("pk_order")
    public String getPk_order() {
      return pk_order;
    }

    /**
     * @param value pk_order
     */
    @JsonProperty("pk_order")
    public void setPk_order(String value) {
      this.pk_order = value;
    }

    /** Wire field pk_dept. */
    @JsonProperty("pk_dept")
    private String pk_dept;

    /**
     * @return pk_dept
     */
    @JsonProperty("pk_dept")
    public String getPk_dept() {
      return pk_dept;
    }

    /**
     * @param value pk_dept
     */
    @JsonProperty("pk_dept")
    public void setPk_dept(String value) {
      this.pk_dept = value;
    }

    /** Wire field cemployeeid. */
    @JsonProperty("cemployeeid")
    private String cemployeeid;

    /**
     * @return cemployeeid
     */
    @JsonProperty("cemployeeid")
    public String getCemployeeid() {
      return cemployeeid;
    }

    /**
     * @param value cemployeeid
     */
    @JsonProperty("cemployeeid")
    public void setCemployeeid(String value) {
      this.cemployeeid = value;
    }
  }

  /**
   * Wire model for PoOrderB.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PoOrderB {
    /** Wire field pk_order_b. */
    @JsonProperty("pk_order_b")
    private String pk_order_b;

    /**
     * @return pk_order_b
     */
    @JsonProperty("pk_order_b")
    public String getPk_order_b() {
      return pk_order_b;
    }

    /**
     * @param value pk_order_b
     */
    @JsonProperty("pk_order_b")
    public void setPk_order_b(String value) {
      this.pk_order_b = value;
    }

    /** Wire field pk_material. */
    @JsonProperty("pk_material")
    private String pk_material;

    /**
     * @return pk_material
     */
    @JsonProperty("pk_material")
    public String getPk_material() {
      return pk_material;
    }

    /**
     * @param value pk_material
     */
    @JsonProperty("pk_material")
    public void setPk_material(String value) {
      this.pk_material = value;
    }

    /** Wire field blargess. */
    @JsonProperty("blargess")
    private String blargess;

    /**
     * @return blargess
     */
    @JsonProperty("blargess")
    public String getBlargess() {
      return blargess;
    }

    /**
     * @param value blargess
     */
    @JsonProperty("blargess")
    public void setBlargess(String value) {
      this.blargess = value;
    }

    /** Wire field pk_arrvstoorg_v. */
    @JsonProperty("pk_arrvstoorg_v")
    private String pk_arrvstoorg_v;

    /**
     * @return pk_arrvstoorg_v
     */
    @JsonProperty("pk_arrvstoorg_v")
    public String getPk_arrvstoorg_v() {
      return pk_arrvstoorg_v;
    }

    /**
     * @param value pk_arrvstoorg_v
     */
    @JsonProperty("pk_arrvstoorg_v")
    public void setPk_arrvstoorg_v(String value) {
      this.pk_arrvstoorg_v = value;
    }

    /** Wire field pk_recvstordoc. */
    @JsonProperty("pk_recvstordoc")
    private String pk_recvstordoc;

    /**
     * @return pk_recvstordoc
     */
    @JsonProperty("pk_recvstordoc")
    public String getPk_recvstordoc() {
      return pk_recvstordoc;
    }

    /**
     * @param value pk_recvstordoc
     */
    @JsonProperty("pk_recvstordoc")
    public void setPk_recvstordoc(String value) {
      this.pk_recvstordoc = value;
    }

    /** Wire field dplanarrvdate. */
    @JsonProperty("dplanarrvdate")
    private String dplanarrvdate;

    /**
     * @return dplanarrvdate
     */
    @JsonProperty("dplanarrvdate")
    public String getDplanarrvdate() {
      return dplanarrvdate;
    }

    /**
     * @param value dplanarrvdate
     */
    @JsonProperty("dplanarrvdate")
    public void setDplanarrvdate(String value) {
      this.dplanarrvdate = value;
    }

    /** Wire field nastnum. */
    @JsonProperty("nastnum")
    private String nastnum;

    /**
     * @return nastnum
     */
    @JsonProperty("nastnum")
    public String getNastnum() {
      return nastnum;
    }

    /**
     * @param value nastnum
     */
    @JsonProperty("nastnum")
    public void setNastnum(String value) {
      this.nastnum = value;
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

    /** Wire field vbdef8. */
    @JsonProperty("vbdef8")
    private String vbdef8;

    /**
     * @return vbdef8
     */
    @JsonProperty("vbdef8")
    public String getVbdef8() {
      return vbdef8;
    }

    /**
     * @param value vbdef8
     */
    @JsonProperty("vbdef8")
    public void setVbdef8(String value) {
      this.vbdef8 = value;
    }
  }
}
