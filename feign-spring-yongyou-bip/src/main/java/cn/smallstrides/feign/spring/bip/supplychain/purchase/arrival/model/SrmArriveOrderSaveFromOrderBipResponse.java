package cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model;

import cn.smallstrides.feign.spring.bip.supplychain.model.CodeInfoResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for SrmArriveOrderSaveFromOrderBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SrmArriveOrderSaveFromOrderBipResponse {
  /** Wire field pu.po_arriveorder. */
  @JsonProperty("pu.po_arriveorder")
  private ArriveOrder poArriveorder;

  /**
   * @return pu.po_arriveorder
   */
  @JsonProperty("pu.po_arriveorder")
  public ArriveOrder getPoArriveorder() {
    return poArriveorder;
  }

  /**
   * @param value pu.po_arriveorder
   */
  @JsonProperty("pu.po_arriveorder")
  public void setPoArriveorder(ArriveOrder value) {
    this.poArriveorder = value;
  }

  /** Wire field pu.po_arriveorder_b. */
  @JsonProperty("pu.po_arriveorder_b")
  private List<ArriveOrderB> poArriveorderB;

  /**
   * @return pu.po_arriveorder_b
   */
  @JsonProperty("pu.po_arriveorder_b")
  public List<ArriveOrderB> getPoArriveorderB() {
    return poArriveorderB;
  }

  /**
   * @param value pu.po_arriveorder_b
   */
  @JsonProperty("pu.po_arriveorder_b")
  public void setPoArriveorderB(List<ArriveOrderB> value) {
    this.poArriveorderB = value;
  }

  /**
   * Wire model for ArriveOrder.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class ArriveOrder {
    /** Wire field pk_arriveorder. */
    @JsonProperty("pk_arriveorder")
    private String pk_arriveorder;

    /**
     * @return pk_arriveorder
     */
    @JsonProperty("pk_arriveorder")
    public String getPk_arriveorder() {
      return pk_arriveorder;
    }

    /**
     * @param value pk_arriveorder
     */
    @JsonProperty("pk_arriveorder")
    public void setPk_arriveorder(String value) {
      this.pk_arriveorder = value;
    }

    /** Wire field vbillcode. */
    @JsonProperty("vbillcode")
    private String vbillcode;

    /**
     * @return vbillcode
     */
    @JsonProperty("vbillcode")
    public String getVbillcode() {
      return vbillcode;
    }

    /**
     * @param value vbillcode
     */
    @JsonProperty("vbillcode")
    public void setVbillcode(String value) {
      this.vbillcode = value;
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

    /** Wire field fbillstatus. */
    @JsonProperty("fbillstatus")
    private Integer fbillstatus;

    /**
     * @return fbillstatus
     */
    @JsonProperty("fbillstatus")
    public Integer getFbillstatus() {
      return fbillstatus;
    }

    /**
     * @param value fbillstatus
     */
    @JsonProperty("fbillstatus")
    public void setFbillstatus(Integer value) {
      this.fbillstatus = value;
    }

    /** Wire field ntotalastnum. */
    @JsonProperty("ntotalastnum")
    private String ntotalastnum;

    /**
     * @return ntotalastnum
     */
    @JsonProperty("ntotalastnum")
    public String getNtotalastnum() {
      return ntotalastnum;
    }

    /**
     * @param value ntotalastnum
     */
    @JsonProperty("ntotalastnum")
    public void setNtotalastnum(String value) {
      this.ntotalastnum = value;
    }

    /** Wire field ntotaltaxmny. */
    @JsonProperty("ntotaltaxmny")
    private String ntotaltaxmny;

    /**
     * @return ntotaltaxmny
     */
    @JsonProperty("ntotaltaxmny")
    public String getNtotaltaxmny() {
      return ntotaltaxmny;
    }

    /**
     * @param value ntotaltaxmny
     */
    @JsonProperty("ntotaltaxmny")
    public void setNtotaltaxmny(String value) {
      this.ntotaltaxmny = value;
    }

    /** Wire field billmaker. */
    @JsonProperty("billmaker")
    private CodeInfoResponse billmaker;

    /**
     * @return billmaker
     */
    @JsonProperty("billmaker")
    public CodeInfoResponse getBillmaker() {
      return billmaker;
    }

    /**
     * @param value billmaker
     */
    @JsonProperty("billmaker")
    public void setBillmaker(CodeInfoResponse value) {
      this.billmaker = value;
    }

    /** Wire field creator. */
    @JsonProperty("creator")
    private CodeInfoResponse creator;

    /**
     * @return creator
     */
    @JsonProperty("creator")
    public CodeInfoResponse getCreator() {
      return creator;
    }

    /**
     * @param value creator
     */
    @JsonProperty("creator")
    public void setCreator(CodeInfoResponse value) {
      this.creator = value;
    }

    /** Wire field pk_pupsndoc. */
    @JsonProperty("pk_pupsndoc")
    private CodeInfoResponse pk_pupsndoc;

    /**
     * @return pk_pupsndoc
     */
    @JsonProperty("pk_pupsndoc")
    public CodeInfoResponse getPk_pupsndoc() {
      return pk_pupsndoc;
    }

    /**
     * @param value pk_pupsndoc
     */
    @JsonProperty("pk_pupsndoc")
    public void setPk_pupsndoc(CodeInfoResponse value) {
      this.pk_pupsndoc = value;
    }

    /** Wire field pk_supplier. */
    @JsonProperty("pk_supplier")
    private CodeInfoResponse pk_supplier;

    /**
     * @return pk_supplier
     */
    @JsonProperty("pk_supplier")
    public CodeInfoResponse getPk_supplier() {
      return pk_supplier;
    }

    /**
     * @param value pk_supplier
     */
    @JsonProperty("pk_supplier")
    public void setPk_supplier(CodeInfoResponse value) {
      this.pk_supplier = value;
    }

    /** Wire field pk_org. */
    @JsonProperty("pk_org")
    private CodeInfoResponse pk_org;

    /**
     * @return pk_org
     */
    @JsonProperty("pk_org")
    public CodeInfoResponse getPk_org() {
      return pk_org;
    }

    /**
     * @param value pk_org
     */
    @JsonProperty("pk_org")
    public void setPk_org(CodeInfoResponse value) {
      this.pk_org = value;
    }

    /** Wire field pk_purchaseorg. */
    @JsonProperty("pk_purchaseorg")
    private CodeInfoResponse pk_purchaseorg;

    /**
     * @return pk_purchaseorg
     */
    @JsonProperty("pk_purchaseorg")
    public CodeInfoResponse getPk_purchaseorg() {
      return pk_purchaseorg;
    }

    /**
     * @param value pk_purchaseorg
     */
    @JsonProperty("pk_purchaseorg")
    public void setPk_purchaseorg(CodeInfoResponse value) {
      this.pk_purchaseorg = value;
    }
  }

  /**
   * Wire model for ArriveOrderB.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class ArriveOrderB {
    /** Wire field pk_arriveorder_b. */
    @JsonProperty("pk_arriveorder_b")
    private String pk_arriveorder_b;

    /**
     * @return pk_arriveorder_b
     */
    @JsonProperty("pk_arriveorder_b")
    public String getPk_arriveorder_b() {
      return pk_arriveorder_b;
    }

    /**
     * @param value pk_arriveorder_b
     */
    @JsonProperty("pk_arriveorder_b")
    public void setPk_arriveorder_b(String value) {
      this.pk_arriveorder_b = value;
    }

    /** Wire field pk_arriveorder. */
    @JsonProperty("pk_arriveorder")
    private String pk_arriveorder;

    /**
     * @return pk_arriveorder
     */
    @JsonProperty("pk_arriveorder")
    public String getPk_arriveorder() {
      return pk_arriveorder;
    }

    /**
     * @param value pk_arriveorder
     */
    @JsonProperty("pk_arriveorder")
    public void setPk_arriveorder(String value) {
      this.pk_arriveorder = value;
    }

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

    /** Wire field nplannum. */
    @JsonProperty("nplannum")
    private String nplannum;

    /**
     * @return nplannum
     */
    @JsonProperty("nplannum")
    public String getNplannum() {
      return nplannum;
    }

    /**
     * @param value nplannum
     */
    @JsonProperty("nplannum")
    public void setNplannum(String value) {
      this.nplannum = value;
    }

    /** Wire field ncanstorenum. */
    @JsonProperty("ncanstorenum")
    private String ncanstorenum;

    /**
     * @return ncanstorenum
     */
    @JsonProperty("ncanstorenum")
    public String getNcanstorenum() {
      return ncanstorenum;
    }

    /**
     * @param value ncanstorenum
     */
    @JsonProperty("ncanstorenum")
    public void setNcanstorenum(String value) {
      this.ncanstorenum = value;
    }

    /** Wire field pk_material. */
    @JsonProperty("pk_material")
    private CodeInfoResponse pk_material;

    /**
     * @return pk_material
     */
    @JsonProperty("pk_material")
    public CodeInfoResponse getPk_material() {
      return pk_material;
    }

    /**
     * @param value pk_material
     */
    @JsonProperty("pk_material")
    public void setPk_material(CodeInfoResponse value) {
      this.pk_material = value;
    }
  }
}
