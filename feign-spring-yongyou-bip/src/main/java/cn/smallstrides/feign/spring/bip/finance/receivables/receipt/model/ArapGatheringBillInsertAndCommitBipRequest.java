package cn.smallstrides.feign.spring.bip.finance.receivables.receipt.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for ArapGatheringBillInsertAndCommitBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ArapGatheringBillInsertAndCommitBipRequest {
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

  /** Wire field pk_tradetype. */
  @JsonProperty("pk_tradetype")
  private String pk_tradetype;

  /**
   * @return pk_tradetype
   */
  @JsonProperty("pk_tradetype")
  public String getPk_tradetype() {
    return pk_tradetype;
  }

  /**
   * @param value pk_tradetype
   */
  @JsonProperty("pk_tradetype")
  public void setPk_tradetype(String value) {
    this.pk_tradetype = value;
  }

  /** Wire field isinit. */
  @JsonProperty("isinit")
  private String isinit;

  /**
   * @return isinit
   */
  @JsonProperty("isinit")
  public String getIsinit() {
    return isinit;
  }

  /**
   * @param value isinit
   */
  @JsonProperty("isinit")
  public void setIsinit(String value) {
    this.isinit = value;
  }

  /** Wire field billdate. */
  @JsonProperty("billdate")
  private String billdate;

  /**
   * @return billdate
   */
  @JsonProperty("billdate")
  public String getBilldate() {
    return billdate;
  }

  /**
   * @param value billdate
   */
  @JsonProperty("billdate")
  public void setBilldate(String value) {
    this.billdate = value;
  }

  /** Wire field busidate. */
  @JsonProperty("busidate")
  private String busidate;

  /**
   * @return busidate
   */
  @JsonProperty("busidate")
  public String getBusidate() {
    return busidate;
  }

  /**
   * @param value busidate
   */
  @JsonProperty("busidate")
  public void setBusidate(String value) {
    this.busidate = value;
  }

  /** Wire field objtype. */
  @JsonProperty("objtype")
  private String objtype;

  /**
   * @return objtype
   */
  @JsonProperty("objtype")
  public String getObjtype() {
    return objtype;
  }

  /**
   * @param value objtype
   */
  @JsonProperty("objtype")
  public void setObjtype(String value) {
    this.objtype = value;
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

  /** Wire field pk_psndoc. */
  @JsonProperty("pk_psndoc")
  private String pk_psndoc;

  /**
   * @return pk_psndoc
   */
  @JsonProperty("pk_psndoc")
  public String getPk_psndoc() {
    return pk_psndoc;
  }

  /**
   * @param value pk_psndoc
   */
  @JsonProperty("pk_psndoc")
  public void setPk_psndoc(String value) {
    this.pk_psndoc = value;
  }

  /** Wire field pk_currtype. */
  @JsonProperty("pk_currtype")
  private String pk_currtype;

  /**
   * @return pk_currtype
   */
  @JsonProperty("pk_currtype")
  public String getPk_currtype() {
    return pk_currtype;
  }

  /**
   * @param value pk_currtype
   */
  @JsonProperty("pk_currtype")
  public void setPk_currtype(String value) {
    this.pk_currtype = value;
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

  /** Wire field ar_payaccount. */
  @JsonProperty("ar_payaccount")
  private String ar_payaccount;

  /**
   * @return ar_payaccount
   */
  @JsonProperty("ar_payaccount")
  public String getAr_payaccount() {
    return ar_payaccount;
  }

  /**
   * @param value ar_payaccount
   */
  @JsonProperty("ar_payaccount")
  public void setAr_payaccount(String value) {
    this.ar_payaccount = value;
  }

  /** Wire field ar_recaccount. */
  @JsonProperty("ar_recaccount")
  private String ar_recaccount;

  /**
   * @return ar_recaccount
   */
  @JsonProperty("ar_recaccount")
  public String getAr_recaccount() {
    return ar_recaccount;
  }

  /**
   * @param value ar_recaccount
   */
  @JsonProperty("ar_recaccount")
  public void setAr_recaccount(String value) {
    this.ar_recaccount = value;
  }

  /** Wire field cashaccount. */
  @JsonProperty("cashaccount")
  private String cashaccount;

  /**
   * @return cashaccount
   */
  @JsonProperty("cashaccount")
  public String getCashaccount() {
    return cashaccount;
  }

  /**
   * @param value cashaccount
   */
  @JsonProperty("cashaccount")
  public void setCashaccount(String value) {
    this.cashaccount = value;
  }

  /** Wire field money. */
  @JsonProperty("money")
  private String money;

  /**
   * @return money
   */
  @JsonProperty("money")
  public String getMoney() {
    return money;
  }

  /**
   * @param value money
   */
  @JsonProperty("money")
  public void setMoney(String value) {
    this.money = value;
  }

  /** Wire field rate. */
  @JsonProperty("rate")
  private String rate;

  /**
   * @return rate
   */
  @JsonProperty("rate")
  public String getRate() {
    return rate;
  }

  /**
   * @param value rate
   */
  @JsonProperty("rate")
  public void setRate(String value) {
    this.rate = value;
  }

  /** Wire field local_money. */
  @JsonProperty("local_money")
  private String local_money;

  /**
   * @return local_money
   */
  @JsonProperty("local_money")
  public String getLocal_money() {
    return local_money;
  }

  /**
   * @param value local_money
   */
  @JsonProperty("local_money")
  public void setLocal_money(String value) {
    this.local_money = value;
  }

  /** Wire field grouprate. */
  @JsonProperty("grouprate")
  private String grouprate;

  /**
   * @return grouprate
   */
  @JsonProperty("grouprate")
  public String getGrouprate() {
    return grouprate;
  }

  /**
   * @param value grouprate
   */
  @JsonProperty("grouprate")
  public void setGrouprate(String value) {
    this.grouprate = value;
  }

  /** Wire field grouplocal. */
  @JsonProperty("grouplocal")
  private String grouplocal;

  /**
   * @return grouplocal
   */
  @JsonProperty("grouplocal")
  public String getGrouplocal() {
    return grouplocal;
  }

  /**
   * @param value grouplocal
   */
  @JsonProperty("grouplocal")
  public void setGrouplocal(String value) {
    this.grouplocal = value;
  }

  /** Wire field globalrate. */
  @JsonProperty("globalrate")
  private String globalrate;

  /**
   * @return globalrate
   */
  @JsonProperty("globalrate")
  public String getGlobalrate() {
    return globalrate;
  }

  /**
   * @param value globalrate
   */
  @JsonProperty("globalrate")
  public void setGlobalrate(String value) {
    this.globalrate = value;
  }

  /** Wire field globallocal. */
  @JsonProperty("globallocal")
  private String globallocal;

  /**
   * @return globallocal
   */
  @JsonProperty("globallocal")
  public String getGloballocal() {
    return globallocal;
  }

  /**
   * @param value globallocal
   */
  @JsonProperty("globallocal")
  public void setGloballocal(String value) {
    this.globallocal = value;
  }

  /** Wire field accessorynum. */
  @JsonProperty("accessorynum")
  private String accessorynum;

  /**
   * @return accessorynum
   */
  @JsonProperty("accessorynum")
  public String getAccessorynum() {
    return accessorynum;
  }

  /**
   * @param value accessorynum
   */
  @JsonProperty("accessorynum")
  public void setAccessorynum(String value) {
    this.accessorynum = value;
  }

  /** Wire field sett_org. */
  @JsonProperty("sett_org")
  private String sett_org;

  /**
   * @return sett_org
   */
  @JsonProperty("sett_org")
  public String getSett_org() {
    return sett_org;
  }

  /**
   * @param value sett_org
   */
  @JsonProperty("sett_org")
  public void setSett_org(String value) {
    this.sett_org = value;
  }

  /** Wire field pk_pcorg. */
  @JsonProperty("pk_pcorg")
  private String pk_pcorg;

  /**
   * @return pk_pcorg
   */
  @JsonProperty("pk_pcorg")
  public String getPk_pcorg() {
    return pk_pcorg;
  }

  /**
   * @param value pk_pcorg
   */
  @JsonProperty("pk_pcorg")
  public void setPk_pcorg(String value) {
    this.pk_pcorg = value;
  }

  /** Wire field pu_org. */
  @JsonProperty("pu_org")
  private String pu_org;

  /**
   * @return pu_org
   */
  @JsonProperty("pu_org")
  public String getPu_org() {
    return pu_org;
  }

  /**
   * @param value pu_org
   */
  @JsonProperty("pu_org")
  public void setPu_org(String value) {
    this.pu_org = value;
  }

  /** Wire field pu_deptid. */
  @JsonProperty("pu_deptid")
  private String pu_deptid;

  /**
   * @return pu_deptid
   */
  @JsonProperty("pu_deptid")
  public String getPu_deptid() {
    return pu_deptid;
  }

  /**
   * @param value pu_deptid
   */
  @JsonProperty("pu_deptid")
  public void setPu_deptid(String value) {
    this.pu_deptid = value;
  }

  /** Wire field pu_psndoc. */
  @JsonProperty("pu_psndoc")
  private String pu_psndoc;

  /**
   * @return pu_psndoc
   */
  @JsonProperty("pu_psndoc")
  public String getPu_psndoc() {
    return pu_psndoc;
  }

  /**
   * @param value pu_psndoc
   */
  @JsonProperty("pu_psndoc")
  public void setPu_psndoc(String value) {
    this.pu_psndoc = value;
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

  /** Wire field billstatus. */
  @JsonProperty("billstatus")
  private String billstatus;

  /**
   * @return billstatus
   */
  @JsonProperty("billstatus")
  public String getBillstatus() {
    return billstatus;
  }

  /**
   * @param value billstatus
   */
  @JsonProperty("billstatus")
  public void setBillstatus(String value) {
    this.billstatus = value;
  }

  /** Wire field approvestatus. */
  @JsonProperty("approvestatus")
  private String approvestatus;

  /**
   * @return approvestatus
   */
  @JsonProperty("approvestatus")
  public String getApprovestatus() {
    return approvestatus;
  }

  /**
   * @param value approvestatus
   */
  @JsonProperty("approvestatus")
  public void setApprovestatus(String value) {
    this.approvestatus = value;
  }

  /** Wire field effectstatus. */
  @JsonProperty("effectstatus")
  private String effectstatus;

  /**
   * @return effectstatus
   */
  @JsonProperty("effectstatus")
  public String getEffectstatus() {
    return effectstatus;
  }

  /**
   * @param value effectstatus
   */
  @JsonProperty("effectstatus")
  public void setEffectstatus(String value) {
    this.effectstatus = value;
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

  /** Wire field approvedate. */
  @JsonProperty("approvedate")
  private String approvedate;

  /**
   * @return approvedate
   */
  @JsonProperty("approvedate")
  public String getApprovedate() {
    return approvedate;
  }

  /**
   * @param value approvedate
   */
  @JsonProperty("approvedate")
  public void setApprovedate(String value) {
    this.approvedate = value;
  }

  /** Wire field confirmuser. */
  @JsonProperty("confirmuser")
  private String confirmuser;

  /**
   * @return confirmuser
   */
  @JsonProperty("confirmuser")
  public String getConfirmuser() {
    return confirmuser;
  }

  /**
   * @param value confirmuser
   */
  @JsonProperty("confirmuser")
  public void setConfirmuser(String value) {
    this.confirmuser = value;
  }

  /** Wire field effectdate. */
  @JsonProperty("effectdate")
  private String effectdate;

  /**
   * @return effectdate
   */
  @JsonProperty("effectdate")
  public String getEffectdate() {
    return effectdate;
  }

  /**
   * @param value effectdate
   */
  @JsonProperty("effectdate")
  public void setEffectdate(String value) {
    this.effectdate = value;
  }

  /** Wire field officialprintuser. */
  @JsonProperty("officialprintuser")
  private String officialprintuser;

  /**
   * @return officialprintuser
   */
  @JsonProperty("officialprintuser")
  public String getOfficialprintuser() {
    return officialprintuser;
  }

  /**
   * @param value officialprintuser
   */
  @JsonProperty("officialprintuser")
  public void setOfficialprintuser(String value) {
    this.officialprintuser = value;
  }

  /** Wire field officialprintdate. */
  @JsonProperty("officialprintdate")
  private String officialprintdate;

  /**
   * @return officialprintdate
   */
  @JsonProperty("officialprintdate")
  public String getOfficialprintdate() {
    return officialprintdate;
  }

  /**
   * @param value officialprintdate
   */
  @JsonProperty("officialprintdate")
  public void setOfficialprintdate(String value) {
    this.officialprintdate = value;
  }

  /** Wire field pk_ratetype. */
  @JsonProperty("pk_ratetype")
  private String pk_ratetype;

  /**
   * @return pk_ratetype
   */
  @JsonProperty("pk_ratetype")
  public String getPk_ratetype() {
    return pk_ratetype;
  }

  /**
   * @param value pk_ratetype
   */
  @JsonProperty("pk_ratetype")
  public void setPk_ratetype(String value) {
    this.pk_ratetype = value;
  }

  /** Wire field ratedate. */
  @JsonProperty("ratedate")
  private String ratedate;

  /**
   * @return ratedate
   */
  @JsonProperty("ratedate")
  public String getRatedate() {
    return ratedate;
  }

  /**
   * @param value ratedate
   */
  @JsonProperty("ratedate")
  public void setRatedate(String value) {
    this.ratedate = value;
  }

  /** Wire field src_syscode. */
  @JsonProperty("src_syscode")
  private String src_syscode;

  /**
   * @return src_syscode
   */
  @JsonProperty("src_syscode")
  public String getSrc_syscode() {
    return src_syscode;
  }

  /**
   * @param value src_syscode
   */
  @JsonProperty("src_syscode")
  public void setSrc_syscode(String value) {
    this.src_syscode = value;
  }

  /** Wire field pk_recpaytype. */
  @JsonProperty("pk_recpaytype")
  private String pk_recpaytype;

  /**
   * @return pk_recpaytype
   */
  @JsonProperty("pk_recpaytype")
  public String getPk_recpaytype() {
    return pk_recpaytype;
  }

  /**
   * @param value pk_recpaytype
   */
  @JsonProperty("pk_recpaytype")
  public void setPk_recpaytype(String value) {
    this.pk_recpaytype = value;
  }

  /** Wire field def1. */
  @JsonProperty("def1")
  private String def1;

  /**
   * @return def1
   */
  @JsonProperty("def1")
  public String getDef1() {
    return def1;
  }

  /**
   * @param value def1
   */
  @JsonProperty("def1")
  public void setDef1(String value) {
    this.def1 = value;
  }

  /** Wire field def2. */
  @JsonProperty("def2")
  private String def2;

  /**
   * @return def2
   */
  @JsonProperty("def2")
  public String getDef2() {
    return def2;
  }

  /**
   * @param value def2
   */
  @JsonProperty("def2")
  public void setDef2(String value) {
    this.def2 = value;
  }

  /** Wire field def3. */
  @JsonProperty("def3")
  private String def3;

  /**
   * @return def3
   */
  @JsonProperty("def3")
  public String getDef3() {
    return def3;
  }

  /**
   * @param value def3
   */
  @JsonProperty("def3")
  public void setDef3(String value) {
    this.def3 = value;
  }

  /** Wire field def4. */
  @JsonProperty("def4")
  private String def4;

  /**
   * @return def4
   */
  @JsonProperty("def4")
  public String getDef4() {
    return def4;
  }

  /**
   * @param value def4
   */
  @JsonProperty("def4")
  public void setDef4(String value) {
    this.def4 = value;
  }

  /** Wire field def5. */
  @JsonProperty("def5")
  private String def5;

  /**
   * @return def5
   */
  @JsonProperty("def5")
  public String getDef5() {
    return def5;
  }

  /**
   * @param value def5
   */
  @JsonProperty("def5")
  public void setDef5(String value) {
    this.def5 = value;
  }

  /** Wire field def6. */
  @JsonProperty("def6")
  private String def6;

  /**
   * @return def6
   */
  @JsonProperty("def6")
  public String getDef6() {
    return def6;
  }

  /**
   * @param value def6
   */
  @JsonProperty("def6")
  public void setDef6(String value) {
    this.def6 = value;
  }

  /** Wire field def7. */
  @JsonProperty("def7")
  private String def7;

  /**
   * @return def7
   */
  @JsonProperty("def7")
  public String getDef7() {
    return def7;
  }

  /**
   * @param value def7
   */
  @JsonProperty("def7")
  public void setDef7(String value) {
    this.def7 = value;
  }

  /** Wire field def8. */
  @JsonProperty("def8")
  private String def8;

  /**
   * @return def8
   */
  @JsonProperty("def8")
  public String getDef8() {
    return def8;
  }

  /**
   * @param value def8
   */
  @JsonProperty("def8")
  public void setDef8(String value) {
    this.def8 = value;
  }

  /** Wire field def9. */
  @JsonProperty("def9")
  private String def9;

  /**
   * @return def9
   */
  @JsonProperty("def9")
  public String getDef9() {
    return def9;
  }

  /**
   * @param value def9
   */
  @JsonProperty("def9")
  public void setDef9(String value) {
    this.def9 = value;
  }

  /** Wire field def10. */
  @JsonProperty("def10")
  private String def10;

  /**
   * @return def10
   */
  @JsonProperty("def10")
  public String getDef10() {
    return def10;
  }

  /**
   * @param value def10
   */
  @JsonProperty("def10")
  public void setDef10(String value) {
    this.def10 = value;
  }

  /** Wire field def11. */
  @JsonProperty("def11")
  private String def11;

  /**
   * @return def11
   */
  @JsonProperty("def11")
  public String getDef11() {
    return def11;
  }

  /**
   * @param value def11
   */
  @JsonProperty("def11")
  public void setDef11(String value) {
    this.def11 = value;
  }

  /** Wire field def12. */
  @JsonProperty("def12")
  private String def12;

  /**
   * @return def12
   */
  @JsonProperty("def12")
  public String getDef12() {
    return def12;
  }

  /**
   * @param value def12
   */
  @JsonProperty("def12")
  public void setDef12(String value) {
    this.def12 = value;
  }

  /** Wire field def13. */
  @JsonProperty("def13")
  private String def13;

  /**
   * @return def13
   */
  @JsonProperty("def13")
  public String getDef13() {
    return def13;
  }

  /**
   * @param value def13
   */
  @JsonProperty("def13")
  public void setDef13(String value) {
    this.def13 = value;
  }

  /** Wire field def14. */
  @JsonProperty("def14")
  private String def14;

  /**
   * @return def14
   */
  @JsonProperty("def14")
  public String getDef14() {
    return def14;
  }

  /**
   * @param value def14
   */
  @JsonProperty("def14")
  public void setDef14(String value) {
    this.def14 = value;
  }

  /** Wire field def15. */
  @JsonProperty("def15")
  private String def15;

  /**
   * @return def15
   */
  @JsonProperty("def15")
  public String getDef15() {
    return def15;
  }

  /**
   * @param value def15
   */
  @JsonProperty("def15")
  public void setDef15(String value) {
    this.def15 = value;
  }

  /** Wire field def16. */
  @JsonProperty("def16")
  private String def16;

  /**
   * @return def16
   */
  @JsonProperty("def16")
  public String getDef16() {
    return def16;
  }

  /**
   * @param value def16
   */
  @JsonProperty("def16")
  public void setDef16(String value) {
    this.def16 = value;
  }

  /** Wire field def17. */
  @JsonProperty("def17")
  private String def17;

  /**
   * @return def17
   */
  @JsonProperty("def17")
  public String getDef17() {
    return def17;
  }

  /**
   * @param value def17
   */
  @JsonProperty("def17")
  public void setDef17(String value) {
    this.def17 = value;
  }

  /** Wire field def18. */
  @JsonProperty("def18")
  private String def18;

  /**
   * @return def18
   */
  @JsonProperty("def18")
  public String getDef18() {
    return def18;
  }

  /**
   * @param value def18
   */
  @JsonProperty("def18")
  public void setDef18(String value) {
    this.def18 = value;
  }

  /** Wire field def19. */
  @JsonProperty("def19")
  private String def19;

  /**
   * @return def19
   */
  @JsonProperty("def19")
  public String getDef19() {
    return def19;
  }

  /**
   * @param value def19
   */
  @JsonProperty("def19")
  public void setDef19(String value) {
    this.def19 = value;
  }

  /** Wire field def20. */
  @JsonProperty("def20")
  private String def20;

  /**
   * @return def20
   */
  @JsonProperty("def20")
  public String getDef20() {
    return def20;
  }

  /**
   * @param value def20
   */
  @JsonProperty("def20")
  public void setDef20(String value) {
    this.def20 = value;
  }

  /** Wire field def21. */
  @JsonProperty("def21")
  private String def21;

  /**
   * @return def21
   */
  @JsonProperty("def21")
  public String getDef21() {
    return def21;
  }

  /**
   * @param value def21
   */
  @JsonProperty("def21")
  public void setDef21(String value) {
    this.def21 = value;
  }

  /** Wire field def22. */
  @JsonProperty("def22")
  private String def22;

  /**
   * @return def22
   */
  @JsonProperty("def22")
  public String getDef22() {
    return def22;
  }

  /**
   * @param value def22
   */
  @JsonProperty("def22")
  public void setDef22(String value) {
    this.def22 = value;
  }

  /** Wire field def23. */
  @JsonProperty("def23")
  private String def23;

  /**
   * @return def23
   */
  @JsonProperty("def23")
  public String getDef23() {
    return def23;
  }

  /**
   * @param value def23
   */
  @JsonProperty("def23")
  public void setDef23(String value) {
    this.def23 = value;
  }

  /** Wire field def24. */
  @JsonProperty("def24")
  private String def24;

  /**
   * @return def24
   */
  @JsonProperty("def24")
  public String getDef24() {
    return def24;
  }

  /**
   * @param value def24
   */
  @JsonProperty("def24")
  public void setDef24(String value) {
    this.def24 = value;
  }

  /** Wire field def25. */
  @JsonProperty("def25")
  private String def25;

  /**
   * @return def25
   */
  @JsonProperty("def25")
  public String getDef25() {
    return def25;
  }

  /**
   * @param value def25
   */
  @JsonProperty("def25")
  public void setDef25(String value) {
    this.def25 = value;
  }

  /** Wire field def26. */
  @JsonProperty("def26")
  private String def26;

  /**
   * @return def26
   */
  @JsonProperty("def26")
  public String getDef26() {
    return def26;
  }

  /**
   * @param value def26
   */
  @JsonProperty("def26")
  public void setDef26(String value) {
    this.def26 = value;
  }

  /** Wire field def27. */
  @JsonProperty("def27")
  private String def27;

  /**
   * @return def27
   */
  @JsonProperty("def27")
  public String getDef27() {
    return def27;
  }

  /**
   * @param value def27
   */
  @JsonProperty("def27")
  public void setDef27(String value) {
    this.def27 = value;
  }

  /** Wire field def28. */
  @JsonProperty("def28")
  private String def28;

  /**
   * @return def28
   */
  @JsonProperty("def28")
  public String getDef28() {
    return def28;
  }

  /**
   * @param value def28
   */
  @JsonProperty("def28")
  public void setDef28(String value) {
    this.def28 = value;
  }

  /** Wire field def29. */
  @JsonProperty("def29")
  private String def29;

  /**
   * @return def29
   */
  @JsonProperty("def29")
  public String getDef29() {
    return def29;
  }

  /**
   * @param value def29
   */
  @JsonProperty("def29")
  public void setDef29(String value) {
    this.def29 = value;
  }

  /** Wire field def30. */
  @JsonProperty("def30")
  private String def30;

  /**
   * @return def30
   */
  @JsonProperty("def30")
  public String getDef30() {
    return def30;
  }

  /**
   * @param value def30
   */
  @JsonProperty("def30")
  public void setDef30(String value) {
    this.def30 = value;
  }

  /** Wire field def31. */
  @JsonProperty("def31")
  private String def31;

  /**
   * @return def31
   */
  @JsonProperty("def31")
  public String getDef31() {
    return def31;
  }

  /**
   * @param value def31
   */
  @JsonProperty("def31")
  public void setDef31(String value) {
    this.def31 = value;
  }

  /** Wire field def32. */
  @JsonProperty("def32")
  private String def32;

  /**
   * @return def32
   */
  @JsonProperty("def32")
  public String getDef32() {
    return def32;
  }

  /**
   * @param value def32
   */
  @JsonProperty("def32")
  public void setDef32(String value) {
    this.def32 = value;
  }

  /** Wire field def33. */
  @JsonProperty("def33")
  private String def33;

  /**
   * @return def33
   */
  @JsonProperty("def33")
  public String getDef33() {
    return def33;
  }

  /**
   * @param value def33
   */
  @JsonProperty("def33")
  public void setDef33(String value) {
    this.def33 = value;
  }

  /** Wire field def34. */
  @JsonProperty("def34")
  private String def34;

  /**
   * @return def34
   */
  @JsonProperty("def34")
  public String getDef34() {
    return def34;
  }

  /**
   * @param value def34
   */
  @JsonProperty("def34")
  public void setDef34(String value) {
    this.def34 = value;
  }

  /** Wire field def35. */
  @JsonProperty("def35")
  private String def35;

  /**
   * @return def35
   */
  @JsonProperty("def35")
  public String getDef35() {
    return def35;
  }

  /**
   * @param value def35
   */
  @JsonProperty("def35")
  public void setDef35(String value) {
    this.def35 = value;
  }

  /** Wire field def36. */
  @JsonProperty("def36")
  private String def36;

  /**
   * @return def36
   */
  @JsonProperty("def36")
  public String getDef36() {
    return def36;
  }

  /**
   * @param value def36
   */
  @JsonProperty("def36")
  public void setDef36(String value) {
    this.def36 = value;
  }

  /** Wire field def37. */
  @JsonProperty("def37")
  private String def37;

  /**
   * @return def37
   */
  @JsonProperty("def37")
  public String getDef37() {
    return def37;
  }

  /**
   * @param value def37
   */
  @JsonProperty("def37")
  public void setDef37(String value) {
    this.def37 = value;
  }

  /** Wire field def38. */
  @JsonProperty("def38")
  private String def38;

  /**
   * @return def38
   */
  @JsonProperty("def38")
  public String getDef38() {
    return def38;
  }

  /**
   * @param value def38
   */
  @JsonProperty("def38")
  public void setDef38(String value) {
    this.def38 = value;
  }

  /** Wire field def39. */
  @JsonProperty("def39")
  private String def39;

  /**
   * @return def39
   */
  @JsonProperty("def39")
  public String getDef39() {
    return def39;
  }

  /**
   * @param value def39
   */
  @JsonProperty("def39")
  public void setDef39(String value) {
    this.def39 = value;
  }

  /** Wire field def40. */
  @JsonProperty("def40")
  private String def40;

  /**
   * @return def40
   */
  @JsonProperty("def40")
  public String getDef40() {
    return def40;
  }

  /**
   * @param value def40
   */
  @JsonProperty("def40")
  public void setDef40(String value) {
    this.def40 = value;
  }

  /** Wire field def41. */
  @JsonProperty("def41")
  private String def41;

  /**
   * @return def41
   */
  @JsonProperty("def41")
  public String getDef41() {
    return def41;
  }

  /**
   * @param value def41
   */
  @JsonProperty("def41")
  public void setDef41(String value) {
    this.def41 = value;
  }

  /** Wire field def42. */
  @JsonProperty("def42")
  private String def42;

  /**
   * @return def42
   */
  @JsonProperty("def42")
  public String getDef42() {
    return def42;
  }

  /**
   * @param value def42
   */
  @JsonProperty("def42")
  public void setDef42(String value) {
    this.def42 = value;
  }

  /** Wire field def43. */
  @JsonProperty("def43")
  private String def43;

  /**
   * @return def43
   */
  @JsonProperty("def43")
  public String getDef43() {
    return def43;
  }

  /**
   * @param value def43
   */
  @JsonProperty("def43")
  public void setDef43(String value) {
    this.def43 = value;
  }

  /** Wire field def44. */
  @JsonProperty("def44")
  private String def44;

  /**
   * @return def44
   */
  @JsonProperty("def44")
  public String getDef44() {
    return def44;
  }

  /**
   * @param value def44
   */
  @JsonProperty("def44")
  public void setDef44(String value) {
    this.def44 = value;
  }

  /** Wire field def45. */
  @JsonProperty("def45")
  private String def45;

  /**
   * @return def45
   */
  @JsonProperty("def45")
  public String getDef45() {
    return def45;
  }

  /**
   * @param value def45
   */
  @JsonProperty("def45")
  public void setDef45(String value) {
    this.def45 = value;
  }

  /** Wire field def46. */
  @JsonProperty("def46")
  private String def46;

  /**
   * @return def46
   */
  @JsonProperty("def46")
  public String getDef46() {
    return def46;
  }

  /**
   * @param value def46
   */
  @JsonProperty("def46")
  public void setDef46(String value) {
    this.def46 = value;
  }

  /** Wire field def47. */
  @JsonProperty("def47")
  private String def47;

  /**
   * @return def47
   */
  @JsonProperty("def47")
  public String getDef47() {
    return def47;
  }

  /**
   * @param value def47
   */
  @JsonProperty("def47")
  public void setDef47(String value) {
    this.def47 = value;
  }

  /** Wire field def48. */
  @JsonProperty("def48")
  private String def48;

  /**
   * @return def48
   */
  @JsonProperty("def48")
  public String getDef48() {
    return def48;
  }

  /**
   * @param value def48
   */
  @JsonProperty("def48")
  public void setDef48(String value) {
    this.def48 = value;
  }

  /** Wire field def49. */
  @JsonProperty("def49")
  private String def49;

  /**
   * @return def49
   */
  @JsonProperty("def49")
  public String getDef49() {
    return def49;
  }

  /**
   * @param value def49
   */
  @JsonProperty("def49")
  public void setDef49(String value) {
    this.def49 = value;
  }

  /** Wire field def50. */
  @JsonProperty("def50")
  private String def50;

  /**
   * @return def50
   */
  @JsonProperty("def50")
  public String getDef50() {
    return def50;
  }

  /**
   * @param value def50
   */
  @JsonProperty("def50")
  public void setDef50(String value) {
    this.def50 = value;
  }

  /** Wire field def51. */
  @JsonProperty("def51")
  private String def51;

  /**
   * @return def51
   */
  @JsonProperty("def51")
  public String getDef51() {
    return def51;
  }

  /**
   * @param value def51
   */
  @JsonProperty("def51")
  public void setDef51(String value) {
    this.def51 = value;
  }

  /** Wire field def52. */
  @JsonProperty("def52")
  private String def52;

  /**
   * @return def52
   */
  @JsonProperty("def52")
  public String getDef52() {
    return def52;
  }

  /**
   * @param value def52
   */
  @JsonProperty("def52")
  public void setDef52(String value) {
    this.def52 = value;
  }

  /** Wire field def53. */
  @JsonProperty("def53")
  private String def53;

  /**
   * @return def53
   */
  @JsonProperty("def53")
  public String getDef53() {
    return def53;
  }

  /**
   * @param value def53
   */
  @JsonProperty("def53")
  public void setDef53(String value) {
    this.def53 = value;
  }

  /** Wire field def54. */
  @JsonProperty("def54")
  private String def54;

  /**
   * @return def54
   */
  @JsonProperty("def54")
  public String getDef54() {
    return def54;
  }

  /**
   * @param value def54
   */
  @JsonProperty("def54")
  public void setDef54(String value) {
    this.def54 = value;
  }

  /** Wire field def55. */
  @JsonProperty("def55")
  private String def55;

  /**
   * @return def55
   */
  @JsonProperty("def55")
  public String getDef55() {
    return def55;
  }

  /**
   * @param value def55
   */
  @JsonProperty("def55")
  public void setDef55(String value) {
    this.def55 = value;
  }

  /** Wire field def56. */
  @JsonProperty("def56")
  private String def56;

  /**
   * @return def56
   */
  @JsonProperty("def56")
  public String getDef56() {
    return def56;
  }

  /**
   * @param value def56
   */
  @JsonProperty("def56")
  public void setDef56(String value) {
    this.def56 = value;
  }

  /** Wire field def57. */
  @JsonProperty("def57")
  private String def57;

  /**
   * @return def57
   */
  @JsonProperty("def57")
  public String getDef57() {
    return def57;
  }

  /**
   * @param value def57
   */
  @JsonProperty("def57")
  public void setDef57(String value) {
    this.def57 = value;
  }

  /** Wire field def58. */
  @JsonProperty("def58")
  private String def58;

  /**
   * @return def58
   */
  @JsonProperty("def58")
  public String getDef58() {
    return def58;
  }

  /**
   * @param value def58
   */
  @JsonProperty("def58")
  public void setDef58(String value) {
    this.def58 = value;
  }

  /** Wire field def59. */
  @JsonProperty("def59")
  private String def59;

  /**
   * @return def59
   */
  @JsonProperty("def59")
  public String getDef59() {
    return def59;
  }

  /**
   * @param value def59
   */
  @JsonProperty("def59")
  public void setDef59(String value) {
    this.def59 = value;
  }

  /** Wire field def60. */
  @JsonProperty("def60")
  private String def60;

  /**
   * @return def60
   */
  @JsonProperty("def60")
  public String getDef60() {
    return def60;
  }

  /**
   * @param value def60
   */
  @JsonProperty("def60")
  public void setDef60(String value) {
    this.def60 = value;
  }

  /** Wire field def61. */
  @JsonProperty("def61")
  private String def61;

  /**
   * @return def61
   */
  @JsonProperty("def61")
  public String getDef61() {
    return def61;
  }

  /**
   * @param value def61
   */
  @JsonProperty("def61")
  public void setDef61(String value) {
    this.def61 = value;
  }

  /** Wire field def62. */
  @JsonProperty("def62")
  private String def62;

  /**
   * @return def62
   */
  @JsonProperty("def62")
  public String getDef62() {
    return def62;
  }

  /**
   * @param value def62
   */
  @JsonProperty("def62")
  public void setDef62(String value) {
    this.def62 = value;
  }

  /** Wire field def63. */
  @JsonProperty("def63")
  private String def63;

  /**
   * @return def63
   */
  @JsonProperty("def63")
  public String getDef63() {
    return def63;
  }

  /**
   * @param value def63
   */
  @JsonProperty("def63")
  public void setDef63(String value) {
    this.def63 = value;
  }

  /** Wire field def64. */
  @JsonProperty("def64")
  private String def64;

  /**
   * @return def64
   */
  @JsonProperty("def64")
  public String getDef64() {
    return def64;
  }

  /**
   * @param value def64
   */
  @JsonProperty("def64")
  public void setDef64(String value) {
    this.def64 = value;
  }

  /** Wire field def65. */
  @JsonProperty("def65")
  private String def65;

  /**
   * @return def65
   */
  @JsonProperty("def65")
  public String getDef65() {
    return def65;
  }

  /**
   * @param value def65
   */
  @JsonProperty("def65")
  public void setDef65(String value) {
    this.def65 = value;
  }

  /** Wire field def66. */
  @JsonProperty("def66")
  private String def66;

  /**
   * @return def66
   */
  @JsonProperty("def66")
  public String getDef66() {
    return def66;
  }

  /**
   * @param value def66
   */
  @JsonProperty("def66")
  public void setDef66(String value) {
    this.def66 = value;
  }

  /** Wire field def67. */
  @JsonProperty("def67")
  private String def67;

  /**
   * @return def67
   */
  @JsonProperty("def67")
  public String getDef67() {
    return def67;
  }

  /**
   * @param value def67
   */
  @JsonProperty("def67")
  public void setDef67(String value) {
    this.def67 = value;
  }

  /** Wire field def68. */
  @JsonProperty("def68")
  private String def68;

  /**
   * @return def68
   */
  @JsonProperty("def68")
  public String getDef68() {
    return def68;
  }

  /**
   * @param value def68
   */
  @JsonProperty("def68")
  public void setDef68(String value) {
    this.def68 = value;
  }

  /** Wire field def69. */
  @JsonProperty("def69")
  private String def69;

  /**
   * @return def69
   */
  @JsonProperty("def69")
  public String getDef69() {
    return def69;
  }

  /**
   * @param value def69
   */
  @JsonProperty("def69")
  public void setDef69(String value) {
    this.def69 = value;
  }

  /** Wire field def70. */
  @JsonProperty("def70")
  private String def70;

  /**
   * @return def70
   */
  @JsonProperty("def70")
  public String getDef70() {
    return def70;
  }

  /**
   * @param value def70
   */
  @JsonProperty("def70")
  public void setDef70(String value) {
    this.def70 = value;
  }

  /** Wire field def71. */
  @JsonProperty("def71")
  private String def71;

  /**
   * @return def71
   */
  @JsonProperty("def71")
  public String getDef71() {
    return def71;
  }

  /**
   * @param value def71
   */
  @JsonProperty("def71")
  public void setDef71(String value) {
    this.def71 = value;
  }

  /** Wire field def72. */
  @JsonProperty("def72")
  private String def72;

  /**
   * @return def72
   */
  @JsonProperty("def72")
  public String getDef72() {
    return def72;
  }

  /**
   * @param value def72
   */
  @JsonProperty("def72")
  public void setDef72(String value) {
    this.def72 = value;
  }

  /** Wire field def73. */
  @JsonProperty("def73")
  private String def73;

  /**
   * @return def73
   */
  @JsonProperty("def73")
  public String getDef73() {
    return def73;
  }

  /**
   * @param value def73
   */
  @JsonProperty("def73")
  public void setDef73(String value) {
    this.def73 = value;
  }

  /** Wire field def74. */
  @JsonProperty("def74")
  private String def74;

  /**
   * @return def74
   */
  @JsonProperty("def74")
  public String getDef74() {
    return def74;
  }

  /**
   * @param value def74
   */
  @JsonProperty("def74")
  public void setDef74(String value) {
    this.def74 = value;
  }

  /** Wire field def75. */
  @JsonProperty("def75")
  private String def75;

  /**
   * @return def75
   */
  @JsonProperty("def75")
  public String getDef75() {
    return def75;
  }

  /**
   * @param value def75
   */
  @JsonProperty("def75")
  public void setDef75(String value) {
    this.def75 = value;
  }

  /** Wire field def76. */
  @JsonProperty("def76")
  private String def76;

  /**
   * @return def76
   */
  @JsonProperty("def76")
  public String getDef76() {
    return def76;
  }

  /**
   * @param value def76
   */
  @JsonProperty("def76")
  public void setDef76(String value) {
    this.def76 = value;
  }

  /** Wire field def77. */
  @JsonProperty("def77")
  private String def77;

  /**
   * @return def77
   */
  @JsonProperty("def77")
  public String getDef77() {
    return def77;
  }

  /**
   * @param value def77
   */
  @JsonProperty("def77")
  public void setDef77(String value) {
    this.def77 = value;
  }

  /** Wire field def78. */
  @JsonProperty("def78")
  private String def78;

  /**
   * @return def78
   */
  @JsonProperty("def78")
  public String getDef78() {
    return def78;
  }

  /**
   * @param value def78
   */
  @JsonProperty("def78")
  public void setDef78(String value) {
    this.def78 = value;
  }

  /** Wire field def79. */
  @JsonProperty("def79")
  private String def79;

  /**
   * @return def79
   */
  @JsonProperty("def79")
  public String getDef79() {
    return def79;
  }

  /**
   * @param value def79
   */
  @JsonProperty("def79")
  public void setDef79(String value) {
    this.def79 = value;
  }

  /** Wire field def80. */
  @JsonProperty("def80")
  private String def80;

  /**
   * @return def80
   */
  @JsonProperty("def80")
  public String getDef80() {
    return def80;
  }

  /**
   * @param value def80
   */
  @JsonProperty("def80")
  public void setDef80(String value) {
    this.def80 = value;
  }

  /** Wire field items. */
  @JsonProperty("items")
  private List<Item> items;

  /**
   * @return items
   */
  @JsonProperty("items")
  public List<Item> getItems() {
    return items;
  }

  /**
   * @param value items
   */
  @JsonProperty("items")
  public void setItems(List<Item> value) {
    this.items = value;
  }

  /**
   * Wire model for Item.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Item {
    /** Wire field contractno. */
    @JsonProperty("contractno")
    private String contractno;

    /**
     * @return contractno
     */
    @JsonProperty("contractno")
    public String getContractno() {
      return contractno;
    }

    /**
     * @param value contractno
     */
    @JsonProperty("contractno")
    public void setContractno(String value) {
      this.contractno = value;
    }

    /** Wire field purchaseorder. */
    @JsonProperty("purchaseorder")
    private String purchaseorder;

    /**
     * @return purchaseorder
     */
    @JsonProperty("purchaseorder")
    public String getPurchaseorder() {
      return purchaseorder;
    }

    /**
     * @param value purchaseorder
     */
    @JsonProperty("purchaseorder")
    public void setPurchaseorder(String value) {
      this.purchaseorder = value;
    }

    /** Wire field invoiceno. */
    @JsonProperty("invoiceno")
    private String invoiceno;

    /**
     * @return invoiceno
     */
    @JsonProperty("invoiceno")
    public String getInvoiceno() {
      return invoiceno;
    }

    /**
     * @param value invoiceno
     */
    @JsonProperty("invoiceno")
    public void setInvoiceno(String value) {
      this.invoiceno = value;
    }

    /** Wire field innerorderno. */
    @JsonProperty("innerorderno")
    private String innerorderno;

    /**
     * @return innerorderno
     */
    @JsonProperty("innerorderno")
    public String getInnerorderno() {
      return innerorderno;
    }

    /**
     * @param value innerorderno
     */
    @JsonProperty("innerorderno")
    public void setInnerorderno(String value) {
      this.innerorderno = value;
    }

    /** Wire field scomment. */
    @JsonProperty("scomment")
    private String scomment;

    /**
     * @return scomment
     */
    @JsonProperty("scomment")
    public String getScomment() {
      return scomment;
    }

    /**
     * @param value scomment
     */
    @JsonProperty("scomment")
    public void setScomment(String value) {
      this.scomment = value;
    }

    /** Wire field material. */
    @JsonProperty("material")
    private String material;

    /**
     * @return material
     */
    @JsonProperty("material")
    public String getMaterial() {
      return material;
    }

    /**
     * @param value material
     */
    @JsonProperty("material")
    public void setMaterial(String value) {
      this.material = value;
    }

    /** Wire field ar_pk_payterm. */
    @JsonProperty("ar_pk_payterm")
    private String ar_pk_payterm;

    /**
     * @return ar_pk_payterm
     */
    @JsonProperty("ar_pk_payterm")
    public String getAr_pk_payterm() {
      return ar_pk_payterm;
    }

    /**
     * @param value ar_pk_payterm
     */
    @JsonProperty("ar_pk_payterm")
    public void setAr_pk_payterm(String value) {
      this.ar_pk_payterm = value;
    }

    /** Wire field objtype. */
    @JsonProperty("objtype")
    private String objtype;

    /**
     * @return objtype
     */
    @JsonProperty("objtype")
    public String getObjtype() {
      return objtype;
    }

    /**
     * @param value objtype
     */
    @JsonProperty("objtype")
    public void setObjtype(String value) {
      this.objtype = value;
    }

    /** Wire field supplier. */
    @JsonProperty("supplier")
    private String supplier;

    /**
     * @return supplier
     */
    @JsonProperty("supplier")
    public String getSupplier() {
      return supplier;
    }

    /**
     * @param value supplier
     */
    @JsonProperty("supplier")
    public void setSupplier(String value) {
      this.supplier = value;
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

    /** Wire field pk_psndoc. */
    @JsonProperty("pk_psndoc")
    private String pk_psndoc;

    /**
     * @return pk_psndoc
     */
    @JsonProperty("pk_psndoc")
    public String getPk_psndoc() {
      return pk_psndoc;
    }

    /**
     * @param value pk_psndoc
     */
    @JsonProperty("pk_psndoc")
    public void setPk_psndoc(String value) {
      this.pk_psndoc = value;
    }

    /** Wire field pk_currtype. */
    @JsonProperty("pk_currtype")
    private String pk_currtype;

    /**
     * @return pk_currtype
     */
    @JsonProperty("pk_currtype")
    public String getPk_currtype() {
      return pk_currtype;
    }

    /**
     * @param value pk_currtype
     */
    @JsonProperty("pk_currtype")
    public void setPk_currtype(String value) {
      this.pk_currtype = value;
    }

    /** Wire field money_cr. */
    @JsonProperty("money_cr")
    private String money_cr;

    /**
     * @return money_cr
     */
    @JsonProperty("money_cr")
    public String getMoney_cr() {
      return money_cr;
    }

    /**
     * @param value money_cr
     */
    @JsonProperty("money_cr")
    public void setMoney_cr(String value) {
      this.money_cr = value;
    }

    /** Wire field rate. */
    @JsonProperty("rate")
    private String rate;

    /**
     * @return rate
     */
    @JsonProperty("rate")
    public String getRate() {
      return rate;
    }

    /**
     * @param value rate
     */
    @JsonProperty("rate")
    public void setRate(String value) {
      this.rate = value;
    }

    /** Wire field local_money_cr. */
    @JsonProperty("local_money_cr")
    private String local_money_cr;

    /**
     * @return local_money_cr
     */
    @JsonProperty("local_money_cr")
    public String getLocal_money_cr() {
      return local_money_cr;
    }

    /**
     * @param value local_money_cr
     */
    @JsonProperty("local_money_cr")
    public void setLocal_money_cr(String value) {
      this.local_money_cr = value;
    }

    /** Wire field grouprate. */
    @JsonProperty("grouprate")
    private String grouprate;

    /**
     * @return grouprate
     */
    @JsonProperty("grouprate")
    public String getGrouprate() {
      return grouprate;
    }

    /**
     * @param value grouprate
     */
    @JsonProperty("grouprate")
    public void setGrouprate(String value) {
      this.grouprate = value;
    }

    /** Wire field groupcrebit. */
    @JsonProperty("groupcrebit")
    private String groupcrebit;

    /**
     * @return groupcrebit
     */
    @JsonProperty("groupcrebit")
    public String getGroupcrebit() {
      return groupcrebit;
    }

    /**
     * @param value groupcrebit
     */
    @JsonProperty("groupcrebit")
    public void setGroupcrebit(String value) {
      this.groupcrebit = value;
    }

    /** Wire field globalrate. */
    @JsonProperty("globalrate")
    private String globalrate;

    /**
     * @return globalrate
     */
    @JsonProperty("globalrate")
    public String getGlobalrate() {
      return globalrate;
    }

    /**
     * @param value globalrate
     */
    @JsonProperty("globalrate")
    public void setGlobalrate(String value) {
      this.globalrate = value;
    }

    /** Wire field globalcrebit. */
    @JsonProperty("globalcrebit")
    private String globalcrebit;

    /**
     * @return globalcrebit
     */
    @JsonProperty("globalcrebit")
    public String getGlobalcrebit() {
      return globalcrebit;
    }

    /**
     * @param value globalcrebit
     */
    @JsonProperty("globalcrebit")
    public void setGlobalcrebit(String value) {
      this.globalcrebit = value;
    }

    /** Wire field quantity_cr. */
    @JsonProperty("quantity_cr")
    private String quantity_cr;

    /**
     * @return quantity_cr
     */
    @JsonProperty("quantity_cr")
    public String getQuantity_cr() {
      return quantity_cr;
    }

    /**
     * @param value quantity_cr
     */
    @JsonProperty("quantity_cr")
    public void setQuantity_cr(String value) {
      this.quantity_cr = value;
    }

    /** Wire field price. */
    @JsonProperty("price")
    private String price;

    /**
     * @return price
     */
    @JsonProperty("price")
    public String getPrice() {
      return price;
    }

    /**
     * @param value price
     */
    @JsonProperty("price")
    public void setPrice(String value) {
      this.price = value;
    }

    /** Wire field local_price. */
    @JsonProperty("local_price")
    private String local_price;

    /**
     * @return local_price
     */
    @JsonProperty("local_price")
    public String getLocal_price() {
      return local_price;
    }

    /**
     * @param value local_price
     */
    @JsonProperty("local_price")
    public void setLocal_price(String value) {
      this.local_price = value;
    }

    /** Wire field quantity_bal. */
    @JsonProperty("quantity_bal")
    private String quantity_bal;

    /**
     * @return quantity_bal
     */
    @JsonProperty("quantity_bal")
    public String getQuantity_bal() {
      return quantity_bal;
    }

    /**
     * @param value quantity_bal
     */
    @JsonProperty("quantity_bal")
    public void setQuantity_bal(String value) {
      this.quantity_bal = value;
    }

    /** Wire field taxprice. */
    @JsonProperty("taxprice")
    private String taxprice;

    /**
     * @return taxprice
     */
    @JsonProperty("taxprice")
    public String getTaxprice() {
      return taxprice;
    }

    /**
     * @param value taxprice
     */
    @JsonProperty("taxprice")
    public void setTaxprice(String value) {
      this.taxprice = value;
    }

    /** Wire field local_taxprice. */
    @JsonProperty("local_taxprice")
    private String local_taxprice;

    /**
     * @return local_taxprice
     */
    @JsonProperty("local_taxprice")
    public String getLocal_taxprice() {
      return local_taxprice;
    }

    /**
     * @param value local_taxprice
     */
    @JsonProperty("local_taxprice")
    public void setLocal_taxprice(String value) {
      this.local_taxprice = value;
    }

    /** Wire field taxcodeid. */
    @JsonProperty("taxcodeid")
    private String taxcodeid;

    /**
     * @return taxcodeid
     */
    @JsonProperty("taxcodeid")
    public String getTaxcodeid() {
      return taxcodeid;
    }

    /**
     * @param value taxcodeid
     */
    @JsonProperty("taxcodeid")
    public void setTaxcodeid(String value) {
      this.taxcodeid = value;
    }

    /** Wire field taxrate. */
    @JsonProperty("taxrate")
    private String taxrate;

    /**
     * @return taxrate
     */
    @JsonProperty("taxrate")
    public String getTaxrate() {
      return taxrate;
    }

    /**
     * @param value taxrate
     */
    @JsonProperty("taxrate")
    public void setTaxrate(String value) {
      this.taxrate = value;
    }

    /** Wire field local_tax_cr. */
    @JsonProperty("local_tax_cr")
    private String local_tax_cr;

    /**
     * @return local_tax_cr
     */
    @JsonProperty("local_tax_cr")
    public String getLocal_tax_cr() {
      return local_tax_cr;
    }

    /**
     * @param value local_tax_cr
     */
    @JsonProperty("local_tax_cr")
    public void setLocal_tax_cr(String value) {
      this.local_tax_cr = value;
    }

    /** Wire field notax_cr. */
    @JsonProperty("notax_cr")
    private String notax_cr;

    /**
     * @return notax_cr
     */
    @JsonProperty("notax_cr")
    public String getNotax_cr() {
      return notax_cr;
    }

    /**
     * @param value notax_cr
     */
    @JsonProperty("notax_cr")
    public void setNotax_cr(String value) {
      this.notax_cr = value;
    }

    /** Wire field sett_org. */
    @JsonProperty("sett_org")
    private String sett_org;

    /**
     * @return sett_org
     */
    @JsonProperty("sett_org")
    public String getSett_org() {
      return sett_org;
    }

    /**
     * @param value sett_org
     */
    @JsonProperty("sett_org")
    public void setSett_org(String value) {
      this.sett_org = value;
    }

    /** Wire field pk_pcorg. */
    @JsonProperty("pk_pcorg")
    private String pk_pcorg;

    /**
     * @return pk_pcorg
     */
    @JsonProperty("pk_pcorg")
    public String getPk_pcorg() {
      return pk_pcorg;
    }

    /**
     * @param value pk_pcorg
     */
    @JsonProperty("pk_pcorg")
    public void setPk_pcorg(String value) {
      this.pk_pcorg = value;
    }

    /** Wire field pu_org. */
    @JsonProperty("pu_org")
    private String pu_org;

    /**
     * @return pu_org
     */
    @JsonProperty("pu_org")
    public String getPu_org() {
      return pu_org;
    }

    /**
     * @param value pu_org
     */
    @JsonProperty("pu_org")
    public void setPu_org(String value) {
      this.pu_org = value;
    }

    /** Wire field pu_deptid. */
    @JsonProperty("pu_deptid")
    private String pu_deptid;

    /**
     * @return pu_deptid
     */
    @JsonProperty("pu_deptid")
    public String getPu_deptid() {
      return pu_deptid;
    }

    /**
     * @param value pu_deptid
     */
    @JsonProperty("pu_deptid")
    public void setPu_deptid(String value) {
      this.pu_deptid = value;
    }

    /** Wire field pu_psndoc. */
    @JsonProperty("pu_psndoc")
    private String pu_psndoc;

    /**
     * @return pu_psndoc
     */
    @JsonProperty("pu_psndoc")
    public String getPu_psndoc() {
      return pu_psndoc;
    }

    /**
     * @param value pu_psndoc
     */
    @JsonProperty("pu_psndoc")
    public void setPu_psndoc(String value) {
      this.pu_psndoc = value;
    }

    /** Wire field facard. */
    @JsonProperty("facard")
    private String facard;

    /**
     * @return facard
     */
    @JsonProperty("facard")
    public String getFacard() {
      return facard;
    }

    /**
     * @param value facard
     */
    @JsonProperty("facard")
    public void setFacard(String value) {
      this.facard = value;
    }

    /** Wire field equipmentcode. */
    @JsonProperty("equipmentcode")
    private String equipmentcode;

    /**
     * @return equipmentcode
     */
    @JsonProperty("equipmentcode")
    public String getEquipmentcode() {
      return equipmentcode;
    }

    /**
     * @param value equipmentcode
     */
    @JsonProperty("equipmentcode")
    public void setEquipmentcode(String value) {
      this.equipmentcode = value;
    }

    /** Wire field pk_subjcode. */
    @JsonProperty("pk_subjcode")
    private String pk_subjcode;

    /**
     * @return pk_subjcode
     */
    @JsonProperty("pk_subjcode")
    public String getPk_subjcode() {
      return pk_subjcode;
    }

    /**
     * @param value pk_subjcode
     */
    @JsonProperty("pk_subjcode")
    public void setPk_subjcode(String value) {
      this.pk_subjcode = value;
    }

    /** Wire field cashitem. */
    @JsonProperty("cashitem")
    private String cashitem;

    /**
     * @return cashitem
     */
    @JsonProperty("cashitem")
    public String getCashitem() {
      return cashitem;
    }

    /**
     * @param value cashitem
     */
    @JsonProperty("cashitem")
    public void setCashitem(String value) {
      this.cashitem = value;
    }

    /** Wire field bankrollproject. */
    @JsonProperty("bankrollproject")
    private String bankrollproject;

    /**
     * @return bankrollproject
     */
    @JsonProperty("bankrollproject")
    public String getBankrollproject() {
      return bankrollproject;
    }

    /**
     * @param value bankrollproject
     */
    @JsonProperty("bankrollproject")
    public void setBankrollproject(String value) {
      this.bankrollproject = value;
    }

    /** Wire field checkelement. */
    @JsonProperty("checkelement")
    private String checkelement;

    /**
     * @return checkelement
     */
    @JsonProperty("checkelement")
    public String getCheckelement() {
      return checkelement;
    }

    /**
     * @param value checkelement
     */
    @JsonProperty("checkelement")
    public void setCheckelement(String value) {
      this.checkelement = value;
    }

    /** Wire field subjcode. */
    @JsonProperty("subjcode")
    private String subjcode;

    /**
     * @return subjcode
     */
    @JsonProperty("subjcode")
    public String getSubjcode() {
      return subjcode;
    }

    /**
     * @param value subjcode
     */
    @JsonProperty("subjcode")
    public void setSubjcode(String value) {
      this.subjcode = value;
    }

    /** Wire field ar_payaccount. */
    @JsonProperty("ar_payaccount")
    private String ar_payaccount;

    /**
     * @return ar_payaccount
     */
    @JsonProperty("ar_payaccount")
    public String getAr_payaccount() {
      return ar_payaccount;
    }

    /**
     * @param value ar_payaccount
     */
    @JsonProperty("ar_payaccount")
    public void setAr_payaccount(String value) {
      this.ar_payaccount = value;
    }

    /** Wire field ar_recaccount. */
    @JsonProperty("ar_recaccount")
    private String ar_recaccount;

    /**
     * @return ar_recaccount
     */
    @JsonProperty("ar_recaccount")
    public String getAr_recaccount() {
      return ar_recaccount;
    }

    /**
     * @param value ar_recaccount
     */
    @JsonProperty("ar_recaccount")
    public void setAr_recaccount(String value) {
      this.ar_recaccount = value;
    }

    /** Wire field ordercubasdoc. */
    @JsonProperty("ordercubasdoc")
    private String ordercubasdoc;

    /**
     * @return ordercubasdoc
     */
    @JsonProperty("ordercubasdoc")
    public String getOrdercubasdoc() {
      return ordercubasdoc;
    }

    /**
     * @param value ordercubasdoc
     */
    @JsonProperty("ordercubasdoc")
    public void setOrdercubasdoc(String value) {
      this.ordercubasdoc = value;
    }

    /** Wire field freecust. */
    @JsonProperty("freecust")
    private String freecust;

    /**
     * @return freecust
     */
    @JsonProperty("freecust")
    public String getFreecust() {
      return freecust;
    }

    /**
     * @param value freecust
     */
    @JsonProperty("freecust")
    public void setFreecust(String value) {
      this.freecust = value;
    }

    /** Wire field so_transtype. */
    @JsonProperty("so_transtype")
    private String so_transtype;

    /**
     * @return so_transtype
     */
    @JsonProperty("so_transtype")
    public String getSo_transtype() {
      return so_transtype;
    }

    /**
     * @param value so_transtype
     */
    @JsonProperty("so_transtype")
    public void setSo_transtype(String value) {
      this.so_transtype = value;
    }

    /** Wire field costcenter. */
    @JsonProperty("costcenter")
    private String costcenter;

    /**
     * @return costcenter
     */
    @JsonProperty("costcenter")
    public String getCostcenter() {
      return costcenter;
    }

    /**
     * @param value costcenter
     */
    @JsonProperty("costcenter")
    public void setCostcenter(String value) {
      this.costcenter = value;
    }

    /** Wire field productline. */
    @JsonProperty("productline")
    private String productline;

    /**
     * @return productline
     */
    @JsonProperty("productline")
    public String getProductline() {
      return productline;
    }

    /**
     * @param value productline
     */
    @JsonProperty("productline")
    public void setProductline(String value) {
      this.productline = value;
    }

    /** Wire field matcustcode. */
    @JsonProperty("matcustcode")
    private String matcustcode;

    /**
     * @return matcustcode
     */
    @JsonProperty("matcustcode")
    public String getMatcustcode() {
      return matcustcode;
    }

    /**
     * @param value matcustcode
     */
    @JsonProperty("matcustcode")
    public void setMatcustcode(String value) {
      this.matcustcode = value;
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

    /** Wire field checktype. */
    @JsonProperty("checktype")
    private String checktype;

    /**
     * @return checktype
     */
    @JsonProperty("checktype")
    public String getChecktype() {
      return checktype;
    }

    /**
     * @param value checktype
     */
    @JsonProperty("checktype")
    public void setChecktype(String value) {
      this.checktype = value;
    }

    /** Wire field checkno. */
    @JsonProperty("checkno")
    private String checkno;

    /**
     * @return checkno
     */
    @JsonProperty("checkno")
    public String getCheckno() {
      return checkno;
    }

    /**
     * @param value checkno
     */
    @JsonProperty("checkno")
    public void setCheckno(String value) {
      this.checkno = value;
    }

    /** Wire field def1. */
    @JsonProperty("def1")
    private String def1;

    /**
     * @return def1
     */
    @JsonProperty("def1")
    public String getDef1() {
      return def1;
    }

    /**
     * @param value def1
     */
    @JsonProperty("def1")
    public void setDef1(String value) {
      this.def1 = value;
    }

    /** Wire field def2. */
    @JsonProperty("def2")
    private String def2;

    /**
     * @return def2
     */
    @JsonProperty("def2")
    public String getDef2() {
      return def2;
    }

    /**
     * @param value def2
     */
    @JsonProperty("def2")
    public void setDef2(String value) {
      this.def2 = value;
    }

    /** Wire field def3. */
    @JsonProperty("def3")
    private String def3;

    /**
     * @return def3
     */
    @JsonProperty("def3")
    public String getDef3() {
      return def3;
    }

    /**
     * @param value def3
     */
    @JsonProperty("def3")
    public void setDef3(String value) {
      this.def3 = value;
    }

    /** Wire field def4. */
    @JsonProperty("def4")
    private String def4;

    /**
     * @return def4
     */
    @JsonProperty("def4")
    public String getDef4() {
      return def4;
    }

    /**
     * @param value def4
     */
    @JsonProperty("def4")
    public void setDef4(String value) {
      this.def4 = value;
    }

    /** Wire field def5. */
    @JsonProperty("def5")
    private String def5;

    /**
     * @return def5
     */
    @JsonProperty("def5")
    public String getDef5() {
      return def5;
    }

    /**
     * @param value def5
     */
    @JsonProperty("def5")
    public void setDef5(String value) {
      this.def5 = value;
    }

    /** Wire field def6. */
    @JsonProperty("def6")
    private String def6;

    /**
     * @return def6
     */
    @JsonProperty("def6")
    public String getDef6() {
      return def6;
    }

    /**
     * @param value def6
     */
    @JsonProperty("def6")
    public void setDef6(String value) {
      this.def6 = value;
    }

    /** Wire field def7. */
    @JsonProperty("def7")
    private String def7;

    /**
     * @return def7
     */
    @JsonProperty("def7")
    public String getDef7() {
      return def7;
    }

    /**
     * @param value def7
     */
    @JsonProperty("def7")
    public void setDef7(String value) {
      this.def7 = value;
    }

    /** Wire field def8. */
    @JsonProperty("def8")
    private String def8;

    /**
     * @return def8
     */
    @JsonProperty("def8")
    public String getDef8() {
      return def8;
    }

    /**
     * @param value def8
     */
    @JsonProperty("def8")
    public void setDef8(String value) {
      this.def8 = value;
    }

    /** Wire field def9. */
    @JsonProperty("def9")
    private String def9;

    /**
     * @return def9
     */
    @JsonProperty("def9")
    public String getDef9() {
      return def9;
    }

    /**
     * @param value def9
     */
    @JsonProperty("def9")
    public void setDef9(String value) {
      this.def9 = value;
    }

    /** Wire field def10. */
    @JsonProperty("def10")
    private String def10;

    /**
     * @return def10
     */
    @JsonProperty("def10")
    public String getDef10() {
      return def10;
    }

    /**
     * @param value def10
     */
    @JsonProperty("def10")
    public void setDef10(String value) {
      this.def10 = value;
    }

    /** Wire field def11. */
    @JsonProperty("def11")
    private String def11;

    /**
     * @return def11
     */
    @JsonProperty("def11")
    public String getDef11() {
      return def11;
    }

    /**
     * @param value def11
     */
    @JsonProperty("def11")
    public void setDef11(String value) {
      this.def11 = value;
    }

    /** Wire field def12. */
    @JsonProperty("def12")
    private String def12;

    /**
     * @return def12
     */
    @JsonProperty("def12")
    public String getDef12() {
      return def12;
    }

    /**
     * @param value def12
     */
    @JsonProperty("def12")
    public void setDef12(String value) {
      this.def12 = value;
    }

    /** Wire field def13. */
    @JsonProperty("def13")
    private String def13;

    /**
     * @return def13
     */
    @JsonProperty("def13")
    public String getDef13() {
      return def13;
    }

    /**
     * @param value def13
     */
    @JsonProperty("def13")
    public void setDef13(String value) {
      this.def13 = value;
    }

    /** Wire field def14. */
    @JsonProperty("def14")
    private String def14;

    /**
     * @return def14
     */
    @JsonProperty("def14")
    public String getDef14() {
      return def14;
    }

    /**
     * @param value def14
     */
    @JsonProperty("def14")
    public void setDef14(String value) {
      this.def14 = value;
    }

    /** Wire field def15. */
    @JsonProperty("def15")
    private String def15;

    /**
     * @return def15
     */
    @JsonProperty("def15")
    public String getDef15() {
      return def15;
    }

    /**
     * @param value def15
     */
    @JsonProperty("def15")
    public void setDef15(String value) {
      this.def15 = value;
    }

    /** Wire field def16. */
    @JsonProperty("def16")
    private String def16;

    /**
     * @return def16
     */
    @JsonProperty("def16")
    public String getDef16() {
      return def16;
    }

    /**
     * @param value def16
     */
    @JsonProperty("def16")
    public void setDef16(String value) {
      this.def16 = value;
    }

    /** Wire field def17. */
    @JsonProperty("def17")
    private String def17;

    /**
     * @return def17
     */
    @JsonProperty("def17")
    public String getDef17() {
      return def17;
    }

    /**
     * @param value def17
     */
    @JsonProperty("def17")
    public void setDef17(String value) {
      this.def17 = value;
    }

    /** Wire field def18. */
    @JsonProperty("def18")
    private String def18;

    /**
     * @return def18
     */
    @JsonProperty("def18")
    public String getDef18() {
      return def18;
    }

    /**
     * @param value def18
     */
    @JsonProperty("def18")
    public void setDef18(String value) {
      this.def18 = value;
    }

    /** Wire field def19. */
    @JsonProperty("def19")
    private String def19;

    /**
     * @return def19
     */
    @JsonProperty("def19")
    public String getDef19() {
      return def19;
    }

    /**
     * @param value def19
     */
    @JsonProperty("def19")
    public void setDef19(String value) {
      this.def19 = value;
    }

    /** Wire field def20. */
    @JsonProperty("def20")
    private String def20;

    /**
     * @return def20
     */
    @JsonProperty("def20")
    public String getDef20() {
      return def20;
    }

    /**
     * @param value def20
     */
    @JsonProperty("def20")
    public void setDef20(String value) {
      this.def20 = value;
    }

    /** Wire field def21. */
    @JsonProperty("def21")
    private String def21;

    /**
     * @return def21
     */
    @JsonProperty("def21")
    public String getDef21() {
      return def21;
    }

    /**
     * @param value def21
     */
    @JsonProperty("def21")
    public void setDef21(String value) {
      this.def21 = value;
    }

    /** Wire field def22. */
    @JsonProperty("def22")
    private String def22;

    /**
     * @return def22
     */
    @JsonProperty("def22")
    public String getDef22() {
      return def22;
    }

    /**
     * @param value def22
     */
    @JsonProperty("def22")
    public void setDef22(String value) {
      this.def22 = value;
    }

    /** Wire field def23. */
    @JsonProperty("def23")
    private String def23;

    /**
     * @return def23
     */
    @JsonProperty("def23")
    public String getDef23() {
      return def23;
    }

    /**
     * @param value def23
     */
    @JsonProperty("def23")
    public void setDef23(String value) {
      this.def23 = value;
    }

    /** Wire field def24. */
    @JsonProperty("def24")
    private String def24;

    /**
     * @return def24
     */
    @JsonProperty("def24")
    public String getDef24() {
      return def24;
    }

    /**
     * @param value def24
     */
    @JsonProperty("def24")
    public void setDef24(String value) {
      this.def24 = value;
    }

    /** Wire field def25. */
    @JsonProperty("def25")
    private String def25;

    /**
     * @return def25
     */
    @JsonProperty("def25")
    public String getDef25() {
      return def25;
    }

    /**
     * @param value def25
     */
    @JsonProperty("def25")
    public void setDef25(String value) {
      this.def25 = value;
    }

    /** Wire field def26. */
    @JsonProperty("def26")
    private String def26;

    /**
     * @return def26
     */
    @JsonProperty("def26")
    public String getDef26() {
      return def26;
    }

    /**
     * @param value def26
     */
    @JsonProperty("def26")
    public void setDef26(String value) {
      this.def26 = value;
    }

    /** Wire field def27. */
    @JsonProperty("def27")
    private String def27;

    /**
     * @return def27
     */
    @JsonProperty("def27")
    public String getDef27() {
      return def27;
    }

    /**
     * @param value def27
     */
    @JsonProperty("def27")
    public void setDef27(String value) {
      this.def27 = value;
    }

    /** Wire field def28. */
    @JsonProperty("def28")
    private String def28;

    /**
     * @return def28
     */
    @JsonProperty("def28")
    public String getDef28() {
      return def28;
    }

    /**
     * @param value def28
     */
    @JsonProperty("def28")
    public void setDef28(String value) {
      this.def28 = value;
    }

    /** Wire field def29. */
    @JsonProperty("def29")
    private String def29;

    /**
     * @return def29
     */
    @JsonProperty("def29")
    public String getDef29() {
      return def29;
    }

    /**
     * @param value def29
     */
    @JsonProperty("def29")
    public void setDef29(String value) {
      this.def29 = value;
    }

    /** Wire field def30. */
    @JsonProperty("def30")
    private String def30;

    /**
     * @return def30
     */
    @JsonProperty("def30")
    public String getDef30() {
      return def30;
    }

    /**
     * @param value def30
     */
    @JsonProperty("def30")
    public void setDef30(String value) {
      this.def30 = value;
    }

    /** Wire field def31. */
    @JsonProperty("def31")
    private String def31;

    /**
     * @return def31
     */
    @JsonProperty("def31")
    public String getDef31() {
      return def31;
    }

    /**
     * @param value def31
     */
    @JsonProperty("def31")
    public void setDef31(String value) {
      this.def31 = value;
    }

    /** Wire field def32. */
    @JsonProperty("def32")
    private String def32;

    /**
     * @return def32
     */
    @JsonProperty("def32")
    public String getDef32() {
      return def32;
    }

    /**
     * @param value def32
     */
    @JsonProperty("def32")
    public void setDef32(String value) {
      this.def32 = value;
    }

    /** Wire field def33. */
    @JsonProperty("def33")
    private String def33;

    /**
     * @return def33
     */
    @JsonProperty("def33")
    public String getDef33() {
      return def33;
    }

    /**
     * @param value def33
     */
    @JsonProperty("def33")
    public void setDef33(String value) {
      this.def33 = value;
    }

    /** Wire field def34. */
    @JsonProperty("def34")
    private String def34;

    /**
     * @return def34
     */
    @JsonProperty("def34")
    public String getDef34() {
      return def34;
    }

    /**
     * @param value def34
     */
    @JsonProperty("def34")
    public void setDef34(String value) {
      this.def34 = value;
    }

    /** Wire field def35. */
    @JsonProperty("def35")
    private String def35;

    /**
     * @return def35
     */
    @JsonProperty("def35")
    public String getDef35() {
      return def35;
    }

    /**
     * @param value def35
     */
    @JsonProperty("def35")
    public void setDef35(String value) {
      this.def35 = value;
    }

    /** Wire field def36. */
    @JsonProperty("def36")
    private String def36;

    /**
     * @return def36
     */
    @JsonProperty("def36")
    public String getDef36() {
      return def36;
    }

    /**
     * @param value def36
     */
    @JsonProperty("def36")
    public void setDef36(String value) {
      this.def36 = value;
    }

    /** Wire field def37. */
    @JsonProperty("def37")
    private String def37;

    /**
     * @return def37
     */
    @JsonProperty("def37")
    public String getDef37() {
      return def37;
    }

    /**
     * @param value def37
     */
    @JsonProperty("def37")
    public void setDef37(String value) {
      this.def37 = value;
    }

    /** Wire field def38. */
    @JsonProperty("def38")
    private String def38;

    /**
     * @return def38
     */
    @JsonProperty("def38")
    public String getDef38() {
      return def38;
    }

    /**
     * @param value def38
     */
    @JsonProperty("def38")
    public void setDef38(String value) {
      this.def38 = value;
    }

    /** Wire field def39. */
    @JsonProperty("def39")
    private String def39;

    /**
     * @return def39
     */
    @JsonProperty("def39")
    public String getDef39() {
      return def39;
    }

    /**
     * @param value def39
     */
    @JsonProperty("def39")
    public void setDef39(String value) {
      this.def39 = value;
    }

    /** Wire field def40. */
    @JsonProperty("def40")
    private String def40;

    /**
     * @return def40
     */
    @JsonProperty("def40")
    public String getDef40() {
      return def40;
    }

    /**
     * @param value def40
     */
    @JsonProperty("def40")
    public void setDef40(String value) {
      this.def40 = value;
    }

    /** Wire field def41. */
    @JsonProperty("def41")
    private String def41;

    /**
     * @return def41
     */
    @JsonProperty("def41")
    public String getDef41() {
      return def41;
    }

    /**
     * @param value def41
     */
    @JsonProperty("def41")
    public void setDef41(String value) {
      this.def41 = value;
    }

    /** Wire field def42. */
    @JsonProperty("def42")
    private String def42;

    /**
     * @return def42
     */
    @JsonProperty("def42")
    public String getDef42() {
      return def42;
    }

    /**
     * @param value def42
     */
    @JsonProperty("def42")
    public void setDef42(String value) {
      this.def42 = value;
    }

    /** Wire field def43. */
    @JsonProperty("def43")
    private String def43;

    /**
     * @return def43
     */
    @JsonProperty("def43")
    public String getDef43() {
      return def43;
    }

    /**
     * @param value def43
     */
    @JsonProperty("def43")
    public void setDef43(String value) {
      this.def43 = value;
    }

    /** Wire field def44. */
    @JsonProperty("def44")
    private String def44;

    /**
     * @return def44
     */
    @JsonProperty("def44")
    public String getDef44() {
      return def44;
    }

    /**
     * @param value def44
     */
    @JsonProperty("def44")
    public void setDef44(String value) {
      this.def44 = value;
    }

    /** Wire field def45. */
    @JsonProperty("def45")
    private String def45;

    /**
     * @return def45
     */
    @JsonProperty("def45")
    public String getDef45() {
      return def45;
    }

    /**
     * @param value def45
     */
    @JsonProperty("def45")
    public void setDef45(String value) {
      this.def45 = value;
    }

    /** Wire field def46. */
    @JsonProperty("def46")
    private String def46;

    /**
     * @return def46
     */
    @JsonProperty("def46")
    public String getDef46() {
      return def46;
    }

    /**
     * @param value def46
     */
    @JsonProperty("def46")
    public void setDef46(String value) {
      this.def46 = value;
    }

    /** Wire field def47. */
    @JsonProperty("def47")
    private String def47;

    /**
     * @return def47
     */
    @JsonProperty("def47")
    public String getDef47() {
      return def47;
    }

    /**
     * @param value def47
     */
    @JsonProperty("def47")
    public void setDef47(String value) {
      this.def47 = value;
    }

    /** Wire field def48. */
    @JsonProperty("def48")
    private String def48;

    /**
     * @return def48
     */
    @JsonProperty("def48")
    public String getDef48() {
      return def48;
    }

    /**
     * @param value def48
     */
    @JsonProperty("def48")
    public void setDef48(String value) {
      this.def48 = value;
    }

    /** Wire field def49. */
    @JsonProperty("def49")
    private String def49;

    /**
     * @return def49
     */
    @JsonProperty("def49")
    public String getDef49() {
      return def49;
    }

    /**
     * @param value def49
     */
    @JsonProperty("def49")
    public void setDef49(String value) {
      this.def49 = value;
    }

    /** Wire field def50. */
    @JsonProperty("def50")
    private String def50;

    /**
     * @return def50
     */
    @JsonProperty("def50")
    public String getDef50() {
      return def50;
    }

    /**
     * @param value def50
     */
    @JsonProperty("def50")
    public void setDef50(String value) {
      this.def50 = value;
    }

    /** Wire field def51. */
    @JsonProperty("def51")
    private String def51;

    /**
     * @return def51
     */
    @JsonProperty("def51")
    public String getDef51() {
      return def51;
    }

    /**
     * @param value def51
     */
    @JsonProperty("def51")
    public void setDef51(String value) {
      this.def51 = value;
    }

    /** Wire field def52. */
    @JsonProperty("def52")
    private String def52;

    /**
     * @return def52
     */
    @JsonProperty("def52")
    public String getDef52() {
      return def52;
    }

    /**
     * @param value def52
     */
    @JsonProperty("def52")
    public void setDef52(String value) {
      this.def52 = value;
    }

    /** Wire field def53. */
    @JsonProperty("def53")
    private String def53;

    /**
     * @return def53
     */
    @JsonProperty("def53")
    public String getDef53() {
      return def53;
    }

    /**
     * @param value def53
     */
    @JsonProperty("def53")
    public void setDef53(String value) {
      this.def53 = value;
    }

    /** Wire field def54. */
    @JsonProperty("def54")
    private String def54;

    /**
     * @return def54
     */
    @JsonProperty("def54")
    public String getDef54() {
      return def54;
    }

    /**
     * @param value def54
     */
    @JsonProperty("def54")
    public void setDef54(String value) {
      this.def54 = value;
    }

    /** Wire field def55. */
    @JsonProperty("def55")
    private String def55;

    /**
     * @return def55
     */
    @JsonProperty("def55")
    public String getDef55() {
      return def55;
    }

    /**
     * @param value def55
     */
    @JsonProperty("def55")
    public void setDef55(String value) {
      this.def55 = value;
    }

    /** Wire field def56. */
    @JsonProperty("def56")
    private String def56;

    /**
     * @return def56
     */
    @JsonProperty("def56")
    public String getDef56() {
      return def56;
    }

    /**
     * @param value def56
     */
    @JsonProperty("def56")
    public void setDef56(String value) {
      this.def56 = value;
    }

    /** Wire field def57. */
    @JsonProperty("def57")
    private String def57;

    /**
     * @return def57
     */
    @JsonProperty("def57")
    public String getDef57() {
      return def57;
    }

    /**
     * @param value def57
     */
    @JsonProperty("def57")
    public void setDef57(String value) {
      this.def57 = value;
    }

    /** Wire field def58. */
    @JsonProperty("def58")
    private String def58;

    /**
     * @return def58
     */
    @JsonProperty("def58")
    public String getDef58() {
      return def58;
    }

    /**
     * @param value def58
     */
    @JsonProperty("def58")
    public void setDef58(String value) {
      this.def58 = value;
    }

    /** Wire field def59. */
    @JsonProperty("def59")
    private String def59;

    /**
     * @return def59
     */
    @JsonProperty("def59")
    public String getDef59() {
      return def59;
    }

    /**
     * @param value def59
     */
    @JsonProperty("def59")
    public void setDef59(String value) {
      this.def59 = value;
    }

    /** Wire field def60. */
    @JsonProperty("def60")
    private String def60;

    /**
     * @return def60
     */
    @JsonProperty("def60")
    public String getDef60() {
      return def60;
    }

    /**
     * @param value def60
     */
    @JsonProperty("def60")
    public void setDef60(String value) {
      this.def60 = value;
    }

    /** Wire field def61. */
    @JsonProperty("def61")
    private String def61;

    /**
     * @return def61
     */
    @JsonProperty("def61")
    public String getDef61() {
      return def61;
    }

    /**
     * @param value def61
     */
    @JsonProperty("def61")
    public void setDef61(String value) {
      this.def61 = value;
    }

    /** Wire field def62. */
    @JsonProperty("def62")
    private String def62;

    /**
     * @return def62
     */
    @JsonProperty("def62")
    public String getDef62() {
      return def62;
    }

    /**
     * @param value def62
     */
    @JsonProperty("def62")
    public void setDef62(String value) {
      this.def62 = value;
    }

    /** Wire field def63. */
    @JsonProperty("def63")
    private String def63;

    /**
     * @return def63
     */
    @JsonProperty("def63")
    public String getDef63() {
      return def63;
    }

    /**
     * @param value def63
     */
    @JsonProperty("def63")
    public void setDef63(String value) {
      this.def63 = value;
    }

    /** Wire field def64. */
    @JsonProperty("def64")
    private String def64;

    /**
     * @return def64
     */
    @JsonProperty("def64")
    public String getDef64() {
      return def64;
    }

    /**
     * @param value def64
     */
    @JsonProperty("def64")
    public void setDef64(String value) {
      this.def64 = value;
    }

    /** Wire field def65. */
    @JsonProperty("def65")
    private String def65;

    /**
     * @return def65
     */
    @JsonProperty("def65")
    public String getDef65() {
      return def65;
    }

    /**
     * @param value def65
     */
    @JsonProperty("def65")
    public void setDef65(String value) {
      this.def65 = value;
    }

    /** Wire field def66. */
    @JsonProperty("def66")
    private String def66;

    /**
     * @return def66
     */
    @JsonProperty("def66")
    public String getDef66() {
      return def66;
    }

    /**
     * @param value def66
     */
    @JsonProperty("def66")
    public void setDef66(String value) {
      this.def66 = value;
    }

    /** Wire field def67. */
    @JsonProperty("def67")
    private String def67;

    /**
     * @return def67
     */
    @JsonProperty("def67")
    public String getDef67() {
      return def67;
    }

    /**
     * @param value def67
     */
    @JsonProperty("def67")
    public void setDef67(String value) {
      this.def67 = value;
    }

    /** Wire field def68. */
    @JsonProperty("def68")
    private String def68;

    /**
     * @return def68
     */
    @JsonProperty("def68")
    public String getDef68() {
      return def68;
    }

    /**
     * @param value def68
     */
    @JsonProperty("def68")
    public void setDef68(String value) {
      this.def68 = value;
    }

    /** Wire field def69. */
    @JsonProperty("def69")
    private String def69;

    /**
     * @return def69
     */
    @JsonProperty("def69")
    public String getDef69() {
      return def69;
    }

    /**
     * @param value def69
     */
    @JsonProperty("def69")
    public void setDef69(String value) {
      this.def69 = value;
    }

    /** Wire field def70. */
    @JsonProperty("def70")
    private String def70;

    /**
     * @return def70
     */
    @JsonProperty("def70")
    public String getDef70() {
      return def70;
    }

    /**
     * @param value def70
     */
    @JsonProperty("def70")
    public void setDef70(String value) {
      this.def70 = value;
    }

    /** Wire field def71. */
    @JsonProperty("def71")
    private String def71;

    /**
     * @return def71
     */
    @JsonProperty("def71")
    public String getDef71() {
      return def71;
    }

    /**
     * @param value def71
     */
    @JsonProperty("def71")
    public void setDef71(String value) {
      this.def71 = value;
    }

    /** Wire field def72. */
    @JsonProperty("def72")
    private String def72;

    /**
     * @return def72
     */
    @JsonProperty("def72")
    public String getDef72() {
      return def72;
    }

    /**
     * @param value def72
     */
    @JsonProperty("def72")
    public void setDef72(String value) {
      this.def72 = value;
    }

    /** Wire field def73. */
    @JsonProperty("def73")
    private String def73;

    /**
     * @return def73
     */
    @JsonProperty("def73")
    public String getDef73() {
      return def73;
    }

    /**
     * @param value def73
     */
    @JsonProperty("def73")
    public void setDef73(String value) {
      this.def73 = value;
    }

    /** Wire field def74. */
    @JsonProperty("def74")
    private String def74;

    /**
     * @return def74
     */
    @JsonProperty("def74")
    public String getDef74() {
      return def74;
    }

    /**
     * @param value def74
     */
    @JsonProperty("def74")
    public void setDef74(String value) {
      this.def74 = value;
    }

    /** Wire field def75. */
    @JsonProperty("def75")
    private String def75;

    /**
     * @return def75
     */
    @JsonProperty("def75")
    public String getDef75() {
      return def75;
    }

    /**
     * @param value def75
     */
    @JsonProperty("def75")
    public void setDef75(String value) {
      this.def75 = value;
    }

    /** Wire field def76. */
    @JsonProperty("def76")
    private String def76;

    /**
     * @return def76
     */
    @JsonProperty("def76")
    public String getDef76() {
      return def76;
    }

    /**
     * @param value def76
     */
    @JsonProperty("def76")
    public void setDef76(String value) {
      this.def76 = value;
    }

    /** Wire field def77. */
    @JsonProperty("def77")
    private String def77;

    /**
     * @return def77
     */
    @JsonProperty("def77")
    public String getDef77() {
      return def77;
    }

    /**
     * @param value def77
     */
    @JsonProperty("def77")
    public void setDef77(String value) {
      this.def77 = value;
    }

    /** Wire field def78. */
    @JsonProperty("def78")
    private String def78;

    /**
     * @return def78
     */
    @JsonProperty("def78")
    public String getDef78() {
      return def78;
    }

    /**
     * @param value def78
     */
    @JsonProperty("def78")
    public void setDef78(String value) {
      this.def78 = value;
    }

    /** Wire field def79. */
    @JsonProperty("def79")
    private String def79;

    /**
     * @return def79
     */
    @JsonProperty("def79")
    public String getDef79() {
      return def79;
    }

    /**
     * @param value def79
     */
    @JsonProperty("def79")
    public void setDef79(String value) {
      this.def79 = value;
    }

    /** Wire field def80. */
    @JsonProperty("def80")
    private String def80;

    /**
     * @return def80
     */
    @JsonProperty("def80")
    public String getDef80() {
      return def80;
    }

    /**
     * @param value def80
     */
    @JsonProperty("def80")
    public void setDef80(String value) {
      this.def80 = value;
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

    /** Wire field pk_recpaytype. */
    @JsonProperty("pk_recpaytype")
    private String pk_recpaytype;

    /**
     * @return pk_recpaytype
     */
    @JsonProperty("pk_recpaytype")
    public String getPk_recpaytype() {
      return pk_recpaytype;
    }

    /**
     * @param value pk_recpaytype
     */
    @JsonProperty("pk_recpaytype")
    public void setPk_recpaytype(String value) {
      this.pk_recpaytype = value;
    }

    /** Wire field pk_ratetype. */
    @JsonProperty("pk_ratetype")
    private String pk_ratetype;

    /**
     * @return pk_ratetype
     */
    @JsonProperty("pk_ratetype")
    public String getPk_ratetype() {
      return pk_ratetype;
    }

    /**
     * @param value pk_ratetype
     */
    @JsonProperty("pk_ratetype")
    public void setPk_ratetype(String value) {
      this.pk_ratetype = value;
    }

    /** Wire field ratedate. */
    @JsonProperty("ratedate")
    private String ratedate;

    /**
     * @return ratedate
     */
    @JsonProperty("ratedate")
    public String getRatedate() {
      return ratedate;
    }

    /**
     * @param value ratedate
     */
    @JsonProperty("ratedate")
    public void setRatedate(String value) {
      this.ratedate = value;
    }

    /** Wire field supplier_v. */
    @JsonProperty("supplier_v")
    private String supplier_v;

    /**
     * @return supplier_v
     */
    @JsonProperty("supplier_v")
    public String getSupplier_v() {
      return supplier_v;
    }

    /**
     * @param value supplier_v
     */
    @JsonProperty("supplier_v")
    public void setSupplier_v(String value) {
      this.supplier_v = value;
    }

    /** Wire field customer_v. */
    @JsonProperty("customer_v")
    private String customer_v;

    /**
     * @return customer_v
     */
    @JsonProperty("customer_v")
    public String getCustomer_v() {
      return customer_v;
    }

    /**
     * @param value customer_v
     */
    @JsonProperty("customer_v")
    public void setCustomer_v(String value) {
      this.customer_v = value;
    }

    /** Wire field prepay. */
    @JsonProperty("prepay")
    private String prepay;

    /**
     * @return prepay
     */
    @JsonProperty("prepay")
    public String getPrepay() {
      return prepay;
    }

    /**
     * @param value prepay
     */
    @JsonProperty("prepay")
    public void setPrepay(String value) {
      this.prepay = value;
    }
  }
}
