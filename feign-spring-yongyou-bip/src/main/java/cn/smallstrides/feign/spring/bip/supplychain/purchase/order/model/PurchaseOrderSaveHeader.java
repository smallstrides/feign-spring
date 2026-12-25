package cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

/**
 * Purchase order header shared by the save request and result.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderSaveHeader {

  /** BIP field approver. */
  @JsonProperty("approver")
  private String approver;

  /** @return approver */
  public String getApprover() {
    return approver;
  }

  /** @param value approver */
  public void setApprover(String value) {
    this.approver = value;
  }

  /** BIP field bcooptoso. */
  @JsonProperty("bcooptoso")
  private Boolean bcooptoso;

  /** @return bcooptoso */
  public Boolean getBcooptoso() {
    return bcooptoso;
  }

  /** @param value bcooptoso */
  public void setBcooptoso(Boolean value) {
    this.bcooptoso = value;
  }

  /** BIP field bdirect. */
  @JsonProperty("bdirect")
  private Boolean bdirect;

  /** @return bdirect */
  public Boolean getBdirect() {
    return bdirect;
  }

  /** @param value bdirect */
  public void setBdirect(Boolean value) {
    this.bdirect = value;
  }

  /** BIP field bfinalclose. */
  @JsonProperty("bfinalclose")
  private Boolean bfinalclose;

  /** @return bfinalclose */
  public Boolean getBfinalclose() {
    return bfinalclose;
  }

  /** @param value bfinalclose */
  public void setBfinalclose(Boolean value) {
    this.bfinalclose = value;
  }

  /** BIP field bfrozen. */
  @JsonProperty("bfrozen")
  private Boolean bfrozen;

  /** @return bfrozen */
  public Boolean getBfrozen() {
    return bfrozen;
  }

  /** @param value bfrozen */
  public void setBfrozen(Boolean value) {
    this.bfrozen = value;
  }

  /** BIP field billmaker. */
  @JsonProperty("billmaker")
  private String billmaker;

  /** @return billmaker */
  public String getBillmaker() {
    return billmaker;
  }

  /** @param value billmaker */
  public void setBillmaker(String value) {
    this.billmaker = value;
  }

  /** BIP field bislatest. */
  @JsonProperty("bislatest")
  private Boolean bislatest;

  /** @return bislatest */
  public Boolean getBislatest() {
    return bislatest;
  }

  /** @param value bislatest */
  public void setBislatest(Boolean value) {
    this.bislatest = value;
  }

  /** BIP field bisreplenish. */
  @JsonProperty("bisreplenish")
  private Boolean bisreplenish;

  /** @return bisreplenish */
  public Boolean getBisreplenish() {
    return bisreplenish;
  }

  /** @param value bisreplenish */
  public void setBisreplenish(Boolean value) {
    this.bisreplenish = value;
  }

  /** BIP field bpublish. */
  @JsonProperty("bpublish")
  private Boolean bpublish;

  /** @return bpublish */
  public Boolean getBpublish() {
    return bpublish;
  }

  /** @param value bpublish */
  public void setBpublish(Boolean value) {
    this.bpublish = value;
  }

  /** BIP field brefwhenreturn. */
  @JsonProperty("brefwhenreturn")
  private Boolean brefwhenreturn;

  /** @return brefwhenreturn */
  public Boolean getBrefwhenreturn() {
    return brefwhenreturn;
  }

  /** @param value brefwhenreturn */
  public void setBrefwhenreturn(Boolean value) {
    this.brefwhenreturn = value;
  }

  /** BIP field breleasedover. */
  @JsonProperty("breleasedover")
  private Boolean breleasedover;

  /** @return breleasedover */
  public Boolean getBreleasedover() {
    return breleasedover;
  }

  /** @param value breleasedover */
  public void setBreleasedover(Boolean value) {
    this.breleasedover = value;
  }

  /** BIP field breturn. */
  @JsonProperty("breturn")
  private Boolean breturn;

  /** @return breturn */
  public Boolean getBreturn() {
    return breturn;
  }

  /** @param value breturn */
  public void setBreturn(Boolean value) {
    this.breturn = value;
  }

  /** BIP field bsocooptome. */
  @JsonProperty("bsocooptome")
  private Boolean bsocooptome;

  /** @return bsocooptome */
  public Boolean getBsocooptome() {
    return bsocooptome;
  }

  /** @param value bsocooptome */
  public void setBsocooptome(Boolean value) {
    this.bsocooptome = value;
  }

  /** BIP field ccontracttextpath. */
  @JsonProperty("ccontracttextpath")
  private String ccontracttextpath;

  /** @return ccontracttextpath */
  public String getCcontracttextpath() {
    return ccontracttextpath;
  }

  /** @param value ccontracttextpath */
  public void setCcontracttextpath(String value) {
    this.ccontracttextpath = value;
  }

  /** BIP field cemployeeid. */
  @JsonProperty("cemployeeid")
  private String cemployeeid;

  /** @return cemployeeid */
  public String getCemployeeid() {
    return cemployeeid;
  }

  /** @param value cemployeeid */
  public void setCemployeeid(String value) {
    this.cemployeeid = value;
  }

  /** BIP field corigcurrencyid. */
  @JsonProperty("corigcurrencyid")
  private String corigcurrencyid;

  /** @return corigcurrencyid */
  public String getCorigcurrencyid() {
    return corigcurrencyid;
  }

  /** @param value corigcurrencyid */
  public void setCorigcurrencyid(String value) {
    this.corigcurrencyid = value;
  }

  /** BIP field creationtime. */
  @JsonProperty("creationtime")
  private String creationtime;

  /** @return creationtime */
  public String getCreationtime() {
    return creationtime;
  }

  /** @param value creationtime */
  public void setCreationtime(String value) {
    this.creationtime = value;
  }

  /** BIP field creator. */
  @JsonProperty("creator")
  private String creator;

  /** @return creator */
  public String getCreator() {
    return creator;
  }

  /** @param value creator */
  public void setCreator(String value) {
    this.creator = value;
  }

  /** BIP field crevisepsn. */
  @JsonProperty("crevisepsn")
  private String crevisepsn;

  /** @return crevisepsn */
  public String getCrevisepsn() {
    return crevisepsn;
  }

  /** @param value crevisepsn */
  public void setCrevisepsn(String value) {
    this.crevisepsn = value;
  }

  /** BIP field ctradewordid. */
  @JsonProperty("ctradewordid")
  private String ctradewordid;

  /** @return ctradewordid */
  public String getCtradewordid() {
    return ctradewordid;
  }

  /** @param value ctradewordid */
  public void setCtradewordid(String value) {
    this.ctradewordid = value;
  }

  /** BIP field ctrantypeid. */
  @JsonProperty("ctrantypeid")
  private String ctrantypeid;

  /** @return ctrantypeid */
  public String getCtrantypeid() {
    return ctrantypeid;
  }

  /** @param value ctrantypeid */
  public void setCtrantypeid(String value) {
    this.ctrantypeid = value;
  }

  /** Order date. */
  @JsonProperty("dbilldate")
  private String dbilldate;

  /** @return dbilldate */
  public String getDbilldate() {
    return dbilldate;
  }

  /** @param value dbilldate */
  public void setDbilldate(String value) {
    this.dbilldate = value;
  }

  /** BIP field dclosedate. */
  @JsonProperty("dclosedate")
  private String dclosedate;

  /** @return dclosedate */
  public String getDclosedate() {
    return dclosedate;
  }

  /** @param value dclosedate */
  public void setDclosedate(String value) {
    this.dclosedate = value;
  }

  /** BIP field dmakedate. */
  @JsonProperty("dmakedate")
  private String dmakedate;

  /** @return dmakedate */
  public String getDmakedate() {
    return dmakedate;
  }

  /** @param value dmakedate */
  public void setDmakedate(String value) {
    this.dmakedate = value;
  }

  /** BIP field fhtaxtypeflag. */
  @JsonProperty("fhtaxtypeflag")
  private Integer fhtaxtypeflag;

  /** @return fhtaxtypeflag */
  public Integer getFhtaxtypeflag() {
    return fhtaxtypeflag;
  }

  /** @param value fhtaxtypeflag */
  public void setFhtaxtypeflag(Integer value) {
    this.fhtaxtypeflag = value;
  }

  /** BIP field forderstatus. */
  @JsonProperty("forderstatus")
  private Integer forderstatus;

  /** @return forderstatus */
  public Integer getForderstatus() {
    return forderstatus;
  }

  /** @param value forderstatus */
  public void setForderstatus(Integer value) {
    this.forderstatus = value;
  }

  /** BIP field iprintegercount. */
  @JsonProperty("iprintegercount")
  private Integer iprintegercount;

  /** @return iprintegercount */
  public Integer getIprintegercount() {
    return iprintegercount;
  }

  /** @param value iprintegercount */
  public void setIprintegercount(Integer value) {
    this.iprintegercount = value;
  }

  /** BIP field irespstatus. */
  @JsonProperty("irespstatus")
  private Integer irespstatus;

  /** @return irespstatus */
  public Integer getIrespstatus() {
    return irespstatus;
  }

  /** @param value irespstatus */
  public void setIrespstatus(Integer value) {
    this.irespstatus = value;
  }

  /** BIP field modifiedtime. */
  @JsonProperty("modifiedtime")
  private String modifiedtime;

  /** @return modifiedtime */
  public String getModifiedtime() {
    return modifiedtime;
  }

  /** @param value modifiedtime */
  public void setModifiedtime(String value) {
    this.modifiedtime = value;
  }

  /** BIP field modifier. */
  @JsonProperty("modifier")
  private String modifier;

  /** @return modifier */
  public String getModifier() {
    return modifier;
  }

  /** @param value modifier */
  public void setModifier(String value) {
    this.modifier = value;
  }

  /** BIP field nhtaxrate. */
  @JsonProperty("nhtaxrate")
  private BigDecimal nhtaxrate;

  /** @return nhtaxrate */
  public BigDecimal getNhtaxrate() {
    return nhtaxrate;
  }

  /** @param value nhtaxrate */
  public void setNhtaxrate(BigDecimal value) {
    this.nhtaxrate = value;
  }

  /** BIP field norgprepaylimit. */
  @JsonProperty("norgprepaylimit")
  private BigDecimal norgprepaylimit;

  /** @return norgprepaylimit */
  public BigDecimal getNorgprepaylimit() {
    return norgprepaylimit;
  }

  /** @param value norgprepaylimit */
  public void setNorgprepaylimit(BigDecimal value) {
    this.norgprepaylimit = value;
  }

  /** BIP field ntotalastnum. */
  @JsonProperty("ntotalastnum")
  private BigDecimal ntotalastnum;

  /** @return ntotalastnum */
  public BigDecimal getNtotalastnum() {
    return ntotalastnum;
  }

  /** @param value ntotalastnum */
  public void setNtotalastnum(BigDecimal value) {
    this.ntotalastnum = value;
  }

  /** BIP field ntotalorigmny. */
  @JsonProperty("ntotalorigmny")
  private BigDecimal ntotalorigmny;

  /** @return ntotalorigmny */
  public BigDecimal getNtotalorigmny() {
    return ntotalorigmny;
  }

  /** @param value ntotalorigmny */
  public void setNtotalorigmny(BigDecimal value) {
    this.ntotalorigmny = value;
  }

  /** BIP field ntotalpiece. */
  @JsonProperty("ntotalpiece")
  private BigDecimal ntotalpiece;

  /** @return ntotalpiece */
  public BigDecimal getNtotalpiece() {
    return ntotalpiece;
  }

  /** @param value ntotalpiece */
  public void setNtotalpiece(BigDecimal value) {
    this.ntotalpiece = value;
  }

  /** BIP field ntotalvolume. */
  @JsonProperty("ntotalvolume")
  private BigDecimal ntotalvolume;

  /** @return ntotalvolume */
  public BigDecimal getNtotalvolume() {
    return ntotalvolume;
  }

  /** @param value ntotalvolume */
  public void setNtotalvolume(BigDecimal value) {
    this.ntotalvolume = value;
  }

  /** BIP field ntotalweight. */
  @JsonProperty("ntotalweight")
  private BigDecimal ntotalweight;

  /** @return ntotalweight */
  public BigDecimal getNtotalweight() {
    return ntotalweight;
  }

  /** @param value ntotalweight */
  public void setNtotalweight(BigDecimal value) {
    this.ntotalweight = value;
  }

  /** BIP field nversion. */
  @JsonProperty("nversion")
  private Integer nversion;

  /** @return nversion */
  public Integer getNversion() {
    return nversion;
  }

  /** @param value nversion */
  public void setNversion(Integer value) {
    this.nversion = value;
  }

  /** BIP field pk_balatype. */
  @JsonProperty("pk_balatype")
  private String pk_balatype;

  /** @return pk_balatype */
  public String getPk_balatype() {
    return pk_balatype;
  }

  /** @param value pk_balatype */
  public void setPk_balatype(String value) {
    this.pk_balatype = value;
  }

  /** BIP field pk_bankdoc. */
  @JsonProperty("pk_bankdoc")
  private String pk_bankdoc;

  /** @return pk_bankdoc */
  public String getPk_bankdoc() {
    return pk_bankdoc;
  }

  /** @param value pk_bankdoc */
  public void setPk_bankdoc(String value) {
    this.pk_bankdoc = value;
  }

  /** BIP field pk_busitype. */
  @JsonProperty("pk_busitype")
  private String pk_busitype;

  /** @return pk_busitype */
  public String getPk_busitype() {
    return pk_busitype;
  }

  /** @param value pk_busitype */
  public void setPk_busitype(String value) {
    this.pk_busitype = value;
  }

  /** BIP field pk_deliveradd. */
  @JsonProperty("pk_deliveradd")
  private String pk_deliveradd;

  /** @return pk_deliveradd */
  public String getPk_deliveradd() {
    return pk_deliveradd;
  }

  /** @param value pk_deliveradd */
  public void setPk_deliveradd(String value) {
    this.pk_deliveradd = value;
  }

  /** Procurement department (required for creation). */
  @JsonProperty("pk_dept")
  private String pk_dept;

  /** @return pk_dept */
  public String getPk_dept() {
    return pk_dept;
  }

  /** @param value pk_dept */
  public void setPk_dept(String value) {
    this.pk_dept = value;
  }

  /** BIP field pk_dept_v. */
  @JsonProperty("pk_dept_v")
  private String pk_dept_v;

  /** @return pk_dept_v */
  public String getPk_dept_v() {
    return pk_dept_v;
  }

  /** @param value pk_dept_v */
  public void setPk_dept_v(String value) {
    this.pk_dept_v = value;
  }

  /** BIP field pk_freecust. */
  @JsonProperty("pk_freecust")
  private String pk_freecust;

  /** @return pk_freecust */
  public String getPk_freecust() {
    return pk_freecust;
  }

  /** @param value pk_freecust */
  public void setPk_freecust(String value) {
    this.pk_freecust = value;
  }

  /** BIP field pk_freezepsndoc. */
  @JsonProperty("pk_freezepsndoc")
  private String pk_freezepsndoc;

  /** @return pk_freezepsndoc */
  public String getPk_freezepsndoc() {
    return pk_freezepsndoc;
  }

  /** @param value pk_freezepsndoc */
  public void setPk_freezepsndoc(String value) {
    this.pk_freezepsndoc = value;
  }

  /** BIP field pk_group. */
  @JsonProperty("pk_group")
  private String pk_group;

  /** @return pk_group */
  public String getPk_group() {
    return pk_group;
  }

  /** @param value pk_group */
  public void setPk_group(String value) {
    this.pk_group = value;
  }

  /** BIP field pk_invcsupllier. */
  @JsonProperty("pk_invcsupllier")
  private String pk_invcsupllier;

  /** @return pk_invcsupllier */
  public String getPk_invcsupllier() {
    return pk_invcsupllier;
  }

  /** @param value pk_invcsupllier */
  public void setPk_invcsupllier(String value) {
    this.pk_invcsupllier = value;
  }

  /** BIP field pk_order. */
  @JsonProperty("pk_order")
  private String pk_order;

  /** @return pk_order */
  public String getPk_order() {
    return pk_order;
  }

  /** @param value pk_order */
  public void setPk_order(String value) {
    this.pk_order = value;
  }

  /** BIP field pk_order_b. */
  @JsonProperty("pk_order_b")
  private String pk_order_b;

  /** @return pk_order_b */
  public String getPk_order_b() {
    return pk_order_b;
  }

  /** @param value pk_order_b */
  public void setPk_order_b(String value) {
    this.pk_order_b = value;
  }

  /** BIP field pk_order_payplan. */
  @JsonProperty("pk_order_payplan")
  private String pk_order_payplan;

  /** @return pk_order_payplan */
  public String getPk_order_payplan() {
    return pk_order_payplan;
  }

  /** @param value pk_order_payplan */
  public void setPk_order_payplan(String value) {
    this.pk_order_payplan = value;
  }

  /** Procurement organization (required for creation). */
  @JsonProperty("pk_org")
  private String pk_org;

  /** @return pk_org */
  public String getPk_org() {
    return pk_org;
  }

  /** @param value pk_org */
  public void setPk_org(String value) {
    this.pk_org = value;
  }

  /** BIP field pk_org_v. */
  @JsonProperty("pk_org_v")
  private String pk_org_v;

  /** @return pk_org_v */
  public String getPk_org_v() {
    return pk_org_v;
  }

  /** @param value pk_org_v */
  public void setPk_org_v(String value) {
    this.pk_org_v = value;
  }

  /** BIP field pk_payment. */
  @JsonProperty("pk_payment")
  private String pk_payment;

  /** @return pk_payment */
  public String getPk_payment() {
    return pk_payment;
  }

  /** @param value pk_payment */
  public void setPk_payment(String value) {
    this.pk_payment = value;
  }

  /** BIP field pk_payterm. */
  @JsonProperty("pk_payterm")
  private String pk_payterm;

  /** @return pk_payterm */
  public String getPk_payterm() {
    return pk_payterm;
  }

  /** @param value pk_payterm */
  public void setPk_payterm(String value) {
    this.pk_payterm = value;
  }

  /** BIP field pk_project. */
  @JsonProperty("pk_project")
  private String pk_project;

  /** @return pk_project */
  public String getPk_project() {
    return pk_project;
  }

  /** @param value pk_project */
  public void setPk_project(String value) {
    this.pk_project = value;
  }

  /** BIP field pk_pubpsn. */
  @JsonProperty("pk_pubpsn")
  private String pk_pubpsn;

  /** @return pk_pubpsn */
  public String getPk_pubpsn() {
    return pk_pubpsn;
  }

  /** @param value pk_pubpsn */
  public void setPk_pubpsn(String value) {
    this.pk_pubpsn = value;
  }

  /** BIP field pk_recvcustomer. */
  @JsonProperty("pk_recvcustomer")
  private String pk_recvcustomer;

  /** @return pk_recvcustomer */
  public String getPk_recvcustomer() {
    return pk_recvcustomer;
  }

  /** @param value pk_recvcustomer */
  public void setPk_recvcustomer(String value) {
    this.pk_recvcustomer = value;
  }

  /** BIP field pk_resppsn. */
  @JsonProperty("pk_resppsn")
  private String pk_resppsn;

  /** @return pk_resppsn */
  public String getPk_resppsn() {
    return pk_resppsn;
  }

  /** @param value pk_resppsn */
  public void setPk_resppsn(String value) {
    this.pk_resppsn = value;
  }

  /** Supplier (required for creation). */
  @JsonProperty("pk_supplier")
  private String pk_supplier;

  /** @return pk_supplier */
  public String getPk_supplier() {
    return pk_supplier;
  }

  /** @param value pk_supplier */
  public void setPk_supplier(String value) {
    this.pk_supplier = value;
  }

  /** BIP field pk_transporttype. */
  @JsonProperty("pk_transporttype")
  private String pk_transporttype;

  /** @return pk_transporttype */
  public String getPk_transporttype() {
    return pk_transporttype;
  }

  /** @param value pk_transporttype */
  public void setPk_transporttype(String value) {
    this.pk_transporttype = value;
  }

  /** BIP field taudittime. */
  @JsonProperty("taudittime")
  private String taudittime;

  /** @return taudittime */
  public String getTaudittime() {
    return taudittime;
  }

  /** @param value taudittime */
  public void setTaudittime(String value) {
    this.taudittime = value;
  }

  /** BIP field tfreezetime. */
  @JsonProperty("tfreezetime")
  private String tfreezetime;

  /** @return tfreezetime */
  public String getTfreezetime() {
    return tfreezetime;
  }

  /** @param value tfreezetime */
  public void setTfreezetime(String value) {
    this.tfreezetime = value;
  }

  /** BIP field tpubtime. */
  @JsonProperty("tpubtime")
  private String tpubtime;

  /** @return tpubtime */
  public String getTpubtime() {
    return tpubtime;
  }

  /** @param value tpubtime */
  public void setTpubtime(String value) {
    this.tpubtime = value;
  }

  /** BIP field tresptime. */
  @JsonProperty("tresptime")
  private String tresptime;

  /** @return tresptime */
  public String getTresptime() {
    return tresptime;
  }

  /** @param value tresptime */
  public void setTresptime(String value) {
    this.tresptime = value;
  }

  /** BIP field trevisiontime. */
  @JsonProperty("trevisiontime")
  private String trevisiontime;

  /** @return trevisiontime */
  public String getTrevisiontime() {
    return trevisiontime;
  }

  /** @param value trevisiontime */
  public void setTrevisiontime(String value) {
    this.trevisiontime = value;
  }

  /** BIP field vbankaccount. */
  @JsonProperty("vbankaccount")
  private String vbankaccount;

  /** @return vbankaccount */
  public String getVbankaccount() {
    return vbankaccount;
  }

  /** @param value vbankaccount */
  public void setVbankaccount(String value) {
    this.vbankaccount = value;
  }

  /** Purchase order number. */
  @JsonProperty("vbillcode")
  private String vbillcode;

  /** @return vbillcode */
  public String getVbillcode() {
    return vbillcode;
  }

  /** @param value vbillcode */
  public void setVbillcode(String value) {
    this.vbillcode = value;
  }

  /** BIP field vcoopordercode. */
  @JsonProperty("vcoopordercode")
  private String vcoopordercode;

  /** @return vcoopordercode */
  public String getVcoopordercode() {
    return vcoopordercode;
  }

  /** @param value vcoopordercode */
  public void setVcoopordercode(String value) {
    this.vcoopordercode = value;
  }

  /** BIP field vdef1. */
  @JsonProperty("vdef1")
  private String vdef1;

  /** @return vdef1 */
  public String getVdef1() {
    return vdef1;
  }

  /** @param value vdef1 */
  public void setVdef1(String value) {
    this.vdef1 = value;
  }

  /** BIP field vdef10. */
  @JsonProperty("vdef10")
  private String vdef10;

  /** @return vdef10 */
  public String getVdef10() {
    return vdef10;
  }

  /** @param value vdef10 */
  public void setVdef10(String value) {
    this.vdef10 = value;
  }

  /** BIP field vdef11. */
  @JsonProperty("vdef11")
  private String vdef11;

  /** @return vdef11 */
  public String getVdef11() {
    return vdef11;
  }

  /** @param value vdef11 */
  public void setVdef11(String value) {
    this.vdef11 = value;
  }

  /** BIP field vdef12. */
  @JsonProperty("vdef12")
  private String vdef12;

  /** @return vdef12 */
  public String getVdef12() {
    return vdef12;
  }

  /** @param value vdef12 */
  public void setVdef12(String value) {
    this.vdef12 = value;
  }

  /** BIP field vdef13. */
  @JsonProperty("vdef13")
  private String vdef13;

  /** @return vdef13 */
  public String getVdef13() {
    return vdef13;
  }

  /** @param value vdef13 */
  public void setVdef13(String value) {
    this.vdef13 = value;
  }

  /** BIP field vdef14. */
  @JsonProperty("vdef14")
  private String vdef14;

  /** @return vdef14 */
  public String getVdef14() {
    return vdef14;
  }

  /** @param value vdef14 */
  public void setVdef14(String value) {
    this.vdef14 = value;
  }

  /** BIP field vdef15. */
  @JsonProperty("vdef15")
  private String vdef15;

  /** @return vdef15 */
  public String getVdef15() {
    return vdef15;
  }

  /** @param value vdef15 */
  public void setVdef15(String value) {
    this.vdef15 = value;
  }

  /** BIP field vdef16. */
  @JsonProperty("vdef16")
  private String vdef16;

  /** @return vdef16 */
  public String getVdef16() {
    return vdef16;
  }

  /** @param value vdef16 */
  public void setVdef16(String value) {
    this.vdef16 = value;
  }

  /** BIP field vdef17. */
  @JsonProperty("vdef17")
  private String vdef17;

  /** @return vdef17 */
  public String getVdef17() {
    return vdef17;
  }

  /** @param value vdef17 */
  public void setVdef17(String value) {
    this.vdef17 = value;
  }

  /** BIP field vdef18. */
  @JsonProperty("vdef18")
  private String vdef18;

  /** @return vdef18 */
  public String getVdef18() {
    return vdef18;
  }

  /** @param value vdef18 */
  public void setVdef18(String value) {
    this.vdef18 = value;
  }

  /** BIP field vdef19. */
  @JsonProperty("vdef19")
  private String vdef19;

  /** @return vdef19 */
  public String getVdef19() {
    return vdef19;
  }

  /** @param value vdef19 */
  public void setVdef19(String value) {
    this.vdef19 = value;
  }

  /** BIP field vdef2. */
  @JsonProperty("vdef2")
  private String vdef2;

  /** @return vdef2 */
  public String getVdef2() {
    return vdef2;
  }

  /** @param value vdef2 */
  public void setVdef2(String value) {
    this.vdef2 = value;
  }

  /** BIP field vdef20. */
  @JsonProperty("vdef20")
  private String vdef20;

  /** @return vdef20 */
  public String getVdef20() {
    return vdef20;
  }

  /** @param value vdef20 */
  public void setVdef20(String value) {
    this.vdef20 = value;
  }

  /** BIP field vdef3. */
  @JsonProperty("vdef3")
  private String vdef3;

  /** @return vdef3 */
  public String getVdef3() {
    return vdef3;
  }

  /** @param value vdef3 */
  public void setVdef3(String value) {
    this.vdef3 = value;
  }

  /** BIP field vdef4. */
  @JsonProperty("vdef4")
  private String vdef4;

  /** @return vdef4 */
  public String getVdef4() {
    return vdef4;
  }

  /** @param value vdef4 */
  public void setVdef4(String value) {
    this.vdef4 = value;
  }

  /** BIP field vdef5. */
  @JsonProperty("vdef5")
  private String vdef5;

  /** @return vdef5 */
  public String getVdef5() {
    return vdef5;
  }

  /** @param value vdef5 */
  public void setVdef5(String value) {
    this.vdef5 = value;
  }

  /** BIP field vdef6. */
  @JsonProperty("vdef6")
  private String vdef6;

  /** @return vdef6 */
  public String getVdef6() {
    return vdef6;
  }

  /** @param value vdef6 */
  public void setVdef6(String value) {
    this.vdef6 = value;
  }

  /** BIP field vdef7. */
  @JsonProperty("vdef7")
  private String vdef7;

  /** @return vdef7 */
  public String getVdef7() {
    return vdef7;
  }

  /** @param value vdef7 */
  public void setVdef7(String value) {
    this.vdef7 = value;
  }

  /** BIP field vdef8. */
  @JsonProperty("vdef8")
  private String vdef8;

  /** @return vdef8 */
  public String getVdef8() {
    return vdef8;
  }

  /** @param value vdef8 */
  public void setVdef8(String value) {
    this.vdef8 = value;
  }

  /** BIP field vdef9. */
  @JsonProperty("vdef9")
  private String vdef9;

  /** @return vdef9 */
  public String getVdef9() {
    return vdef9;
  }

  /** @param value vdef9 */
  public void setVdef9(String value) {
    this.vdef9 = value;
  }

  /** BIP field vfrozenreason. */
  @JsonProperty("vfrozenreason")
  private String vfrozenreason;

  /** @return vfrozenreason */
  public String getVfrozenreason() {
    return vfrozenreason;
  }

  /** @param value vfrozenreason */
  public void setVfrozenreason(String value) {
    this.vfrozenreason = value;
  }

  /** BIP field vmemo. */
  @JsonProperty("vmemo")
  private String vmemo;

  /** @return vmemo */
  public String getVmemo() {
    return vmemo;
  }

  /** @param value vmemo */
  public void setVmemo(String value) {
    this.vmemo = value;
  }

  /** BIP field vreason. */
  @JsonProperty("vreason")
  private String vreason;

  /** @return vreason */
  public String getVreason() {
    return vreason;
  }

  /** @param value vreason */
  public void setVreason(String value) {
    this.vreason = value;
  }

  /** Order type code (required for creation). */
  @JsonProperty("vtrantypecode")
  private String vtrantypecode;

  /** @return vtrantypecode */
  public String getVtrantypecode() {
    return vtrantypecode;
  }

  /** @param value vtrantypecode */
  public void setVtrantypecode(String value) {
    this.vtrantypecode = value;
  }
}
