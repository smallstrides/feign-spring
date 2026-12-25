package cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model;

import cn.smallstrides.feign.spring.bip.BipResponseMetadata;
import cn.smallstrides.feign.spring.bip.supplychain.model.CodeInfoResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import java.util.Map;

/**
 * Wire model for PutIntoStorageQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStorageQueryBipResponse extends BipResponseMetadata {
  /** Wire field pu.po_arriveorder. */
  @JsonProperty("pu.po_arriveorder")
  private PoArriveOrder poArriveOrder;

  /**
   * @return pu.po_arriveorder
   */
  @JsonProperty("pu.po_arriveorder")
  public PoArriveOrder getPoArriveOrder() {
    return poArriveOrder;
  }

  /**
   * @param value pu.po_arriveorder
   */
  @JsonProperty("pu.po_arriveorder")
  public void setPoArriveOrder(PoArriveOrder value) {
    this.poArriveOrder = value;
  }

  /** Wire field pu.po_arriveorder_b. */
  @JsonProperty("pu.po_arriveorder_b")
  private List<PoArriveOrderB> poArriveOrderBList;

  /**
   * @return pu.po_arriveorder_b
   */
  @JsonProperty("pu.po_arriveorder_b")
  public List<PoArriveOrderB> getPoArriveOrderBList() {
    return poArriveOrderBList;
  }

  /**
   * @param value pu.po_arriveorder_b
   */
  @JsonProperty("pu.po_arriveorder_b")
  public void setPoArriveOrderBList(List<PoArriveOrderB> value) {
    this.poArriveOrderBList = value;
  }

  /** Wire field expendParametersByYulian001. */
  @JsonProperty("expendParametersByYulian001")
  private Map<String, JsonNode> expendParametersByYulian001;

  /**
   * @return expendParametersByYulian001
   */
  @JsonProperty("expendParametersByYulian001")
  public Map<String, JsonNode> getExpendParametersByYulian001() {
    return expendParametersByYulian001;
  }

  /**
   * @param value expendParametersByYulian001
   */
  @JsonProperty("expendParametersByYulian001")
  public void setExpendParametersByYulian001(Map<String, JsonNode> value) {
    this.expendParametersByYulian001 = value;
  }

  /**
   * Wire model for PoArriveOrder.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PoArriveOrder {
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

    /** Wire field bisback. */
    @JsonProperty("bisback")
    private String bisback;

    /**
     * @return bisback
     */
    @JsonProperty("bisback")
    public String getBisback() {
      return bisback;
    }

    /**
     * @param value bisback
     */
    @JsonProperty("bisback")
    public void setBisback(String value) {
      this.bisback = value;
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

    /** Wire field pk_dept_v. */
    @JsonProperty("pk_dept_v")
    private CodeInfoResponse pk_dept_v;

    /**
     * @return pk_dept_v
     */
    @JsonProperty("pk_dept_v")
    public CodeInfoResponse getPk_dept_v() {
      return pk_dept_v;
    }

    /**
     * @param value pk_dept_v
     */
    @JsonProperty("pk_dept_v")
    public void setPk_dept_v(CodeInfoResponse value) {
      this.pk_dept_v = value;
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

    /** Wire field bpublish. */
    @JsonProperty("bpublish")
    private String bpublish;

    /**
     * @return bpublish
     */
    @JsonProperty("bpublish")
    public String getBpublish() {
      return bpublish;
    }

    /**
     * @param value bpublish
     */
    @JsonProperty("bpublish")
    public void setBpublish(String value) {
      this.bpublish = value;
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

    /** Wire field ts. */
    @JsonProperty("ts")
    private String ts;

    /**
     * @return ts
     */
    @JsonProperty("ts")
    public String getTs() {
      return ts;
    }

    /**
     * @param value ts
     */
    @JsonProperty("ts")
    public void setTs(String value) {
      this.ts = value;
    }

    /** Wire field pk_group. */
    @JsonProperty("pk_group")
    private CodeInfoResponse pk_group;

    /**
     * @return pk_group
     */
    @JsonProperty("pk_group")
    public CodeInfoResponse getPk_group() {
      return pk_group;
    }

    /**
     * @param value pk_group
     */
    @JsonProperty("pk_group")
    public void setPk_group(CodeInfoResponse value) {
      this.pk_group = value;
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

    /** Wire field fbillstatus. */
    @JsonProperty("fbillstatus")
    private String fbillstatus;

    /**
     * @return fbillstatus
     */
    @JsonProperty("fbillstatus")
    public String getFbillstatus() {
      return fbillstatus;
    }

    /**
     * @param value fbillstatus
     */
    @JsonProperty("fbillstatus")
    public void setFbillstatus(String value) {
      this.fbillstatus = value;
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

    /** Wire field pk_supplier_v. */
    @JsonProperty("pk_supplier_v")
    private CodeInfoResponse pk_supplier_v;

    /**
     * @return pk_supplier_v
     */
    @JsonProperty("pk_supplier_v")
    public CodeInfoResponse getPk_supplier_v() {
      return pk_supplier_v;
    }

    /**
     * @param value pk_supplier_v
     */
    @JsonProperty("pk_supplier_v")
    public void setPk_supplier_v(CodeInfoResponse value) {
      this.pk_supplier_v = value;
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

    /** Wire field pk_org_v. */
    @JsonProperty("pk_org_v")
    private CodeInfoResponse pk_org_v;

    /**
     * @return pk_org_v
     */
    @JsonProperty("pk_org_v")
    public CodeInfoResponse getPk_org_v() {
      return pk_org_v;
    }

    /**
     * @param value pk_org_v
     */
    @JsonProperty("pk_org_v")
    public void setPk_org_v(CodeInfoResponse value) {
      this.pk_org_v = value;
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

    /** Wire field pk_purchaseorg_v. */
    @JsonProperty("pk_purchaseorg_v")
    private CodeInfoResponse pk_purchaseorg_v;

    /**
     * @return pk_purchaseorg_v
     */
    @JsonProperty("pk_purchaseorg_v")
    public CodeInfoResponse getPk_purchaseorg_v() {
      return pk_purchaseorg_v;
    }

    /**
     * @param value pk_purchaseorg_v
     */
    @JsonProperty("pk_purchaseorg_v")
    public void setPk_purchaseorg_v(CodeInfoResponse value) {
      this.pk_purchaseorg_v = value;
    }
  }

  /**
   * Wire model for PoArriveOrderB.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PoArriveOrderB {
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

    /** Wire field ccurrencyid. */
    @JsonProperty("ccurrencyid")
    private CodeInfoResponse ccurrencyid;

    /**
     * @return ccurrencyid
     */
    @JsonProperty("ccurrencyid")
    public CodeInfoResponse getCcurrencyid() {
      return ccurrencyid;
    }

    /**
     * @param value ccurrencyid
     */
    @JsonProperty("ccurrencyid")
    public void setCcurrencyid(CodeInfoResponse value) {
      this.ccurrencyid = value;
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

    /** Wire field ftaxtypeflag. */
    @JsonProperty("ftaxtypeflag")
    private int ftaxtypeflag;

    /**
     * @return ftaxtypeflag
     */
    @JsonProperty("ftaxtypeflag")
    public int getFtaxtypeflag() {
      return ftaxtypeflag;
    }

    /**
     * @param value ftaxtypeflag
     */
    @JsonProperty("ftaxtypeflag")
    public void setFtaxtypeflag(int value) {
      this.ftaxtypeflag = value;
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

    /** Wire field bletgostate. */
    @JsonProperty("bletgostate")
    private String bletgostate;

    /**
     * @return bletgostate
     */
    @JsonProperty("bletgostate")
    public String getBletgostate() {
      return bletgostate;
    }

    /**
     * @param value bletgostate
     */
    @JsonProperty("bletgostate")
    public void setBletgostate(String value) {
      this.bletgostate = value;
    }

    /** Wire field bfaflag. */
    @JsonProperty("bfaflag")
    private String bfaflag;

    /**
     * @return bfaflag
     */
    @JsonProperty("bfaflag")
    public String getBfaflag() {
      return bfaflag;
    }

    /**
     * @param value bfaflag
     */
    @JsonProperty("bfaflag")
    public void setBfaflag(String value) {
      this.bfaflag = value;
    }

    /** Wire field bpresentsource. */
    @JsonProperty("bpresentsource")
    private String bpresentsource;

    /**
     * @return bpresentsource
     */
    @JsonProperty("bpresentsource")
    public String getBpresentsource() {
      return bpresentsource;
    }

    /**
     * @param value bpresentsource
     */
    @JsonProperty("bpresentsource")
    public void setBpresentsource(String value) {
      this.bpresentsource = value;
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

    /** Wire field ts. */
    @JsonProperty("ts")
    private String ts;

    /**
     * @return ts
     */
    @JsonProperty("ts")
    public String getTs() {
      return ts;
    }

    /**
     * @param value ts
     */
    @JsonProperty("ts")
    public void setTs(String value) {
      this.ts = value;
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

    /** Wire field pk_apfinanceorg. */
    @JsonProperty("pk_apfinanceorg")
    private CodeInfoResponse pk_apfinanceorg;

    /**
     * @return pk_apfinanceorg
     */
    @JsonProperty("pk_apfinanceorg")
    public CodeInfoResponse getPk_apfinanceorg() {
      return pk_apfinanceorg;
    }

    /**
     * @param value pk_apfinanceorg
     */
    @JsonProperty("pk_apfinanceorg")
    public void setPk_apfinanceorg(CodeInfoResponse value) {
      this.pk_apfinanceorg = value;
    }

    /** Wire field bbackreforder. */
    @JsonProperty("bbackreforder")
    private String bbackreforder;

    /**
     * @return bbackreforder
     */
    @JsonProperty("bbackreforder")
    public String getBbackreforder() {
      return bbackreforder;
    }

    /**
     * @param value bbackreforder
     */
    @JsonProperty("bbackreforder")
    public void setBbackreforder(String value) {
      this.bbackreforder = value;
    }

    /** Wire field pk_srcmaterial. */
    @JsonProperty("pk_srcmaterial")
    private CodeInfoResponse pk_srcmaterial;

    /**
     * @return pk_srcmaterial
     */
    @JsonProperty("pk_srcmaterial")
    public CodeInfoResponse getPk_srcmaterial() {
      return pk_srcmaterial;
    }

    /**
     * @param value pk_srcmaterial
     */
    @JsonProperty("pk_srcmaterial")
    public void setPk_srcmaterial(CodeInfoResponse value) {
      this.pk_srcmaterial = value;
    }

    /** Wire field nnotelignum. */
    @JsonProperty("nnotelignum")
    private String nnotelignum;

    /**
     * @return nnotelignum
     */
    @JsonProperty("nnotelignum")
    public String getNnotelignum() {
      return nnotelignum;
    }

    /**
     * @param value nnotelignum
     */
    @JsonProperty("nnotelignum")
    public void setNnotelignum(String value) {
      this.nnotelignum = value;
    }

    /** Wire field naccumchecknum. */
    @JsonProperty("naccumchecknum")
    private String naccumchecknum;

    /**
     * @return naccumchecknum
     */
    @JsonProperty("naccumchecknum")
    public String getNaccumchecknum() {
      return naccumchecknum;
    }

    /**
     * @param value naccumchecknum
     */
    @JsonProperty("naccumchecknum")
    public void setNaccumchecknum(String value) {
      this.naccumchecknum = value;
    }

    /** Wire field pk_receivestore. */
    @JsonProperty("pk_receivestore")
    private CodeInfoResponse pk_receivestore;

    /**
     * @return pk_receivestore
     */
    @JsonProperty("pk_receivestore")
    public CodeInfoResponse getPk_receivestore() {
      return pk_receivestore;
    }

    /**
     * @param value pk_receivestore
     */
    @JsonProperty("pk_receivestore")
    public void setPk_receivestore(CodeInfoResponse value) {
      this.pk_receivestore = value;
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

    /** Wire field nelignum. */
    @JsonProperty("nelignum")
    private String nelignum;

    /**
     * @return nelignum
     */
    @JsonProperty("nelignum")
    public String getNelignum() {
      return nelignum;
    }

    /**
     * @param value nelignum
     */
    @JsonProperty("nelignum")
    public void setNelignum(String value) {
      this.nelignum = value;
    }

    /** Wire field norigprice. */
    @JsonProperty("norigprice")
    private String norigprice;

    /**
     * @return norigprice
     */
    @JsonProperty("norigprice")
    public String getNorigprice() {
      return norigprice;
    }

    /**
     * @param value norigprice
     */
    @JsonProperty("norigprice")
    public void setNorigprice(String value) {
      this.norigprice = value;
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

    /** Wire field naccumstorenum. */
    @JsonProperty("naccumstorenum")
    private String naccumstorenum;

    /**
     * @return naccumstorenum
     */
    @JsonProperty("naccumstorenum")
    public String getNaccumstorenum() {
      return naccumstorenum;
    }

    /**
     * @param value naccumstorenum
     */
    @JsonProperty("naccumstorenum")
    public void setNaccumstorenum(String value) {
      this.naccumstorenum = value;
    }

    /** Wire field ctaxcountryid. */
    @JsonProperty("ctaxcountryid")
    private CodeInfoResponse ctaxcountryid;

    /**
     * @return ctaxcountryid
     */
    @JsonProperty("ctaxcountryid")
    public CodeInfoResponse getCtaxcountryid() {
      return ctaxcountryid;
    }

    /**
     * @param value ctaxcountryid
     */
    @JsonProperty("ctaxcountryid")
    public void setCtaxcountryid(CodeInfoResponse value) {
      this.ctaxcountryid = value;
    }

    /** Wire field bpresent. */
    @JsonProperty("bpresent")
    private String bpresent;

    /**
     * @return bpresent
     */
    @JsonProperty("bpresent")
    public String getBpresent() {
      return bpresent;
    }

    /**
     * @param value bpresent
     */
    @JsonProperty("bpresent")
    public void setBpresent(String value) {
      this.bpresent = value;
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

    /** Wire field castunitid. */
    @JsonProperty("castunitid")
    private CodeInfoResponse castunitid;

    /**
     * @return castunitid
     */
    @JsonProperty("castunitid")
    public CodeInfoResponse getCastunitid() {
      return castunitid;
    }

    /**
     * @param value castunitid
     */
    @JsonProperty("castunitid")
    public void setCastunitid(CodeInfoResponse value) {
      this.castunitid = value;
    }

    /** Wire field pk_apfinanceorg_v. */
    @JsonProperty("pk_apfinanceorg_v")
    private CodeInfoResponse pk_apfinanceorg_v;

    /**
     * @return pk_apfinanceorg_v
     */
    @JsonProperty("pk_apfinanceorg_v")
    public CodeInfoResponse getPk_apfinanceorg_v() {
      return pk_apfinanceorg_v;
    }

    /**
     * @param value pk_apfinanceorg_v
     */
    @JsonProperty("pk_apfinanceorg_v")
    public void setPk_apfinanceorg_v(CodeInfoResponse value) {
      this.pk_apfinanceorg_v = value;
    }

    /** Wire field cunitid. */
    @JsonProperty("cunitid")
    private CodeInfoResponse cunitid;

    /**
     * @return cunitid
     */
    @JsonProperty("cunitid")
    public CodeInfoResponse getCunitid() {
      return cunitid;
    }

    /**
     * @param value cunitid
     */
    @JsonProperty("cunitid")
    public void setCunitid(CodeInfoResponse value) {
      this.cunitid = value;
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

    /** Wire field pk_reqstoorg_v. */
    @JsonProperty("pk_reqstoorg_v")
    private CodeInfoResponse pk_reqstoorg_v;

    /**
     * @return pk_reqstoorg_v
     */
    @JsonProperty("pk_reqstoorg_v")
    public CodeInfoResponse getPk_reqstoorg_v() {
      return pk_reqstoorg_v;
    }

    /**
     * @param value pk_reqstoorg_v
     */
    @JsonProperty("pk_reqstoorg_v")
    public void setPk_reqstoorg_v(CodeInfoResponse value) {
      this.pk_reqstoorg_v = value;
    }

    /** Wire field ntaxmny. */
    @JsonProperty("ntaxmny")
    private String ntaxmny;

    /**
     * @return ntaxmny
     */
    @JsonProperty("ntaxmny")
    public String getNtaxmny() {
      return ntaxmny;
    }

    /**
     * @param value ntaxmny
     */
    @JsonProperty("ntaxmny")
    public void setNtaxmny(String value) {
      this.ntaxmny = value;
    }

    /** Wire field ntaxprice. */
    @JsonProperty("ntaxprice")
    private String ntaxprice;

    /**
     * @return ntaxprice
     */
    @JsonProperty("ntaxprice")
    public String getNtaxprice() {
      return ntaxprice;
    }

    /**
     * @param value ntaxprice
     */
    @JsonProperty("ntaxprice")
    public void setNtaxprice(String value) {
      this.ntaxprice = value;
    }

    /** Wire field crececountryid. */
    @JsonProperty("crececountryid")
    private CodeInfoResponse crececountryid;

    /**
     * @return crececountryid
     */
    @JsonProperty("crececountryid")
    public CodeInfoResponse getCrececountryid() {
      return crececountryid;
    }

    /**
     * @param value crececountryid
     */
    @JsonProperty("crececountryid")
    public void setCrececountryid(CodeInfoResponse value) {
      this.crececountryid = value;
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

    /** Wire field corigcurrencyid. */
    @JsonProperty("corigcurrencyid")
    private CodeInfoResponse corigcurrencyid;

    /**
     * @return corigcurrencyid
     */
    @JsonProperty("corigcurrencyid")
    public CodeInfoResponse getCorigcurrencyid() {
      return corigcurrencyid;
    }

    /**
     * @param value corigcurrencyid
     */
    @JsonProperty("corigcurrencyid")
    public void setCorigcurrencyid(CodeInfoResponse value) {
      this.corigcurrencyid = value;
    }

    /** Wire field nexchangerate. */
    @JsonProperty("nexchangerate")
    private String nexchangerate;

    /**
     * @return nexchangerate
     */
    @JsonProperty("nexchangerate")
    public String getNexchangerate() {
      return nexchangerate;
    }

    /**
     * @param value nexchangerate
     */
    @JsonProperty("nexchangerate")
    public void setNexchangerate(String value) {
      this.nexchangerate = value;
    }

    /** Wire field csendcountryid. */
    @JsonProperty("csendcountryid")
    private CodeInfoResponse csendcountryid;

    /**
     * @return csendcountryid
     */
    @JsonProperty("csendcountryid")
    public CodeInfoResponse getCsendcountryid() {
      return csendcountryid;
    }

    /**
     * @param value csendcountryid
     */
    @JsonProperty("csendcountryid")
    public void setCsendcountryid(CodeInfoResponse value) {
      this.csendcountryid = value;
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

    /** Wire field btransasset. */
    @JsonProperty("btransasset")
    private String btransasset;

    /**
     * @return btransasset
     */
    @JsonProperty("btransasset")
    public String getBtransasset() {
      return btransasset;
    }

    /**
     * @param value btransasset
     */
    @JsonProperty("btransasset")
    public void setBtransasset(String value) {
      this.btransasset = value;
    }

    /** Wire field pk_group. */
    @JsonProperty("pk_group")
    private CodeInfoResponse pk_group;

    /**
     * @return pk_group
     */
    @JsonProperty("pk_group")
    public CodeInfoResponse getPk_group() {
      return pk_group;
    }

    /**
     * @param value pk_group
     */
    @JsonProperty("pk_group")
    public void setPk_group(CodeInfoResponse value) {
      this.pk_group = value;
    }

    /** Wire field pk_reqstoorg. */
    @JsonProperty("pk_reqstoorg")
    private CodeInfoResponse pk_reqstoorg;

    /**
     * @return pk_reqstoorg
     */
    @JsonProperty("pk_reqstoorg")
    public CodeInfoResponse getPk_reqstoorg() {
      return pk_reqstoorg;
    }

    /**
     * @param value pk_reqstoorg
     */
    @JsonProperty("pk_reqstoorg")
    public void setPk_reqstoorg(CodeInfoResponse value) {
      this.pk_reqstoorg = value;
    }

    /** Wire field nplanastnum. */
    @JsonProperty("nplanastnum")
    private String nplanastnum;

    /**
     * @return nplanastnum
     */
    @JsonProperty("nplanastnum")
    public String getNplanastnum() {
      return nplanastnum;
    }

    /**
     * @param value nplanastnum
     */
    @JsonProperty("nplanastnum")
    public void setNplanastnum(String value) {
      this.nplanastnum = value;
    }

    /** Wire field nprice. */
    @JsonProperty("nprice")
    private String nprice;

    /**
     * @return nprice
     */
    @JsonProperty("nprice")
    public String getNprice() {
      return nprice;
    }

    /**
     * @param value nprice
     */
    @JsonProperty("nprice")
    public void setNprice(String value) {
      this.nprice = value;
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

    /** Wire field pk_psfinanceorg_v. */
    @JsonProperty("pk_psfinanceorg_v")
    private CodeInfoResponse pk_psfinanceorg_v;

    /**
     * @return pk_psfinanceorg_v
     */
    @JsonProperty("pk_psfinanceorg_v")
    public CodeInfoResponse getPk_psfinanceorg_v() {
      return pk_psfinanceorg_v;
    }

    /**
     * @param value pk_psfinanceorg_v
     */
    @JsonProperty("pk_psfinanceorg_v")
    public void setPk_psfinanceorg_v(CodeInfoResponse value) {
      this.pk_psfinanceorg_v = value;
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

    /** Wire field fproductclass. */
    @JsonProperty("fproductclass")
    private int fproductclass;

    /**
     * @return fproductclass
     */
    @JsonProperty("fproductclass")
    public int getFproductclass() {
      return fproductclass;
    }

    /**
     * @param value fproductclass
     */
    @JsonProperty("fproductclass")
    public void setFproductclass(int value) {
      this.fproductclass = value;
    }

    /** Wire field btriatradeflag. */
    @JsonProperty("btriatradeflag")
    private String btriatradeflag;

    /**
     * @return btriatradeflag
     */
    @JsonProperty("btriatradeflag")
    public String getBtriatradeflag() {
      return btriatradeflag;
    }

    /**
     * @param value btriatradeflag
     */
    @JsonProperty("btriatradeflag")
    public void setBtriatradeflag(String value) {
      this.btriatradeflag = value;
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

    /** Wire field fbuysellflag. */
    @JsonProperty("fbuysellflag")
    private int fbuysellflag;

    /**
     * @return fbuysellflag
     */
    @JsonProperty("fbuysellflag")
    public int getFbuysellflag() {
      return fbuysellflag;
    }

    /**
     * @param value fbuysellflag
     */
    @JsonProperty("fbuysellflag")
    public void setFbuysellflag(int value) {
      this.fbuysellflag = value;
    }

    /** Wire field pk_org_v. */
    @JsonProperty("pk_org_v")
    private CodeInfoResponse pk_org_v;

    /**
     * @return pk_org_v
     */
    @JsonProperty("pk_org_v")
    public CodeInfoResponse getPk_org_v() {
      return pk_org_v;
    }

    /**
     * @param value pk_org_v
     */
    @JsonProperty("pk_org_v")
    public void setPk_org_v(CodeInfoResponse value) {
      this.pk_org_v = value;
    }

    /** Wire field pk_psfinanceorg. */
    @JsonProperty("pk_psfinanceorg")
    private CodeInfoResponse pk_psfinanceorg;

    /**
     * @return pk_psfinanceorg
     */
    @JsonProperty("pk_psfinanceorg")
    public CodeInfoResponse getPk_psfinanceorg() {
      return pk_psfinanceorg;
    }

    /**
     * @param value pk_psfinanceorg
     */
    @JsonProperty("pk_psfinanceorg")
    public void setPk_psfinanceorg(CodeInfoResponse value) {
      this.pk_psfinanceorg = value;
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

    /** Wire field nmny. */
    @JsonProperty("nmny")
    private String nmny;

    /**
     * @return nmny
     */
    @JsonProperty("nmny")
    public String getNmny() {
      return nmny;
    }

    /**
     * @param value nmny
     */
    @JsonProperty("nmny")
    public void setNmny(String value) {
      this.nmny = value;
    }

    /** Wire field norigmny. */
    @JsonProperty("norigmny")
    private String norigmny;

    /**
     * @return norigmny
     */
    @JsonProperty("norigmny")
    public String getNorigmny() {
      return norigmny;
    }

    /**
     * @param value norigmny
     */
    @JsonProperty("norigmny")
    public void setNorigmny(String value) {
      this.norigmny = value;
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
  }
}
