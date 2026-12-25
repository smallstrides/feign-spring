package cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model;

import cn.smallstrides.feign.spring.bip.supplychain.model.CodeInfoResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for PurchaseOrderQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderQueryBipResponse {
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

    /** Wire field bcooptoso. */
    @JsonProperty("bcooptoso")
    private Boolean bcooptoso;

    /**
     * @return bcooptoso
     */
    @JsonProperty("bcooptoso")
    public Boolean getBcooptoso() {
      return bcooptoso;
    }

    /**
     * @param value bcooptoso
     */
    @JsonProperty("bcooptoso")
    public void setBcooptoso(Boolean value) {
      this.bcooptoso = value;
    }

    /** Wire field bdirect. */
    @JsonProperty("bdirect")
    private Boolean bdirect;

    /**
     * @return bdirect
     */
    @JsonProperty("bdirect")
    public Boolean getBdirect() {
      return bdirect;
    }

    /**
     * @param value bdirect
     */
    @JsonProperty("bdirect")
    public void setBdirect(Boolean value) {
      this.bdirect = value;
    }

    /** Wire field bfinalclose. */
    @JsonProperty("bfinalclose")
    private Boolean bfinalclose;

    /**
     * @return bfinalclose
     */
    @JsonProperty("bfinalclose")
    public Boolean getBfinalclose() {
      return bfinalclose;
    }

    /**
     * @param value bfinalclose
     */
    @JsonProperty("bfinalclose")
    public void setBfinalclose(Boolean value) {
      this.bfinalclose = value;
    }

    /** Wire field bfrozen. */
    @JsonProperty("bfrozen")
    private Boolean bfrozen;

    /**
     * @return bfrozen
     */
    @JsonProperty("bfrozen")
    public Boolean getBfrozen() {
      return bfrozen;
    }

    /**
     * @param value bfrozen
     */
    @JsonProperty("bfrozen")
    public void setBfrozen(Boolean value) {
      this.bfrozen = value;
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

    /** Wire field bislatest. */
    @JsonProperty("bislatest")
    private Boolean bislatest;

    /**
     * @return bislatest
     */
    @JsonProperty("bislatest")
    public Boolean getBislatest() {
      return bislatest;
    }

    /**
     * @param value bislatest
     */
    @JsonProperty("bislatest")
    public void setBislatest(Boolean value) {
      this.bislatest = value;
    }

    /** Wire field bisreplenish. */
    @JsonProperty("bisreplenish")
    private Boolean bisreplenish;

    /**
     * @return bisreplenish
     */
    @JsonProperty("bisreplenish")
    public Boolean getBisreplenish() {
      return bisreplenish;
    }

    /**
     * @param value bisreplenish
     */
    @JsonProperty("bisreplenish")
    public void setBisreplenish(Boolean value) {
      this.bisreplenish = value;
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

    /** Wire field brefwhenreturn. */
    @JsonProperty("brefwhenreturn")
    private Boolean brefwhenreturn;

    /**
     * @return brefwhenreturn
     */
    @JsonProperty("brefwhenreturn")
    public Boolean getBrefwhenreturn() {
      return brefwhenreturn;
    }

    /**
     * @param value brefwhenreturn
     */
    @JsonProperty("brefwhenreturn")
    public void setBrefwhenreturn(Boolean value) {
      this.brefwhenreturn = value;
    }

    /** Wire field breleasedover. */
    @JsonProperty("breleasedover")
    private Boolean breleasedover;

    /**
     * @return breleasedover
     */
    @JsonProperty("breleasedover")
    public Boolean getBreleasedover() {
      return breleasedover;
    }

    /**
     * @param value breleasedover
     */
    @JsonProperty("breleasedover")
    public void setBreleasedover(Boolean value) {
      this.breleasedover = value;
    }

    /** Wire field breturn. */
    @JsonProperty("breturn")
    private Boolean breturn;

    /**
     * @return breturn
     */
    @JsonProperty("breturn")
    public Boolean getBreturn() {
      return breturn;
    }

    /**
     * @param value breturn
     */
    @JsonProperty("breturn")
    public void setBreturn(Boolean value) {
      this.breturn = value;
    }

    /** Wire field bsocooptome. */
    @JsonProperty("bsocooptome")
    private Boolean bsocooptome;

    /**
     * @return bsocooptome
     */
    @JsonProperty("bsocooptome")
    public Boolean getBsocooptome() {
      return bsocooptome;
    }

    /**
     * @param value bsocooptome
     */
    @JsonProperty("bsocooptome")
    public void setBsocooptome(Boolean value) {
      this.bsocooptome = value;
    }

    /** Wire field ccontracttextpath. */
    @JsonProperty("ccontracttextpath")
    private String ccontracttextpath;

    /**
     * @return ccontracttextpath
     */
    @JsonProperty("ccontracttextpath")
    public String getCcontracttextpath() {
      return ccontracttextpath;
    }

    /**
     * @param value ccontracttextpath
     */
    @JsonProperty("ccontracttextpath")
    public void setCcontracttextpath(String value) {
      this.ccontracttextpath = value;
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

    /** Wire field crevisepsn. */
    @JsonProperty("crevisepsn")
    private String crevisepsn;

    /**
     * @return crevisepsn
     */
    @JsonProperty("crevisepsn")
    public String getCrevisepsn() {
      return crevisepsn;
    }

    /**
     * @param value crevisepsn
     */
    @JsonProperty("crevisepsn")
    public void setCrevisepsn(String value) {
      this.crevisepsn = value;
    }

    /** Wire field ctradewordid. */
    @JsonProperty("ctradewordid")
    private String ctradewordid;

    /**
     * @return ctradewordid
     */
    @JsonProperty("ctradewordid")
    public String getCtradewordid() {
      return ctradewordid;
    }

    /**
     * @param value ctradewordid
     */
    @JsonProperty("ctradewordid")
    public void setCtradewordid(String value) {
      this.ctradewordid = value;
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

    /** Wire field dclosedate. */
    @JsonProperty("dclosedate")
    private String dclosedate;

    /**
     * @return dclosedate
     */
    @JsonProperty("dclosedate")
    public String getDclosedate() {
      return dclosedate;
    }

    /**
     * @param value dclosedate
     */
    @JsonProperty("dclosedate")
    public void setDclosedate(String value) {
      this.dclosedate = value;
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

    /** Wire field fhtaxtypeflag. */
    @JsonProperty("fhtaxtypeflag")
    private Integer fhtaxtypeflag;

    /**
     * @return fhtaxtypeflag
     */
    @JsonProperty("fhtaxtypeflag")
    public Integer getFhtaxtypeflag() {
      return fhtaxtypeflag;
    }

    /**
     * @param value fhtaxtypeflag
     */
    @JsonProperty("fhtaxtypeflag")
    public void setFhtaxtypeflag(Integer value) {
      this.fhtaxtypeflag = value;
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

    /** Wire field iprintegercount. */
    @JsonProperty("iprintegercount")
    private Integer iprintegercount;

    /**
     * @return iprintegercount
     */
    @JsonProperty("iprintegercount")
    public Integer getIprintegercount() {
      return iprintegercount;
    }

    /**
     * @param value iprintegercount
     */
    @JsonProperty("iprintegercount")
    public void setIprintegercount(Integer value) {
      this.iprintegercount = value;
    }

    /** Wire field irespstatus. */
    @JsonProperty("irespstatus")
    private Integer irespstatus;

    /**
     * @return irespstatus
     */
    @JsonProperty("irespstatus")
    public Integer getIrespstatus() {
      return irespstatus;
    }

    /**
     * @param value irespstatus
     */
    @JsonProperty("irespstatus")
    public void setIrespstatus(Integer value) {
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

    /** Wire field nhtaxrate. */
    @JsonProperty("nhtaxrate")
    private Double nhtaxrate;

    /**
     * @return nhtaxrate
     */
    @JsonProperty("nhtaxrate")
    public Double getNhtaxrate() {
      return nhtaxrate;
    }

    /**
     * @param value nhtaxrate
     */
    @JsonProperty("nhtaxrate")
    public void setNhtaxrate(Double value) {
      this.nhtaxrate = value;
    }

    /** Wire field norgprepaylimit. */
    @JsonProperty("norgprepaylimit")
    private Double norgprepaylimit;

    /**
     * @return norgprepaylimit
     */
    @JsonProperty("norgprepaylimit")
    public Double getNorgprepaylimit() {
      return norgprepaylimit;
    }

    /**
     * @param value norgprepaylimit
     */
    @JsonProperty("norgprepaylimit")
    public void setNorgprepaylimit(Double value) {
      this.norgprepaylimit = value;
    }

    /** Wire field norgprepaylimit2. */
    @JsonProperty("norgprepaylimit2")
    private Double norgprepaylimit2;

    /**
     * @return norgprepaylimit2
     */
    @JsonProperty("norgprepaylimit2")
    public Double getNorgprepaylimit2() {
      return norgprepaylimit2;
    }

    /**
     * @param value norgprepaylimit2
     */
    @JsonProperty("norgprepaylimit2")
    public void setNorgprepaylimit2(Double value) {
      this.norgprepaylimit2 = value;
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

    /** Wire field ntotalorigmny. */
    @JsonProperty("ntotalorigmny")
    private Double ntotalorigmny;

    /**
     * @return ntotalorigmny
     */
    @JsonProperty("ntotalorigmny")
    public Double getNtotalorigmny() {
      return ntotalorigmny;
    }

    /**
     * @param value ntotalorigmny
     */
    @JsonProperty("ntotalorigmny")
    public void setNtotalorigmny(Double value) {
      this.ntotalorigmny = value;
    }

    /** Wire field ntotalpiece. */
    @JsonProperty("ntotalpiece")
    private Double ntotalpiece;

    /**
     * @return ntotalpiece
     */
    @JsonProperty("ntotalpiece")
    public Double getNtotalpiece() {
      return ntotalpiece;
    }

    /**
     * @param value ntotalpiece
     */
    @JsonProperty("ntotalpiece")
    public void setNtotalpiece(Double value) {
      this.ntotalpiece = value;
    }

    /** Wire field ntotalvolume. */
    @JsonProperty("ntotalvolume")
    private Double ntotalvolume;

    /**
     * @return ntotalvolume
     */
    @JsonProperty("ntotalvolume")
    public Double getNtotalvolume() {
      return ntotalvolume;
    }

    /**
     * @param value ntotalvolume
     */
    @JsonProperty("ntotalvolume")
    public void setNtotalvolume(Double value) {
      this.ntotalvolume = value;
    }

    /** Wire field ntotalweight. */
    @JsonProperty("ntotalweight")
    private Double ntotalweight;

    /**
     * @return ntotalweight
     */
    @JsonProperty("ntotalweight")
    public Double getNtotalweight() {
      return ntotalweight;
    }

    /**
     * @param value ntotalweight
     */
    @JsonProperty("ntotalweight")
    public void setNtotalweight(Double value) {
      this.ntotalweight = value;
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

    /** Wire field pk_balatype. */
    @JsonProperty("pk_balatype")
    private String pk_balatype;

    /**
     * @return pk_balatype
     */
    @JsonProperty("pk_balatype")
    public String getPk_balatype() {
      return pk_balatype;
    }

    /**
     * @param value pk_balatype
     */
    @JsonProperty("pk_balatype")
    public void setPk_balatype(String value) {
      this.pk_balatype = value;
    }

    /** Wire field pk_balatype2. */
    @JsonProperty("pk_balatype2")
    private String pk_balatype2;

    /**
     * @return pk_balatype2
     */
    @JsonProperty("pk_balatype2")
    public String getPk_balatype2() {
      return pk_balatype2;
    }

    /**
     * @param value pk_balatype2
     */
    @JsonProperty("pk_balatype2")
    public void setPk_balatype2(String value) {
      this.pk_balatype2 = value;
    }

    /** Wire field pk_bankdoc. */
    @JsonProperty("pk_bankdoc")
    private String pk_bankdoc;

    /**
     * @return pk_bankdoc
     */
    @JsonProperty("pk_bankdoc")
    public String getPk_bankdoc() {
      return pk_bankdoc;
    }

    /**
     * @param value pk_bankdoc
     */
    @JsonProperty("pk_bankdoc")
    public void setPk_bankdoc(String value) {
      this.pk_bankdoc = value;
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

    /** Wire field pk_deliveradd. */
    @JsonProperty("pk_deliveradd")
    private String pk_deliveradd;

    /**
     * @return pk_deliveradd
     */
    @JsonProperty("pk_deliveradd")
    public String getPk_deliveradd() {
      return pk_deliveradd;
    }

    /**
     * @param value pk_deliveradd
     */
    @JsonProperty("pk_deliveradd")
    public void setPk_deliveradd(String value) {
      this.pk_deliveradd = value;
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

    /** Wire field pk_freezepsndoc. */
    @JsonProperty("pk_freezepsndoc")
    private String pk_freezepsndoc;

    /**
     * @return pk_freezepsndoc
     */
    @JsonProperty("pk_freezepsndoc")
    public String getPk_freezepsndoc() {
      return pk_freezepsndoc;
    }

    /**
     * @param value pk_freezepsndoc
     */
    @JsonProperty("pk_freezepsndoc")
    public void setPk_freezepsndoc(String value) {
      this.pk_freezepsndoc = value;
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

    /** Wire field pk_group2. */
    @JsonProperty("pk_group2")
    private String pk_group2;

    /**
     * @return pk_group2
     */
    @JsonProperty("pk_group2")
    public String getPk_group2() {
      return pk_group2;
    }

    /**
     * @param value pk_group2
     */
    @JsonProperty("pk_group2")
    public void setPk_group2(String value) {
      this.pk_group2 = value;
    }

    /** Wire field pk_invcsupllier. */
    @JsonProperty("pk_invcsupllier")
    private String pk_invcsupllier;

    /**
     * @return pk_invcsupllier
     */
    @JsonProperty("pk_invcsupllier")
    public String getPk_invcsupllier() {
      return pk_invcsupllier;
    }

    /**
     * @param value pk_invcsupllier
     */
    @JsonProperty("pk_invcsupllier")
    public void setPk_invcsupllier(String value) {
      this.pk_invcsupllier = value;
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

    /** Wire field pk_payment. */
    @JsonProperty("pk_payment")
    private String pk_payment;

    /**
     * @return pk_payment
     */
    @JsonProperty("pk_payment")
    public String getPk_payment() {
      return pk_payment;
    }

    /**
     * @param value pk_payment
     */
    @JsonProperty("pk_payment")
    public void setPk_payment(String value) {
      this.pk_payment = value;
    }

    /** Wire field pk_payterm. */
    @JsonProperty("pk_payterm")
    private String pk_payterm;

    /**
     * @return pk_payterm
     */
    @JsonProperty("pk_payterm")
    public String getPk_payterm() {
      return pk_payterm;
    }

    /**
     * @param value pk_payterm
     */
    @JsonProperty("pk_payterm")
    public void setPk_payterm(String value) {
      this.pk_payterm = value;
    }

    /** Wire field pk_project. */
    @JsonProperty("pk_project")
    private String pk_project;

    /**
     * @return pk_project
     */
    @JsonProperty("pk_project")
    public String getPk_project() {
      return pk_project;
    }

    /**
     * @param value pk_project
     */
    @JsonProperty("pk_project")
    public void setPk_project(String value) {
      this.pk_project = value;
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

    /** Wire field pk_recvcustomer. */
    @JsonProperty("pk_recvcustomer")
    private String pk_recvcustomer;

    /**
     * @return pk_recvcustomer
     */
    @JsonProperty("pk_recvcustomer")
    public String getPk_recvcustomer() {
      return pk_recvcustomer;
    }

    /**
     * @param value pk_recvcustomer
     */
    @JsonProperty("pk_recvcustomer")
    public void setPk_recvcustomer(String value) {
      this.pk_recvcustomer = value;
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

    /** Wire field tfreezetime. */
    @JsonProperty("tfreezetime")
    private String tfreezetime;

    /**
     * @return tfreezetime
     */
    @JsonProperty("tfreezetime")
    public String getTfreezetime() {
      return tfreezetime;
    }

    /**
     * @param value tfreezetime
     */
    @JsonProperty("tfreezetime")
    public void setTfreezetime(String value) {
      this.tfreezetime = value;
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

    /** Wire field vbankaccount. */
    @JsonProperty("vbankaccount")
    private String vbankaccount;

    /**
     * @return vbankaccount
     */
    @JsonProperty("vbankaccount")
    public String getVbankaccount() {
      return vbankaccount;
    }

    /**
     * @param value vbankaccount
     */
    @JsonProperty("vbankaccount")
    public void setVbankaccount(String value) {
      this.vbankaccount = value;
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

    /** Wire field vcoopordercode. */
    @JsonProperty("vcoopordercode")
    private String vcoopordercode;

    /**
     * @return vcoopordercode
     */
    @JsonProperty("vcoopordercode")
    public String getVcoopordercode() {
      return vcoopordercode;
    }

    /**
     * @param value vcoopordercode
     */
    @JsonProperty("vcoopordercode")
    public void setVcoopordercode(String value) {
      this.vcoopordercode = value;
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
    /** Wire field barriveclose. */
    @JsonProperty("barriveclose")
    private Boolean barriveclose;

    /**
     * @return barriveclose
     */
    @JsonProperty("barriveclose")
    public Boolean getBarriveclose() {
      return barriveclose;
    }

    /**
     * @param value barriveclose
     */
    @JsonProperty("barriveclose")
    public void setBarriveclose(Boolean value) {
      this.barriveclose = value;
    }

    /** Wire field bborrowpur. */
    @JsonProperty("bborrowpur")
    private Boolean bborrowpur;

    /**
     * @return bborrowpur
     */
    @JsonProperty("bborrowpur")
    public Boolean getBborrowpur() {
      return bborrowpur;
    }

    /**
     * @param value bborrowpur
     */
    @JsonProperty("bborrowpur")
    public void setBborrowpur(Boolean value) {
      this.bborrowpur = value;
    }

    /** Wire field binvoiceclose. */
    @JsonProperty("binvoiceclose")
    private Boolean binvoiceclose;

    /**
     * @return binvoiceclose
     */
    @JsonProperty("binvoiceclose")
    public Boolean getBinvoiceclose() {
      return binvoiceclose;
    }

    /**
     * @param value binvoiceclose
     */
    @JsonProperty("binvoiceclose")
    public void setBinvoiceclose(Boolean value) {
      this.binvoiceclose = value;
    }

    /** Wire field blargess. */
    @JsonProperty("blargess")
    private Boolean blargess;

    /**
     * @return blargess
     */
    @JsonProperty("blargess")
    public Boolean getBlargess() {
      return blargess;
    }

    /**
     * @param value blargess
     */
    @JsonProperty("blargess")
    public void setBlargess(Boolean value) {
      this.blargess = value;
    }

    /** Wire field bpayclose. */
    @JsonProperty("bpayclose")
    private Boolean bpayclose;

    /**
     * @return bpayclose
     */
    @JsonProperty("bpayclose")
    public Boolean getBpayclose() {
      return bpayclose;
    }

    /**
     * @param value bpayclose
     */
    @JsonProperty("bpayclose")
    public void setBpayclose(Boolean value) {
      this.bpayclose = value;
    }

    /** Wire field breceiveplan. */
    @JsonProperty("breceiveplan")
    private Boolean breceiveplan;

    /**
     * @return breceiveplan
     */
    @JsonProperty("breceiveplan")
    public Boolean getBreceiveplan() {
      return breceiveplan;
    }

    /**
     * @param value breceiveplan
     */
    @JsonProperty("breceiveplan")
    public void setBreceiveplan(Boolean value) {
      this.breceiveplan = value;
    }

    /** Wire field bstockclose. */
    @JsonProperty("bstockclose")
    private Boolean bstockclose;

    /**
     * @return bstockclose
     */
    @JsonProperty("bstockclose")
    public Boolean getBstockclose() {
      return bstockclose;
    }

    /**
     * @param value bstockclose
     */
    @JsonProperty("bstockclose")
    public void setBstockclose(Boolean value) {
      this.bstockclose = value;
    }

    /** Wire field btransclosed. */
    @JsonProperty("btransclosed")
    private Boolean btransclosed;

    /**
     * @return btransclosed
     */
    @JsonProperty("btransclosed")
    public Boolean getBtransclosed() {
      return btransclosed;
    }

    /**
     * @param value btransclosed
     */
    @JsonProperty("btransclosed")
    public void setBtransclosed(Boolean value) {
      this.btransclosed = value;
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

    /** Wire field ccontractid. */
    @JsonProperty("ccontractid")
    private String ccontractid;

    /**
     * @return ccontractid
     */
    @JsonProperty("ccontractid")
    public String getCcontractid() {
      return ccontractid;
    }

    /**
     * @param value ccontractid
     */
    @JsonProperty("ccontractid")
    public void setCcontractid(String value) {
      this.ccontractid = value;
    }

    /** Wire field ccontractrowid. */
    @JsonProperty("ccontractrowid")
    private String ccontractrowid;

    /**
     * @return ccontractrowid
     */
    @JsonProperty("ccontractrowid")
    public String getCcontractrowid() {
      return ccontractrowid;
    }

    /**
     * @param value ccontractrowid
     */
    @JsonProperty("ccontractrowid")
    public void setCcontractrowid(String value) {
      this.ccontractrowid = value;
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

    /** Wire field cdestiareaid. */
    @JsonProperty("cdestiareaid")
    private String cdestiareaid;

    /**
     * @return cdestiareaid
     */
    @JsonProperty("cdestiareaid")
    public String getCdestiareaid() {
      return cdestiareaid;
    }

    /**
     * @param value cdestiareaid
     */
    @JsonProperty("cdestiareaid")
    public void setCdestiareaid(String value) {
      this.cdestiareaid = value;
    }

    /** Wire field cdesticountryid. */
    @JsonProperty("cdesticountryid")
    private String cdesticountryid;

    /**
     * @return cdesticountryid
     */
    @JsonProperty("cdesticountryid")
    public String getCdesticountryid() {
      return cdesticountryid;
    }

    /**
     * @param value cdesticountryid
     */
    @JsonProperty("cdesticountryid")
    public void setCdesticountryid(String value) {
      this.cdesticountryid = value;
    }

    /** Wire field cdevaddrid. */
    @JsonProperty("cdevaddrid")
    private String cdevaddrid;

    /**
     * @return cdevaddrid
     */
    @JsonProperty("cdevaddrid")
    public String getCdevaddrid() {
      return cdevaddrid;
    }

    /**
     * @param value cdevaddrid
     */
    @JsonProperty("cdevaddrid")
    public void setCdevaddrid(String value) {
      this.cdevaddrid = value;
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

    /** Wire field cecbillbid. */
    @JsonProperty("cecbillbid")
    private String cecbillbid;

    /**
     * @return cecbillbid
     */
    @JsonProperty("cecbillbid")
    public String getCecbillbid() {
      return cecbillbid;
    }

    /**
     * @param value cecbillbid
     */
    @JsonProperty("cecbillbid")
    public void setCecbillbid(String value) {
      this.cecbillbid = value;
    }

    /** Wire field cecbillid. */
    @JsonProperty("cecbillid")
    private String cecbillid;

    /**
     * @return cecbillid
     */
    @JsonProperty("cecbillid")
    public String getCecbillid() {
      return cecbillid;
    }

    /**
     * @param value cecbillid
     */
    @JsonProperty("cecbillid")
    public void setCecbillid(String value) {
      this.cecbillid = value;
    }

    /** Wire field cectypecode. */
    @JsonProperty("cectypecode")
    private String cectypecode;

    /**
     * @return cectypecode
     */
    @JsonProperty("cectypecode")
    public String getCectypecode() {
      return cectypecode;
    }

    /**
     * @param value cectypecode
     */
    @JsonProperty("cectypecode")
    public void setCectypecode(String value) {
      this.cectypecode = value;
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

    /** Wire field chandler. */
    @JsonProperty("chandler")
    private String chandler;

    /**
     * @return chandler
     */
    @JsonProperty("chandler")
    public String getChandler() {
      return chandler;
    }

    /**
     * @param value chandler
     */
    @JsonProperty("chandler")
    public void setChandler(String value) {
      this.chandler = value;
    }

    /** Wire field corigareaid. */
    @JsonProperty("corigareaid")
    private String corigareaid;

    /**
     * @return corigareaid
     */
    @JsonProperty("corigareaid")
    public String getCorigareaid() {
      return corigareaid;
    }

    /**
     * @param value corigareaid
     */
    @JsonProperty("corigareaid")
    public void setCorigareaid(String value) {
      this.corigareaid = value;
    }

    /** Wire field corigcountryid. */
    @JsonProperty("corigcountryid")
    private String corigcountryid;

    /**
     * @return corigcountryid
     */
    @JsonProperty("corigcountryid")
    public String getCorigcountryid() {
      return corigcountryid;
    }

    /**
     * @param value corigcountryid
     */
    @JsonProperty("corigcountryid")
    public void setCorigcountryid(String value) {
      this.corigcountryid = value;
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

    /** Wire field cpraybillbid. */
    @JsonProperty("cpraybillbid")
    private String cpraybillbid;

    /**
     * @return cpraybillbid
     */
    @JsonProperty("cpraybillbid")
    public String getCpraybillbid() {
      return cpraybillbid;
    }

    /**
     * @param value cpraybillbid
     */
    @JsonProperty("cpraybillbid")
    public void setCpraybillbid(String value) {
      this.cpraybillbid = value;
    }

    /** Wire field cpraybillcode. */
    @JsonProperty("cpraybillcode")
    private String cpraybillcode;

    /**
     * @return cpraybillcode
     */
    @JsonProperty("cpraybillcode")
    public String getCpraybillcode() {
      return cpraybillcode;
    }

    /**
     * @param value cpraybillcode
     */
    @JsonProperty("cpraybillcode")
    public void setCpraybillcode(String value) {
      this.cpraybillcode = value;
    }

    /** Wire field cpraybillhid. */
    @JsonProperty("cpraybillhid")
    private String cpraybillhid;

    /**
     * @return cpraybillhid
     */
    @JsonProperty("cpraybillhid")
    public String getCpraybillhid() {
      return cpraybillhid;
    }

    /**
     * @param value cpraybillhid
     */
    @JsonProperty("cpraybillhid")
    public void setCpraybillhid(String value) {
      this.cpraybillhid = value;
    }

    /** Wire field cpraybillrowno. */
    @JsonProperty("cpraybillrowno")
    private String cpraybillrowno;

    /**
     * @return cpraybillrowno
     */
    @JsonProperty("cpraybillrowno")
    public String getCpraybillrowno() {
      return cpraybillrowno;
    }

    /**
     * @param value cpraybillrowno
     */
    @JsonProperty("cpraybillrowno")
    public void setCpraybillrowno(String value) {
      this.cpraybillrowno = value;
    }

    /** Wire field cpraytypecode. */
    @JsonProperty("cpraytypecode")
    private String cpraytypecode;

    /**
     * @return cpraytypecode
     */
    @JsonProperty("cpraytypecode")
    public String getCpraytypecode() {
      return cpraytypecode;
    }

    /**
     * @param value cpraytypecode
     */
    @JsonProperty("cpraytypecode")
    public void setCpraytypecode(String value) {
      this.cpraytypecode = value;
    }

    /** Wire field cpriceaudit_bb1id. */
    @JsonProperty("cpriceaudit_bb1id")
    private String cpriceaudit_bb1id;

    /**
     * @return cpriceaudit_bb1id
     */
    @JsonProperty("cpriceaudit_bb1id")
    public String getCpriceaudit_bb1id() {
      return cpriceaudit_bb1id;
    }

    /**
     * @param value cpriceaudit_bb1id
     */
    @JsonProperty("cpriceaudit_bb1id")
    public void setCpriceaudit_bb1id(String value) {
      this.cpriceaudit_bb1id = value;
    }

    /** Wire field cpriceaudit_bb1id2. */
    @JsonProperty("cpriceaudit_bb1id2")
    private String cpriceaudit_bb1id2;

    /**
     * @return cpriceaudit_bb1id2
     */
    @JsonProperty("cpriceaudit_bb1id2")
    public String getCpriceaudit_bb1id2() {
      return cpriceaudit_bb1id2;
    }

    /**
     * @param value cpriceaudit_bb1id2
     */
    @JsonProperty("cpriceaudit_bb1id2")
    public void setCpriceaudit_bb1id2(String value) {
      this.cpriceaudit_bb1id2 = value;
    }

    /** Wire field cpriceaudit_bid. */
    @JsonProperty("cpriceaudit_bid")
    private String cpriceaudit_bid;

    /**
     * @return cpriceaudit_bid
     */
    @JsonProperty("cpriceaudit_bid")
    public String getCpriceaudit_bid() {
      return cpriceaudit_bid;
    }

    /**
     * @param value cpriceaudit_bid
     */
    @JsonProperty("cpriceaudit_bid")
    public void setCpriceaudit_bid(String value) {
      this.cpriceaudit_bid = value;
    }

    /** Wire field cpriceauditid. */
    @JsonProperty("cpriceauditid")
    private String cpriceauditid;

    /**
     * @return cpriceauditid
     */
    @JsonProperty("cpriceauditid")
    public String getCpriceauditid() {
      return cpriceauditid;
    }

    /**
     * @param value cpriceauditid
     */
    @JsonProperty("cpriceauditid")
    public void setCpriceauditid(String value) {
      this.cpriceauditid = value;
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

    /** Wire field cqpbaseschemeid. */
    @JsonProperty("cqpbaseschemeid")
    private String cqpbaseschemeid;

    /**
     * @return cqpbaseschemeid
     */
    @JsonProperty("cqpbaseschemeid")
    public String getCqpbaseschemeid() {
      return cqpbaseschemeid;
    }

    /**
     * @param value cqpbaseschemeid
     */
    @JsonProperty("cqpbaseschemeid")
    public void setCqpbaseschemeid(String value) {
      this.cqpbaseschemeid = value;
    }

    /** Wire field cqtunitid. */
    @JsonProperty("cqtunitid")
    private String cqtunitid;

    /**
     * @return cqtunitid
     */
    @JsonProperty("cqtunitid")
    public String getCqtunitid() {
      return cqtunitid;
    }

    /**
     * @param value cqtunitid
     */
    @JsonProperty("cqtunitid")
    public void setCqtunitid(String value) {
      this.cqtunitid = value;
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

    /** Wire field ctaxcodeid. */
    @JsonProperty("ctaxcodeid")
    private String ctaxcodeid;

    /**
     * @return ctaxcodeid
     */
    @JsonProperty("ctaxcodeid")
    public String getCtaxcodeid() {
      return ctaxcodeid;
    }

    /**
     * @param value ctaxcodeid
     */
    @JsonProperty("ctaxcodeid")
    public void setCtaxcodeid(String value) {
      this.ctaxcodeid = value;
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

    /** Wire field cvenddevaddrid. */
    @JsonProperty("cvenddevaddrid")
    private String cvenddevaddrid;

    /**
     * @return cvenddevaddrid
     */
    @JsonProperty("cvenddevaddrid")
    public String getCvenddevaddrid() {
      return cvenddevaddrid;
    }

    /**
     * @param value cvenddevaddrid
     */
    @JsonProperty("cvenddevaddrid")
    public void setCvenddevaddrid(String value) {
      this.cvenddevaddrid = value;
    }

    /** Wire field cvenddevareaid. */
    @JsonProperty("cvenddevareaid")
    private String cvenddevareaid;

    /**
     * @return cvenddevareaid
     */
    @JsonProperty("cvenddevareaid")
    public String getCvenddevareaid() {
      return cvenddevareaid;
    }

    /**
     * @param value cvenddevareaid
     */
    @JsonProperty("cvenddevareaid")
    public void setCvenddevareaid(String value) {
      this.cvenddevareaid = value;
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

    /** Wire field dconfirmdate. */
    @JsonProperty("dconfirmdate")
    private String dconfirmdate;

    /**
     * @return dconfirmdate
     */
    @JsonProperty("dconfirmdate")
    public String getDconfirmdate() {
      return dconfirmdate;
    }

    /**
     * @param value dconfirmdate
     */
    @JsonProperty("dconfirmdate")
    public void setDconfirmdate(String value) {
      this.dconfirmdate = value;
    }

    /** Wire field dcorrectdate. */
    @JsonProperty("dcorrectdate")
    private String dcorrectdate;

    /**
     * @return dcorrectdate
     */
    @JsonProperty("dcorrectdate")
    public String getDcorrectdate() {
      return dcorrectdate;
    }

    /**
     * @param value dcorrectdate
     */
    @JsonProperty("dcorrectdate")
    public void setDcorrectdate(String value) {
      this.dcorrectdate = value;
    }

    /** Wire field dorigplanarrvdate. */
    @JsonProperty("dorigplanarrvdate")
    private String dorigplanarrvdate;

    /**
     * @return dorigplanarrvdate
     */
    @JsonProperty("dorigplanarrvdate")
    public String getDorigplanarrvdate() {
      return dorigplanarrvdate;
    }

    /**
     * @param value dorigplanarrvdate
     */
    @JsonProperty("dorigplanarrvdate")
    public void setDorigplanarrvdate(String value) {
      this.dorigplanarrvdate = value;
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

    /** Wire field factpurtype. */
    @JsonProperty("factpurtype")
    private Integer factpurtype;

    /**
     * @return factpurtype
     */
    @JsonProperty("factpurtype")
    public Integer getFactpurtype() {
      return factpurtype;
    }

    /**
     * @param value factpurtype
     */
    @JsonProperty("factpurtype")
    public void setFactpurtype(Integer value) {
      this.factpurtype = value;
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

    /** Wire field fisactive. */
    @JsonProperty("fisactive")
    private Integer fisactive;

    /**
     * @return fisactive
     */
    @JsonProperty("fisactive")
    public Integer getFisactive() {
      return fisactive;
    }

    /**
     * @param value fisactive
     */
    @JsonProperty("fisactive")
    public void setFisactive(Integer value) {
      this.fisactive = value;
    }

    /** Wire field fneedpurtype. */
    @JsonProperty("fneedpurtype")
    private Integer fneedpurtype;

    /**
     * @return fneedpurtype
     */
    @JsonProperty("fneedpurtype")
    public Integer getFneedpurtype() {
      return fneedpurtype;
    }

    /**
     * @param value fneedpurtype
     */
    @JsonProperty("fneedpurtype")
    public void setFneedpurtype(Integer value) {
      this.fneedpurtype = value;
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

    /** Wire field istorestatus. */
    @JsonProperty("istorestatus")
    private Integer istorestatus;

    /**
     * @return istorestatus
     */
    @JsonProperty("istorestatus")
    public Integer getIstorestatus() {
      return istorestatus;
    }

    /**
     * @param value istorestatus
     */
    @JsonProperty("istorestatus")
    public void setIstorestatus(Integer value) {
      this.istorestatus = value;
    }

    /** Wire field nacccancelinvmny. */
    @JsonProperty("nacccancelinvmny")
    private Double nacccancelinvmny;

    /**
     * @return nacccancelinvmny
     */
    @JsonProperty("nacccancelinvmny")
    public Double getNacccancelinvmny() {
      return nacccancelinvmny;
    }

    /**
     * @param value nacccancelinvmny
     */
    @JsonProperty("nacccancelinvmny")
    public void setNacccancelinvmny(Double value) {
      this.nacccancelinvmny = value;
    }

    /** Wire field naccumarrvnum. */
    @JsonProperty("naccumarrvnum")
    private Double naccumarrvnum;

    /**
     * @return naccumarrvnum
     */
    @JsonProperty("naccumarrvnum")
    public Double getNaccumarrvnum() {
      return naccumarrvnum;
    }

    /**
     * @param value naccumarrvnum
     */
    @JsonProperty("naccumarrvnum")
    public void setNaccumarrvnum(Double value) {
      this.naccumarrvnum = value;
    }

    /** Wire field naccumdevnum. */
    @JsonProperty("naccumdevnum")
    private Double naccumdevnum;

    /**
     * @return naccumdevnum
     */
    @JsonProperty("naccumdevnum")
    public Double getNaccumdevnum() {
      return naccumdevnum;
    }

    /**
     * @param value naccumdevnum
     */
    @JsonProperty("naccumdevnum")
    public void setNaccumdevnum(Double value) {
      this.naccumdevnum = value;
    }

    /** Wire field naccuminvoicemny. */
    @JsonProperty("naccuminvoicemny")
    private Double naccuminvoicemny;

    /**
     * @return naccuminvoicemny
     */
    @JsonProperty("naccuminvoicemny")
    public Double getNaccuminvoicemny() {
      return naccuminvoicemny;
    }

    /**
     * @param value naccuminvoicemny
     */
    @JsonProperty("naccuminvoicemny")
    public void setNaccuminvoicemny(Double value) {
      this.naccuminvoicemny = value;
    }

    /** Wire field naccuminvoicenum. */
    @JsonProperty("naccuminvoicenum")
    private Double naccuminvoicenum;

    /**
     * @return naccuminvoicenum
     */
    @JsonProperty("naccuminvoicenum")
    public Double getNaccuminvoicenum() {
      return naccuminvoicenum;
    }

    /**
     * @param value naccuminvoicenum
     */
    @JsonProperty("naccuminvoicenum")
    public void setNaccuminvoicenum(Double value) {
      this.naccuminvoicenum = value;
    }

    /** Wire field naccumpickupnum. */
    @JsonProperty("naccumpickupnum")
    private Double naccumpickupnum;

    /**
     * @return naccumpickupnum
     */
    @JsonProperty("naccumpickupnum")
    public Double getNaccumpickupnum() {
      return naccumpickupnum;
    }

    /**
     * @param value naccumpickupnum
     */
    @JsonProperty("naccumpickupnum")
    public void setNaccumpickupnum(Double value) {
      this.naccumpickupnum = value;
    }

    /** Wire field naccumrpnum. */
    @JsonProperty("naccumrpnum")
    private Double naccumrpnum;

    /**
     * @return naccumrpnum
     */
    @JsonProperty("naccumrpnum")
    public Double getNaccumrpnum() {
      return naccumrpnum;
    }

    /**
     * @param value naccumrpnum
     */
    @JsonProperty("naccumrpnum")
    public void setNaccumrpnum(Double value) {
      this.naccumrpnum = value;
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

    /** Wire field naccumwastnum. */
    @JsonProperty("naccumwastnum")
    private Double naccumwastnum;

    /**
     * @return naccumwastnum
     */
    @JsonProperty("naccumwastnum")
    public Double getNaccumwastnum() {
      return naccumwastnum;
    }

    /**
     * @param value naccumwastnum
     */
    @JsonProperty("naccumwastnum")
    public void setNaccumwastnum(Double value) {
      this.naccumwastnum = value;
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

    /** Wire field nbackarrvnum. */
    @JsonProperty("nbackarrvnum")
    private String nbackarrvnum;

    /**
     * @return nbackarrvnum
     */
    @JsonProperty("nbackarrvnum")
    public String getNbackarrvnum() {
      return nbackarrvnum;
    }

    /**
     * @param value nbackarrvnum
     */
    @JsonProperty("nbackarrvnum")
    public void setNbackarrvnum(String value) {
      this.nbackarrvnum = value;
    }

    /** Wire field nbackstorenum. */
    @JsonProperty("nbackstorenum")
    private String nbackstorenum;

    /**
     * @return nbackstorenum
     */
    @JsonProperty("nbackstorenum")
    public String getNbackstorenum() {
      return nbackstorenum;
    }

    /**
     * @param value nbackstorenum
     */
    @JsonProperty("nbackstorenum")
    public void setNbackstorenum(String value) {
      this.nbackstorenum = value;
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

    /** Wire field ncanarrivenum. */
    @JsonProperty("ncanarrivenum")
    private String ncanarrivenum;

    /**
     * @return ncanarrivenum
     */
    @JsonProperty("ncanarrivenum")
    public String getNcanarrivenum() {
      return ncanarrivenum;
    }

    /**
     * @param value ncanarrivenum
     */
    @JsonProperty("ncanarrivenum")
    public void setNcanarrivenum(String value) {
      this.ncanarrivenum = value;
    }

    /** Wire field ncaninnum. */
    @JsonProperty("ncaninnum")
    private String ncaninnum;

    /**
     * @return ncaninnum
     */
    @JsonProperty("ncaninnum")
    public String getNcaninnum() {
      return ncaninnum;
    }

    /**
     * @param value ncaninnum
     */
    @JsonProperty("ncaninnum")
    public void setNcaninnum(String value) {
      this.ncaninnum = value;
    }

    /** Wire field ncaninvoicenum. */
    @JsonProperty("ncaninvoicenum")
    private String ncaninvoicenum;

    /**
     * @return ncaninvoicenum
     */
    @JsonProperty("ncaninvoicenum")
    public String getNcaninvoicenum() {
      return ncaninvoicenum;
    }

    /**
     * @param value ncaninvoicenum
     */
    @JsonProperty("ncaninvoicenum")
    public void setNcaninvoicenum(String value) {
      this.ncaninvoicenum = value;
    }

    /** Wire field nconfirmmny. */
    @JsonProperty("nconfirmmny")
    private String nconfirmmny;

    /**
     * @return nconfirmmny
     */
    @JsonProperty("nconfirmmny")
    public String getNconfirmmny() {
      return nconfirmmny;
    }

    /**
     * @param value nconfirmmny
     */
    @JsonProperty("nconfirmmny")
    public void setNconfirmmny(String value) {
      this.nconfirmmny = value;
    }

    /** Wire field nconfirmnum. */
    @JsonProperty("nconfirmnum")
    private String nconfirmnum;

    /**
     * @return nconfirmnum
     */
    @JsonProperty("nconfirmnum")
    public String getNconfirmnum() {
      return nconfirmnum;
    }

    /**
     * @param value nconfirmnum
     */
    @JsonProperty("nconfirmnum")
    public void setNconfirmnum(String value) {
      this.nconfirmnum = value;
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

    /** Wire field nfeemny. */
    @JsonProperty("nfeemny")
    private String nfeemny;

    /**
     * @return nfeemny
     */
    @JsonProperty("nfeemny")
    public String getNfeemny() {
      return nfeemny;
    }

    /**
     * @param value nfeemny
     */
    @JsonProperty("nfeemny")
    public void setNfeemny(String value) {
      this.nfeemny = value;
    }

    /** Wire field nglobalexchgrate. */
    @JsonProperty("nglobalexchgrate")
    private String nglobalexchgrate;

    /**
     * @return nglobalexchgrate
     */
    @JsonProperty("nglobalexchgrate")
    public String getNglobalexchgrate() {
      return nglobalexchgrate;
    }

    /**
     * @param value nglobalexchgrate
     */
    @JsonProperty("nglobalexchgrate")
    public void setNglobalexchgrate(String value) {
      this.nglobalexchgrate = value;
    }

    /** Wire field nglobalmny. */
    @JsonProperty("nglobalmny")
    private String nglobalmny;

    /**
     * @return nglobalmny
     */
    @JsonProperty("nglobalmny")
    public String getNglobalmny() {
      return nglobalmny;
    }

    /**
     * @param value nglobalmny
     */
    @JsonProperty("nglobalmny")
    public void setNglobalmny(String value) {
      this.nglobalmny = value;
    }

    /** Wire field nglobaltaxmny. */
    @JsonProperty("nglobaltaxmny")
    private String nglobaltaxmny;

    /**
     * @return nglobaltaxmny
     */
    @JsonProperty("nglobaltaxmny")
    public String getNglobaltaxmny() {
      return nglobaltaxmny;
    }

    /**
     * @param value nglobaltaxmny
     */
    @JsonProperty("nglobaltaxmny")
    public void setNglobaltaxmny(String value) {
      this.nglobaltaxmny = value;
    }

    /** Wire field ngroupexchgrate. */
    @JsonProperty("ngroupexchgrate")
    private String ngroupexchgrate;

    /**
     * @return ngroupexchgrate
     */
    @JsonProperty("ngroupexchgrate")
    public String getNgroupexchgrate() {
      return ngroupexchgrate;
    }

    /**
     * @param value ngroupexchgrate
     */
    @JsonProperty("ngroupexchgrate")
    public void setNgroupexchgrate(String value) {
      this.ngroupexchgrate = value;
    }

    /** Wire field ngroupmny. */
    @JsonProperty("ngroupmny")
    private String ngroupmny;

    /**
     * @return ngroupmny
     */
    @JsonProperty("ngroupmny")
    public String getNgroupmny() {
      return ngroupmny;
    }

    /**
     * @param value ngroupmny
     */
    @JsonProperty("ngroupmny")
    public void setNgroupmny(String value) {
      this.ngroupmny = value;
    }

    /** Wire field ngrouptaxmny. */
    @JsonProperty("ngrouptaxmny")
    private String ngrouptaxmny;

    /**
     * @return ngrouptaxmny
     */
    @JsonProperty("ngrouptaxmny")
    public String getNgrouptaxmny() {
      return ngrouptaxmny;
    }

    /**
     * @param value ngrouptaxmny
     */
    @JsonProperty("ngrouptaxmny")
    public void setNgrouptaxmny(String value) {
      this.ngrouptaxmny = value;
    }

    /** Wire field nitemdiscountrate. */
    @JsonProperty("nitemdiscountrate")
    private String nitemdiscountrate;

    /**
     * @return nitemdiscountrate
     */
    @JsonProperty("nitemdiscountrate")
    public String getNitemdiscountrate() {
      return nitemdiscountrate;
    }

    /**
     * @param value nitemdiscountrate
     */
    @JsonProperty("nitemdiscountrate")
    public void setNitemdiscountrate(String value) {
      this.nitemdiscountrate = value;
    }

    /** Wire field nmaxprice. */
    @JsonProperty("nmaxprice")
    private String nmaxprice;

    /**
     * @return nmaxprice
     */
    @JsonProperty("nmaxprice")
    public String getNmaxprice() {
      return nmaxprice;
    }

    /**
     * @param value nmaxprice
     */
    @JsonProperty("nmaxprice")
    public void setNmaxprice(String value) {
      this.nmaxprice = value;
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

    /** Wire field nnopayorgmny. */
    @JsonProperty("nnopayorgmny")
    private String nnopayorgmny;

    /**
     * @return nnopayorgmny
     */
    @JsonProperty("nnopayorgmny")
    public String getNnopayorgmny() {
      return nnopayorgmny;
    }

    /**
     * @param value nnopayorgmny
     */
    @JsonProperty("nnopayorgmny")
    public void setNnopayorgmny(String value) {
      this.nnopayorgmny = value;
    }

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

    /** Wire field norigordernum. */
    @JsonProperty("norigordernum")
    private String norigordernum;

    /**
     * @return norigordernum
     */
    @JsonProperty("norigordernum")
    public String getNorigordernum() {
      return norigordernum;
    }

    /**
     * @param value norigordernum
     */
    @JsonProperty("norigordernum")
    public void setNorigordernum(String value) {
      this.norigordernum = value;
    }

    /** Wire field norigorderprice. */
    @JsonProperty("norigorderprice")
    private String norigorderprice;

    /**
     * @return norigorderprice
     */
    @JsonProperty("norigorderprice")
    public String getNorigorderprice() {
      return norigorderprice;
    }

    /**
     * @param value norigorderprice
     */
    @JsonProperty("norigorderprice")
    public void setNorigorderprice(String value) {
      this.norigorderprice = value;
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

    /** Wire field npacknum. */
    @JsonProperty("npacknum")
    private String npacknum;

    /**
     * @return npacknum
     */
    @JsonProperty("npacknum")
    public String getNpacknum() {
      return npacknum;
    }

    /**
     * @param value npacknum
     */
    @JsonProperty("npacknum")
    public void setNpacknum(String value) {
      this.npacknum = value;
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

    /** Wire field nsendplannum. */
    @JsonProperty("nsendplannum")
    private String nsendplannum;

    /**
     * @return nsendplannum
     */
    @JsonProperty("nsendplannum")
    public String getNsendplannum() {
      return nsendplannum;
    }

    /**
     * @param value nsendplannum
     */
    @JsonProperty("nsendplannum")
    public void setNsendplannum(String value) {
      this.nsendplannum = value;
    }

    /** Wire field nsourcenum. */
    @JsonProperty("nsourcenum")
    private String nsourcenum;

    /**
     * @return nsourcenum
     */
    @JsonProperty("nsourcenum")
    public String getNsourcenum() {
      return nsourcenum;
    }

    /**
     * @param value nsourcenum
     */
    @JsonProperty("nsourcenum")
    public void setNsourcenum(String value) {
      this.nsourcenum = value;
    }

    /** Wire field nsuprsnum. */
    @JsonProperty("nsuprsnum")
    private String nsuprsnum;

    /**
     * @return nsuprsnum
     */
    @JsonProperty("nsuprsnum")
    public String getNsuprsnum() {
      return nsuprsnum;
    }

    /**
     * @param value nsuprsnum
     */
    @JsonProperty("nsuprsnum")
    public void setNsuprsnum(String value) {
      this.nsuprsnum = value;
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

    /** Wire field pk_arrvstoorg. */
    @JsonProperty("pk_arrvstoorg")
    private String pk_arrvstoorg;

    /**
     * @return pk_arrvstoorg
     */
    @JsonProperty("pk_arrvstoorg")
    public String getPk_arrvstoorg() {
      return pk_arrvstoorg;
    }

    /**
     * @param value pk_arrvstoorg
     */
    @JsonProperty("pk_arrvstoorg")
    public void setPk_arrvstoorg(String value) {
      this.pk_arrvstoorg = value;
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

    /** Wire field pk_cenpurule_b. */
    @JsonProperty("pk_cenpurule_b")
    private String pk_cenpurule_b;

    /**
     * @return pk_cenpurule_b
     */
    @JsonProperty("pk_cenpurule_b")
    public String getPk_cenpurule_b() {
      return pk_cenpurule_b;
    }

    /**
     * @param value pk_cenpurule_b
     */
    @JsonProperty("pk_cenpurule_b")
    public void setPk_cenpurule_b(String value) {
      this.pk_cenpurule_b = value;
    }

    /** Wire field pk_detail_info. */
    @JsonProperty("pk_detail_info")
    private String pk_detail_info;

    /**
     * @return pk_detail_info
     */
    @JsonProperty("pk_detail_info")
    public String getPk_detail_info() {
      return pk_detail_info;
    }

    /**
     * @param value pk_detail_info
     */
    @JsonProperty("pk_detail_info")
    public void setPk_detail_info(String value) {
      this.pk_detail_info = value;
    }

    /** Wire field pk_discount. */
    @JsonProperty("pk_discount")
    private String pk_discount;

    /**
     * @return pk_discount
     */
    @JsonProperty("pk_discount")
    public String getPk_discount() {
      return pk_discount;
    }

    /**
     * @param value pk_discount
     */
    @JsonProperty("pk_discount")
    public void setPk_discount(String value) {
      this.pk_discount = value;
    }

    /** Wire field pk_flowstockorg. */
    @JsonProperty("pk_flowstockorg")
    private String pk_flowstockorg;

    /**
     * @return pk_flowstockorg
     */
    @JsonProperty("pk_flowstockorg")
    public String getPk_flowstockorg() {
      return pk_flowstockorg;
    }

    /**
     * @param value pk_flowstockorg
     */
    @JsonProperty("pk_flowstockorg")
    public void setPk_flowstockorg(String value) {
      this.pk_flowstockorg = value;
    }

    /** Wire field pk_flowstockorg_v. */
    @JsonProperty("pk_flowstockorg_v")
    private String pk_flowstockorg_v;

    /**
     * @return pk_flowstockorg_v
     */
    @JsonProperty("pk_flowstockorg_v")
    public String getPk_flowstockorg_v() {
      return pk_flowstockorg_v;
    }

    /**
     * @param value pk_flowstockorg_v
     */
    @JsonProperty("pk_flowstockorg_v")
    public void setPk_flowstockorg_v(String value) {
      this.pk_flowstockorg_v = value;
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

    /** Wire field pk_receiveaddress. */
    @JsonProperty("pk_receiveaddress")
    private String pk_receiveaddress;

    /**
     * @return pk_receiveaddress
     */
    @JsonProperty("pk_receiveaddress")
    public String getPk_receiveaddress() {
      return pk_receiveaddress;
    }

    /**
     * @param value pk_receiveaddress
     */
    @JsonProperty("pk_receiveaddress")
    public void setPk_receiveaddress(String value) {
      this.pk_receiveaddress = value;
    }

    /** Wire field pk_receiveplan. */
    @JsonProperty("pk_receiveplan")
    private String pk_receiveplan;

    /**
     * @return pk_receiveplan
     */
    @JsonProperty("pk_receiveplan")
    public String getPk_receiveplan() {
      return pk_receiveplan;
    }

    /**
     * @param value pk_receiveplan
     */
    @JsonProperty("pk_receiveplan")
    public void setPk_receiveplan(String value) {
      this.pk_receiveplan = value;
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

    /** Wire field pk_reqcorp. */
    @JsonProperty("pk_reqcorp")
    private String pk_reqcorp;

    /**
     * @return pk_reqcorp
     */
    @JsonProperty("pk_reqcorp")
    public String getPk_reqcorp() {
      return pk_reqcorp;
    }

    /**
     * @param value pk_reqcorp
     */
    @JsonProperty("pk_reqcorp")
    public void setPk_reqcorp(String value) {
      this.pk_reqcorp = value;
    }

    /** Wire field pk_reqdept. */
    @JsonProperty("pk_reqdept")
    private String pk_reqdept;

    /**
     * @return pk_reqdept
     */
    @JsonProperty("pk_reqdept")
    public String getPk_reqdept() {
      return pk_reqdept;
    }

    /**
     * @param value pk_reqdept
     */
    @JsonProperty("pk_reqdept")
    public void setPk_reqdept(String value) {
      this.pk_reqdept = value;
    }

    /** Wire field pk_reqdept_v. */
    @JsonProperty("pk_reqdept_v")
    private String pk_reqdept_v;

    /**
     * @return pk_reqdept_v
     */
    @JsonProperty("pk_reqdept_v")
    public String getPk_reqdept_v() {
      return pk_reqdept_v;
    }

    /**
     * @param value pk_reqdept_v
     */
    @JsonProperty("pk_reqdept_v")
    public void setPk_reqdept_v(String value) {
      this.pk_reqdept_v = value;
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

    /** Wire field pk_reqstordoc. */
    @JsonProperty("pk_reqstordoc")
    private String pk_reqstordoc;

    /**
     * @return pk_reqstordoc
     */
    @JsonProperty("pk_reqstordoc")
    public String getPk_reqstordoc() {
      return pk_reqstordoc;
    }

    /**
     * @param value pk_reqstordoc
     */
    @JsonProperty("pk_reqstordoc")
    public void setPk_reqstordoc(String value) {
      this.pk_reqstordoc = value;
    }

    /** Wire field pk_schedule. */
    @JsonProperty("pk_schedule")
    private String pk_schedule;

    /**
     * @return pk_schedule
     */
    @JsonProperty("pk_schedule")
    public String getPk_schedule() {
      return pk_schedule;
    }

    /**
     * @param value pk_schedule
     */
    @JsonProperty("pk_schedule")
    public void setPk_schedule(String value) {
      this.pk_schedule = value;
    }

    /** Wire field pk_schedule_b. */
    @JsonProperty("pk_schedule_b")
    private String pk_schedule_b;

    /**
     * @return pk_schedule_b
     */
    @JsonProperty("pk_schedule_b")
    public String getPk_schedule_b() {
      return pk_schedule_b;
    }

    /**
     * @param value pk_schedule_b
     */
    @JsonProperty("pk_schedule_b")
    public void setPk_schedule_b(String value) {
      this.pk_schedule_b = value;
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

    /** Wire field pk_srcorder_b. */
    @JsonProperty("pk_srcorder_b")
    private String pk_srcorder_b;

    /**
     * @return pk_srcorder_b
     */
    @JsonProperty("pk_srcorder_b")
    public String getPk_srcorder_b() {
      return pk_srcorder_b;
    }

    /**
     * @param value pk_srcorder_b
     */
    @JsonProperty("pk_srcorder_b")
    public void setPk_srcorder_b(String value) {
      this.pk_srcorder_b = value;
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
  }
}
