package cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model;

import cn.smallstrides.feign.spring.bip.BipBillQuery;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for PutIntoStoragePlanQueryBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStoragePlanQueryBipRequest extends BipBillQuery {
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
  private String nversion;

  /**
   * @return nversion
   */
  @JsonProperty("nversion")
  public String getNversion() {
    return nversion;
  }

  /**
   * @param value nversion
   */
  @JsonProperty("nversion")
  public void setNversion(String value) {
    this.nversion = value;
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

  /** Wire field bisapproving. */
  @JsonProperty("bisapproving")
  private String bisapproving;

  /**
   * @return bisapproving
   */
  @JsonProperty("bisapproving")
  public String getBisapproving() {
    return bisapproving;
  }

  /**
   * @param value bisapproving
   */
  @JsonProperty("bisapproving")
  public void setBisapproving(String value) {
    this.bisapproving = value;
  }

  /** Wire field fonwaystatus. */
  @JsonProperty("fonwaystatus")
  private String fonwaystatus;

  /**
   * @return fonwaystatus
   */
  @JsonProperty("fonwaystatus")
  public String getFonwaystatus() {
    return fonwaystatus;
  }

  /**
   * @param value fonwaystatus
   */
  @JsonProperty("fonwaystatus")
  public void setFonwaystatus(String value) {
    this.fonwaystatus = value;
  }

  /** Wire field pk_supplier.name. */
  @JsonProperty("pk_supplier.name")
  private String pk_supplier_name;

  /**
   * @return pk_supplier.name
   */
  @JsonProperty("pk_supplier.name")
  public String getPk_supplier_name() {
    return pk_supplier_name;
  }

  /**
   * @param value pk_supplier.name
   */
  @JsonProperty("pk_supplier.name")
  public void setPk_supplier_name(String value) {
    this.pk_supplier_name = value;
  }

  /** Wire field pk_supplier.code. */
  @JsonProperty("pk_supplier.code")
  private String pk_supplier_code;

  /**
   * @return pk_supplier.code
   */
  @JsonProperty("pk_supplier.code")
  public String getPk_supplier_code() {
    return pk_supplier_code;
  }

  /**
   * @param value pk_supplier.code
   */
  @JsonProperty("pk_supplier.code")
  public void setPk_supplier_code(String value) {
    this.pk_supplier_code = value;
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

  /** Wire field pk_order_b.pk_srcmaterial.name. */
  @JsonProperty("pk_order_b.pk_srcmaterial.name")
  private String pk_order_b_pk_srcmaterial_name;

  /**
   * @return pk_order_b.pk_srcmaterial.name
   */
  @JsonProperty("pk_order_b.pk_srcmaterial.name")
  public String getPk_order_b_pk_srcmaterial_name() {
    return pk_order_b_pk_srcmaterial_name;
  }

  /**
   * @param value pk_order_b.pk_srcmaterial.name
   */
  @JsonProperty("pk_order_b.pk_srcmaterial.name")
  public void setPk_order_b_pk_srcmaterial_name(String value) {
    this.pk_order_b_pk_srcmaterial_name = value;
  }

  /** Wire field pk_order_b.pk_material.pk_marbasclass.code. */
  @JsonProperty("pk_order_b.pk_material.pk_marbasclass.code")
  private String pk_order_b_pk_material_pk_marbasclass_code;

  /**
   * @return pk_order_b.pk_material.pk_marbasclass.code
   */
  @JsonProperty("pk_order_b.pk_material.pk_marbasclass.code")
  public String getPk_order_b_pk_material_pk_marbasclass_code() {
    return pk_order_b_pk_material_pk_marbasclass_code;
  }

  /**
   * @param value pk_order_b.pk_material.pk_marbasclass.code
   */
  @JsonProperty("pk_order_b.pk_material.pk_marbasclass.code")
  public void setPk_order_b_pk_material_pk_marbasclass_code(String value) {
    this.pk_order_b_pk_material_pk_marbasclass_code = value;
  }

  /** Wire field pk_order_b.pk_material.materialstock.pk_marpuclass.code. */
  @JsonProperty("pk_order_b.pk_material.materialstock.pk_marpuclass.code")
  private String pk_order_b_pk_material_materialstock_pk_marpuclass_code;

  /**
   * @return pk_order_b.pk_material.materialstock.pk_marpuclass.code
   */
  @JsonProperty("pk_order_b.pk_material.materialstock.pk_marpuclass.code")
  public String getPk_order_b_pk_material_materialstock_pk_marpuclass_code() {
    return pk_order_b_pk_material_materialstock_pk_marpuclass_code;
  }

  /**
   * @param value pk_order_b.pk_material.materialstock.pk_marpuclass.code
   */
  @JsonProperty("pk_order_b.pk_material.materialstock.pk_marpuclass.code")
  public void setPk_order_b_pk_material_materialstock_pk_marpuclass_code(String value) {
    this.pk_order_b_pk_material_materialstock_pk_marpuclass_code = value;
  }

  /** Wire field pk_order_b.pk_srcmaterial.code. */
  @JsonProperty("pk_order_b.pk_srcmaterial.code")
  private String pk_order_b_pk_srcmaterial_code;

  /**
   * @return pk_order_b.pk_srcmaterial.code
   */
  @JsonProperty("pk_order_b.pk_srcmaterial.code")
  public String getPk_order_b_pk_srcmaterial_code() {
    return pk_order_b_pk_srcmaterial_code;
  }

  /**
   * @param value pk_order_b.pk_srcmaterial.code
   */
  @JsonProperty("pk_order_b.pk_srcmaterial.code")
  public void setPk_order_b_pk_srcmaterial_code(String value) {
    this.pk_order_b_pk_srcmaterial_code = value;
  }

  /** Wire field pk_order_b.dplanarrvdate. */
  @JsonProperty("pk_order_b.dplanarrvdate")
  private String pk_order_b_dplanarrvdate;

  /**
   * @return pk_order_b.dplanarrvdate
   */
  @JsonProperty("pk_order_b.dplanarrvdate")
  public String getPk_order_b_dplanarrvdate() {
    return pk_order_b_dplanarrvdate;
  }

  /**
   * @param value pk_order_b.dplanarrvdate
   */
  @JsonProperty("pk_order_b.dplanarrvdate")
  public void setPk_order_b_dplanarrvdate(String value) {
    this.pk_order_b_dplanarrvdate = value;
  }

  /** Wire field pk_order_b.vbatchcode. */
  @JsonProperty("pk_order_b.vbatchcode")
  private String pk_order_b_vbatchcode;

  /**
   * @return pk_order_b.vbatchcode
   */
  @JsonProperty("pk_order_b.vbatchcode")
  public String getPk_order_b_vbatchcode() {
    return pk_order_b_vbatchcode;
  }

  /**
   * @param value pk_order_b.vbatchcode
   */
  @JsonProperty("pk_order_b.vbatchcode")
  public void setPk_order_b_vbatchcode(String value) {
    this.pk_order_b_vbatchcode = value;
  }

  /** Wire field pk_order_b.vvendinventorycode. */
  @JsonProperty("pk_order_b.vvendinventorycode")
  private String pk_order_b_vvendinventorycode;

  /**
   * @return pk_order_b.vvendinventorycode
   */
  @JsonProperty("pk_order_b.vvendinventorycode")
  public String getPk_order_b_vvendinventorycode() {
    return pk_order_b_vvendinventorycode;
  }

  /**
   * @param value pk_order_b.vvendinventorycode
   */
  @JsonProperty("pk_order_b.vvendinventorycode")
  public void setPk_order_b_vvendinventorycode(String value) {
    this.pk_order_b_vvendinventorycode = value;
  }

  /** Wire field pk_order_b.vvendinventoryname. */
  @JsonProperty("pk_order_b.vvendinventoryname")
  private String pk_order_b_vvendinventoryname;

  /**
   * @return pk_order_b.vvendinventoryname
   */
  @JsonProperty("pk_order_b.vvendinventoryname")
  public String getPk_order_b_vvendinventoryname() {
    return pk_order_b_vvendinventoryname;
  }

  /**
   * @param value pk_order_b.vvendinventoryname
   */
  @JsonProperty("pk_order_b.vvendinventoryname")
  public void setPk_order_b_vvendinventoryname(String value) {
    this.pk_order_b_vvendinventoryname = value;
  }

  /** Wire field pk_order_b.vfree1. */
  @JsonProperty("pk_order_b.vfree1")
  private String pk_order_b_vfree1;

  /**
   * @return pk_order_b.vfree1
   */
  @JsonProperty("pk_order_b.vfree1")
  public String getPk_order_b_vfree1() {
    return pk_order_b_vfree1;
  }

  /**
   * @param value pk_order_b.vfree1
   */
  @JsonProperty("pk_order_b.vfree1")
  public void setPk_order_b_vfree1(String value) {
    this.pk_order_b_vfree1 = value;
  }

  /** Wire field pk_order_b.vfree2. */
  @JsonProperty("pk_order_b.vfree2")
  private String pk_order_b_vfree2;

  /**
   * @return pk_order_b.vfree2
   */
  @JsonProperty("pk_order_b.vfree2")
  public String getPk_order_b_vfree2() {
    return pk_order_b_vfree2;
  }

  /**
   * @param value pk_order_b.vfree2
   */
  @JsonProperty("pk_order_b.vfree2")
  public void setPk_order_b_vfree2(String value) {
    this.pk_order_b_vfree2 = value;
  }

  /** Wire field pk_order_b.vfree3. */
  @JsonProperty("pk_order_b.vfree3")
  private String pk_order_b_vfree3;

  /**
   * @return pk_order_b.vfree3
   */
  @JsonProperty("pk_order_b.vfree3")
  public String getPk_order_b_vfree3() {
    return pk_order_b_vfree3;
  }

  /**
   * @param value pk_order_b.vfree3
   */
  @JsonProperty("pk_order_b.vfree3")
  public void setPk_order_b_vfree3(String value) {
    this.pk_order_b_vfree3 = value;
  }

  /** Wire field pk_order_b.vfree4. */
  @JsonProperty("pk_order_b.vfree4")
  private String pk_order_b_vfree4;

  /**
   * @return pk_order_b.vfree4
   */
  @JsonProperty("pk_order_b.vfree4")
  public String getPk_order_b_vfree4() {
    return pk_order_b_vfree4;
  }

  /**
   * @param value pk_order_b.vfree4
   */
  @JsonProperty("pk_order_b.vfree4")
  public void setPk_order_b_vfree4(String value) {
    this.pk_order_b_vfree4 = value;
  }

  /** Wire field pk_order_b.vfree5. */
  @JsonProperty("pk_order_b.vfree5")
  private String pk_order_b_vfree5;

  /**
   * @return pk_order_b.vfree5
   */
  @JsonProperty("pk_order_b.vfree5")
  public String getPk_order_b_vfree5() {
    return pk_order_b_vfree5;
  }

  /**
   * @param value pk_order_b.vfree5
   */
  @JsonProperty("pk_order_b.vfree5")
  public void setPk_order_b_vfree5(String value) {
    this.pk_order_b_vfree5 = value;
  }

  /** Wire field pk_order_b.vfree6. */
  @JsonProperty("pk_order_b.vfree6")
  private String pk_order_b_vfree6;

  /**
   * @return pk_order_b.vfree6
   */
  @JsonProperty("pk_order_b.vfree6")
  public String getPk_order_b_vfree6() {
    return pk_order_b_vfree6;
  }

  /**
   * @param value pk_order_b.vfree6
   */
  @JsonProperty("pk_order_b.vfree6")
  public void setPk_order_b_vfree6(String value) {
    this.pk_order_b_vfree6 = value;
  }

  /** Wire field pk_order_b.vfree7. */
  @JsonProperty("pk_order_b.vfree7")
  private String pk_order_b_vfree7;

  /**
   * @return pk_order_b.vfree7
   */
  @JsonProperty("pk_order_b.vfree7")
  public String getPk_order_b_vfree7() {
    return pk_order_b_vfree7;
  }

  /**
   * @param value pk_order_b.vfree7
   */
  @JsonProperty("pk_order_b.vfree7")
  public void setPk_order_b_vfree7(String value) {
    this.pk_order_b_vfree7 = value;
  }

  /** Wire field pk_order_b.vfree8. */
  @JsonProperty("pk_order_b.vfree8")
  private String pk_order_b_vfree8;

  /**
   * @return pk_order_b.vfree8
   */
  @JsonProperty("pk_order_b.vfree8")
  public String getPk_order_b_vfree8() {
    return pk_order_b_vfree8;
  }

  /**
   * @param value pk_order_b.vfree8
   */
  @JsonProperty("pk_order_b.vfree8")
  public void setPk_order_b_vfree8(String value) {
    this.pk_order_b_vfree8 = value;
  }

  /** Wire field pk_order_b.vfree9. */
  @JsonProperty("pk_order_b.vfree9")
  private String pk_order_b_vfree9;

  /**
   * @return pk_order_b.vfree9
   */
  @JsonProperty("pk_order_b.vfree9")
  public String getPk_order_b_vfree9() {
    return pk_order_b_vfree9;
  }

  /**
   * @param value pk_order_b.vfree9
   */
  @JsonProperty("pk_order_b.vfree9")
  public void setPk_order_b_vfree9(String value) {
    this.pk_order_b_vfree9 = value;
  }

  /** Wire field pk_order_b.vfree10. */
  @JsonProperty("pk_order_b.vfree10")
  private String pk_order_b_vfree10;

  /**
   * @return pk_order_b.vfree10
   */
  @JsonProperty("pk_order_b.vfree10")
  public String getPk_order_b_vfree10() {
    return pk_order_b_vfree10;
  }

  /**
   * @param value pk_order_b.vfree10
   */
  @JsonProperty("pk_order_b.vfree10")
  public void setPk_order_b_vfree10(String value) {
    this.pk_order_b_vfree10 = value;
  }

  /** Wire field pk_order_b.vfirstcode. */
  @JsonProperty("pk_order_b.vfirstcode")
  private String pk_order_b_vfirstcode;

  /**
   * @return pk_order_b.vfirstcode
   */
  @JsonProperty("pk_order_b.vfirstcode")
  public String getPk_order_b_vfirstcode() {
    return pk_order_b_vfirstcode;
  }

  /**
   * @param value pk_order_b.vfirstcode
   */
  @JsonProperty("pk_order_b.vfirstcode")
  public void setPk_order_b_vfirstcode(String value) {
    this.pk_order_b_vfirstcode = value;
  }

  /** Wire field pk_order_b.vsourcecode. */
  @JsonProperty("pk_order_b.vsourcecode")
  private String pk_order_b_vsourcecode;

  /**
   * @return pk_order_b.vsourcecode
   */
  @JsonProperty("pk_order_b.vsourcecode")
  public String getPk_order_b_vsourcecode() {
    return pk_order_b_vsourcecode;
  }

  /**
   * @param value pk_order_b.vsourcecode
   */
  @JsonProperty("pk_order_b.vsourcecode")
  public void setPk_order_b_vsourcecode(String value) {
    this.pk_order_b_vsourcecode = value;
  }

  /** Wire field pk_order_b.pk_arrvstoorg. */
  @JsonProperty("pk_order_b.pk_arrvstoorg")
  private String pk_order_b_pk_arrvstoorg;

  /**
   * @return pk_order_b.pk_arrvstoorg
   */
  @JsonProperty("pk_order_b.pk_arrvstoorg")
  public String getPk_order_b_pk_arrvstoorg() {
    return pk_order_b_pk_arrvstoorg;
  }

  /**
   * @param value pk_order_b.pk_arrvstoorg
   */
  @JsonProperty("pk_order_b.pk_arrvstoorg")
  public void setPk_order_b_pk_arrvstoorg(String value) {
    this.pk_order_b_pk_arrvstoorg = value;
  }

  /** Wire field pk_order_b.pk_reqstoorg. */
  @JsonProperty("pk_order_b.pk_reqstoorg")
  private String pk_order_b_pk_reqstoorg;

  /**
   * @return pk_order_b.pk_reqstoorg
   */
  @JsonProperty("pk_order_b.pk_reqstoorg")
  public String getPk_order_b_pk_reqstoorg() {
    return pk_order_b_pk_reqstoorg;
  }

  /**
   * @param value pk_order_b.pk_reqstoorg
   */
  @JsonProperty("pk_order_b.pk_reqstoorg")
  public void setPk_order_b_pk_reqstoorg(String value) {
    this.pk_order_b_pk_reqstoorg = value;
  }

  /** Wire field pk_order_b.pk_reqstordoc. */
  @JsonProperty("pk_order_b.pk_reqstordoc")
  private String pk_order_b_pk_reqstordoc;

  /**
   * @return pk_order_b.pk_reqstordoc
   */
  @JsonProperty("pk_order_b.pk_reqstordoc")
  public String getPk_order_b_pk_reqstordoc() {
    return pk_order_b_pk_reqstordoc;
  }

  /**
   * @param value pk_order_b.pk_reqstordoc
   */
  @JsonProperty("pk_order_b.pk_reqstordoc")
  public void setPk_order_b_pk_reqstordoc(String value) {
    this.pk_order_b_pk_reqstordoc = value;
  }

  /** Wire field pk_order_b.pk_recvstordoc. */
  @JsonProperty("pk_order_b.pk_recvstordoc")
  private String pk_order_b_pk_recvstordoc;

  /**
   * @return pk_order_b.pk_recvstordoc
   */
  @JsonProperty("pk_order_b.pk_recvstordoc")
  public String getPk_order_b_pk_recvstordoc() {
    return pk_order_b_pk_recvstordoc;
  }

  /**
   * @param value pk_order_b.pk_recvstordoc
   */
  @JsonProperty("pk_order_b.pk_recvstordoc")
  public void setPk_order_b_pk_recvstordoc(String value) {
    this.pk_order_b_pk_recvstordoc = value;
  }

  /** Wire field pk_order_b.pk_reqdept. */
  @JsonProperty("pk_order_b.pk_reqdept")
  private String pk_order_b_pk_reqdept;

  /**
   * @return pk_order_b.pk_reqdept
   */
  @JsonProperty("pk_order_b.pk_reqdept")
  public String getPk_order_b_pk_reqdept() {
    return pk_order_b_pk_reqdept;
  }

  /**
   * @param value pk_order_b.pk_reqdept
   */
  @JsonProperty("pk_order_b.pk_reqdept")
  public void setPk_order_b_pk_reqdept(String value) {
    this.pk_order_b_pk_reqdept = value;
  }

  /** Wire field pk_order_b.cprojectid. */
  @JsonProperty("pk_order_b.cprojectid")
  private String pk_order_b_cprojectid;

  /**
   * @return pk_order_b.cprojectid
   */
  @JsonProperty("pk_order_b.cprojectid")
  public String getPk_order_b_cprojectid() {
    return pk_order_b_cprojectid;
  }

  /**
   * @param value pk_order_b.cprojectid
   */
  @JsonProperty("pk_order_b.cprojectid")
  public void setPk_order_b_cprojectid(String value) {
    this.pk_order_b_cprojectid = value;
  }

  /** Wire field pk_order_b.cffileid.vskucode. */
  @JsonProperty("pk_order_b.cffileid.vskucode")
  private String pk_order_b_cffileid_vskucode;

  /**
   * @return pk_order_b.cffileid.vskucode
   */
  @JsonProperty("pk_order_b.cffileid.vskucode")
  public String getPk_order_b_cffileid_vskucode() {
    return pk_order_b_cffileid_vskucode;
  }

  /**
   * @param value pk_order_b.cffileid.vskucode
   */
  @JsonProperty("pk_order_b.cffileid.vskucode")
  public void setPk_order_b_cffileid_vskucode(String value) {
    this.pk_order_b_cffileid_vskucode = value;
  }

  /** Wire field pk_order_b.cffileid. */
  @JsonProperty("pk_order_b.cffileid")
  private String pk_order_b_cffileid;

  /**
   * @return pk_order_b.cffileid
   */
  @JsonProperty("pk_order_b.cffileid")
  public String getPk_order_b_cffileid() {
    return pk_order_b_cffileid;
  }

  /**
   * @param value pk_order_b.cffileid
   */
  @JsonProperty("pk_order_b.cffileid")
  public void setPk_order_b_cffileid(String value) {
    this.pk_order_b_cffileid = value;
  }
}
