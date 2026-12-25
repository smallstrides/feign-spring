package cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model;

import cn.smallstrides.feign.spring.bip.BipResponseMetadata;
import cn.smallstrides.feign.spring.bip.supplychain.model.CodeInfoResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for PutIntoStoragePlanQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStoragePlanQueryBipResponse extends BipResponseMetadata {
  /** Wire field pu.po_order. */
  @JsonProperty("pu.po_order")
  private PoOrder puPoOrder;

  /**
   * @return pu.po_order
   */
  @JsonProperty("pu.po_order")
  public PoOrder getPuPoOrder() {
    return puPoOrder;
  }

  /**
   * @param value pu.po_order
   */
  @JsonProperty("pu.po_order")
  public void setPuPoOrder(PoOrder value) {
    this.puPoOrder = value;
  }

  /** Wire field pu.po_order_b. */
  @JsonProperty("pu.po_order_b")
  private List<PoOrderB> puPoOrderB;

  /**
   * @return pu.po_order_b
   */
  @JsonProperty("pu.po_order_b")
  public List<PoOrderB> getPuPoOrderB() {
    return puPoOrderB;
  }

  /**
   * @param value pu.po_order_b
   */
  @JsonProperty("pu.po_order_b")
  public void setPuPoOrderB(List<PoOrderB> value) {
    this.puPoOrderB = value;
  }

  /** Wire field pu.po_order_payplan. */
  @JsonProperty("pu.po_order_payplan")
  private List<PoOrderPayPlan> puPoOrderPayPlan;

  /**
   * @return pu.po_order_payplan
   */
  @JsonProperty("pu.po_order_payplan")
  public List<PoOrderPayPlan> getPuPoOrderPayPlan() {
    return puPoOrderPayPlan;
  }

  /**
   * @param value pu.po_order_payplan
   */
  @JsonProperty("pu.po_order_payplan")
  public void setPuPoOrderPayPlan(List<PoOrderPayPlan> value) {
    this.puPoOrderPayPlan = value;
  }

  /**
   * Wire model for PoOrder.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PoOrder {
    /** Wire field bdirect. */
    @JsonProperty("bdirect")
    private String bdirect;

    /**
     * @return bdirect
     */
    @JsonProperty("bdirect")
    public String getBdirect() {
      return bdirect;
    }

    /**
     * @param value bdirect
     */
    @JsonProperty("bdirect")
    public void setBdirect(String value) {
      this.bdirect = value;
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
    private int nversion;

    /**
     * @return nversion
     */
    @JsonProperty("nversion")
    public int getNversion() {
      return nversion;
    }

    /**
     * @param value nversion
     */
    @JsonProperty("nversion")
    public void setNversion(int value) {
      this.nversion = value;
    }

    /** Wire field revisionstatus. */
    @JsonProperty("revisionstatus")
    private int revisionstatus;

    /**
     * @return revisionstatus
     */
    @JsonProperty("revisionstatus")
    public int getRevisionstatus() {
      return revisionstatus;
    }

    /**
     * @param value revisionstatus
     */
    @JsonProperty("revisionstatus")
    public void setRevisionstatus(int value) {
      this.revisionstatus = value;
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

    /** Wire field bfrozen. */
    @JsonProperty("bfrozen")
    private String bfrozen;

    /**
     * @return bfrozen
     */
    @JsonProperty("bfrozen")
    public String getBfrozen() {
      return bfrozen;
    }

    /**
     * @param value bfrozen
     */
    @JsonProperty("bfrozen")
    public void setBfrozen(String value) {
      this.bfrozen = value;
    }

    /** Wire field naccpaymny. */
    @JsonProperty("naccpaymny")
    private String naccpaymny;

    /**
     * @return naccpaymny
     */
    @JsonProperty("naccpaymny")
    public String getNaccpaymny() {
      return naccpaymny;
    }

    /**
     * @param value naccpaymny
     */
    @JsonProperty("naccpaymny")
    public void setNaccpaymny(String value) {
      this.naccpaymny = value;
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

    /** Wire field ntotalpiece. */
    @JsonProperty("ntotalpiece")
    private String ntotalpiece;

    /**
     * @return ntotalpiece
     */
    @JsonProperty("ntotalpiece")
    public String getNtotalpiece() {
      return ntotalpiece;
    }

    /**
     * @param value ntotalpiece
     */
    @JsonProperty("ntotalpiece")
    public void setNtotalpiece(String value) {
      this.ntotalpiece = value;
    }

    /** Wire field bislatest. */
    @JsonProperty("bislatest")
    private String bislatest;

    /**
     * @return bislatest
     */
    @JsonProperty("bislatest")
    public String getBislatest() {
      return bislatest;
    }

    /**
     * @param value bislatest
     */
    @JsonProperty("bislatest")
    public void setBislatest(String value) {
      this.bislatest = value;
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

    /** Wire field bisreviselatest. */
    @JsonProperty("bisreviselatest")
    private String bisreviselatest;

    /**
     * @return bisreviselatest
     */
    @JsonProperty("bisreviselatest")
    public String getBisreviselatest() {
      return bisreviselatest;
    }

    /**
     * @param value bisreviselatest
     */
    @JsonProperty("bisreviselatest")
    public void setBisreviselatest(String value) {
      this.bisreviselatest = value;
    }

    /** Wire field breturn. */
    @JsonProperty("breturn")
    private String breturn;

    /**
     * @return breturn
     */
    @JsonProperty("breturn")
    public String getBreturn() {
      return breturn;
    }

    /**
     * @param value breturn
     */
    @JsonProperty("breturn")
    public void setBreturn(String value) {
      this.breturn = value;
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

    /** Wire field pk_invcsupllier. */
    @JsonProperty("pk_invcsupllier")
    private CodeInfoResponse pk_invcsupllier;

    /**
     * @return pk_invcsupllier
     */
    @JsonProperty("pk_invcsupllier")
    public CodeInfoResponse getPk_invcsupllier() {
      return pk_invcsupllier;
    }

    /**
     * @param value pk_invcsupllier
     */
    @JsonProperty("pk_invcsupllier")
    public void setPk_invcsupllier(CodeInfoResponse value) {
      this.pk_invcsupllier = value;
    }

    /** Wire field bisreplenish. */
    @JsonProperty("bisreplenish")
    private String bisreplenish;

    /**
     * @return bisreplenish
     */
    @JsonProperty("bisreplenish")
    public String getBisreplenish() {
      return bisreplenish;
    }

    /**
     * @param value bisreplenish
     */
    @JsonProperty("bisreplenish")
    public void setBisreplenish(String value) {
      this.bisreplenish = value;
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

    /** Wire field modifier. */
    @JsonProperty("modifier")
    private CodeInfoResponse modifier;

    /**
     * @return modifier
     */
    @JsonProperty("modifier")
    public CodeInfoResponse getModifier() {
      return modifier;
    }

    /**
     * @param value modifier
     */
    @JsonProperty("modifier")
    public void setModifier(CodeInfoResponse value) {
      this.modifier = value;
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

    /** Wire field naccpayreqmny. */
    @JsonProperty("naccpayreqmny")
    private String naccpayreqmny;

    /**
     * @return naccpayreqmny
     */
    @JsonProperty("naccpayreqmny")
    public String getNaccpayreqmny() {
      return naccpayreqmny;
    }

    /**
     * @param value naccpayreqmny
     */
    @JsonProperty("naccpayreqmny")
    public void setNaccpayreqmny(String value) {
      this.naccpayreqmny = value;
    }

    /** Wire field ntotalweight. */
    @JsonProperty("ntotalweight")
    private String ntotalweight;

    /**
     * @return ntotalweight
     */
    @JsonProperty("ntotalweight")
    public String getNtotalweight() {
      return ntotalweight;
    }

    /**
     * @param value ntotalweight
     */
    @JsonProperty("ntotalweight")
    public void setNtotalweight(String value) {
      this.ntotalweight = value;
    }

    /** Wire field ninvoicemny. */
    @JsonProperty("ninvoicemny")
    private String ninvoicemny;

    /**
     * @return ninvoicemny
     */
    @JsonProperty("ninvoicemny")
    public String getNinvoicemny() {
      return ninvoicemny;
    }

    /**
     * @param value ninvoicemny
     */
    @JsonProperty("ninvoicemny")
    public void setNinvoicemny(String value) {
      this.ninvoicemny = value;
    }

    /** Wire field bcooptoso. */
    @JsonProperty("bcooptoso")
    private String bcooptoso;

    /**
     * @return bcooptoso
     */
    @JsonProperty("bcooptoso")
    public String getBcooptoso() {
      return bcooptoso;
    }

    /**
     * @param value bcooptoso
     */
    @JsonProperty("bcooptoso")
    public void setBcooptoso(String value) {
      this.bcooptoso = value;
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

    /** Wire field breleasedover. */
    @JsonProperty("breleasedover")
    private String breleasedover;

    /**
     * @return breleasedover
     */
    @JsonProperty("breleasedover")
    public String getBreleasedover() {
      return breleasedover;
    }

    /**
     * @param value breleasedover
     */
    @JsonProperty("breleasedover")
    public void setBreleasedover(String value) {
      this.breleasedover = value;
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

    /** Wire field bsocooptome. */
    @JsonProperty("bsocooptome")
    private String bsocooptome;

    /**
     * @return bsocooptome
     */
    @JsonProperty("bsocooptome")
    public String getBsocooptome() {
      return bsocooptome;
    }

    /**
     * @param value bsocooptome
     */
    @JsonProperty("bsocooptome")
    public void setBsocooptome(String value) {
      this.bsocooptome = value;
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

    /** Wire field ntotalvolume. */
    @JsonProperty("ntotalvolume")
    private String ntotalvolume;

    /**
     * @return ntotalvolume
     */
    @JsonProperty("ntotalvolume")
    public String getNtotalvolume() {
      return ntotalvolume;
    }

    /**
     * @param value ntotalvolume
     */
    @JsonProperty("ntotalvolume")
    public void setNtotalvolume(String value) {
      this.ntotalvolume = value;
    }

    /** Wire field brefwhenreturn. */
    @JsonProperty("brefwhenreturn")
    private String brefwhenreturn;

    /**
     * @return brefwhenreturn
     */
    @JsonProperty("brefwhenreturn")
    public String getBrefwhenreturn() {
      return brefwhenreturn;
    }

    /**
     * @param value brefwhenreturn
     */
    @JsonProperty("brefwhenreturn")
    public void setBrefwhenreturn(String value) {
      this.brefwhenreturn = value;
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

    /** Wire field pk_invcsupllier_v. */
    @JsonProperty("pk_invcsupllier_v")
    private CodeInfoResponse pk_invcsupllier_v;

    /**
     * @return pk_invcsupllier_v
     */
    @JsonProperty("pk_invcsupllier_v")
    public CodeInfoResponse getPk_invcsupllier_v() {
      return pk_invcsupllier_v;
    }

    /**
     * @param value pk_invcsupllier_v
     */
    @JsonProperty("pk_invcsupllier_v")
    public void setPk_invcsupllier_v(CodeInfoResponse value) {
      this.pk_invcsupllier_v = value;
    }

    /** Wire field fhtaxtypeflag. */
    @JsonProperty("fhtaxtypeflag")
    private int fhtaxtypeflag;

    /**
     * @return fhtaxtypeflag
     */
    @JsonProperty("fhtaxtypeflag")
    public int getFhtaxtypeflag() {
      return fhtaxtypeflag;
    }

    /**
     * @param value fhtaxtypeflag
     */
    @JsonProperty("fhtaxtypeflag")
    public void setFhtaxtypeflag(int value) {
      this.fhtaxtypeflag = value;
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

    /** Wire field bfinalclose. */
    @JsonProperty("bfinalclose")
    private String bfinalclose;

    /**
     * @return bfinalclose
     */
    @JsonProperty("bfinalclose")
    public String getBfinalclose() {
      return bfinalclose;
    }

    /**
     * @param value bfinalclose
     */
    @JsonProperty("bfinalclose")
    public void setBfinalclose(String value) {
      this.bfinalclose = value;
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
    /** Wire field nnosubtax. */
    @JsonProperty("nnosubtax")
    private String nnosubtax;

    /**
     * @return nnosubtax
     */
    @JsonProperty("nnosubtax")
    public String getNnosubtax() {
      return nnosubtax;
    }

    /**
     * @param value nnosubtax
     */
    @JsonProperty("nnosubtax")
    public void setNnosubtax(String value) {
      this.nnosubtax = value;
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

    /** Wire field fisactive. */
    @JsonProperty("fisactive")
    private int fisactive;

    /**
     * @return fisactive
     */
    @JsonProperty("fisactive")
    public int getFisactive() {
      return fisactive;
    }

    /**
     * @param value fisactive
     */
    @JsonProperty("fisactive")
    public void setFisactive(int value) {
      this.fisactive = value;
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

    /** Wire field breceiveplan. */
    @JsonProperty("breceiveplan")
    private String breceiveplan;

    /**
     * @return breceiveplan
     */
    @JsonProperty("breceiveplan")
    public String getBreceiveplan() {
      return breceiveplan;
    }

    /**
     * @param value breceiveplan
     */
    @JsonProperty("breceiveplan")
    public void setBreceiveplan(String value) {
      this.breceiveplan = value;
    }

    /** Wire field nqtnetprice. */
    @JsonProperty("nqtnetprice")
    private String nqtnetprice;

    /**
     * @return nqtnetprice
     */
    @JsonProperty("nqtnetprice")
    public String getNqtnetprice() {
      return nqtnetprice;
    }

    /**
     * @param value nqtnetprice
     */
    @JsonProperty("nqtnetprice")
    public void setNqtnetprice(String value) {
      this.nqtnetprice = value;
    }

    /** Wire field ntax. */
    @JsonProperty("ntax")
    private String ntax;

    /**
     * @return ntax
     */
    @JsonProperty("ntax")
    public String getNtax() {
      return ntax;
    }

    /**
     * @param value ntax
     */
    @JsonProperty("ntax")
    public void setNtax(String value) {
      this.ntax = value;
    }

    /** Wire field norigtaxnetprice. */
    @JsonProperty("norigtaxnetprice")
    private String norigtaxnetprice;

    /**
     * @return norigtaxnetprice
     */
    @JsonProperty("norigtaxnetprice")
    public String getNorigtaxnetprice() {
      return norigtaxnetprice;
    }

    /**
     * @param value norigtaxnetprice
     */
    @JsonProperty("norigtaxnetprice")
    public void setNorigtaxnetprice(String value) {
      this.norigtaxnetprice = value;
    }

    /** Wire field nnosubtaxrate. */
    @JsonProperty("nnosubtaxrate")
    private String nnosubtaxrate;

    /**
     * @return nnosubtaxrate
     */
    @JsonProperty("nnosubtaxrate")
    public String getNnosubtaxrate() {
      return nnosubtaxrate;
    }

    /**
     * @param value nnosubtaxrate
     */
    @JsonProperty("nnosubtaxrate")
    public void setNnosubtaxrate(String value) {
      this.nnosubtaxrate = value;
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

    /** Wire field nqtprice. */
    @JsonProperty("nqtprice")
    private String nqtprice;

    /**
     * @return nqtprice
     */
    @JsonProperty("nqtprice")
    public String getNqtprice() {
      return nqtprice;
    }

    /**
     * @param value nqtprice
     */
    @JsonProperty("nqtprice")
    public void setNqtprice(String value) {
      this.nqtprice = value;
    }

    /** Wire field binvoiceclose. */
    @JsonProperty("binvoiceclose")
    private String binvoiceclose;

    /**
     * @return binvoiceclose
     */
    @JsonProperty("binvoiceclose")
    public String getBinvoiceclose() {
      return binvoiceclose;
    }

    /**
     * @param value binvoiceclose
     */
    @JsonProperty("binvoiceclose")
    public void setBinvoiceclose(String value) {
      this.binvoiceclose = value;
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

    /** Wire field bborrowpur. */
    @JsonProperty("bborrowpur")
    private String bborrowpur;

    /**
     * @return bborrowpur
     */
    @JsonProperty("bborrowpur")
    public String getBborrowpur() {
      return bborrowpur;
    }

    /**
     * @param value bborrowpur
     */
    @JsonProperty("bborrowpur")
    public void setBborrowpur(String value) {
      this.bborrowpur = value;
    }

    /** Wire field barriveclose. */
    @JsonProperty("barriveclose")
    private String barriveclose;

    /**
     * @return barriveclose
     */
    @JsonProperty("barriveclose")
    public String getBarriveclose() {
      return barriveclose;
    }

    /**
     * @param value barriveclose
     */
    @JsonProperty("barriveclose")
    public void setBarriveclose(String value) {
      this.barriveclose = value;
    }

    /** Wire field ntaxnetprice. */
    @JsonProperty("ntaxnetprice")
    private String ntaxnetprice;

    /**
     * @return ntaxnetprice
     */
    @JsonProperty("ntaxnetprice")
    public String getNtaxnetprice() {
      return ntaxnetprice;
    }

    /**
     * @param value ntaxnetprice
     */
    @JsonProperty("ntaxnetprice")
    public void setNtaxnetprice(String value) {
      this.ntaxnetprice = value;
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

    /** Wire field nqttaxprice. */
    @JsonProperty("nqttaxprice")
    private String nqttaxprice;

    /**
     * @return nqttaxprice
     */
    @JsonProperty("nqttaxprice")
    public String getNqttaxprice() {
      return nqttaxprice;
    }

    /**
     * @param value nqttaxprice
     */
    @JsonProperty("nqttaxprice")
    public void setNqttaxprice(String value) {
      this.nqttaxprice = value;
    }

    /** Wire field bcompare. */
    @JsonProperty("bcompare")
    private String bcompare;

    /**
     * @return bcompare
     */
    @JsonProperty("bcompare")
    public String getBcompare() {
      return bcompare;
    }

    /**
     * @param value bcompare
     */
    @JsonProperty("bcompare")
    public void setBcompare(String value) {
      this.bcompare = value;
    }

    /** Wire field bpayclose. */
    @JsonProperty("bpayclose")
    private String bpayclose;

    /**
     * @return bpayclose
     */
    @JsonProperty("bpayclose")
    public String getBpayclose() {
      return bpayclose;
    }

    /**
     * @param value bpayclose
     */
    @JsonProperty("bpayclose")
    public void setBpayclose(String value) {
      this.bpayclose = value;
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

    /** Wire field nqtorigprice. */
    @JsonProperty("nqtorigprice")
    private String nqtorigprice;

    /**
     * @return nqtorigprice
     */
    @JsonProperty("nqtorigprice")
    public String getNqtorigprice() {
      return nqtorigprice;
    }

    /**
     * @param value nqtorigprice
     */
    @JsonProperty("nqtorigprice")
    public void setNqtorigprice(String value) {
      this.nqtorigprice = value;
    }

    /** Wire field pk_recvstordoc. */
    @JsonProperty("pk_recvstordoc")
    private CodeInfoResponse pk_recvstordoc;

    /**
     * @return pk_recvstordoc
     */
    @JsonProperty("pk_recvstordoc")
    public CodeInfoResponse getPk_recvstordoc() {
      return pk_recvstordoc;
    }

    /**
     * @param value pk_recvstordoc
     */
    @JsonProperty("pk_recvstordoc")
    public void setPk_recvstordoc(CodeInfoResponse value) {
      this.pk_recvstordoc = value;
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

    /** Wire field ctaxcodeid. */
    @JsonProperty("ctaxcodeid")
    private CodeInfoResponse ctaxcodeid;

    /**
     * @return ctaxcodeid
     */
    @JsonProperty("ctaxcodeid")
    public CodeInfoResponse getCtaxcodeid() {
      return ctaxcodeid;
    }

    /**
     * @param value ctaxcodeid
     */
    @JsonProperty("ctaxcodeid")
    public void setCtaxcodeid(CodeInfoResponse value) {
      this.ctaxcodeid = value;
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

    /** Wire field ncaltaxmny. */
    @JsonProperty("ncaltaxmny")
    private String ncaltaxmny;

    /**
     * @return ncaltaxmny
     */
    @JsonProperty("ncaltaxmny")
    public String getNcaltaxmny() {
      return ncaltaxmny;
    }

    /**
     * @param value ncaltaxmny
     */
    @JsonProperty("ncaltaxmny")
    public void setNcaltaxmny(String value) {
      this.ncaltaxmny = value;
    }

    /** Wire field vqtunitrate. */
    @JsonProperty("vqtunitrate")
    private String vqtunitrate;

    /**
     * @return vqtunitrate
     */
    @JsonProperty("vqtunitrate")
    public String getVqtunitrate() {
      return vqtunitrate;
    }

    /**
     * @param value vqtunitrate
     */
    @JsonProperty("vqtunitrate")
    public void setVqtunitrate(String value) {
      this.vqtunitrate = value;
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

    /** Wire field nqtorigtaxprice. */
    @JsonProperty("nqtorigtaxprice")
    private String nqtorigtaxprice;

    /**
     * @return nqtorigtaxprice
     */
    @JsonProperty("nqtorigtaxprice")
    public String getNqtorigtaxprice() {
      return nqtorigtaxprice;
    }

    /**
     * @param value nqtorigtaxprice
     */
    @JsonProperty("nqtorigtaxprice")
    public void setNqtorigtaxprice(String value) {
      this.nqtorigtaxprice = value;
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

    /** Wire field nqtorignetprice. */
    @JsonProperty("nqtorignetprice")
    private String nqtorignetprice;

    /**
     * @return nqtorignetprice
     */
    @JsonProperty("nqtorignetprice")
    public String getNqtorignetprice() {
      return nqtorignetprice;
    }

    /**
     * @param value nqtorignetprice
     */
    @JsonProperty("nqtorignetprice")
    public void setNqtorignetprice(String value) {
      this.nqtorignetprice = value;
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

    /** Wire field nnetprice. */
    @JsonProperty("nnetprice")
    private String nnetprice;

    /**
     * @return nnetprice
     */
    @JsonProperty("nnetprice")
    public String getNnetprice() {
      return nnetprice;
    }

    /**
     * @param value nnetprice
     */
    @JsonProperty("nnetprice")
    public void setNnetprice(String value) {
      this.nnetprice = value;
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

    /** Wire field nvolumn. */
    @JsonProperty("nvolumn")
    private String nvolumn;

    /**
     * @return nvolumn
     */
    @JsonProperty("nvolumn")
    public String getNvolumn() {
      return nvolumn;
    }

    /**
     * @param value nvolumn
     */
    @JsonProperty("nvolumn")
    public void setNvolumn(String value) {
      this.nvolumn = value;
    }

    /** Wire field pk_arrvstoorg_v. */
    @JsonProperty("pk_arrvstoorg_v")
    private CodeInfoResponse pk_arrvstoorg_v;

    /**
     * @return pk_arrvstoorg_v
     */
    @JsonProperty("pk_arrvstoorg_v")
    public CodeInfoResponse getPk_arrvstoorg_v() {
      return pk_arrvstoorg_v;
    }

    /**
     * @param value pk_arrvstoorg_v
     */
    @JsonProperty("pk_arrvstoorg_v")
    public void setPk_arrvstoorg_v(CodeInfoResponse value) {
      this.pk_arrvstoorg_v = value;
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

    /** Wire field pk_reqcorp. */
    @JsonProperty("pk_reqcorp")
    private CodeInfoResponse pk_reqcorp;

    /**
     * @return pk_reqcorp
     */
    @JsonProperty("pk_reqcorp")
    public CodeInfoResponse getPk_reqcorp() {
      return pk_reqcorp;
    }

    /**
     * @param value pk_reqcorp
     */
    @JsonProperty("pk_reqcorp")
    public void setPk_reqcorp(CodeInfoResponse value) {
      this.pk_reqcorp = value;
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

    /** Wire field pk_flowstockorg_v. */
    @JsonProperty("pk_flowstockorg_v")
    private CodeInfoResponse pk_flowstockorg_v;

    /**
     * @return pk_flowstockorg_v
     */
    @JsonProperty("pk_flowstockorg_v")
    public CodeInfoResponse getPk_flowstockorg_v() {
      return pk_flowstockorg_v;
    }

    /**
     * @param value pk_flowstockorg_v
     */
    @JsonProperty("pk_flowstockorg_v")
    public void setPk_flowstockorg_v(CodeInfoResponse value) {
      this.pk_flowstockorg_v = value;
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

    /** Wire field nqtorigtaxnetprc. */
    @JsonProperty("nqtorigtaxnetprc")
    private String nqtorigtaxnetprc;

    /**
     * @return nqtorigtaxnetprc
     */
    @JsonProperty("nqtorigtaxnetprc")
    public String getNqtorigtaxnetprc() {
      return nqtorigtaxnetprc;
    }

    /**
     * @param value nqtorigtaxnetprc
     */
    @JsonProperty("nqtorigtaxnetprc")
    public void setNqtorigtaxnetprc(String value) {
      this.nqtorigtaxnetprc = value;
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

    /** Wire field norignetprice. */
    @JsonProperty("norignetprice")
    private String norignetprice;

    /**
     * @return norignetprice
     */
    @JsonProperty("norignetprice")
    public String getNorignetprice() {
      return norignetprice;
    }

    /**
     * @param value norignetprice
     */
    @JsonProperty("norignetprice")
    public void setNorignetprice(String value) {
      this.norignetprice = value;
    }

    /** Wire field pk_flowstockorg. */
    @JsonProperty("pk_flowstockorg")
    private CodeInfoResponse pk_flowstockorg;

    /**
     * @return pk_flowstockorg
     */
    @JsonProperty("pk_flowstockorg")
    public CodeInfoResponse getPk_flowstockorg() {
      return pk_flowstockorg;
    }

    /**
     * @param value pk_flowstockorg
     */
    @JsonProperty("pk_flowstockorg")
    public void setPk_flowstockorg(CodeInfoResponse value) {
      this.pk_flowstockorg = value;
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

    /** Wire field nqttaxnetprice. */
    @JsonProperty("nqttaxnetprice")
    private String nqttaxnetprice;

    /**
     * @return nqttaxnetprice
     */
    @JsonProperty("nqttaxnetprice")
    public String getNqttaxnetprice() {
      return nqttaxnetprice;
    }

    /**
     * @param value nqttaxnetprice
     */
    @JsonProperty("nqttaxnetprice")
    public void setNqttaxnetprice(String value) {
      this.nqttaxnetprice = value;
    }

    /** Wire field nweight. */
    @JsonProperty("nweight")
    private String nweight;

    /**
     * @return nweight
     */
    @JsonProperty("nweight")
    public String getNweight() {
      return nweight;
    }

    /**
     * @param value nweight
     */
    @JsonProperty("nweight")
    public void setNweight(String value) {
      this.nweight = value;
    }

    /** Wire field pk_arrvstoorg. */
    @JsonProperty("pk_arrvstoorg")
    private CodeInfoResponse pk_arrvstoorg;

    /**
     * @return pk_arrvstoorg
     */
    @JsonProperty("pk_arrvstoorg")
    public CodeInfoResponse getPk_arrvstoorg() {
      return pk_arrvstoorg;
    }

    /**
     * @param value pk_arrvstoorg
     */
    @JsonProperty("pk_arrvstoorg")
    public void setPk_arrvstoorg(CodeInfoResponse value) {
      this.pk_arrvstoorg = value;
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

    /** Wire field nqtunitnum. */
    @JsonProperty("nqtunitnum")
    private String nqtunitnum;

    /**
     * @return nqtunitnum
     */
    @JsonProperty("nqtunitnum")
    public String getNqtunitnum() {
      return nqtunitnum;
    }

    /**
     * @param value nqtunitnum
     */
    @JsonProperty("nqtunitnum")
    public void setNqtunitnum(String value) {
      this.nqtunitnum = value;
    }

    /** Wire field bstockclose. */
    @JsonProperty("bstockclose")
    private String bstockclose;

    /**
     * @return bstockclose
     */
    @JsonProperty("bstockclose")
    public String getBstockclose() {
      return bstockclose;
    }

    /**
     * @param value bstockclose
     */
    @JsonProperty("bstockclose")
    public void setBstockclose(String value) {
      this.bstockclose = value;
    }

    /** Wire field cqtunitid. */
    @JsonProperty("cqtunitid")
    private CodeInfoResponse cqtunitid;

    /**
     * @return cqtunitid
     */
    @JsonProperty("cqtunitid")
    public CodeInfoResponse getCqtunitid() {
      return cqtunitid;
    }

    /**
     * @param value cqtunitid
     */
    @JsonProperty("cqtunitid")
    public void setCqtunitid(CodeInfoResponse value) {
      this.cqtunitid = value;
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

    /** Wire field btransclosed. */
    @JsonProperty("btransclosed")
    private String btransclosed;

    /**
     * @return btransclosed
     */
    @JsonProperty("btransclosed")
    public String getBtransclosed() {
      return btransclosed;
    }

    /**
     * @param value btransclosed
     */
    @JsonProperty("btransclosed")
    public void setBtransclosed(String value) {
      this.btransclosed = value;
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

    /** Wire field ncalcostmny. */
    @JsonProperty("ncalcostmny")
    private String ncalcostmny;

    /**
     * @return ncalcostmny
     */
    @JsonProperty("ncalcostmny")
    public String getNcalcostmny() {
      return ncalcostmny;
    }

    /**
     * @param value ncalcostmny
     */
    @JsonProperty("ncalcostmny")
    public void setNcalcostmny(String value) {
      this.ncalcostmny = value;
    }
  }

  /**
   * Wire model for PoOrderPayPlan.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PoOrderPayPlan {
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

    /** Wire field nrate. */
    @JsonProperty("nrate")
    private String nrate;

    /**
     * @return nrate
     */
    @JsonProperty("nrate")
    public String getNrate() {
      return nrate;
    }

    /**
     * @param value nrate
     */
    @JsonProperty("nrate")
    public void setNrate(String value) {
      this.nrate = value;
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

    /** Wire field pk_financeorg. */
    @JsonProperty("pk_financeorg")
    private CodeInfoResponse pk_financeorg;

    /**
     * @return pk_financeorg
     */
    @JsonProperty("pk_financeorg")
    public CodeInfoResponse getPk_financeorg() {
      return pk_financeorg;
    }

    /**
     * @param value pk_financeorg
     */
    @JsonProperty("pk_financeorg")
    public void setPk_financeorg(CodeInfoResponse value) {
      this.pk_financeorg = value;
    }

    /** Wire field bpreflag. */
    @JsonProperty("bpreflag")
    private String bpreflag;

    /**
     * @return bpreflag
     */
    @JsonProperty("bpreflag")
    public String getBpreflag() {
      return bpreflag;
    }

    /**
     * @param value bpreflag
     */
    @JsonProperty("bpreflag")
    public void setBpreflag(String value) {
      this.bpreflag = value;
    }

    /** Wire field pk_financeorg_v. */
    @JsonProperty("pk_financeorg_v")
    private CodeInfoResponse pk_financeorg_v;

    /**
     * @return pk_financeorg_v
     */
    @JsonProperty("pk_financeorg_v")
    public CodeInfoResponse getPk_financeorg_v() {
      return pk_financeorg_v;
    }

    /**
     * @param value pk_financeorg_v
     */
    @JsonProperty("pk_financeorg_v")
    public void setPk_financeorg_v(CodeInfoResponse value) {
      this.pk_financeorg_v = value;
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

    /** Wire field pk_order_payplan. */
    @JsonProperty("pk_order_payplan")
    private String pk_order_payplan;

    /**
     * @return pk_order_payplan
     */
    @JsonProperty("pk_order_payplan")
    public String getPk_order_payplan() {
      return pk_order_payplan;
    }

    /**
     * @param value pk_order_payplan
     */
    @JsonProperty("pk_order_payplan")
    public void setPk_order_payplan(String value) {
      this.pk_order_payplan = value;
    }

    /** Wire field isdeposit. */
    @JsonProperty("isdeposit")
    private String isdeposit;

    /**
     * @return isdeposit
     */
    @JsonProperty("isdeposit")
    public String getIsdeposit() {
      return isdeposit;
    }

    /**
     * @param value isdeposit
     */
    @JsonProperty("isdeposit")
    public void setIsdeposit(String value) {
      this.isdeposit = value;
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
  }
}
