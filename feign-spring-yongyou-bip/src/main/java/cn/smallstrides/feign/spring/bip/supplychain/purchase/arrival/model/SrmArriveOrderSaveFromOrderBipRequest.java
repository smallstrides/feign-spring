package cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for SrmArriveOrderSaveFromOrderBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SrmArriveOrderSaveFromOrderBipRequest {
  /** Wire field po_arriveorder. */
  @JsonProperty("po_arriveorder")
  private ArriveOrder po_arriveorder;

  /**
   * @return po_arriveorder
   */
  @JsonProperty("po_arriveorder")
  public ArriveOrder getPo_arriveorder() {
    return po_arriveorder;
  }

  /**
   * @param value po_arriveorder
   */
  @JsonProperty("po_arriveorder")
  public void setPo_arriveorder(ArriveOrder value) {
    this.po_arriveorder = value;
  }

  /** Wire field po_arriveorder_b. */
  @JsonProperty("po_arriveorder_b")
  private List<ArriveOrderLine> po_arriveorder_b;

  /**
   * @return po_arriveorder_b
   */
  @JsonProperty("po_arriveorder_b")
  public List<ArriveOrderLine> getPo_arriveorder_b() {
    return po_arriveorder_b;
  }

  /**
   * @param value po_arriveorder_b
   */
  @JsonProperty("po_arriveorder_b")
  public void setPo_arriveorder_b(List<ArriveOrderLine> value) {
    this.po_arriveorder_b = value;
  }

  /**
   * Wire model for ArriveOrder.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class ArriveOrder {
    /** Wire field pk_org. */
    @JsonProperty("pk_org")
    private String pk_org;

    /**
     * @return pk_org
     */
    @JsonProperty("pk_org")
    public String getPk_org() {
      return pk_org;
    }

    /**
     * @param value pk_org
     */
    @JsonProperty("pk_org")
    public void setPk_org(String value) {
      this.pk_org = value;
    }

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

    /** Wire field approver. */
    @JsonProperty("approver")
    private String approver;

    /**
     * @return approver
     */
    @JsonProperty("approver")
    public String getApprover() {
      return approver;
    }

    /**
     * @param value approver
     */
    @JsonProperty("approver")
    public void setApprover(String value) {
      this.approver = value;
    }

    /** Wire field billmaker. */
    @JsonProperty("billmaker")
    private String billmaker;

    /**
     * @return billmaker
     */
    @JsonProperty("billmaker")
    public String getBillmaker() {
      return billmaker;
    }

    /**
     * @param value billmaker
     */
    @JsonProperty("billmaker")
    public void setBillmaker(String value) {
      this.billmaker = value;
    }

    /** Wire field bisback. */
    @JsonProperty("bisback")
    private Boolean bisback;

    /**
     * @return bisback
     */
    @JsonProperty("bisback")
    public Boolean getBisback() {
      return bisback;
    }

    /**
     * @param value bisback
     */
    @JsonProperty("bisback")
    public void setBisback(Boolean value) {
      this.bisback = value;
    }

    /** Wire field bpublish. */
    @JsonProperty("bpublish")
    private Boolean bpublish;

    /**
     * @return bpublish
     */
    @JsonProperty("bpublish")
    public Boolean getBpublish() {
      return bpublish;
    }

    /**
     * @param value bpublish
     */
    @JsonProperty("bpublish")
    public void setBpublish(Boolean value) {
      this.bpublish = value;
    }

    /** Wire field creationtime. */
    @JsonProperty("creationtime")
    private String creationtime;

    /**
     * @return creationtime
     */
    @JsonProperty("creationtime")
    public String getCreationtime() {
      return creationtime;
    }

    /**
     * @param value creationtime
     */
    @JsonProperty("creationtime")
    public void setCreationtime(String value) {
      this.creationtime = value;
    }

    /** Wire field creator. */
    @JsonProperty("creator")
    private String creator;

    /**
     * @return creator
     */
    @JsonProperty("creator")
    public String getCreator() {
      return creator;
    }

    /**
     * @param value creator
     */
    @JsonProperty("creator")
    public void setCreator(String value) {
      this.creator = value;
    }

    /** Wire field ctrantypeid. */
    @JsonProperty("ctrantypeid")
    private String ctrantypeid;

    /**
     * @return ctrantypeid
     */
    @JsonProperty("ctrantypeid")
    public String getCtrantypeid() {
      return ctrantypeid;
    }

    /**
     * @param value ctrantypeid
     */
    @JsonProperty("ctrantypeid")
    public void setCtrantypeid(String value) {
      this.ctrantypeid = value;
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

    /** Wire field dmakedate. */
    @JsonProperty("dmakedate")
    private String dmakedate;

    /**
     * @return dmakedate
     */
    @JsonProperty("dmakedate")
    public String getDmakedate() {
      return dmakedate;
    }

    /**
     * @param value dmakedate
     */
    @JsonProperty("dmakedate")
    public void setDmakedate(String value) {
      this.dmakedate = value;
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

    /** Wire field iprintcount. */
    @JsonProperty("iprintcount")
    private Integer iprintcount;

    /**
     * @return iprintcount
     */
    @JsonProperty("iprintcount")
    public Integer getIprintcount() {
      return iprintcount;
    }

    /**
     * @param value iprintcount
     */
    @JsonProperty("iprintcount")
    public void setIprintcount(Integer value) {
      this.iprintcount = value;
    }

    /** Wire field irespstatus. */
    @JsonProperty("irespstatus")
    private Boolean irespstatus;

    /**
     * @return irespstatus
     */
    @JsonProperty("irespstatus")
    public Boolean getIrespstatus() {
      return irespstatus;
    }

    /**
     * @param value irespstatus
     */
    @JsonProperty("irespstatus")
    public void setIrespstatus(Boolean value) {
      this.irespstatus = value;
    }

    /** Wire field modifiedtime. */
    @JsonProperty("modifiedtime")
    private String modifiedtime;

    /**
     * @return modifiedtime
     */
    @JsonProperty("modifiedtime")
    public String getModifiedtime() {
      return modifiedtime;
    }

    /**
     * @param value modifiedtime
     */
    @JsonProperty("modifiedtime")
    public void setModifiedtime(String value) {
      this.modifiedtime = value;
    }

    /** Wire field modifier. */
    @JsonProperty("modifier")
    private String modifier;

    /**
     * @return modifier
     */
    @JsonProperty("modifier")
    public String getModifier() {
      return modifier;
    }

    /**
     * @param value modifier
     */
    @JsonProperty("modifier")
    public void setModifier(String value) {
      this.modifier = value;
    }

    /** Wire field ntotalastnum. */
    @JsonProperty("ntotalastnum")
    private Double ntotalastnum;

    /**
     * @return ntotalastnum
     */
    @JsonProperty("ntotalastnum")
    public Double getNtotalastnum() {
      return ntotalastnum;
    }

    /**
     * @param value ntotalastnum
     */
    @JsonProperty("ntotalastnum")
    public void setNtotalastnum(Double value) {
      this.ntotalastnum = value;
    }

    /** Wire field ntotaltaxmny. */
    @JsonProperty("ntotaltaxmny")
    private Double ntotaltaxmny;

    /**
     * @return ntotaltaxmny
     */
    @JsonProperty("ntotaltaxmny")
    public Double getNtotaltaxmny() {
      return ntotaltaxmny;
    }

    /**
     * @param value ntotaltaxmny
     */
    @JsonProperty("ntotaltaxmny")
    public void setNtotaltaxmny(Double value) {
      this.ntotaltaxmny = value;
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

    /** Wire field pk_busitype. */
    @JsonProperty("pk_busitype")
    private String pk_busitype;

    /**
     * @return pk_busitype
     */
    @JsonProperty("pk_busitype")
    public String getPk_busitype() {
      return pk_busitype;
    }

    /**
     * @param value pk_busitype
     */
    @JsonProperty("pk_busitype")
    public void setPk_busitype(String value) {
      this.pk_busitype = value;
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

    /** Wire field pk_dept_v. */
    @JsonProperty("pk_dept_v")
    private String pk_dept_v;

    /**
     * @return pk_dept_v
     */
    @JsonProperty("pk_dept_v")
    public String getPk_dept_v() {
      return pk_dept_v;
    }

    /**
     * @param value pk_dept_v
     */
    @JsonProperty("pk_dept_v")
    public void setPk_dept_v(String value) {
      this.pk_dept_v = value;
    }

    /** Wire field pk_freecust. */
    @JsonProperty("pk_freecust")
    private String pk_freecust;

    /**
     * @return pk_freecust
     */
    @JsonProperty("pk_freecust")
    public String getPk_freecust() {
      return pk_freecust;
    }

    /**
     * @param value pk_freecust
     */
    @JsonProperty("pk_freecust")
    public void setPk_freecust(String value) {
      this.pk_freecust = value;
    }

    /** Wire field pk_group. */
    @JsonProperty("pk_group")
    private String pk_group;

    /**
     * @return pk_group
     */
    @JsonProperty("pk_group")
    public String getPk_group() {
      return pk_group;
    }

    /**
     * @param value pk_group
     */
    @JsonProperty("pk_group")
    public void setPk_group(String value) {
      this.pk_group = value;
    }

    /** Wire field pk_org_v. */
    @JsonProperty("pk_org_v")
    private String pk_org_v;

    /**
     * @return pk_org_v
     */
    @JsonProperty("pk_org_v")
    public String getPk_org_v() {
      return pk_org_v;
    }

    /**
     * @param value pk_org_v
     */
    @JsonProperty("pk_org_v")
    public void setPk_org_v(String value) {
      this.pk_org_v = value;
    }

    /** Wire field pk_pubpsn. */
    @JsonProperty("pk_pubpsn")
    private String pk_pubpsn;

    /**
     * @return pk_pubpsn
     */
    @JsonProperty("pk_pubpsn")
    public String getPk_pubpsn() {
      return pk_pubpsn;
    }

    /**
     * @param value pk_pubpsn
     */
    @JsonProperty("pk_pubpsn")
    public void setPk_pubpsn(String value) {
      this.pk_pubpsn = value;
    }

    /** Wire field pk_pupsndoc. */
    @JsonProperty("pk_pupsndoc")
    private String pk_pupsndoc;

    /**
     * @return pk_pupsndoc
     */
    @JsonProperty("pk_pupsndoc")
    public String getPk_pupsndoc() {
      return pk_pupsndoc;
    }

    /**
     * @param value pk_pupsndoc
     */
    @JsonProperty("pk_pupsndoc")
    public void setPk_pupsndoc(String value) {
      this.pk_pupsndoc = value;
    }

    /** Wire field pk_purchaseorg. */
    @JsonProperty("pk_purchaseorg")
    private String pk_purchaseorg;

    /**
     * @return pk_purchaseorg
     */
    @JsonProperty("pk_purchaseorg")
    public String getPk_purchaseorg() {
      return pk_purchaseorg;
    }

    /**
     * @param value pk_purchaseorg
     */
    @JsonProperty("pk_purchaseorg")
    public void setPk_purchaseorg(String value) {
      this.pk_purchaseorg = value;
    }

    /** Wire field pk_purchaseorg_v. */
    @JsonProperty("pk_purchaseorg_v")
    private String pk_purchaseorg_v;

    /**
     * @return pk_purchaseorg_v
     */
    @JsonProperty("pk_purchaseorg_v")
    public String getPk_purchaseorg_v() {
      return pk_purchaseorg_v;
    }

    /**
     * @param value pk_purchaseorg_v
     */
    @JsonProperty("pk_purchaseorg_v")
    public void setPk_purchaseorg_v(String value) {
      this.pk_purchaseorg_v = value;
    }

    /** Wire field pk_receivepsndoc. */
    @JsonProperty("pk_receivepsndoc")
    private String pk_receivepsndoc;

    /**
     * @return pk_receivepsndoc
     */
    @JsonProperty("pk_receivepsndoc")
    public String getPk_receivepsndoc() {
      return pk_receivepsndoc;
    }

    /**
     * @param value pk_receivepsndoc
     */
    @JsonProperty("pk_receivepsndoc")
    public void setPk_receivepsndoc(String value) {
      this.pk_receivepsndoc = value;
    }

    /** Wire field pk_resppsn. */
    @JsonProperty("pk_resppsn")
    private String pk_resppsn;

    /**
     * @return pk_resppsn
     */
    @JsonProperty("pk_resppsn")
    public String getPk_resppsn() {
      return pk_resppsn;
    }

    /**
     * @param value pk_resppsn
     */
    @JsonProperty("pk_resppsn")
    public void setPk_resppsn(String value) {
      this.pk_resppsn = value;
    }

    /** Wire field pk_supplier. */
    @JsonProperty("pk_supplier")
    private String pk_supplier;

    /**
     * @return pk_supplier
     */
    @JsonProperty("pk_supplier")
    public String getPk_supplier() {
      return pk_supplier;
    }

    /**
     * @param value pk_supplier
     */
    @JsonProperty("pk_supplier")
    public void setPk_supplier(String value) {
      this.pk_supplier = value;
    }

    /** Wire field pk_transporttype. */
    @JsonProperty("pk_transporttype")
    private String pk_transporttype;

    /**
     * @return pk_transporttype
     */
    @JsonProperty("pk_transporttype")
    public String getPk_transporttype() {
      return pk_transporttype;
    }

    /**
     * @param value pk_transporttype
     */
    @JsonProperty("pk_transporttype")
    public void setPk_transporttype(String value) {
      this.pk_transporttype = value;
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

    /** Wire field tpubtime. */
    @JsonProperty("tpubtime")
    private String tpubtime;

    /**
     * @return tpubtime
     */
    @JsonProperty("tpubtime")
    public String getTpubtime() {
      return tpubtime;
    }

    /**
     * @param value tpubtime
     */
    @JsonProperty("tpubtime")
    public void setTpubtime(String value) {
      this.tpubtime = value;
    }

    /** Wire field tresptime. */
    @JsonProperty("tresptime")
    private String tresptime;

    /**
     * @return tresptime
     */
    @JsonProperty("tresptime")
    public String getTresptime() {
      return tresptime;
    }

    /**
     * @param value tresptime
     */
    @JsonProperty("tresptime")
    public void setTresptime(String value) {
      this.tresptime = value;
    }

    /** Wire field vbackreason. */
    @JsonProperty("vbackreason")
    private String vbackreason;

    /**
     * @return vbackreason
     */
    @JsonProperty("vbackreason")
    public String getVbackreason() {
      return vbackreason;
    }

    /**
     * @param value vbackreason
     */
    @JsonProperty("vbackreason")
    public void setVbackreason(String value) {
      this.vbackreason = value;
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

    /** Wire field vdef1. */
    @JsonProperty("vdef1")
    private String vdef1;

    /**
     * @return vdef1
     */
    @JsonProperty("vdef1")
    public String getVdef1() {
      return vdef1;
    }

    /**
     * @param value vdef1
     */
    @JsonProperty("vdef1")
    public void setVdef1(String value) {
      this.vdef1 = value;
    }

    /** Wire field vdef2. */
    @JsonProperty("vdef2")
    private String vdef2;

    /**
     * @return vdef2
     */
    @JsonProperty("vdef2")
    public String getVdef2() {
      return vdef2;
    }

    /**
     * @param value vdef2
     */
    @JsonProperty("vdef2")
    public void setVdef2(String value) {
      this.vdef2 = value;
    }

    /** Wire field vdef3. */
    @JsonProperty("vdef3")
    private String vdef3;

    /**
     * @return vdef3
     */
    @JsonProperty("vdef3")
    public String getVdef3() {
      return vdef3;
    }

    /**
     * @param value vdef3
     */
    @JsonProperty("vdef3")
    public void setVdef3(String value) {
      this.vdef3 = value;
    }

    /** Wire field vdef4. */
    @JsonProperty("vdef4")
    private String vdef4;

    /**
     * @return vdef4
     */
    @JsonProperty("vdef4")
    public String getVdef4() {
      return vdef4;
    }

    /**
     * @param value vdef4
     */
    @JsonProperty("vdef4")
    public void setVdef4(String value) {
      this.vdef4 = value;
    }

    /** Wire field vdef5. */
    @JsonProperty("vdef5")
    private String vdef5;

    /**
     * @return vdef5
     */
    @JsonProperty("vdef5")
    public String getVdef5() {
      return vdef5;
    }

    /**
     * @param value vdef5
     */
    @JsonProperty("vdef5")
    public void setVdef5(String value) {
      this.vdef5 = value;
    }

    /** Wire field vdef6. */
    @JsonProperty("vdef6")
    private String vdef6;

    /**
     * @return vdef6
     */
    @JsonProperty("vdef6")
    public String getVdef6() {
      return vdef6;
    }

    /**
     * @param value vdef6
     */
    @JsonProperty("vdef6")
    public void setVdef6(String value) {
      this.vdef6 = value;
    }

    /** Wire field vdef7. */
    @JsonProperty("vdef7")
    private String vdef7;

    /**
     * @return vdef7
     */
    @JsonProperty("vdef7")
    public String getVdef7() {
      return vdef7;
    }

    /**
     * @param value vdef7
     */
    @JsonProperty("vdef7")
    public void setVdef7(String value) {
      this.vdef7 = value;
    }

    /** Wire field vdef8. */
    @JsonProperty("vdef8")
    private String vdef8;

    /**
     * @return vdef8
     */
    @JsonProperty("vdef8")
    public String getVdef8() {
      return vdef8;
    }

    /**
     * @param value vdef8
     */
    @JsonProperty("vdef8")
    public void setVdef8(String value) {
      this.vdef8 = value;
    }

    /** Wire field vdef9. */
    @JsonProperty("vdef9")
    private String vdef9;

    /**
     * @return vdef9
     */
    @JsonProperty("vdef9")
    public String getVdef9() {
      return vdef9;
    }

    /**
     * @param value vdef9
     */
    @JsonProperty("vdef9")
    public void setVdef9(String value) {
      this.vdef9 = value;
    }

    /** Wire field vdef10. */
    @JsonProperty("vdef10")
    private String vdef10;

    /**
     * @return vdef10
     */
    @JsonProperty("vdef10")
    public String getVdef10() {
      return vdef10;
    }

    /**
     * @param value vdef10
     */
    @JsonProperty("vdef10")
    public void setVdef10(String value) {
      this.vdef10 = value;
    }

    /** Wire field vdef11. */
    @JsonProperty("vdef11")
    private String vdef11;

    /**
     * @return vdef11
     */
    @JsonProperty("vdef11")
    public String getVdef11() {
      return vdef11;
    }

    /**
     * @param value vdef11
     */
    @JsonProperty("vdef11")
    public void setVdef11(String value) {
      this.vdef11 = value;
    }

    /** Wire field vdef12. */
    @JsonProperty("vdef12")
    private String vdef12;

    /**
     * @return vdef12
     */
    @JsonProperty("vdef12")
    public String getVdef12() {
      return vdef12;
    }

    /**
     * @param value vdef12
     */
    @JsonProperty("vdef12")
    public void setVdef12(String value) {
      this.vdef12 = value;
    }

    /** Wire field vdef13. */
    @JsonProperty("vdef13")
    private String vdef13;

    /**
     * @return vdef13
     */
    @JsonProperty("vdef13")
    public String getVdef13() {
      return vdef13;
    }

    /**
     * @param value vdef13
     */
    @JsonProperty("vdef13")
    public void setVdef13(String value) {
      this.vdef13 = value;
    }

    /** Wire field vdef14. */
    @JsonProperty("vdef14")
    private String vdef14;

    /**
     * @return vdef14
     */
    @JsonProperty("vdef14")
    public String getVdef14() {
      return vdef14;
    }

    /**
     * @param value vdef14
     */
    @JsonProperty("vdef14")
    public void setVdef14(String value) {
      this.vdef14 = value;
    }

    /** Wire field vdef15. */
    @JsonProperty("vdef15")
    private String vdef15;

    /**
     * @return vdef15
     */
    @JsonProperty("vdef15")
    public String getVdef15() {
      return vdef15;
    }

    /**
     * @param value vdef15
     */
    @JsonProperty("vdef15")
    public void setVdef15(String value) {
      this.vdef15 = value;
    }

    /** Wire field vdef16. */
    @JsonProperty("vdef16")
    private String vdef16;

    /**
     * @return vdef16
     */
    @JsonProperty("vdef16")
    public String getVdef16() {
      return vdef16;
    }

    /**
     * @param value vdef16
     */
    @JsonProperty("vdef16")
    public void setVdef16(String value) {
      this.vdef16 = value;
    }

    /** Wire field vdef17. */
    @JsonProperty("vdef17")
    private String vdef17;

    /**
     * @return vdef17
     */
    @JsonProperty("vdef17")
    public String getVdef17() {
      return vdef17;
    }

    /**
     * @param value vdef17
     */
    @JsonProperty("vdef17")
    public void setVdef17(String value) {
      this.vdef17 = value;
    }

    /** Wire field vdef18. */
    @JsonProperty("vdef18")
    private String vdef18;

    /**
     * @return vdef18
     */
    @JsonProperty("vdef18")
    public String getVdef18() {
      return vdef18;
    }

    /**
     * @param value vdef18
     */
    @JsonProperty("vdef18")
    public void setVdef18(String value) {
      this.vdef18 = value;
    }

    /** Wire field vdef19. */
    @JsonProperty("vdef19")
    private String vdef19;

    /**
     * @return vdef19
     */
    @JsonProperty("vdef19")
    public String getVdef19() {
      return vdef19;
    }

    /**
     * @param value vdef19
     */
    @JsonProperty("vdef19")
    public void setVdef19(String value) {
      this.vdef19 = value;
    }

    /** Wire field vdef20. */
    @JsonProperty("vdef20")
    private String vdef20;

    /**
     * @return vdef20
     */
    @JsonProperty("vdef20")
    public String getVdef20() {
      return vdef20;
    }

    /**
     * @param value vdef20
     */
    @JsonProperty("vdef20")
    public void setVdef20(String value) {
      this.vdef20 = value;
    }

    /** Wire field vmemo. */
    @JsonProperty("vmemo")
    private String vmemo;

    /**
     * @return vmemo
     */
    @JsonProperty("vmemo")
    public String getVmemo() {
      return vmemo;
    }

    /**
     * @param value vmemo
     */
    @JsonProperty("vmemo")
    public void setVmemo(String value) {
      this.vmemo = value;
    }

    /** Wire field vsupbackreason. */
    @JsonProperty("vsupbackreason")
    private String vsupbackreason;

    /**
     * @return vsupbackreason
     */
    @JsonProperty("vsupbackreason")
    public String getVsupbackreason() {
      return vsupbackreason;
    }

    /**
     * @param value vsupbackreason
     */
    @JsonProperty("vsupbackreason")
    public void setVsupbackreason(String value) {
      this.vsupbackreason = value;
    }
  }

  /**
   * Wire model for ArriveOrderLine.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class ArriveOrderLine {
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
    private Double nnum;

    /**
     * @return nnum
     */
    @JsonProperty("nnum")
    public Double getNnum() {
      return nnum;
    }

    /**
     * @param value nnum
     */
    @JsonProperty("nnum")
    public void setNnum(Double value) {
      this.nnum = value;
    }

    /** Wire field nastnum. */
    @JsonProperty("nastnum")
    private Double nastnum;

    /**
     * @return nastnum
     */
    @JsonProperty("nastnum")
    public Double getNastnum() {
      return nastnum;
    }

    /**
     * @param value nastnum
     */
    @JsonProperty("nastnum")
    public void setNastnum(Double value) {
      this.nastnum = value;
    }

    /** Wire field nplannum. */
    @JsonProperty("nplannum")
    private Double nplannum;

    /**
     * @return nplannum
     */
    @JsonProperty("nplannum")
    public Double getNplannum() {
      return nplannum;
    }

    /**
     * @param value nplannum
     */
    @JsonProperty("nplannum")
    public void setNplannum(Double value) {
      this.nplannum = value;
    }

    /** Wire field bbackreforder. */
    @JsonProperty("bbackreforder")
    private Boolean bbackreforder;

    /**
     * @return bbackreforder
     */
    @JsonProperty("bbackreforder")
    public Boolean getBbackreforder() {
      return bbackreforder;
    }

    /**
     * @param value bbackreforder
     */
    @JsonProperty("bbackreforder")
    public void setBbackreforder(Boolean value) {
      this.bbackreforder = value;
    }

    /** Wire field bc_bseal. */
    @JsonProperty("bc_bseal")
    private Boolean bc_bseal;

    /**
     * @return bc_bseal
     */
    @JsonProperty("bc_bseal")
    public Boolean getBc_bseal() {
      return bc_bseal;
    }

    /**
     * @param value bc_bseal
     */
    @JsonProperty("bc_bseal")
    public void setBc_bseal(Boolean value) {
      this.bc_bseal = value;
    }

    /** Wire field bc_cqualitylevelid. */
    @JsonProperty("bc_cqualitylevelid")
    private String bc_cqualitylevelid;

    /**
     * @return bc_cqualitylevelid
     */
    @JsonProperty("bc_cqualitylevelid")
    public String getBc_cqualitylevelid() {
      return bc_cqualitylevelid;
    }

    /**
     * @param value bc_cqualitylevelid
     */
    @JsonProperty("bc_cqualitylevelid")
    public void setBc_cqualitylevelid(String value) {
      this.bc_cqualitylevelid = value;
    }

    /** Wire field bc_cstateid. */
    @JsonProperty("bc_cstateid")
    private String bc_cstateid;

    /**
     * @return bc_cstateid
     */
    @JsonProperty("bc_cstateid")
    public String getBc_cstateid() {
      return bc_cstateid;
    }

    /**
     * @param value bc_cstateid
     */
    @JsonProperty("bc_cstateid")
    public void setBc_cstateid(String value) {
      this.bc_cstateid = value;
    }

    /** Wire field bc_tbatchtime. */
    @JsonProperty("bc_tbatchtime")
    private String bc_tbatchtime;

    /**
     * @return bc_tbatchtime
     */
    @JsonProperty("bc_tbatchtime")
    public String getBc_tbatchtime() {
      return bc_tbatchtime;
    }

    /**
     * @param value bc_tbatchtime
     */
    @JsonProperty("bc_tbatchtime")
    public void setBc_tbatchtime(String value) {
      this.bc_tbatchtime = value;
    }

    /** Wire field bc_tchecktime. */
    @JsonProperty("bc_tchecktime")
    private String bc_tchecktime;

    /**
     * @return bc_tchecktime
     */
    @JsonProperty("bc_tchecktime")
    public String getBc_tchecktime() {
      return bc_tchecktime;
    }

    /**
     * @param value bc_tchecktime
     */
    @JsonProperty("bc_tchecktime")
    public void setBc_tchecktime(String value) {
      this.bc_tchecktime = value;
    }

    /** Wire field bc_ts. */
    @JsonProperty("bc_ts")
    private String bc_ts;

    /**
     * @return bc_ts
     */
    @JsonProperty("bc_ts")
    public String getBc_ts() {
      return bc_ts;
    }

    /**
     * @param value bc_ts
     */
    @JsonProperty("bc_ts")
    public void setBc_ts(String value) {
      this.bc_ts = value;
    }

    /** Wire field bc_vdef1. */
    @JsonProperty("bc_vdef1")
    private String bc_vdef1;

    /**
     * @return bc_vdef1
     */
    @JsonProperty("bc_vdef1")
    public String getBc_vdef1() {
      return bc_vdef1;
    }

    /**
     * @param value bc_vdef1
     */
    @JsonProperty("bc_vdef1")
    public void setBc_vdef1(String value) {
      this.bc_vdef1 = value;
    }

    /** Wire field bc_vdef2. */
    @JsonProperty("bc_vdef2")
    private String bc_vdef2;

    /**
     * @return bc_vdef2
     */
    @JsonProperty("bc_vdef2")
    public String getBc_vdef2() {
      return bc_vdef2;
    }

    /**
     * @param value bc_vdef2
     */
    @JsonProperty("bc_vdef2")
    public void setBc_vdef2(String value) {
      this.bc_vdef2 = value;
    }

    /** Wire field bc_vdef3. */
    @JsonProperty("bc_vdef3")
    private String bc_vdef3;

    /**
     * @return bc_vdef3
     */
    @JsonProperty("bc_vdef3")
    public String getBc_vdef3() {
      return bc_vdef3;
    }

    /**
     * @param value bc_vdef3
     */
    @JsonProperty("bc_vdef3")
    public void setBc_vdef3(String value) {
      this.bc_vdef3 = value;
    }

    /** Wire field bc_vdef4. */
    @JsonProperty("bc_vdef4")
    private String bc_vdef4;

    /**
     * @return bc_vdef4
     */
    @JsonProperty("bc_vdef4")
    public String getBc_vdef4() {
      return bc_vdef4;
    }

    /**
     * @param value bc_vdef4
     */
    @JsonProperty("bc_vdef4")
    public void setBc_vdef4(String value) {
      this.bc_vdef4 = value;
    }

    /** Wire field bc_vdef5. */
    @JsonProperty("bc_vdef5")
    private String bc_vdef5;

    /**
     * @return bc_vdef5
     */
    @JsonProperty("bc_vdef5")
    public String getBc_vdef5() {
      return bc_vdef5;
    }

    /**
     * @param value bc_vdef5
     */
    @JsonProperty("bc_vdef5")
    public void setBc_vdef5(String value) {
      this.bc_vdef5 = value;
    }

    /** Wire field bc_vdef6. */
    @JsonProperty("bc_vdef6")
    private String bc_vdef6;

    /**
     * @return bc_vdef6
     */
    @JsonProperty("bc_vdef6")
    public String getBc_vdef6() {
      return bc_vdef6;
    }

    /**
     * @param value bc_vdef6
     */
    @JsonProperty("bc_vdef6")
    public void setBc_vdef6(String value) {
      this.bc_vdef6 = value;
    }

    /** Wire field bc_vdef7. */
    @JsonProperty("bc_vdef7")
    private String bc_vdef7;

    /**
     * @return bc_vdef7
     */
    @JsonProperty("bc_vdef7")
    public String getBc_vdef7() {
      return bc_vdef7;
    }

    /**
     * @param value bc_vdef7
     */
    @JsonProperty("bc_vdef7")
    public void setBc_vdef7(String value) {
      this.bc_vdef7 = value;
    }

    /** Wire field bc_vdef8. */
    @JsonProperty("bc_vdef8")
    private String bc_vdef8;

    /**
     * @return bc_vdef8
     */
    @JsonProperty("bc_vdef8")
    public String getBc_vdef8() {
      return bc_vdef8;
    }

    /**
     * @param value bc_vdef8
     */
    @JsonProperty("bc_vdef8")
    public void setBc_vdef8(String value) {
      this.bc_vdef8 = value;
    }

    /** Wire field bc_vdef9. */
    @JsonProperty("bc_vdef9")
    private String bc_vdef9;

    /**
     * @return bc_vdef9
     */
    @JsonProperty("bc_vdef9")
    public String getBc_vdef9() {
      return bc_vdef9;
    }

    /**
     * @param value bc_vdef9
     */
    @JsonProperty("bc_vdef9")
    public void setBc_vdef9(String value) {
      this.bc_vdef9 = value;
    }

    /** Wire field bc_vdef10. */
    @JsonProperty("bc_vdef10")
    private String bc_vdef10;

    /**
     * @return bc_vdef10
     */
    @JsonProperty("bc_vdef10")
    public String getBc_vdef10() {
      return bc_vdef10;
    }

    /**
     * @param value bc_vdef10
     */
    @JsonProperty("bc_vdef10")
    public void setBc_vdef10(String value) {
      this.bc_vdef10 = value;
    }

    /** Wire field bc_vdef11. */
    @JsonProperty("bc_vdef11")
    private String bc_vdef11;

    /**
     * @return bc_vdef11
     */
    @JsonProperty("bc_vdef11")
    public String getBc_vdef11() {
      return bc_vdef11;
    }

    /**
     * @param value bc_vdef11
     */
    @JsonProperty("bc_vdef11")
    public void setBc_vdef11(String value) {
      this.bc_vdef11 = value;
    }

    /** Wire field bc_vdef12. */
    @JsonProperty("bc_vdef12")
    private String bc_vdef12;

    /**
     * @return bc_vdef12
     */
    @JsonProperty("bc_vdef12")
    public String getBc_vdef12() {
      return bc_vdef12;
    }

    /**
     * @param value bc_vdef12
     */
    @JsonProperty("bc_vdef12")
    public void setBc_vdef12(String value) {
      this.bc_vdef12 = value;
    }

    /** Wire field bc_vdef13. */
    @JsonProperty("bc_vdef13")
    private String bc_vdef13;

    /**
     * @return bc_vdef13
     */
    @JsonProperty("bc_vdef13")
    public String getBc_vdef13() {
      return bc_vdef13;
    }

    /**
     * @param value bc_vdef13
     */
    @JsonProperty("bc_vdef13")
    public void setBc_vdef13(String value) {
      this.bc_vdef13 = value;
    }

    /** Wire field bc_vdef14. */
    @JsonProperty("bc_vdef14")
    private String bc_vdef14;

    /**
     * @return bc_vdef14
     */
    @JsonProperty("bc_vdef14")
    public String getBc_vdef14() {
      return bc_vdef14;
    }

    /**
     * @param value bc_vdef14
     */
    @JsonProperty("bc_vdef14")
    public void setBc_vdef14(String value) {
      this.bc_vdef14 = value;
    }

    /** Wire field bc_vdef15. */
    @JsonProperty("bc_vdef15")
    private String bc_vdef15;

    /**
     * @return bc_vdef15
     */
    @JsonProperty("bc_vdef15")
    public String getBc_vdef15() {
      return bc_vdef15;
    }

    /**
     * @param value bc_vdef15
     */
    @JsonProperty("bc_vdef15")
    public void setBc_vdef15(String value) {
      this.bc_vdef15 = value;
    }

    /** Wire field bc_vdef16. */
    @JsonProperty("bc_vdef16")
    private String bc_vdef16;

    /**
     * @return bc_vdef16
     */
    @JsonProperty("bc_vdef16")
    public String getBc_vdef16() {
      return bc_vdef16;
    }

    /**
     * @param value bc_vdef16
     */
    @JsonProperty("bc_vdef16")
    public void setBc_vdef16(String value) {
      this.bc_vdef16 = value;
    }

    /** Wire field bc_vdef17. */
    @JsonProperty("bc_vdef17")
    private String bc_vdef17;

    /**
     * @return bc_vdef17
     */
    @JsonProperty("bc_vdef17")
    public String getBc_vdef17() {
      return bc_vdef17;
    }

    /**
     * @param value bc_vdef17
     */
    @JsonProperty("bc_vdef17")
    public void setBc_vdef17(String value) {
      this.bc_vdef17 = value;
    }

    /** Wire field bc_vdef18. */
    @JsonProperty("bc_vdef18")
    private String bc_vdef18;

    /**
     * @return bc_vdef18
     */
    @JsonProperty("bc_vdef18")
    public String getBc_vdef18() {
      return bc_vdef18;
    }

    /**
     * @param value bc_vdef18
     */
    @JsonProperty("bc_vdef18")
    public void setBc_vdef18(String value) {
      this.bc_vdef18 = value;
    }

    /** Wire field bc_vdef19. */
    @JsonProperty("bc_vdef19")
    private String bc_vdef19;

    /**
     * @return bc_vdef19
     */
    @JsonProperty("bc_vdef19")
    public String getBc_vdef19() {
      return bc_vdef19;
    }

    /**
     * @param value bc_vdef19
     */
    @JsonProperty("bc_vdef19")
    public void setBc_vdef19(String value) {
      this.bc_vdef19 = value;
    }

    /** Wire field bc_vdef20. */
    @JsonProperty("bc_vdef20")
    private String bc_vdef20;

    /**
     * @return bc_vdef20
     */
    @JsonProperty("bc_vdef20")
    public String getBc_vdef20() {
      return bc_vdef20;
    }

    /**
     * @param value bc_vdef20
     */
    @JsonProperty("bc_vdef20")
    public void setBc_vdef20(String value) {
      this.bc_vdef20 = value;
    }

    /** Wire field bc_version. */
    @JsonProperty("bc_version")
    private Integer bc_version;

    /**
     * @return bc_version
     */
    @JsonProperty("bc_version")
    public Integer getBc_version() {
      return bc_version;
    }

    /**
     * @param value bc_version
     */
    @JsonProperty("bc_version")
    public void setBc_version(Integer value) {
      this.bc_version = value;
    }

    /** Wire field bc_vhashcode. */
    @JsonProperty("bc_vhashcode")
    private String bc_vhashcode;

    /**
     * @return bc_vhashcode
     */
    @JsonProperty("bc_vhashcode")
    public String getBc_vhashcode() {
      return bc_vhashcode;
    }

    /**
     * @param value bc_vhashcode
     */
    @JsonProperty("bc_vhashcode")
    public void setBc_vhashcode(String value) {
      this.bc_vhashcode = value;
    }

    /** Wire field bc_vnote. */
    @JsonProperty("bc_vnote")
    private String bc_vnote;

    /**
     * @return bc_vnote
     */
    @JsonProperty("bc_vnote")
    public String getBc_vnote() {
      return bc_vnote;
    }

    /**
     * @param value bc_vnote
     */
    @JsonProperty("bc_vnote")
    public void setBc_vnote(String value) {
      this.bc_vnote = value;
    }

    /** Wire field bc_vvendbatchcode. */
    @JsonProperty("bc_vvendbatchcode")
    private String bc_vvendbatchcode;

    /**
     * @return bc_vvendbatchcode
     */
    @JsonProperty("bc_vvendbatchcode")
    public String getBc_vvendbatchcode() {
      return bc_vvendbatchcode;
    }

    /**
     * @param value bc_vvendbatchcode
     */
    @JsonProperty("bc_vvendbatchcode")
    public void setBc_vvendbatchcode(String value) {
      this.bc_vvendbatchcode = value;
    }

    /** Wire field bcloseorder. */
    @JsonProperty("bcloseorder")
    private Boolean bcloseorder;

    /**
     * @return bcloseorder
     */
    @JsonProperty("bcloseorder")
    public Boolean getBcloseorder() {
      return bcloseorder;
    }

    /**
     * @param value bcloseorder
     */
    @JsonProperty("bcloseorder")
    public void setBcloseorder(Boolean value) {
      this.bcloseorder = value;
    }

    /** Wire field bfaflag. */
    @JsonProperty("bfaflag")
    private Boolean bfaflag;

    /**
     * @return bfaflag
     */
    @JsonProperty("bfaflag")
    public Boolean getBfaflag() {
      return bfaflag;
    }

    /**
     * @param value bfaflag
     */
    @JsonProperty("bfaflag")
    public void setBfaflag(Boolean value) {
      this.bfaflag = value;
    }

    /** Wire field bfixedrate. */
    @JsonProperty("bfixedrate")
    private Boolean bfixedrate;

    /**
     * @return bfixedrate
     */
    @JsonProperty("bfixedrate")
    public Boolean getBfixedrate() {
      return bfixedrate;
    }

    /**
     * @param value bfixedrate
     */
    @JsonProperty("bfixedrate")
    public void setBfixedrate(Boolean value) {
      this.bfixedrate = value;
    }

    /** Wire field bletgostate. */
    @JsonProperty("bletgostate")
    private Boolean bletgostate;

    /**
     * @return bletgostate
     */
    @JsonProperty("bletgostate")
    public Boolean getBletgostate() {
      return bletgostate;
    }

    /**
     * @param value bletgostate
     */
    @JsonProperty("bletgostate")
    public void setBletgostate(Boolean value) {
      this.bletgostate = value;
    }

    /** Wire field bpresent. */
    @JsonProperty("bpresent")
    private Boolean bpresent;

    /**
     * @return bpresent
     */
    @JsonProperty("bpresent")
    public Boolean getBpresent() {
      return bpresent;
    }

    /**
     * @param value bpresent
     */
    @JsonProperty("bpresent")
    public void setBpresent(Boolean value) {
      this.bpresent = value;
    }

    /** Wire field bpresentsource. */
    @JsonProperty("bpresentsource")
    private Boolean bpresentsource;

    /**
     * @return bpresentsource
     */
    @JsonProperty("bpresentsource")
    public Boolean getBpresentsource() {
      return bpresentsource;
    }

    /**
     * @param value bpresentsource
     */
    @JsonProperty("bpresentsource")
    public void setBpresentsource(Boolean value) {
      this.bpresentsource = value;
    }

    /** Wire field btransasset. */
    @JsonProperty("btransasset")
    private Boolean btransasset;

    /**
     * @return btransasset
     */
    @JsonProperty("btransasset")
    public Boolean getBtransasset() {
      return btransasset;
    }

    /**
     * @param value btransasset
     */
    @JsonProperty("btransasset")
    public void setBtransasset(Boolean value) {
      this.btransasset = value;
    }

    /** Wire field btriatradeflag. */
    @JsonProperty("btriatradeflag")
    private Boolean btriatradeflag;

    /**
     * @return btriatradeflag
     */
    @JsonProperty("btriatradeflag")
    public Boolean getBtriatradeflag() {
      return btriatradeflag;
    }

    /**
     * @param value btriatradeflag
     */
    @JsonProperty("btriatradeflag")
    public void setBtriatradeflag(Boolean value) {
      this.btriatradeflag = value;
    }

    /** Wire field casscustid. */
    @JsonProperty("casscustid")
    private String casscustid;

    /**
     * @return casscustid
     */
    @JsonProperty("casscustid")
    public String getCasscustid() {
      return casscustid;
    }

    /**
     * @param value casscustid
     */
    @JsonProperty("casscustid")
    public void setCasscustid(String value) {
      this.casscustid = value;
    }

    /** Wire field castunitid. */
    @JsonProperty("castunitid")
    private String castunitid;

    /**
     * @return castunitid
     */
    @JsonProperty("castunitid")
    public String getCastunitid() {
      return castunitid;
    }

    /**
     * @param value castunitid
     */
    @JsonProperty("castunitid")
    public void setCastunitid(String value) {
      this.castunitid = value;
    }

    /** Wire field ccurrencyid. */
    @JsonProperty("ccurrencyid")
    private String ccurrencyid;

    /**
     * @return ccurrencyid
     */
    @JsonProperty("ccurrencyid")
    public String getCcurrencyid() {
      return ccurrencyid;
    }

    /**
     * @param value ccurrencyid
     */
    @JsonProperty("ccurrencyid")
    public void setCcurrencyid(String value) {
      this.ccurrencyid = value;
    }

    /** Wire field cffileid. */
    @JsonProperty("cffileid")
    private String cffileid;

    /**
     * @return cffileid
     */
    @JsonProperty("cffileid")
    public String getCffileid() {
      return cffileid;
    }

    /**
     * @param value cffileid
     */
    @JsonProperty("cffileid")
    public void setCffileid(String value) {
      this.cffileid = value;
    }

    /** Wire field cfirstbid. */
    @JsonProperty("cfirstbid")
    private String cfirstbid;

    /**
     * @return cfirstbid
     */
    @JsonProperty("cfirstbid")
    public String getCfirstbid() {
      return cfirstbid;
    }

    /**
     * @param value cfirstbid
     */
    @JsonProperty("cfirstbid")
    public void setCfirstbid(String value) {
      this.cfirstbid = value;
    }

    /** Wire field cfirstid. */
    @JsonProperty("cfirstid")
    private String cfirstid;

    /**
     * @return cfirstid
     */
    @JsonProperty("cfirstid")
    public String getCfirstid() {
      return cfirstid;
    }

    /**
     * @param value cfirstid
     */
    @JsonProperty("cfirstid")
    public void setCfirstid(String value) {
      this.cfirstid = value;
    }

    /** Wire field cfirsttypecode. */
    @JsonProperty("cfirsttypecode")
    private String cfirsttypecode;

    /**
     * @return cfirsttypecode
     */
    @JsonProperty("cfirsttypecode")
    public String getCfirsttypecode() {
      return cfirsttypecode;
    }

    /**
     * @param value cfirsttypecode
     */
    @JsonProperty("cfirsttypecode")
    public void setCfirsttypecode(String value) {
      this.cfirsttypecode = value;
    }

    /** Wire field corigcurrencyid. */
    @JsonProperty("corigcurrencyid")
    private String corigcurrencyid;

    /**
     * @return corigcurrencyid
     */
    @JsonProperty("corigcurrencyid")
    public String getCorigcurrencyid() {
      return corigcurrencyid;
    }

    /**
     * @param value corigcurrencyid
     */
    @JsonProperty("corigcurrencyid")
    public void setCorigcurrencyid(String value) {
      this.corigcurrencyid = value;
    }

    /** Wire field cpassbollrowno. */
    @JsonProperty("cpassbollrowno")
    private String cpassbollrowno;

    /**
     * @return cpassbollrowno
     */
    @JsonProperty("cpassbollrowno")
    public String getCpassbollrowno() {
      return cpassbollrowno;
    }

    /**
     * @param value cpassbollrowno
     */
    @JsonProperty("cpassbollrowno")
    public void setCpassbollrowno(String value) {
      this.cpassbollrowno = value;
    }

    /** Wire field cproductorid. */
    @JsonProperty("cproductorid")
    private String cproductorid;

    /**
     * @return cproductorid
     */
    @JsonProperty("cproductorid")
    public String getCproductorid() {
      return cproductorid;
    }

    /**
     * @param value cproductorid
     */
    @JsonProperty("cproductorid")
    public void setCproductorid(String value) {
      this.cproductorid = value;
    }

    /** Wire field cprojectid. */
    @JsonProperty("cprojectid")
    private String cprojectid;

    /**
     * @return cprojectid
     */
    @JsonProperty("cprojectid")
    public String getCprojectid() {
      return cprojectid;
    }

    /**
     * @param value cprojectid
     */
    @JsonProperty("cprojectid")
    public void setCprojectid(String value) {
      this.cprojectid = value;
    }

    /** Wire field cprojecttaskid. */
    @JsonProperty("cprojecttaskid")
    private String cprojecttaskid;

    /**
     * @return cprojecttaskid
     */
    @JsonProperty("cprojecttaskid")
    public String getCprojecttaskid() {
      return cprojecttaskid;
    }

    /**
     * @param value cprojecttaskid
     */
    @JsonProperty("cprojecttaskid")
    public void setCprojecttaskid(String value) {
      this.cprojecttaskid = value;
    }

    /** Wire field cqualitylevelid. */
    @JsonProperty("cqualitylevelid")
    private String cqualitylevelid;

    /**
     * @return cqualitylevelid
     */
    @JsonProperty("cqualitylevelid")
    public String getCqualitylevelid() {
      return cqualitylevelid;
    }

    /**
     * @param value cqualitylevelid
     */
    @JsonProperty("cqualitylevelid")
    public void setCqualitylevelid(String value) {
      this.cqualitylevelid = value;
    }

    /** Wire field crececountryid. */
    @JsonProperty("crececountryid")
    private String crececountryid;

    /**
     * @return crececountryid
     */
    @JsonProperty("crececountryid")
    public String getCrececountryid() {
      return crececountryid;
    }

    /**
     * @param value crececountryid
     */
    @JsonProperty("crececountryid")
    public void setCrececountryid(String value) {
      this.crececountryid = value;
    }

    /** Wire field creporterid. */
    @JsonProperty("creporterid")
    private String creporterid;

    /**
     * @return creporterid
     */
    @JsonProperty("creporterid")
    public String getCreporterid() {
      return creporterid;
    }

    /**
     * @param value creporterid
     */
    @JsonProperty("creporterid")
    public void setCreporterid(String value) {
      this.creporterid = value;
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

    /** Wire field csendcountryid. */
    @JsonProperty("csendcountryid")
    private String csendcountryid;

    /**
     * @return csendcountryid
     */
    @JsonProperty("csendcountryid")
    public String getCsendcountryid() {
      return csendcountryid;
    }

    /**
     * @param value csendcountryid
     */
    @JsonProperty("csendcountryid")
    public void setCsendcountryid(String value) {
      this.csendcountryid = value;
    }

    /** Wire field csourcearrivebid. */
    @JsonProperty("csourcearrivebid")
    private String csourcearrivebid;

    /**
     * @return csourcearrivebid
     */
    @JsonProperty("csourcearrivebid")
    public String getCsourcearrivebid() {
      return csourcearrivebid;
    }

    /**
     * @param value csourcearrivebid
     */
    @JsonProperty("csourcearrivebid")
    public void setCsourcearrivebid(String value) {
      this.csourcearrivebid = value;
    }

    /** Wire field csourcearriveid. */
    @JsonProperty("csourcearriveid")
    private String csourcearriveid;

    /**
     * @return csourcearriveid
     */
    @JsonProperty("csourcearriveid")
    public String getCsourcearriveid() {
      return csourcearriveid;
    }

    /**
     * @param value csourcearriveid
     */
    @JsonProperty("csourcearriveid")
    public void setCsourcearriveid(String value) {
      this.csourcearriveid = value;
    }

    /** Wire field csourcetypecode. */
    @JsonProperty("csourcetypecode")
    private String csourcetypecode;

    /**
     * @return csourcetypecode
     */
    @JsonProperty("csourcetypecode")
    public String getCsourcetypecode() {
      return csourcetypecode;
    }

    /**
     * @param value csourcetypecode
     */
    @JsonProperty("csourcetypecode")
    public void setCsourcetypecode(String value) {
      this.csourcetypecode = value;
    }

    /** Wire field ctaxcountryid. */
    @JsonProperty("ctaxcountryid")
    private String ctaxcountryid;

    /**
     * @return ctaxcountryid
     */
    @JsonProperty("ctaxcountryid")
    public String getCtaxcountryid() {
      return ctaxcountryid;
    }

    /**
     * @param value ctaxcountryid
     */
    @JsonProperty("ctaxcountryid")
    public void setCtaxcountryid(String value) {
      this.ctaxcountryid = value;
    }

    /** Wire field cunitid. */
    @JsonProperty("cunitid")
    private String cunitid;

    /**
     * @return cunitid
     */
    @JsonProperty("cunitid")
    public String getCunitid() {
      return cunitid;
    }

    /**
     * @param value cunitid
     */
    @JsonProperty("cunitid")
    public void setCunitid(String value) {
      this.cunitid = value;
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

    /** Wire field dinvaliddate. */
    @JsonProperty("dinvaliddate")
    private String dinvaliddate;

    /**
     * @return dinvaliddate
     */
    @JsonProperty("dinvaliddate")
    public String getDinvaliddate() {
      return dinvaliddate;
    }

    /**
     * @param value dinvaliddate
     */
    @JsonProperty("dinvaliddate")
    public void setDinvaliddate(String value) {
      this.dinvaliddate = value;
    }

    /** Wire field dplanreceivedate. */
    @JsonProperty("dplanreceivedate")
    private String dplanreceivedate;

    /**
     * @return dplanreceivedate
     */
    @JsonProperty("dplanreceivedate")
    public String getDplanreceivedate() {
      return dplanreceivedate;
    }

    /**
     * @param value dplanreceivedate
     */
    @JsonProperty("dplanreceivedate")
    public void setDplanreceivedate(String value) {
      this.dplanreceivedate = value;
    }

    /** Wire field dproducedate. */
    @JsonProperty("dproducedate")
    private String dproducedate;

    /**
     * @return dproducedate
     */
    @JsonProperty("dproducedate")
    public String getDproducedate() {
      return dproducedate;
    }

    /**
     * @param value dproducedate
     */
    @JsonProperty("dproducedate")
    public void setDproducedate(String value) {
      this.dproducedate = value;
    }

    /** Wire field dreportdate. */
    @JsonProperty("dreportdate")
    private String dreportdate;

    /**
     * @return dreportdate
     */
    @JsonProperty("dreportdate")
    public String getDreportdate() {
      return dreportdate;
    }

    /**
     * @param value dreportdate
     */
    @JsonProperty("dreportdate")
    public void setDreportdate(String value) {
      this.dreportdate = value;
    }

    /** Wire field fbuysellflag. */
    @JsonProperty("fbuysellflag")
    private Integer fbuysellflag;

    /**
     * @return fbuysellflag
     */
    @JsonProperty("fbuysellflag")
    public Integer getFbuysellflag() {
      return fbuysellflag;
    }

    /**
     * @param value fbuysellflag
     */
    @JsonProperty("fbuysellflag")
    public void setFbuysellflag(Integer value) {
      this.fbuysellflag = value;
    }

    /** Wire field fproductclass. */
    @JsonProperty("fproductclass")
    private Integer fproductclass;

    /**
     * @return fproductclass
     */
    @JsonProperty("fproductclass")
    public Integer getFproductclass() {
      return fproductclass;
    }

    /**
     * @param value fproductclass
     */
    @JsonProperty("fproductclass")
    public void setFproductclass(Integer value) {
      this.fproductclass = value;
    }

    /** Wire field ftaxtypeflag. */
    @JsonProperty("ftaxtypeflag")
    private Integer ftaxtypeflag;

    /**
     * @return ftaxtypeflag
     */
    @JsonProperty("ftaxtypeflag")
    public Integer getFtaxtypeflag() {
      return ftaxtypeflag;
    }

    /**
     * @param value ftaxtypeflag
     */
    @JsonProperty("ftaxtypeflag")
    public void setFtaxtypeflag(Integer value) {
      this.ftaxtypeflag = value;
    }

    /** Wire field ivalidday. */
    @JsonProperty("ivalidday")
    private Integer ivalidday;

    /**
     * @return ivalidday
     */
    @JsonProperty("ivalidday")
    public Integer getIvalidday() {
      return ivalidday;
    }

    /**
     * @param value ivalidday
     */
    @JsonProperty("ivalidday")
    public void setIvalidday(Integer value) {
      this.ivalidday = value;
    }

    /** Wire field naccumbacknum. */
    @JsonProperty("naccumbacknum")
    private Double naccumbacknum;

    /**
     * @return naccumbacknum
     */
    @JsonProperty("naccumbacknum")
    public Double getNaccumbacknum() {
      return naccumbacknum;
    }

    /**
     * @param value naccumbacknum
     */
    @JsonProperty("naccumbacknum")
    public void setNaccumbacknum(Double value) {
      this.naccumbacknum = value;
    }

    /** Wire field naccumchecknum. */
    @JsonProperty("naccumchecknum")
    private Double naccumchecknum;

    /**
     * @return naccumchecknum
     */
    @JsonProperty("naccumchecknum")
    public Double getNaccumchecknum() {
      return naccumchecknum;
    }

    /**
     * @param value naccumchecknum
     */
    @JsonProperty("naccumchecknum")
    public void setNaccumchecknum(Double value) {
      this.naccumchecknum = value;
    }

    /** Wire field naccumletgoinnum. */
    @JsonProperty("naccumletgoinnum")
    private Double naccumletgoinnum;

    /**
     * @return naccumletgoinnum
     */
    @JsonProperty("naccumletgoinnum")
    public Double getNaccumletgoinnum() {
      return naccumletgoinnum;
    }

    /**
     * @param value naccumletgoinnum
     */
    @JsonProperty("naccumletgoinnum")
    public void setNaccumletgoinnum(Double value) {
      this.naccumletgoinnum = value;
    }

    /** Wire field naccumletgonum. */
    @JsonProperty("naccumletgonum")
    private Double naccumletgonum;

    /**
     * @return naccumletgonum
     */
    @JsonProperty("naccumletgonum")
    public Double getNaccumletgonum() {
      return naccumletgonum;
    }

    /**
     * @param value naccumletgonum
     */
    @JsonProperty("naccumletgonum")
    public void setNaccumletgonum(Double value) {
      this.naccumletgonum = value;
    }

    /** Wire field naccumreplnum. */
    @JsonProperty("naccumreplnum")
    private Double naccumreplnum;

    /**
     * @return naccumreplnum
     */
    @JsonProperty("naccumreplnum")
    public Double getNaccumreplnum() {
      return naccumreplnum;
    }

    /**
     * @param value naccumreplnum
     */
    @JsonProperty("naccumreplnum")
    public void setNaccumreplnum(Double value) {
      this.naccumreplnum = value;
    }

    /** Wire field naccumstorenum. */
    @JsonProperty("naccumstorenum")
    private Double naccumstorenum;

    /**
     * @return naccumstorenum
     */
    @JsonProperty("naccumstorenum")
    public Double getNaccumstorenum() {
      return naccumstorenum;
    }

    /**
     * @param value naccumstorenum
     */
    @JsonProperty("naccumstorenum")
    public void setNaccumstorenum(Double value) {
      this.naccumstorenum = value;
    }

    /** Wire field ncanarrivenum. */
    @JsonProperty("ncanarrivenum")
    private Double ncanarrivenum;

    /**
     * @return ncanarrivenum
     */
    @JsonProperty("ncanarrivenum")
    public Double getNcanarrivenum() {
      return ncanarrivenum;
    }

    /**
     * @param value ncanarrivenum
     */
    @JsonProperty("ncanarrivenum")
    public void setNcanarrivenum(Double value) {
      this.ncanarrivenum = value;
    }

    /** Wire field ncanreplnum. */
    @JsonProperty("ncanreplnum")
    private Double ncanreplnum;

    /**
     * @return ncanreplnum
     */
    @JsonProperty("ncanreplnum")
    public Double getNcanreplnum() {
      return ncanreplnum;
    }

    /**
     * @param value ncanreplnum
     */
    @JsonProperty("ncanreplnum")
    public void setNcanreplnum(Double value) {
      this.ncanreplnum = value;
    }

    /** Wire field ncanstorenum. */
    @JsonProperty("ncanstorenum")
    private Double ncanstorenum;

    /**
     * @return ncanstorenum
     */
    @JsonProperty("ncanstorenum")
    public Double getNcanstorenum() {
      return ncanstorenum;
    }

    /**
     * @param value ncanstorenum
     */
    @JsonProperty("ncanstorenum")
    public void setNcanstorenum(Double value) {
      this.ncanstorenum = value;
    }

    /** Wire field nchecknum. */
    @JsonProperty("nchecknum")
    private Double nchecknum;

    /**
     * @return nchecknum
     */
    @JsonProperty("nchecknum")
    public Double getNchecknum() {
      return nchecknum;
    }

    /**
     * @param value nchecknum
     */
    @JsonProperty("nchecknum")
    public void setNchecknum(Double value) {
      this.nchecknum = value;
    }

    /** Wire field nelignum. */
    @JsonProperty("nelignum")
    private Double nelignum;

    /**
     * @return nelignum
     */
    @JsonProperty("nelignum")
    public Double getNelignum() {
      return nelignum;
    }

    /**
     * @param value nelignum
     */
    @JsonProperty("nelignum")
    public void setNelignum(Double value) {
      this.nelignum = value;
    }

    /** Wire field nexchangerate. */
    @JsonProperty("nexchangerate")
    private Double nexchangerate;

    /**
     * @return nexchangerate
     */
    @JsonProperty("nexchangerate")
    public Double getNexchangerate() {
      return nexchangerate;
    }

    /**
     * @param value nexchangerate
     */
    @JsonProperty("nexchangerate")
    public void setNexchangerate(Double value) {
      this.nexchangerate = value;
    }

    /** Wire field nmny. */
    @JsonProperty("nmny")
    private Double nmny;

    /**
     * @return nmny
     */
    @JsonProperty("nmny")
    public Double getNmny() {
      return nmny;
    }

    /**
     * @param value nmny
     */
    @JsonProperty("nmny")
    public void setNmny(Double value) {
      this.nmny = value;
    }

    /** Wire field nnotelignum. */
    @JsonProperty("nnotelignum")
    private Double nnotelignum;

    /**
     * @return nnotelignum
     */
    @JsonProperty("nnotelignum")
    public Double getNnotelignum() {
      return nnotelignum;
    }

    /**
     * @param value nnotelignum
     */
    @JsonProperty("nnotelignum")
    public void setNnotelignum(Double value) {
      this.nnotelignum = value;
    }

    /** Wire field norigmny. */
    @JsonProperty("norigmny")
    private Double norigmny;

    /**
     * @return norigmny
     */
    @JsonProperty("norigmny")
    public Double getNorigmny() {
      return norigmny;
    }

    /**
     * @param value norigmny
     */
    @JsonProperty("norigmny")
    public void setNorigmny(Double value) {
      this.norigmny = value;
    }

    /** Wire field norigprice. */
    @JsonProperty("norigprice")
    private Double norigprice;

    /**
     * @return norigprice
     */
    @JsonProperty("norigprice")
    public Double getNorigprice() {
      return norigprice;
    }

    /**
     * @param value norigprice
     */
    @JsonProperty("norigprice")
    public void setNorigprice(Double value) {
      this.norigprice = value;
    }

    /** Wire field norigtaxmny. */
    @JsonProperty("norigtaxmny")
    private Double norigtaxmny;

    /**
     * @return norigtaxmny
     */
    @JsonProperty("norigtaxmny")
    public Double getNorigtaxmny() {
      return norigtaxmny;
    }

    /**
     * @param value norigtaxmny
     */
    @JsonProperty("norigtaxmny")
    public void setNorigtaxmny(Double value) {
      this.norigtaxmny = value;
    }

    /** Wire field norigtaxprice. */
    @JsonProperty("norigtaxprice")
    private Double norigtaxprice;

    /**
     * @return norigtaxprice
     */
    @JsonProperty("norigtaxprice")
    public Double getNorigtaxprice() {
      return norigtaxprice;
    }

    /**
     * @param value norigtaxprice
     */
    @JsonProperty("norigtaxprice")
    public void setNorigtaxprice(Double value) {
      this.norigtaxprice = value;
    }

    /** Wire field nplanastnum. */
    @JsonProperty("nplanastnum")
    private Double nplanastnum;

    /**
     * @return nplanastnum
     */
    @JsonProperty("nplanastnum")
    public Double getNplanastnum() {
      return nplanastnum;
    }

    /**
     * @param value nplanastnum
     */
    @JsonProperty("nplanastnum")
    public void setNplanastnum(Double value) {
      this.nplanastnum = value;
    }

    /** Wire field npresentastnum. */
    @JsonProperty("npresentastnum")
    private Double npresentastnum;

    /**
     * @return npresentastnum
     */
    @JsonProperty("npresentastnum")
    public Double getNpresentastnum() {
      return npresentastnum;
    }

    /**
     * @param value npresentastnum
     */
    @JsonProperty("npresentastnum")
    public void setNpresentastnum(Double value) {
      this.npresentastnum = value;
    }

    /** Wire field npresentnum. */
    @JsonProperty("npresentnum")
    private Double npresentnum;

    /**
     * @return npresentnum
     */
    @JsonProperty("npresentnum")
    public Double getNpresentnum() {
      return npresentnum;
    }

    /**
     * @param value npresentnum
     */
    @JsonProperty("npresentnum")
    public void setNpresentnum(Double value) {
      this.npresentnum = value;
    }

    /** Wire field nprice. */
    @JsonProperty("nprice")
    private Double nprice;

    /**
     * @return nprice
     */
    @JsonProperty("nprice")
    public Double getNprice() {
      return nprice;
    }

    /**
     * @param value nprice
     */
    @JsonProperty("nprice")
    public void setNprice(Double value) {
      this.nprice = value;
    }

    /** Wire field nsourcenum. */
    @JsonProperty("nsourcenum")
    private Double nsourcenum;

    /**
     * @return nsourcenum
     */
    @JsonProperty("nsourcenum")
    public Double getNsourcenum() {
      return nsourcenum;
    }

    /**
     * @param value nsourcenum
     */
    @JsonProperty("nsourcenum")
    public void setNsourcenum(Double value) {
      this.nsourcenum = value;
    }

    /** Wire field ntax. */
    @JsonProperty("ntax")
    private Double ntax;

    /**
     * @return ntax
     */
    @JsonProperty("ntax")
    public Double getNtax() {
      return ntax;
    }

    /**
     * @param value ntax
     */
    @JsonProperty("ntax")
    public void setNtax(Double value) {
      this.ntax = value;
    }

    /** Wire field ntaxmny. */
    @JsonProperty("ntaxmny")
    private Double ntaxmny;

    /**
     * @return ntaxmny
     */
    @JsonProperty("ntaxmny")
    public Double getNtaxmny() {
      return ntaxmny;
    }

    /**
     * @param value ntaxmny
     */
    @JsonProperty("ntaxmny")
    public void setNtaxmny(Double value) {
      this.ntaxmny = value;
    }

    /** Wire field ntaxprice. */
    @JsonProperty("ntaxprice")
    private Double ntaxprice;

    /**
     * @return ntaxprice
     */
    @JsonProperty("ntaxprice")
    public Double getNtaxprice() {
      return ntaxprice;
    }

    /**
     * @param value ntaxprice
     */
    @JsonProperty("ntaxprice")
    public void setNtaxprice(Double value) {
      this.ntaxprice = value;
    }

    /** Wire field ntaxrate. */
    @JsonProperty("ntaxrate")
    private Double ntaxrate;

    /**
     * @return ntaxrate
     */
    @JsonProperty("ntaxrate")
    public Double getNtaxrate() {
      return ntaxrate;
    }

    /**
     * @param value ntaxrate
     */
    @JsonProperty("ntaxrate")
    public void setNtaxrate(Double value) {
      this.ntaxrate = value;
    }

    /** Wire field nwastastnum. */
    @JsonProperty("nwastastnum")
    private Double nwastastnum;

    /**
     * @return nwastastnum
     */
    @JsonProperty("nwastastnum")
    public Double getNwastastnum() {
      return nwastastnum;
    }

    /**
     * @param value nwastastnum
     */
    @JsonProperty("nwastastnum")
    public void setNwastastnum(Double value) {
      this.nwastastnum = value;
    }

    /** Wire field nwastnum. */
    @JsonProperty("nwastnum")
    private Double nwastnum;

    /**
     * @return nwastnum
     */
    @JsonProperty("nwastnum")
    public Double getNwastnum() {
      return nwastnum;
    }

    /**
     * @param value nwastnum
     */
    @JsonProperty("nwastnum")
    public void setNwastnum(Double value) {
      this.nwastnum = value;
    }

    /** Wire field nwillelignum. */
    @JsonProperty("nwillelignum")
    private Double nwillelignum;

    /**
     * @return nwillelignum
     */
    @JsonProperty("nwillelignum")
    public Double getNwillelignum() {
      return nwillelignum;
    }

    /**
     * @param value nwillelignum
     */
    @JsonProperty("nwillelignum")
    public void setNwillelignum(Double value) {
      this.nwillelignum = value;
    }

    /** Wire field nwillnotelignum. */
    @JsonProperty("nwillnotelignum")
    private Double nwillnotelignum;

    /**
     * @return nwillnotelignum
     */
    @JsonProperty("nwillnotelignum")
    public Double getNwillnotelignum() {
      return nwillnotelignum;
    }

    /**
     * @param value nwillnotelignum
     */
    @JsonProperty("nwillnotelignum")
    public void setNwillnotelignum(Double value) {
      this.nwillnotelignum = value;
    }

    /** Wire field pk_apfinanceorg. */
    @JsonProperty("pk_apfinanceorg")
    private String pk_apfinanceorg;

    /**
     * @return pk_apfinanceorg
     */
    @JsonProperty("pk_apfinanceorg")
    public String getPk_apfinanceorg() {
      return pk_apfinanceorg;
    }

    /**
     * @param value pk_apfinanceorg
     */
    @JsonProperty("pk_apfinanceorg")
    public void setPk_apfinanceorg(String value) {
      this.pk_apfinanceorg = value;
    }

    /** Wire field pk_apfinanceorg_v. */
    @JsonProperty("pk_apfinanceorg_v")
    private String pk_apfinanceorg_v;

    /**
     * @return pk_apfinanceorg_v
     */
    @JsonProperty("pk_apfinanceorg_v")
    public String getPk_apfinanceorg_v() {
      return pk_apfinanceorg_v;
    }

    /**
     * @param value pk_apfinanceorg_v
     */
    @JsonProperty("pk_apfinanceorg_v")
    public void setPk_apfinanceorg_v(String value) {
      this.pk_apfinanceorg_v = value;
    }

    /** Wire field pk_apliabcenter. */
    @JsonProperty("pk_apliabcenter")
    private String pk_apliabcenter;

    /**
     * @return pk_apliabcenter
     */
    @JsonProperty("pk_apliabcenter")
    public String getPk_apliabcenter() {
      return pk_apliabcenter;
    }

    /**
     * @param value pk_apliabcenter
     */
    @JsonProperty("pk_apliabcenter")
    public void setPk_apliabcenter(String value) {
      this.pk_apliabcenter = value;
    }

    /** Wire field pk_apliabcenter_v. */
    @JsonProperty("pk_apliabcenter_v")
    private String pk_apliabcenter_v;

    /**
     * @return pk_apliabcenter_v
     */
    @JsonProperty("pk_apliabcenter_v")
    public String getPk_apliabcenter_v() {
      return pk_apliabcenter_v;
    }

    /**
     * @param value pk_apliabcenter_v
     */
    @JsonProperty("pk_apliabcenter_v")
    public void setPk_apliabcenter_v(String value) {
      this.pk_apliabcenter_v = value;
    }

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

    /** Wire field pk_arrliabcenter. */
    @JsonProperty("pk_arrliabcenter")
    private String pk_arrliabcenter;

    /**
     * @return pk_arrliabcenter
     */
    @JsonProperty("pk_arrliabcenter")
    public String getPk_arrliabcenter() {
      return pk_arrliabcenter;
    }

    /**
     * @param value pk_arrliabcenter
     */
    @JsonProperty("pk_arrliabcenter")
    public void setPk_arrliabcenter(String value) {
      this.pk_arrliabcenter = value;
    }

    /** Wire field pk_arrliabcenter_v. */
    @JsonProperty("pk_arrliabcenter_v")
    private String pk_arrliabcenter_v;

    /**
     * @return pk_arrliabcenter_v
     */
    @JsonProperty("pk_arrliabcenter_v")
    public String getPk_arrliabcenter_v() {
      return pk_arrliabcenter_v;
    }

    /**
     * @param value pk_arrliabcenter_v
     */
    @JsonProperty("pk_arrliabcenter_v")
    public void setPk_arrliabcenter_v(String value) {
      this.pk_arrliabcenter_v = value;
    }

    /** Wire field pk_batchcode. */
    @JsonProperty("pk_batchcode")
    private String pk_batchcode;

    /**
     * @return pk_batchcode
     */
    @JsonProperty("pk_batchcode")
    public String getPk_batchcode() {
      return pk_batchcode;
    }

    /**
     * @param value pk_batchcode
     */
    @JsonProperty("pk_batchcode")
    public void setPk_batchcode(String value) {
      this.pk_batchcode = value;
    }

    /** Wire field pk_checkdetail. */
    @JsonProperty("pk_checkdetail")
    private String pk_checkdetail;

    /**
     * @return pk_checkdetail
     */
    @JsonProperty("pk_checkdetail")
    public String getPk_checkdetail() {
      return pk_checkdetail;
    }

    /**
     * @param value pk_checkdetail
     */
    @JsonProperty("pk_checkdetail")
    public void setPk_checkdetail(String value) {
      this.pk_checkdetail = value;
    }

    /** Wire field pk_group. */
    @JsonProperty("pk_group")
    private String pk_group;

    /**
     * @return pk_group
     */
    @JsonProperty("pk_group")
    public String getPk_group() {
      return pk_group;
    }

    /**
     * @param value pk_group
     */
    @JsonProperty("pk_group")
    public void setPk_group(String value) {
      this.pk_group = value;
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

    /** Wire field pk_order_bb1. */
    @JsonProperty("pk_order_bb1")
    private String pk_order_bb1;

    /**
     * @return pk_order_bb1
     */
    @JsonProperty("pk_order_bb1")
    public String getPk_order_bb1() {
      return pk_order_bb1;
    }

    /**
     * @param value pk_order_bb1
     */
    @JsonProperty("pk_order_bb1")
    public void setPk_order_bb1(String value) {
      this.pk_order_bb1 = value;
    }

    /** Wire field pk_org. */
    @JsonProperty("pk_org")
    private String pk_org;

    /**
     * @return pk_org
     */
    @JsonProperty("pk_org")
    public String getPk_org() {
      return pk_org;
    }

    /**
     * @param value pk_org
     */
    @JsonProperty("pk_org")
    public void setPk_org(String value) {
      this.pk_org = value;
    }

    /** Wire field pk_org_v. */
    @JsonProperty("pk_org_v")
    private String pk_org_v;

    /**
     * @return pk_org_v
     */
    @JsonProperty("pk_org_v")
    public String getPk_org_v() {
      return pk_org_v;
    }

    /**
     * @param value pk_org_v
     */
    @JsonProperty("pk_org_v")
    public void setPk_org_v(String value) {
      this.pk_org_v = value;
    }

    /** Wire field pk_passbill. */
    @JsonProperty("pk_passbill")
    private String pk_passbill;

    /**
     * @return pk_passbill
     */
    @JsonProperty("pk_passbill")
    public String getPk_passbill() {
      return pk_passbill;
    }

    /**
     * @param value pk_passbill
     */
    @JsonProperty("pk_passbill")
    public void setPk_passbill(String value) {
      this.pk_passbill = value;
    }

    /** Wire field pk_passbill_b. */
    @JsonProperty("pk_passbill_b")
    private String pk_passbill_b;

    /**
     * @return pk_passbill_b
     */
    @JsonProperty("pk_passbill_b")
    public String getPk_passbill_b() {
      return pk_passbill_b;
    }

    /**
     * @param value pk_passbill_b
     */
    @JsonProperty("pk_passbill_b")
    public void setPk_passbill_b(String value) {
      this.pk_passbill_b = value;
    }

    /** Wire field pk_psfinanceorg. */
    @JsonProperty("pk_psfinanceorg")
    private String pk_psfinanceorg;

    /**
     * @return pk_psfinanceorg
     */
    @JsonProperty("pk_psfinanceorg")
    public String getPk_psfinanceorg() {
      return pk_psfinanceorg;
    }

    /**
     * @param value pk_psfinanceorg
     */
    @JsonProperty("pk_psfinanceorg")
    public void setPk_psfinanceorg(String value) {
      this.pk_psfinanceorg = value;
    }

    /** Wire field pk_psfinanceorg_v. */
    @JsonProperty("pk_psfinanceorg_v")
    private String pk_psfinanceorg_v;

    /**
     * @return pk_psfinanceorg_v
     */
    @JsonProperty("pk_psfinanceorg_v")
    public String getPk_psfinanceorg_v() {
      return pk_psfinanceorg_v;
    }

    /**
     * @param value pk_psfinanceorg_v
     */
    @JsonProperty("pk_psfinanceorg_v")
    public void setPk_psfinanceorg_v(String value) {
      this.pk_psfinanceorg_v = value;
    }

    /** Wire field pk_qccenter. */
    @JsonProperty("pk_qccenter")
    private String pk_qccenter;

    /**
     * @return pk_qccenter
     */
    @JsonProperty("pk_qccenter")
    public String getPk_qccenter() {
      return pk_qccenter;
    }

    /**
     * @param value pk_qccenter
     */
    @JsonProperty("pk_qccenter")
    public void setPk_qccenter(String value) {
      this.pk_qccenter = value;
    }

    /** Wire field pk_rack. */
    @JsonProperty("pk_rack")
    private String pk_rack;

    /**
     * @return pk_rack
     */
    @JsonProperty("pk_rack")
    public String getPk_rack() {
      return pk_rack;
    }

    /**
     * @param value pk_rack
     */
    @JsonProperty("pk_rack")
    public void setPk_rack(String value) {
      this.pk_rack = value;
    }

    /** Wire field pk_receivestore. */
    @JsonProperty("pk_receivestore")
    private String pk_receivestore;

    /**
     * @return pk_receivestore
     */
    @JsonProperty("pk_receivestore")
    public String getPk_receivestore() {
      return pk_receivestore;
    }

    /**
     * @param value pk_receivestore
     */
    @JsonProperty("pk_receivestore")
    public void setPk_receivestore(String value) {
      this.pk_receivestore = value;
    }

    /** Wire field pk_reqstoorg. */
    @JsonProperty("pk_reqstoorg")
    private String pk_reqstoorg;

    /**
     * @return pk_reqstoorg
     */
    @JsonProperty("pk_reqstoorg")
    public String getPk_reqstoorg() {
      return pk_reqstoorg;
    }

    /**
     * @param value pk_reqstoorg
     */
    @JsonProperty("pk_reqstoorg")
    public void setPk_reqstoorg(String value) {
      this.pk_reqstoorg = value;
    }

    /** Wire field pk_reqstoorg_v. */
    @JsonProperty("pk_reqstoorg_v")
    private String pk_reqstoorg_v;

    /**
     * @return pk_reqstoorg_v
     */
    @JsonProperty("pk_reqstoorg_v")
    public String getPk_reqstoorg_v() {
      return pk_reqstoorg_v;
    }

    /**
     * @param value pk_reqstoorg_v
     */
    @JsonProperty("pk_reqstoorg_v")
    public void setPk_reqstoorg_v(String value) {
      this.pk_reqstoorg_v = value;
    }

    /** Wire field pk_reqstore. */
    @JsonProperty("pk_reqstore")
    private String pk_reqstore;

    /**
     * @return pk_reqstore
     */
    @JsonProperty("pk_reqstore")
    public String getPk_reqstore() {
      return pk_reqstore;
    }

    /**
     * @param value pk_reqstore
     */
    @JsonProperty("pk_reqstore")
    public void setPk_reqstore(String value) {
      this.pk_reqstore = value;
    }

    /** Wire field pk_srcmaterial. */
    @JsonProperty("pk_srcmaterial")
    private String pk_srcmaterial;

    /**
     * @return pk_srcmaterial
     */
    @JsonProperty("pk_srcmaterial")
    public String getPk_srcmaterial() {
      return pk_srcmaterial;
    }

    /**
     * @param value pk_srcmaterial
     */
    @JsonProperty("pk_srcmaterial")
    public void setPk_srcmaterial(String value) {
      this.pk_srcmaterial = value;
    }

    /** Wire field sourcebts. */
    @JsonProperty("sourcebts")
    private String sourcebts;

    /**
     * @return sourcebts
     */
    @JsonProperty("sourcebts")
    public String getSourcebts() {
      return sourcebts;
    }

    /**
     * @param value sourcebts
     */
    @JsonProperty("sourcebts")
    public void setSourcebts(String value) {
      this.sourcebts = value;
    }

    /** Wire field sourcets. */
    @JsonProperty("sourcets")
    private String sourcets;

    /**
     * @return sourcets
     */
    @JsonProperty("sourcets")
    public String getSourcets() {
      return sourcets;
    }

    /**
     * @param value sourcets
     */
    @JsonProperty("sourcets")
    public void setSourcets(String value) {
      this.sourcets = value;
    }

    /** Wire field vbackreasonb. */
    @JsonProperty("vbackreasonb")
    private String vbackreasonb;

    /**
     * @return vbackreasonb
     */
    @JsonProperty("vbackreasonb")
    public String getVbackreasonb() {
      return vbackreasonb;
    }

    /**
     * @param value vbackreasonb
     */
    @JsonProperty("vbackreasonb")
    public void setVbackreasonb(String value) {
      this.vbackreasonb = value;
    }

    /** Wire field vbatchcode. */
    @JsonProperty("vbatchcode")
    private String vbatchcode;

    /**
     * @return vbatchcode
     */
    @JsonProperty("vbatchcode")
    public String getVbatchcode() {
      return vbatchcode;
    }

    /**
     * @param value vbatchcode
     */
    @JsonProperty("vbatchcode")
    public void setVbatchcode(String value) {
      this.vbatchcode = value;
    }

    /** Wire field vbdef1. */
    @JsonProperty("vbdef1")
    private String vbdef1;

    /**
     * @return vbdef1
     */
    @JsonProperty("vbdef1")
    public String getVbdef1() {
      return vbdef1;
    }

    /**
     * @param value vbdef1
     */
    @JsonProperty("vbdef1")
    public void setVbdef1(String value) {
      this.vbdef1 = value;
    }

    /** Wire field vbdef2. */
    @JsonProperty("vbdef2")
    private String vbdef2;

    /**
     * @return vbdef2
     */
    @JsonProperty("vbdef2")
    public String getVbdef2() {
      return vbdef2;
    }

    /**
     * @param value vbdef2
     */
    @JsonProperty("vbdef2")
    public void setVbdef2(String value) {
      this.vbdef2 = value;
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

    /** Wire field vbdef4. */
    @JsonProperty("vbdef4")
    private String vbdef4;

    /**
     * @return vbdef4
     */
    @JsonProperty("vbdef4")
    public String getVbdef4() {
      return vbdef4;
    }

    /**
     * @param value vbdef4
     */
    @JsonProperty("vbdef4")
    public void setVbdef4(String value) {
      this.vbdef4 = value;
    }

    /** Wire field vbdef5. */
    @JsonProperty("vbdef5")
    private String vbdef5;

    /**
     * @return vbdef5
     */
    @JsonProperty("vbdef5")
    public String getVbdef5() {
      return vbdef5;
    }

    /**
     * @param value vbdef5
     */
    @JsonProperty("vbdef5")
    public void setVbdef5(String value) {
      this.vbdef5 = value;
    }

    /** Wire field vbdef6. */
    @JsonProperty("vbdef6")
    private String vbdef6;

    /**
     * @return vbdef6
     */
    @JsonProperty("vbdef6")
    public String getVbdef6() {
      return vbdef6;
    }

    /**
     * @param value vbdef6
     */
    @JsonProperty("vbdef6")
    public void setVbdef6(String value) {
      this.vbdef6 = value;
    }

    /** Wire field vbdef7. */
    @JsonProperty("vbdef7")
    private String vbdef7;

    /**
     * @return vbdef7
     */
    @JsonProperty("vbdef7")
    public String getVbdef7() {
      return vbdef7;
    }

    /**
     * @param value vbdef7
     */
    @JsonProperty("vbdef7")
    public void setVbdef7(String value) {
      this.vbdef7 = value;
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

    /** Wire field vbdef9. */
    @JsonProperty("vbdef9")
    private String vbdef9;

    /**
     * @return vbdef9
     */
    @JsonProperty("vbdef9")
    public String getVbdef9() {
      return vbdef9;
    }

    /**
     * @param value vbdef9
     */
    @JsonProperty("vbdef9")
    public void setVbdef9(String value) {
      this.vbdef9 = value;
    }

    /** Wire field vbdef10. */
    @JsonProperty("vbdef10")
    private String vbdef10;

    /**
     * @return vbdef10
     */
    @JsonProperty("vbdef10")
    public String getVbdef10() {
      return vbdef10;
    }

    /**
     * @param value vbdef10
     */
    @JsonProperty("vbdef10")
    public void setVbdef10(String value) {
      this.vbdef10 = value;
    }

    /** Wire field vbdef11. */
    @JsonProperty("vbdef11")
    private String vbdef11;

    /**
     * @return vbdef11
     */
    @JsonProperty("vbdef11")
    public String getVbdef11() {
      return vbdef11;
    }

    /**
     * @param value vbdef11
     */
    @JsonProperty("vbdef11")
    public void setVbdef11(String value) {
      this.vbdef11 = value;
    }

    /** Wire field vbdef12. */
    @JsonProperty("vbdef12")
    private String vbdef12;

    /**
     * @return vbdef12
     */
    @JsonProperty("vbdef12")
    public String getVbdef12() {
      return vbdef12;
    }

    /**
     * @param value vbdef12
     */
    @JsonProperty("vbdef12")
    public void setVbdef12(String value) {
      this.vbdef12 = value;
    }

    /** Wire field vbdef13. */
    @JsonProperty("vbdef13")
    private String vbdef13;

    /**
     * @return vbdef13
     */
    @JsonProperty("vbdef13")
    public String getVbdef13() {
      return vbdef13;
    }

    /**
     * @param value vbdef13
     */
    @JsonProperty("vbdef13")
    public void setVbdef13(String value) {
      this.vbdef13 = value;
    }

    /** Wire field vbdef14. */
    @JsonProperty("vbdef14")
    private String vbdef14;

    /**
     * @return vbdef14
     */
    @JsonProperty("vbdef14")
    public String getVbdef14() {
      return vbdef14;
    }

    /**
     * @param value vbdef14
     */
    @JsonProperty("vbdef14")
    public void setVbdef14(String value) {
      this.vbdef14 = value;
    }

    /** Wire field vbdef15. */
    @JsonProperty("vbdef15")
    private String vbdef15;

    /**
     * @return vbdef15
     */
    @JsonProperty("vbdef15")
    public String getVbdef15() {
      return vbdef15;
    }

    /**
     * @param value vbdef15
     */
    @JsonProperty("vbdef15")
    public void setVbdef15(String value) {
      this.vbdef15 = value;
    }

    /** Wire field vbdef16. */
    @JsonProperty("vbdef16")
    private String vbdef16;

    /**
     * @return vbdef16
     */
    @JsonProperty("vbdef16")
    public String getVbdef16() {
      return vbdef16;
    }

    /**
     * @param value vbdef16
     */
    @JsonProperty("vbdef16")
    public void setVbdef16(String value) {
      this.vbdef16 = value;
    }

    /** Wire field vbdef17. */
    @JsonProperty("vbdef17")
    private String vbdef17;

    /**
     * @return vbdef17
     */
    @JsonProperty("vbdef17")
    public String getVbdef17() {
      return vbdef17;
    }

    /**
     * @param value vbdef17
     */
    @JsonProperty("vbdef17")
    public void setVbdef17(String value) {
      this.vbdef17 = value;
    }

    /** Wire field vbdef18. */
    @JsonProperty("vbdef18")
    private String vbdef18;

    /**
     * @return vbdef18
     */
    @JsonProperty("vbdef18")
    public String getVbdef18() {
      return vbdef18;
    }

    /**
     * @param value vbdef18
     */
    @JsonProperty("vbdef18")
    public void setVbdef18(String value) {
      this.vbdef18 = value;
    }

    /** Wire field vbdef19. */
    @JsonProperty("vbdef19")
    private String vbdef19;

    /**
     * @return vbdef19
     */
    @JsonProperty("vbdef19")
    public String getVbdef19() {
      return vbdef19;
    }

    /**
     * @param value vbdef19
     */
    @JsonProperty("vbdef19")
    public void setVbdef19(String value) {
      this.vbdef19 = value;
    }

    /** Wire field vbdef20. */
    @JsonProperty("vbdef20")
    private String vbdef20;

    /**
     * @return vbdef20
     */
    @JsonProperty("vbdef20")
    public String getVbdef20() {
      return vbdef20;
    }

    /**
     * @param value vbdef20
     */
    @JsonProperty("vbdef20")
    public void setVbdef20(String value) {
      this.vbdef20 = value;
    }

    /** Wire field vchangerate. */
    @JsonProperty("vchangerate")
    private String vchangerate;

    /**
     * @return vchangerate
     */
    @JsonProperty("vchangerate")
    public String getVchangerate() {
      return vchangerate;
    }

    /**
     * @param value vchangerate
     */
    @JsonProperty("vchangerate")
    public void setVchangerate(String value) {
      this.vchangerate = value;
    }

    /** Wire field vfirstcode. */
    @JsonProperty("vfirstcode")
    private String vfirstcode;

    /**
     * @return vfirstcode
     */
    @JsonProperty("vfirstcode")
    public String getVfirstcode() {
      return vfirstcode;
    }

    /**
     * @param value vfirstcode
     */
    @JsonProperty("vfirstcode")
    public void setVfirstcode(String value) {
      this.vfirstcode = value;
    }

    /** Wire field vfirstrowno. */
    @JsonProperty("vfirstrowno")
    private String vfirstrowno;

    /**
     * @return vfirstrowno
     */
    @JsonProperty("vfirstrowno")
    public String getVfirstrowno() {
      return vfirstrowno;
    }

    /**
     * @param value vfirstrowno
     */
    @JsonProperty("vfirstrowno")
    public void setVfirstrowno(String value) {
      this.vfirstrowno = value;
    }

    /** Wire field vfirsttrantype. */
    @JsonProperty("vfirsttrantype")
    private String vfirsttrantype;

    /**
     * @return vfirsttrantype
     */
    @JsonProperty("vfirsttrantype")
    public String getVfirsttrantype() {
      return vfirsttrantype;
    }

    /**
     * @param value vfirsttrantype
     */
    @JsonProperty("vfirsttrantype")
    public void setVfirsttrantype(String value) {
      this.vfirsttrantype = value;
    }

    /** Wire field vfree1. */
    @JsonProperty("vfree1")
    private String vfree1;

    /**
     * @return vfree1
     */
    @JsonProperty("vfree1")
    public String getVfree1() {
      return vfree1;
    }

    /**
     * @param value vfree1
     */
    @JsonProperty("vfree1")
    public void setVfree1(String value) {
      this.vfree1 = value;
    }

    /** Wire field vfree2. */
    @JsonProperty("vfree2")
    private String vfree2;

    /**
     * @return vfree2
     */
    @JsonProperty("vfree2")
    public String getVfree2() {
      return vfree2;
    }

    /**
     * @param value vfree2
     */
    @JsonProperty("vfree2")
    public void setVfree2(String value) {
      this.vfree2 = value;
    }

    /** Wire field vfree3. */
    @JsonProperty("vfree3")
    private String vfree3;

    /**
     * @return vfree3
     */
    @JsonProperty("vfree3")
    public String getVfree3() {
      return vfree3;
    }

    /**
     * @param value vfree3
     */
    @JsonProperty("vfree3")
    public void setVfree3(String value) {
      this.vfree3 = value;
    }

    /** Wire field vfree4. */
    @JsonProperty("vfree4")
    private String vfree4;

    /**
     * @return vfree4
     */
    @JsonProperty("vfree4")
    public String getVfree4() {
      return vfree4;
    }

    /**
     * @param value vfree4
     */
    @JsonProperty("vfree4")
    public void setVfree4(String value) {
      this.vfree4 = value;
    }

    /** Wire field vfree5. */
    @JsonProperty("vfree5")
    private String vfree5;

    /**
     * @return vfree5
     */
    @JsonProperty("vfree5")
    public String getVfree5() {
      return vfree5;
    }

    /**
     * @param value vfree5
     */
    @JsonProperty("vfree5")
    public void setVfree5(String value) {
      this.vfree5 = value;
    }

    /** Wire field vfree6. */
    @JsonProperty("vfree6")
    private String vfree6;

    /**
     * @return vfree6
     */
    @JsonProperty("vfree6")
    public String getVfree6() {
      return vfree6;
    }

    /**
     * @param value vfree6
     */
    @JsonProperty("vfree6")
    public void setVfree6(String value) {
      this.vfree6 = value;
    }

    /** Wire field vfree7. */
    @JsonProperty("vfree7")
    private String vfree7;

    /**
     * @return vfree7
     */
    @JsonProperty("vfree7")
    public String getVfree7() {
      return vfree7;
    }

    /**
     * @param value vfree7
     */
    @JsonProperty("vfree7")
    public void setVfree7(String value) {
      this.vfree7 = value;
    }

    /** Wire field vfree8. */
    @JsonProperty("vfree8")
    private String vfree8;

    /**
     * @return vfree8
     */
    @JsonProperty("vfree8")
    public String getVfree8() {
      return vfree8;
    }

    /**
     * @param value vfree8
     */
    @JsonProperty("vfree8")
    public void setVfree8(String value) {
      this.vfree8 = value;
    }

    /** Wire field vfree9. */
    @JsonProperty("vfree9")
    private String vfree9;

    /**
     * @return vfree9
     */
    @JsonProperty("vfree9")
    public String getVfree9() {
      return vfree9;
    }

    /**
     * @param value vfree9
     */
    @JsonProperty("vfree9")
    public void setVfree9(String value) {
      this.vfree9 = value;
    }

    /** Wire field vfree10. */
    @JsonProperty("vfree10")
    private String vfree10;

    /**
     * @return vfree10
     */
    @JsonProperty("vfree10")
    public String getVfree10() {
      return vfree10;
    }

    /**
     * @param value vfree10
     */
    @JsonProperty("vfree10")
    public void setVfree10(String value) {
      this.vfree10 = value;
    }

    /** Wire field vmemob. */
    @JsonProperty("vmemob")
    private String vmemob;

    /**
     * @return vmemob
     */
    @JsonProperty("vmemob")
    public String getVmemob() {
      return vmemob;
    }

    /**
     * @param value vmemob
     */
    @JsonProperty("vmemob")
    public void setVmemob(String value) {
      this.vmemob = value;
    }

    /** Wire field vpassbillcode. */
    @JsonProperty("vpassbillcode")
    private String vpassbillcode;

    /**
     * @return vpassbillcode
     */
    @JsonProperty("vpassbillcode")
    public String getVpassbillcode() {
      return vpassbillcode;
    }

    /**
     * @param value vpassbillcode
     */
    @JsonProperty("vpassbillcode")
    public void setVpassbillcode(String value) {
      this.vpassbillcode = value;
    }

    /** Wire field vprodbatchcode. */
    @JsonProperty("vprodbatchcode")
    private String vprodbatchcode;

    /**
     * @return vprodbatchcode
     */
    @JsonProperty("vprodbatchcode")
    public String getVprodbatchcode() {
      return vprodbatchcode;
    }

    /**
     * @param value vprodbatchcode
     */
    @JsonProperty("vprodbatchcode")
    public void setVprodbatchcode(String value) {
      this.vprodbatchcode = value;
    }

    /** Wire field vsourcecode. */
    @JsonProperty("vsourcecode")
    private String vsourcecode;

    /**
     * @return vsourcecode
     */
    @JsonProperty("vsourcecode")
    public String getVsourcecode() {
      return vsourcecode;
    }

    /**
     * @param value vsourcecode
     */
    @JsonProperty("vsourcecode")
    public void setVsourcecode(String value) {
      this.vsourcecode = value;
    }

    /** Wire field vsourcerowno. */
    @JsonProperty("vsourcerowno")
    private String vsourcerowno;

    /**
     * @return vsourcerowno
     */
    @JsonProperty("vsourcerowno")
    public String getVsourcerowno() {
      return vsourcerowno;
    }

    /**
     * @param value vsourcerowno
     */
    @JsonProperty("vsourcerowno")
    public void setVsourcerowno(String value) {
      this.vsourcerowno = value;
    }

    /** Wire field vsourcetrantype. */
    @JsonProperty("vsourcetrantype")
    private String vsourcetrantype;

    /**
     * @return vsourcetrantype
     */
    @JsonProperty("vsourcetrantype")
    public String getVsourcetrantype() {
      return vsourcetrantype;
    }

    /**
     * @param value vsourcetrantype
     */
    @JsonProperty("vsourcetrantype")
    public void setVsourcetrantype(String value) {
      this.vsourcetrantype = value;
    }
  }
}
