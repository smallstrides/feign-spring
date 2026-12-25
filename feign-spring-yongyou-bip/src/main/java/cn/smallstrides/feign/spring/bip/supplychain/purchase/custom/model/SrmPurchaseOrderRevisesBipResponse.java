package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import cn.smallstrides.feign.spring.bip.supplychain.model.CodeInfoResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for SrmPurchaseOrderRevisesBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SrmPurchaseOrderRevisesBipResponse {
  /** Wire field pu.po_order. */
  @JsonProperty("pu.po_order")
  private PoOrder poOrder;

  /**
   * @return pu.po_order
   */
  @JsonProperty("pu.po_order")
  public PoOrder getPoOrder() {
    return poOrder;
  }

  /**
   * @param value pu.po_order
   */
  @JsonProperty("pu.po_order")
  public void setPoOrder(PoOrder value) {
    this.poOrder = value;
  }

  /** Wire field pu.po_order_b. */
  @JsonProperty("pu.po_order_b")
  private List<PoOrderB> poOrderB;

  /**
   * @return pu.po_order_b
   */
  @JsonProperty("pu.po_order_b")
  public List<PoOrderB> getPoOrderB() {
    return poOrderB;
  }

  /**
   * @param value pu.po_order_b
   */
  @JsonProperty("pu.po_order_b")
  public void setPoOrderB(List<PoOrderB> value) {
    this.poOrderB = value;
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

    /** Wire field forderstatus. */
    @JsonProperty("forderstatus")
    private String forderstatus;

    /**
     * @return forderstatus
     */
    @JsonProperty("forderstatus")
    public String getForderstatus() {
      return forderstatus;
    }

    /**
     * @param value forderstatus
     */
    @JsonProperty("forderstatus")
    public void setForderstatus(String value) {
      this.forderstatus = value;
    }

    /** Wire field nversion. */
    @JsonProperty("nversion")
    private Integer nversion;

    /**
     * @return nversion
     */
    @JsonProperty("nversion")
    public Integer getNversion() {
      return nversion;
    }

    /**
     * @param value nversion
     */
    @JsonProperty("nversion")
    public void setNversion(Integer value) {
      this.nversion = value;
    }

    /** Wire field ntotalorigmny. */
    @JsonProperty("ntotalorigmny")
    private String ntotalorigmny;

    /**
     * @return ntotalorigmny
     */
    @JsonProperty("ntotalorigmny")
    public String getNtotalorigmny() {
      return ntotalorigmny;
    }

    /**
     * @param value ntotalorigmny
     */
    @JsonProperty("ntotalorigmny")
    public void setNtotalorigmny(String value) {
      this.ntotalorigmny = value;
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

    /** Wire field crevisepsn. */
    @JsonProperty("crevisepsn")
    private CodeInfoResponse crevisepsn;

    /**
     * @return crevisepsn
     */
    @JsonProperty("crevisepsn")
    public CodeInfoResponse getCrevisepsn() {
      return crevisepsn;
    }

    /**
     * @param value crevisepsn
     */
    @JsonProperty("crevisepsn")
    public void setCrevisepsn(CodeInfoResponse value) {
      this.crevisepsn = value;
    }

    /** Wire field approver. */
    @JsonProperty("approver")
    private CodeInfoResponse approver;

    /**
     * @return approver
     */
    @JsonProperty("approver")
    public CodeInfoResponse getApprover() {
      return approver;
    }

    /**
     * @param value approver
     */
    @JsonProperty("approver")
    public void setApprover(CodeInfoResponse value) {
      this.approver = value;
    }

    /** Wire field trevisiontime. */
    @JsonProperty("trevisiontime")
    private String trevisiontime;

    /**
     * @return trevisiontime
     */
    @JsonProperty("trevisiontime")
    public String getTrevisiontime() {
      return trevisiontime;
    }

    /**
     * @param value trevisiontime
     */
    @JsonProperty("trevisiontime")
    public void setTrevisiontime(String value) {
      this.trevisiontime = value;
    }

    /** Wire field taudittime. */
    @JsonProperty("taudittime")
    private String taudittime;

    /**
     * @return taudittime
     */
    @JsonProperty("taudittime")
    public String getTaudittime() {
      return taudittime;
    }

    /**
     * @param value taudittime
     */
    @JsonProperty("taudittime")
    public void setTaudittime(String value) {
      this.taudittime = value;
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

    /** Wire field pk_dept. */
    @JsonProperty("pk_dept")
    private CodeInfoResponse pk_dept;

    /**
     * @return pk_dept
     */
    @JsonProperty("pk_dept")
    public CodeInfoResponse getPk_dept() {
      return pk_dept;
    }

    /**
     * @param value pk_dept
     */
    @JsonProperty("pk_dept")
    public void setPk_dept(CodeInfoResponse value) {
      this.pk_dept = value;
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

    /** Wire field crowno. */
    @JsonProperty("crowno")
    private String crowno;

    /**
     * @return crowno
     */
    @JsonProperty("crowno")
    public String getCrowno() {
      return crowno;
    }

    /**
     * @param value crowno
     */
    @JsonProperty("crowno")
    public void setCrowno(String value) {
      this.crowno = value;
    }
  }
}
