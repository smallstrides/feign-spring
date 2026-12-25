package cn.smallstrides.feign.spring.bip.supplychain.purchase.requisition.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.util.List;

/**
 * One purchase requisition in the top-level save array. Omitted fields use server defaults.
 * UFBoolean values use BIP flags such as Y and N.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PurchaseRequisitionRequest {

  /** BIP field header. */
  @JsonProperty("po_praybill")
  private Header header;

  /** @return po_praybill */
  public Header getHeader() {
    return header;
  }

  /** @param value po_praybill */
  public void setHeader(Header value) {
    this.header = value;
  }

  /** BIP field lines. */
  @JsonProperty("po_praybill_b")
  private List<Line> lines;

  /** @return po_praybill_b */
  public List<Line> getLines() {
    return lines;
  }

  /** @param value po_praybill_b */
  public void setLines(List<Line> value) {
    this.lines = value;
  }

  /** Purchase requisition header.
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  public static class Header {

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

    /** BIP field bdirecttransit. */
    @JsonProperty("bdirecttransit")
    private String bdirecttransit;

    /** @return bdirecttransit */
    public String getBdirecttransit() {
      return bdirecttransit;
    }

    /** @param value bdirecttransit */
    public void setBdirecttransit(String value) {
      this.bdirecttransit = value;
    }

    /** BIP field bfilterzeroflag. */
    @JsonProperty("bfilterzeroflag")
    private String bfilterzeroflag;

    /** @return bfilterzeroflag */
    public String getBfilterzeroflag() {
      return bfilterzeroflag;
    }

    /** @param value bfilterzeroflag */
    public void setBfilterzeroflag(String value) {
      this.bfilterzeroflag = value;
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

    /** BIP field biseffectprice. */
    @JsonProperty("biseffectprice")
    private String biseffectprice;

    /** @return biseffectprice */
    public String getBiseffectprice() {
      return biseffectprice;
    }

    /** @param value biseffectprice */
    public void setBiseffectprice(String value) {
      this.biseffectprice = value;
    }

    /** BIP field bisgenaskbill. */
    @JsonProperty("bisgenaskbill")
    private String bisgenaskbill;

    /** @return bisgenaskbill */
    public String getBisgenaskbill() {
      return bisgenaskbill;
    }

    /** @param value bisgenaskbill */
    public void setBisgenaskbill(String value) {
      this.bisgenaskbill = value;
    }

    /** BIP field bisgenorderbill. */
    @JsonProperty("bisgenorderbill")
    private String bisgenorderbill;

    /** @return bisgenorderbill */
    public String getBisgenorderbill() {
      return bisgenorderbill;
    }

    /** @param value bisgenorderbill */
    public void setBisgenorderbill(String value) {
      this.bisgenorderbill = value;
    }

    /** BIP field bisgenpriceauditbill. */
    @JsonProperty("bisgenpriceauditbill")
    private String bisgenpriceauditbill;

    /** @return bisgenpriceauditbill */
    public String getBisgenpriceauditbill() {
      return bisgenpriceauditbill;
    }

    /** @param value bisgenpriceauditbill */
    public void setBisgenpriceauditbill(String value) {
      this.bisgenpriceauditbill = value;
    }

    /** BIP field bislatest. */
    @JsonProperty("bislatest")
    private String bislatest;

    /** @return bislatest */
    public String getBislatest() {
      return bislatest;
    }

    /** @param value bislatest */
    public void setBislatest(String value) {
      this.bislatest = value;
    }

    /** BIP field bisngenct. */
    @JsonProperty("bisngenct")
    private String bisngenct;

    /** @return bisngenct */
    public String getBisngenct() {
      return bisngenct;
    }

    /** @param value bisngenct */
    public void setBisngenct(String value) {
      this.bisngenct = value;
    }

    /** BIP field bispositioninv. */
    @JsonProperty("bispositioninv")
    private String bispositioninv;

    /** @return bispositioninv */
    public String getBispositioninv() {
      return bispositioninv;
    }

    /** @param value bispositioninv */
    public void setBispositioninv(String value) {
      this.bispositioninv = value;
    }

    /** BIP field biswaitaudit. */
    @JsonProperty("biswaitaudit")
    private String biswaitaudit;

    /** @return biswaitaudit */
    public String getBiswaitaudit() {
      return biswaitaudit;
    }

    /** @param value biswaitaudit */
    public void setBiswaitaudit(String value) {
      this.biswaitaudit = value;
    }

    /** BIP field bordernumexec. */
    @JsonProperty("bordernumexec")
    private String bordernumexec;

    /** @return bordernumexec */
    public String getBordernumexec() {
      return bordernumexec;
    }

    /** @param value bordernumexec */
    public void setBordernumexec(String value) {
      this.bordernumexec = value;
    }

    /** BIP field bsctype. */
    @JsonProperty("bsctype")
    private String bsctype;

    /** @return bsctype */
    public String getBsctype() {
      return bsctype;
    }

    /** @param value bsctype */
    public void setBsctype(String value) {
      this.bsctype = value;
    }

    /** BIP field bshowlatest. */
    @JsonProperty("bshowlatest")
    private String bshowlatest;

    /** @return bshowlatest */
    public String getBshowlatest() {
      return bshowlatest;
    }

    /** @param value bshowlatest */
    public void setBshowlatest(String value) {
      this.bshowlatest = value;
    }

    /** BIP field ccurrencyid. */
    @JsonProperty("ccurrencyid")
    private String ccurrencyid;

    /** @return ccurrencyid */
    public String getCcurrencyid() {
      return ccurrencyid;
    }

    /** @param value ccurrencyid */
    public void setCcurrencyid(String value) {
      this.ccurrencyid = value;
    }

    /** BIP field chprojectid. */
    @JsonProperty("chprojectid")
    private String chprojectid;

    /** @return chprojectid */
    public String getChprojectid() {
      return chprojectid;
    }

    /** @param value chprojectid */
    public void setChprojectid(String value) {
      this.chprojectid = value;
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

    /** BIP field creviseoperid. */
    @JsonProperty("creviseoperid")
    private String creviseoperid;

    /** @return creviseoperid */
    public String getCreviseoperid() {
      return creviseoperid;
    }

    /** @param value creviseoperid */
    public void setCreviseoperid(String value) {
      this.creviseoperid = value;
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

    /** BIP field dbilldate. */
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

    /** BIP field fbillstatus. */
    @JsonProperty("fbillstatus")
    private Integer fbillstatus;

    /** @return fbillstatus */
    public Integer getFbillstatus() {
      return fbillstatus;
    }

    /** @param value fbillstatus */
    public void setFbillstatus(Integer value) {
      this.fbillstatus = value;
    }

    /** BIP field fpotype. */
    @JsonProperty("fpotype")
    private Integer fpotype;

    /** @return fpotype */
    public Integer getFpotype() {
      return fpotype;
    }

    /** @param value fpotype */
    public void setFpotype(Integer value) {
      this.fpotype = value;
    }

    /** BIP field fpraysource. */
    @JsonProperty("fpraysource")
    private Integer fpraysource;

    /** @return fpraysource */
    public Integer getFpraysource() {
      return fpraysource;
    }

    /** @param value fpraysource */
    public void setFpraysource(Integer value) {
      this.fpraysource = value;
    }

    /** BIP field iprintcount. */
    @JsonProperty("iprintcount")
    private Integer iprintcount;

    /** @return iprintcount */
    public Integer getIprintcount() {
      return iprintcount;
    }

    /** @param value iprintcount */
    public void setIprintcount(Integer value) {
      this.iprintcount = value;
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

    /** BIP field modifystatus. */
    @JsonProperty("modifystatus")
    private Integer modifystatus;

    /** @return modifystatus */
    public Integer getModifystatus() {
      return modifystatus;
    }

    /** @param value modifystatus */
    public void setModifystatus(Integer value) {
      this.modifystatus = value;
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

    /** BIP field ntotaltaxmny. */
    @JsonProperty("ntotaltaxmny")
    private BigDecimal ntotaltaxmny;

    /** @return ntotaltaxmny */
    public BigDecimal getNtotaltaxmny() {
      return ntotaltaxmny;
    }

    /** @param value ntotaltaxmny */
    public void setNtotaltaxmny(BigDecimal value) {
      this.ntotaltaxmny = value;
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

    /** Inventory organization code (required on the header). */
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

    /** BIP field pk_plandept. */
    @JsonProperty("pk_plandept")
    private String pk_plandept;

    /** @return pk_plandept */
    public String getPk_plandept() {
      return pk_plandept;
    }

    /** @param value pk_plandept */
    public void setPk_plandept(String value) {
      this.pk_plandept = value;
    }

    /** BIP field pk_plandept_v. */
    @JsonProperty("pk_plandept_v")
    private String pk_plandept_v;

    /** @return pk_plandept_v */
    public String getPk_plandept_v() {
      return pk_plandept_v;
    }

    /** @param value pk_plandept_v */
    public void setPk_plandept_v(String value) {
      this.pk_plandept_v = value;
    }

    /** BIP field pk_planpsn. */
    @JsonProperty("pk_planpsn")
    private String pk_planpsn;

    /** @return pk_planpsn */
    public String getPk_planpsn() {
      return pk_planpsn;
    }

    /** @param value pk_planpsn */
    public void setPk_planpsn(String value) {
      this.pk_planpsn = value;
    }

    /** BIP field pk_praybill. */
    @JsonProperty("pk_praybill")
    private String pk_praybill;

    /** @return pk_praybill */
    public String getPk_praybill() {
      return pk_praybill;
    }

    /** @param value pk_praybill */
    public void setPk_praybill(String value) {
      this.pk_praybill = value;
    }

    /** BIP field pk_praybill_b. */
    @JsonProperty("pk_praybill_b")
    private String pk_praybill_b;

    /** @return pk_praybill_b */
    public String getPk_praybill_b() {
      return pk_praybill_b;
    }

    /** @param value pk_praybill_b */
    public void setPk_praybill_b(String value) {
      this.pk_praybill_b = value;
    }

    /** BIP field pk_srcpraybill. */
    @JsonProperty("pk_srcpraybill")
    private String pk_srcpraybill;

    /** @return pk_srcpraybill */
    public String getPk_srcpraybill() {
      return pk_srcpraybill;
    }

    /** @param value pk_srcpraybill */
    public void setPk_srcpraybill(String value) {
      this.pk_srcpraybill = value;
    }

    /** BIP field saga_btxid. */
    @JsonProperty("saga_btxid")
    private String saga_btxid;

    /** @return saga_btxid */
    public String getSaga_btxid() {
      return saga_btxid;
    }

    /** @param value saga_btxid */
    public void setSaga_btxid(String value) {
      this.saga_btxid = value;
    }

    /** BIP field saga_frozen. */
    @JsonProperty("saga_frozen")
    private Integer saga_frozen;

    /** @return saga_frozen */
    public Integer getSaga_frozen() {
      return saga_frozen;
    }

    /** @param value saga_frozen */
    public void setSaga_frozen(Integer value) {
      this.saga_frozen = value;
    }

    /** BIP field saga_gtxid. */
    @JsonProperty("saga_gtxid")
    private String saga_gtxid;

    /** @return saga_gtxid */
    public String getSaga_gtxid() {
      return saga_gtxid;
    }

    /** @param value saga_gtxid */
    public void setSaga_gtxid(String value) {
      this.saga_gtxid = value;
    }

    /** BIP field saga_status. */
    @JsonProperty("saga_status")
    private String saga_status;

    /** @return saga_status */
    public String getSaga_status() {
      return saga_status;
    }

    /** @param value saga_status */
    public void setSaga_status(String value) {
      this.saga_status = value;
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

    /** Requisition number. */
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

    /** BIP field vdef30. */
    @JsonProperty("vdef30")
    private String vdef30;

    /** @return vdef30 */
    public String getVdef30() {
      return vdef30;
    }

    /** @param value vdef30 */
    public void setVdef30(String value) {
      this.vdef30 = value;
    }

    /** BIP field vdef31. */
    @JsonProperty("vdef31")
    private String vdef31;

    /** @return vdef31 */
    public String getVdef31() {
      return vdef31;
    }

    /** @param value vdef31 */
    public void setVdef31(String value) {
      this.vdef31 = value;
    }

    /** BIP field vdef32. */
    @JsonProperty("vdef32")
    private String vdef32;

    /** @return vdef32 */
    public String getVdef32() {
      return vdef32;
    }

    /** @param value vdef32 */
    public void setVdef32(String value) {
      this.vdef32 = value;
    }

    /** BIP field vdef33. */
    @JsonProperty("vdef33")
    private String vdef33;

    /** @return vdef33 */
    public String getVdef33() {
      return vdef33;
    }

    /** @param value vdef33 */
    public void setVdef33(String value) {
      this.vdef33 = value;
    }

    /** BIP field vdef34. */
    @JsonProperty("vdef34")
    private String vdef34;

    /** @return vdef34 */
    public String getVdef34() {
      return vdef34;
    }

    /** @param value vdef34 */
    public void setVdef34(String value) {
      this.vdef34 = value;
    }

    /** BIP field vdef35. */
    @JsonProperty("vdef35")
    private String vdef35;

    /** @return vdef35 */
    public String getVdef35() {
      return vdef35;
    }

    /** @param value vdef35 */
    public void setVdef35(String value) {
      this.vdef35 = value;
    }

    /** BIP field vdef36. */
    @JsonProperty("vdef36")
    private String vdef36;

    /** @return vdef36 */
    public String getVdef36() {
      return vdef36;
    }

    /** @param value vdef36 */
    public void setVdef36(String value) {
      this.vdef36 = value;
    }

    /** BIP field vdef37. */
    @JsonProperty("vdef37")
    private String vdef37;

    /** @return vdef37 */
    public String getVdef37() {
      return vdef37;
    }

    /** @param value vdef37 */
    public void setVdef37(String value) {
      this.vdef37 = value;
    }

    /** BIP field vdef38. */
    @JsonProperty("vdef38")
    private String vdef38;

    /** @return vdef38 */
    public String getVdef38() {
      return vdef38;
    }

    /** @param value vdef38 */
    public void setVdef38(String value) {
      this.vdef38 = value;
    }

    /** BIP field vdef39. */
    @JsonProperty("vdef39")
    private String vdef39;

    /** @return vdef39 */
    public String getVdef39() {
      return vdef39;
    }

    /** @param value vdef39 */
    public void setVdef39(String value) {
      this.vdef39 = value;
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

    /** BIP field vdef40. */
    @JsonProperty("vdef40")
    private String vdef40;

    /** @return vdef40 */
    public String getVdef40() {
      return vdef40;
    }

    /** @param value vdef40 */
    public void setVdef40(String value) {
      this.vdef40 = value;
    }

    /** BIP field vdef41. */
    @JsonProperty("vdef41")
    private String vdef41;

    /** @return vdef41 */
    public String getVdef41() {
      return vdef41;
    }

    /** @param value vdef41 */
    public void setVdef41(String value) {
      this.vdef41 = value;
    }

    /** BIP field vdef42. */
    @JsonProperty("vdef42")
    private String vdef42;

    /** @return vdef42 */
    public String getVdef42() {
      return vdef42;
    }

    /** @param value vdef42 */
    public void setVdef42(String value) {
      this.vdef42 = value;
    }

    /** BIP field vdef43. */
    @JsonProperty("vdef43")
    private String vdef43;

    /** @return vdef43 */
    public String getVdef43() {
      return vdef43;
    }

    /** @param value vdef43 */
    public void setVdef43(String value) {
      this.vdef43 = value;
    }

    /** BIP field vdef44. */
    @JsonProperty("vdef44")
    private String vdef44;

    /** @return vdef44 */
    public String getVdef44() {
      return vdef44;
    }

    /** @param value vdef44 */
    public void setVdef44(String value) {
      this.vdef44 = value;
    }

    /** BIP field vdef45. */
    @JsonProperty("vdef45")
    private String vdef45;

    /** @return vdef45 */
    public String getVdef45() {
      return vdef45;
    }

    /** @param value vdef45 */
    public void setVdef45(String value) {
      this.vdef45 = value;
    }

    /** BIP field vdef46. */
    @JsonProperty("vdef46")
    private String vdef46;

    /** @return vdef46 */
    public String getVdef46() {
      return vdef46;
    }

    /** @param value vdef46 */
    public void setVdef46(String value) {
      this.vdef46 = value;
    }

    /** BIP field vdef47. */
    @JsonProperty("vdef47")
    private String vdef47;

    /** @return vdef47 */
    public String getVdef47() {
      return vdef47;
    }

    /** @param value vdef47 */
    public void setVdef47(String value) {
      this.vdef47 = value;
    }

    /** BIP field vdef48. */
    @JsonProperty("vdef48")
    private String vdef48;

    /** @return vdef48 */
    public String getVdef48() {
      return vdef48;
    }

    /** @param value vdef48 */
    public void setVdef48(String value) {
      this.vdef48 = value;
    }

    /** BIP field vdef49. */
    @JsonProperty("vdef49")
    private String vdef49;

    /** @return vdef49 */
    public String getVdef49() {
      return vdef49;
    }

    /** @param value vdef49 */
    public void setVdef49(String value) {
      this.vdef49 = value;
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

    /** BIP field vdef50. */
    @JsonProperty("vdef50")
    private String vdef50;

    /** @return vdef50 */
    public String getVdef50() {
      return vdef50;
    }

    /** @param value vdef50 */
    public void setVdef50(String value) {
      this.vdef50 = value;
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

    /** Requisition transaction type code. */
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

    /** Supplier code. */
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

    /** Department code. */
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

    /** Original currency code. */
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
  }

  /** Purchase requisition line.
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  public static class Line {

    /** BIP field bcanpurchaseorgedit. */
    @JsonProperty("bcanpurchaseorgedit")
    private String bcanpurchaseorgedit;

    /** @return bcanpurchaseorgedit */
    public String getBcanpurchaseorgedit() {
      return bcanpurchaseorgedit;
    }

    /** @param value bcanpurchaseorgedit */
    public void setBcanpurchaseorgedit(String value) {
      this.bcanpurchaseorgedit = value;
    }

    /** BIP field bfixedrate. */
    @JsonProperty("bfixedrate")
    private String bfixedrate;

    /** @return bfixedrate */
    public String getBfixedrate() {
      return bfixedrate;
    }

    /** @param value bfixedrate */
    public void setBfixedrate(String value) {
      this.bfixedrate = value;
    }

    /** BIP field bisarrange. */
    @JsonProperty("bisarrange")
    private String bisarrange;

    /** @return bisarrange */
    public String getBisarrange() {
      return bisarrange;
    }

    /** @param value bisarrange */
    public void setBisarrange(String value) {
      this.bisarrange = value;
    }

    /** BIP field bisgensaorder. */
    @JsonProperty("bisgensaorder")
    private String bisgensaorder;

    /** @return bisgensaorder */
    public String getBisgensaorder() {
      return bisgensaorder;
    }

    /** @param value bisgensaorder */
    public void setBisgensaorder(String value) {
      this.bisgensaorder = value;
    }

    /** BIP field bpublishtoec. */
    @JsonProperty("bpublishtoec")
    private String bpublishtoec;

    /** @return bpublishtoec */
    public String getBpublishtoec() {
      return bpublishtoec;
    }

    /** @param value bpublishtoec */
    public void setBpublishtoec(String value) {
      this.bpublishtoec = value;
    }

    /** BIP field browclose. */
    @JsonProperty("browclose")
    private String browclose;

    /** @return browclose */
    public String getBrowclose() {
      return browclose;
    }

    /** @param value browclose */
    public void setBrowclose(String value) {
      this.browclose = value;
    }

    /** BIP field casscustid. */
    @JsonProperty("casscustid")
    private String casscustid;

    /** @return casscustid */
    public String getCasscustid() {
      return casscustid;
    }

    /** @param value casscustid */
    public void setCasscustid(String value) {
      this.casscustid = value;
    }

    /** BIP field casscustvid. */
    @JsonProperty("casscustvid")
    private String casscustvid;

    /** @return casscustvid */
    public String getCasscustvid() {
      return casscustvid;
    }

    /** @param value casscustvid */
    public void setCasscustvid(String value) {
      this.casscustvid = value;
    }

    /** BIP field cffileid. */
    @JsonProperty("cffileid")
    private String cffileid;

    /** @return cffileid */
    public String getCffileid() {
      return cffileid;
    }

    /** @param value cffileid */
    public void setCffileid(String value) {
      this.cffileid = value;
    }

    /** BIP field cfirstbid. */
    @JsonProperty("cfirstbid")
    private String cfirstbid;

    /** @return cfirstbid */
    public String getCfirstbid() {
      return cfirstbid;
    }

    /** @param value cfirstbid */
    public void setCfirstbid(String value) {
      this.cfirstbid = value;
    }

    /** BIP field cfirstid. */
    @JsonProperty("cfirstid")
    private String cfirstid;

    /** @return cfirstid */
    public String getCfirstid() {
      return cfirstid;
    }

    /** @param value cfirstid */
    public void setCfirstid(String value) {
      this.cfirstid = value;
    }

    /** BIP field cfirsttypecode. */
    @JsonProperty("cfirsttypecode")
    private String cfirsttypecode;

    /** @return cfirsttypecode */
    public String getCfirsttypecode() {
      return cfirsttypecode;
    }

    /** @param value cfirsttypecode */
    public void setCfirsttypecode(String value) {
      this.cfirsttypecode = value;
    }

    /** BIP field cordertrantypecode. */
    @JsonProperty("cordertrantypecode")
    private String cordertrantypecode;

    /** @return cordertrantypecode */
    public String getCordertrantypecode() {
      return cordertrantypecode;
    }

    /** @param value cordertrantypecode */
    public void setCordertrantypecode(String value) {
      this.cordertrantypecode = value;
    }

    /** BIP field cproductorid. */
    @JsonProperty("cproductorid")
    private String cproductorid;

    /** @return cproductorid */
    public String getCproductorid() {
      return cproductorid;
    }

    /** @param value cproductorid */
    public void setCproductorid(String value) {
      this.cproductorid = value;
    }

    /** BIP field cprojectid. */
    @JsonProperty("cprojectid")
    private String cprojectid;

    /** @return cprojectid */
    public String getCprojectid() {
      return cprojectid;
    }

    /** @param value cprojectid */
    public void setCprojectid(String value) {
      this.cprojectid = value;
    }

    /** BIP field cprojecttaskid. */
    @JsonProperty("cprojecttaskid")
    private String cprojecttaskid;

    /** @return cprojecttaskid */
    public String getCprojecttaskid() {
      return cprojecttaskid;
    }

    /** @param value cprojecttaskid */
    public void setCprojecttaskid(String value) {
      this.cprojecttaskid = value;
    }

    /** BIP field cqualitylevelid. */
    @JsonProperty("cqualitylevelid")
    private String cqualitylevelid;

    /** @return cqualitylevelid */
    public String getCqualitylevelid() {
      return cqualitylevelid;
    }

    /** @param value cqualitylevelid */
    public void setCqualitylevelid(String value) {
      this.cqualitylevelid = value;
    }

    /** BIP field crowno. */
    @JsonProperty("crowno")
    private String crowno;

    /** @return crowno */
    public String getCrowno() {
      return crowno;
    }

    /** @param value crowno */
    public void setCrowno(String value) {
      this.crowno = value;
    }

    /** BIP field csourcebid. */
    @JsonProperty("csourcebid")
    private String csourcebid;

    /** @return csourcebid */
    public String getCsourcebid() {
      return csourcebid;
    }

    /** @param value csourcebid */
    public void setCsourcebid(String value) {
      this.csourcebid = value;
    }

    /** BIP field csourceid. */
    @JsonProperty("csourceid")
    private String csourceid;

    /** @return csourceid */
    public String getCsourceid() {
      return csourceid;
    }

    /** @param value csourceid */
    public void setCsourceid(String value) {
      this.csourceid = value;
    }

    /** BIP field csourcetypecode. */
    @JsonProperty("csourcetypecode")
    private String csourcetypecode;

    /** @return csourcetypecode */
    public String getCsourcetypecode() {
      return csourcetypecode;
    }

    /** @param value csourcetypecode */
    public void setCsourcetypecode(String value) {
      this.csourcetypecode = value;
    }

    /** BIP field cunitid. */
    @JsonProperty("cunitid")
    private String cunitid;

    /** @return cunitid */
    public String getCunitid() {
      return cunitid;
    }

    /** @param value cunitid */
    public void setCunitid(String value) {
      this.cunitid = value;
    }

    /** BIP field dbilldate. */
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

    /** Requested delivery date. */
    @JsonProperty("dreqdate")
    private String dreqdate;

    /** @return dreqdate */
    public String getDreqdate() {
      return dreqdate;
    }

    /** @param value dreqdate */
    public void setDreqdate(String value) {
      this.dreqdate = value;
    }

    /** BIP field dsuggestdate. */
    @JsonProperty("dsuggestdate")
    private String dsuggestdate;

    /** @return dsuggestdate */
    public String getDsuggestdate() {
      return dsuggestdate;
    }

    /** @param value dsuggestdate */
    public void setDsuggestdate(String value) {
      this.dsuggestdate = value;
    }

    /** BIP field naccumsettnum. */
    @JsonProperty("naccumsettnum")
    private BigDecimal naccumsettnum;

    /** @return naccumsettnum */
    public BigDecimal getNaccumsettnum() {
      return naccumsettnum;
    }

    /** @param value naccumsettnum */
    public void setNaccumsettnum(BigDecimal value) {
      this.naccumsettnum = value;
    }

    /** Requested quantity (required). */
    @JsonProperty("nastnum")
    private BigDecimal nastnum;

    /** @return nastnum */
    public BigDecimal getNastnum() {
      return nastnum;
    }

    /** @param value nastnum */
    public void setNastnum(BigDecimal value) {
      this.nastnum = value;
    }

    /** BIP field ngenct. */
    @JsonProperty("ngenct")
    private Integer ngenct;

    /** @return ngenct */
    public Integer getNgenct() {
      return ngenct;
    }

    /** @param value ngenct */
    public void setNgenct(Integer value) {
      this.ngenct = value;
    }

    /** BIP field nnum. */
    @JsonProperty("nnum")
    private BigDecimal nnum;

    /** @return nnum */
    public BigDecimal getNnum() {
      return nnum;
    }

    /** @param value nnum */
    public void setNnum(BigDecimal value) {
      this.nnum = value;
    }

    /** BIP field npriceauditbill. */
    @JsonProperty("npriceauditbill")
    private Integer npriceauditbill;

    /** @return npriceauditbill */
    public Integer getNpriceauditbill() {
      return npriceauditbill;
    }

    /** @param value npriceauditbill */
    public void setNpriceauditbill(Integer value) {
      this.npriceauditbill = value;
    }

    /** BIP field nquotebill. */
    @JsonProperty("nquotebill")
    private Integer nquotebill;

    /** @return nquotebill */
    public Integer getNquotebill() {
      return nquotebill;
    }

    /** @param value nquotebill */
    public void setNquotebill(Integer value) {
      this.nquotebill = value;
    }

    /** BIP field ntaxmny. */
    @JsonProperty("ntaxmny")
    private BigDecimal ntaxmny;

    /** @return ntaxmny */
    public BigDecimal getNtaxmny() {
      return ntaxmny;
    }

    /** @param value ntaxmny */
    public void setNtaxmny(BigDecimal value) {
      this.ntaxmny = value;
    }

    /** BIP field ntaxprice. */
    @JsonProperty("ntaxprice")
    private BigDecimal ntaxprice;

    /** @return ntaxprice */
    public BigDecimal getNtaxprice() {
      return ntaxprice;
    }

    /** @param value ntaxprice */
    public void setNtaxprice(BigDecimal value) {
      this.ntaxprice = value;
    }

    /** BIP field pk_batchcode. */
    @JsonProperty("pk_batchcode")
    private String pk_batchcode;

    /** @return pk_batchcode */
    public String getPk_batchcode() {
      return pk_batchcode;
    }

    /** @param value pk_batchcode */
    public void setPk_batchcode(String value) {
      this.pk_batchcode = value;
    }

    /** BIP field pk_employee. */
    @JsonProperty("pk_employee")
    private String pk_employee;

    /** @return pk_employee */
    public String getPk_employee() {
      return pk_employee;
    }

    /** @param value pk_employee */
    public void setPk_employee(String value) {
      this.pk_employee = value;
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

    /** Material version code (required). */
    @JsonProperty("pk_material")
    private String pk_material;

    /** @return pk_material */
    public String getPk_material() {
      return pk_material;
    }

    /** @param value pk_material */
    public void setPk_material(String value) {
      this.pk_material = value;
    }

    /** Inventory organization code (required on the header). */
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

    /** BIP field pk_praybill_b. */
    @JsonProperty("pk_praybill_b")
    private String pk_praybill_b;

    /** @return pk_praybill_b */
    public String getPk_praybill_b() {
      return pk_praybill_b;
    }

    /** @param value pk_praybill_b */
    public void setPk_praybill_b(String value) {
      this.pk_praybill_b = value;
    }

    /** BIP field pk_product. */
    @JsonProperty("pk_product")
    private String pk_product;

    /** @return pk_product */
    public String getPk_product() {
      return pk_product;
    }

    /** @param value pk_product */
    public void setPk_product(String value) {
      this.pk_product = value;
    }

    /** BIP field pk_product_v. */
    @JsonProperty("pk_product_v")
    private String pk_product_v;

    /** @return pk_product_v */
    public String getPk_product_v() {
      return pk_product_v;
    }

    /** @param value pk_product_v */
    public void setPk_product_v(String value) {
      this.pk_product_v = value;
    }

    /** BIP field pk_purchaseorg. */
    @JsonProperty("pk_purchaseorg")
    private String pk_purchaseorg;

    /** @return pk_purchaseorg */
    public String getPk_purchaseorg() {
      return pk_purchaseorg;
    }

    /** @param value pk_purchaseorg */
    public void setPk_purchaseorg(String value) {
      this.pk_purchaseorg = value;
    }

    /** BIP field pk_purchaseorg_v. */
    @JsonProperty("pk_purchaseorg_v")
    private String pk_purchaseorg_v;

    /** @return pk_purchaseorg_v */
    public String getPk_purchaseorg_v() {
      return pk_purchaseorg_v;
    }

    /** @param value pk_purchaseorg_v */
    public void setPk_purchaseorg_v(String value) {
      this.pk_purchaseorg_v = value;
    }

    /** BIP field pk_reqdept. */
    @JsonProperty("pk_reqdept")
    private String pk_reqdept;

    /** @return pk_reqdept */
    public String getPk_reqdept() {
      return pk_reqdept;
    }

    /** @param value pk_reqdept */
    public void setPk_reqdept(String value) {
      this.pk_reqdept = value;
    }

    /** BIP field pk_reqdept_v. */
    @JsonProperty("pk_reqdept_v")
    private String pk_reqdept_v;

    /** @return pk_reqdept_v */
    public String getPk_reqdept_v() {
      return pk_reqdept_v;
    }

    /** @param value pk_reqdept_v */
    public void setPk_reqdept_v(String value) {
      this.pk_reqdept_v = value;
    }

    /** BIP field pk_reqstoorg. */
    @JsonProperty("pk_reqstoorg")
    private String pk_reqstoorg;

    /** @return pk_reqstoorg */
    public String getPk_reqstoorg() {
      return pk_reqstoorg;
    }

    /** @param value pk_reqstoorg */
    public void setPk_reqstoorg(String value) {
      this.pk_reqstoorg = value;
    }

    /** BIP field pk_reqstoorg_v. */
    @JsonProperty("pk_reqstoorg_v")
    private String pk_reqstoorg_v;

    /** @return pk_reqstoorg_v */
    public String getPk_reqstoorg_v() {
      return pk_reqstoorg_v;
    }

    /** @param value pk_reqstoorg_v */
    public void setPk_reqstoorg_v(String value) {
      this.pk_reqstoorg_v = value;
    }

    /** BIP field pk_reqstor. */
    @JsonProperty("pk_reqstor")
    private String pk_reqstor;

    /** @return pk_reqstor */
    public String getPk_reqstor() {
      return pk_reqstor;
    }

    /** @param value pk_reqstor */
    public void setPk_reqstor(String value) {
      this.pk_reqstor = value;
    }

    /** BIP field pk_srcmaterial. */
    @JsonProperty("pk_srcmaterial")
    private String pk_srcmaterial;

    /** @return pk_srcmaterial */
    public String getPk_srcmaterial() {
      return pk_srcmaterial;
    }

    /** @param value pk_srcmaterial */
    public void setPk_srcmaterial(String value) {
      this.pk_srcmaterial = value;
    }

    /** BIP field pk_srcpraybillb. */
    @JsonProperty("pk_srcpraybillb")
    private String pk_srcpraybillb;

    /** @return pk_srcpraybillb */
    public String getPk_srcpraybillb() {
      return pk_srcpraybillb;
    }

    /** @param value pk_srcpraybillb */
    public void setPk_srcpraybillb(String value) {
      this.pk_srcpraybillb = value;
    }

    /** BIP field pk_suggestsupplier. */
    @JsonProperty("pk_suggestsupplier")
    private String pk_suggestsupplier;

    /** @return pk_suggestsupplier */
    public String getPk_suggestsupplier() {
      return pk_suggestsupplier;
    }

    /** @param value pk_suggestsupplier */
    public void setPk_suggestsupplier(String value) {
      this.pk_suggestsupplier = value;
    }

    /** BIP field pk_suggestsupplier_v. */
    @JsonProperty("pk_suggestsupplier_v")
    private String pk_suggestsupplier_v;

    /** @return pk_suggestsupplier_v */
    public String getPk_suggestsupplier_v() {
      return pk_suggestsupplier_v;
    }

    /** @param value pk_suggestsupplier_v */
    public void setPk_suggestsupplier_v(String value) {
      this.pk_suggestsupplier_v = value;
    }

    /** BIP field sourcebts. */
    @JsonProperty("sourcebts")
    private String sourcebts;

    /** @return sourcebts */
    public String getSourcebts() {
      return sourcebts;
    }

    /** @param value sourcebts */
    public void setSourcebts(String value) {
      this.sourcebts = value;
    }

    /** BIP field sourcets. */
    @JsonProperty("sourcets")
    private String sourcets;

    /** @return sourcets */
    public String getSourcets() {
      return sourcets;
    }

    /** @param value sourcets */
    public void setSourcets(String value) {
      this.sourcets = value;
    }

    /** BIP field vbatchcode. */
    @JsonProperty("vbatchcode")
    private String vbatchcode;

    /** @return vbatchcode */
    public String getVbatchcode() {
      return vbatchcode;
    }

    /** @param value vbatchcode */
    public void setVbatchcode(String value) {
      this.vbatchcode = value;
    }

    /** BIP field vbdef1. */
    @JsonProperty("vbdef1")
    private String vbdef1;

    /** @return vbdef1 */
    public String getVbdef1() {
      return vbdef1;
    }

    /** @param value vbdef1 */
    public void setVbdef1(String value) {
      this.vbdef1 = value;
    }

    /** BIP field vbdef10. */
    @JsonProperty("vbdef10")
    private String vbdef10;

    /** @return vbdef10 */
    public String getVbdef10() {
      return vbdef10;
    }

    /** @param value vbdef10 */
    public void setVbdef10(String value) {
      this.vbdef10 = value;
    }

    /** BIP field vbdef11. */
    @JsonProperty("vbdef11")
    private String vbdef11;

    /** @return vbdef11 */
    public String getVbdef11() {
      return vbdef11;
    }

    /** @param value vbdef11 */
    public void setVbdef11(String value) {
      this.vbdef11 = value;
    }

    /** BIP field vbdef12. */
    @JsonProperty("vbdef12")
    private String vbdef12;

    /** @return vbdef12 */
    public String getVbdef12() {
      return vbdef12;
    }

    /** @param value vbdef12 */
    public void setVbdef12(String value) {
      this.vbdef12 = value;
    }

    /** BIP field vbdef13. */
    @JsonProperty("vbdef13")
    private String vbdef13;

    /** @return vbdef13 */
    public String getVbdef13() {
      return vbdef13;
    }

    /** @param value vbdef13 */
    public void setVbdef13(String value) {
      this.vbdef13 = value;
    }

    /** BIP field vbdef14. */
    @JsonProperty("vbdef14")
    private String vbdef14;

    /** @return vbdef14 */
    public String getVbdef14() {
      return vbdef14;
    }

    /** @param value vbdef14 */
    public void setVbdef14(String value) {
      this.vbdef14 = value;
    }

    /** BIP field vbdef15. */
    @JsonProperty("vbdef15")
    private String vbdef15;

    /** @return vbdef15 */
    public String getVbdef15() {
      return vbdef15;
    }

    /** @param value vbdef15 */
    public void setVbdef15(String value) {
      this.vbdef15 = value;
    }

    /** BIP field vbdef16. */
    @JsonProperty("vbdef16")
    private String vbdef16;

    /** @return vbdef16 */
    public String getVbdef16() {
      return vbdef16;
    }

    /** @param value vbdef16 */
    public void setVbdef16(String value) {
      this.vbdef16 = value;
    }

    /** BIP field vbdef17. */
    @JsonProperty("vbdef17")
    private String vbdef17;

    /** @return vbdef17 */
    public String getVbdef17() {
      return vbdef17;
    }

    /** @param value vbdef17 */
    public void setVbdef17(String value) {
      this.vbdef17 = value;
    }

    /** BIP field vbdef18. */
    @JsonProperty("vbdef18")
    private String vbdef18;

    /** @return vbdef18 */
    public String getVbdef18() {
      return vbdef18;
    }

    /** @param value vbdef18 */
    public void setVbdef18(String value) {
      this.vbdef18 = value;
    }

    /** BIP field vbdef19. */
    @JsonProperty("vbdef19")
    private String vbdef19;

    /** @return vbdef19 */
    public String getVbdef19() {
      return vbdef19;
    }

    /** @param value vbdef19 */
    public void setVbdef19(String value) {
      this.vbdef19 = value;
    }

    /** BIP field vbdef2. */
    @JsonProperty("vbdef2")
    private String vbdef2;

    /** @return vbdef2 */
    public String getVbdef2() {
      return vbdef2;
    }

    /** @param value vbdef2 */
    public void setVbdef2(String value) {
      this.vbdef2 = value;
    }

    /** BIP field vbdef20. */
    @JsonProperty("vbdef20")
    private String vbdef20;

    /** @return vbdef20 */
    public String getVbdef20() {
      return vbdef20;
    }

    /** @param value vbdef20 */
    public void setVbdef20(String value) {
      this.vbdef20 = value;
    }

    /** BIP field vbdef3. */
    @JsonProperty("vbdef3")
    private String vbdef3;

    /** @return vbdef3 */
    public String getVbdef3() {
      return vbdef3;
    }

    /** @param value vbdef3 */
    public void setVbdef3(String value) {
      this.vbdef3 = value;
    }

    /** BIP field vbdef30. */
    @JsonProperty("vbdef30")
    private String vbdef30;

    /** @return vbdef30 */
    public String getVbdef30() {
      return vbdef30;
    }

    /** @param value vbdef30 */
    public void setVbdef30(String value) {
      this.vbdef30 = value;
    }

    /** BIP field vbdef31. */
    @JsonProperty("vbdef31")
    private String vbdef31;

    /** @return vbdef31 */
    public String getVbdef31() {
      return vbdef31;
    }

    /** @param value vbdef31 */
    public void setVbdef31(String value) {
      this.vbdef31 = value;
    }

    /** BIP field vbdef32. */
    @JsonProperty("vbdef32")
    private String vbdef32;

    /** @return vbdef32 */
    public String getVbdef32() {
      return vbdef32;
    }

    /** @param value vbdef32 */
    public void setVbdef32(String value) {
      this.vbdef32 = value;
    }

    /** BIP field vbdef33. */
    @JsonProperty("vbdef33")
    private String vbdef33;

    /** @return vbdef33 */
    public String getVbdef33() {
      return vbdef33;
    }

    /** @param value vbdef33 */
    public void setVbdef33(String value) {
      this.vbdef33 = value;
    }

    /** BIP field vbdef34. */
    @JsonProperty("vbdef34")
    private String vbdef34;

    /** @return vbdef34 */
    public String getVbdef34() {
      return vbdef34;
    }

    /** @param value vbdef34 */
    public void setVbdef34(String value) {
      this.vbdef34 = value;
    }

    /** BIP field vbdef35. */
    @JsonProperty("vbdef35")
    private String vbdef35;

    /** @return vbdef35 */
    public String getVbdef35() {
      return vbdef35;
    }

    /** @param value vbdef35 */
    public void setVbdef35(String value) {
      this.vbdef35 = value;
    }

    /** BIP field vbdef36. */
    @JsonProperty("vbdef36")
    private String vbdef36;

    /** @return vbdef36 */
    public String getVbdef36() {
      return vbdef36;
    }

    /** @param value vbdef36 */
    public void setVbdef36(String value) {
      this.vbdef36 = value;
    }

    /** BIP field vbdef37. */
    @JsonProperty("vbdef37")
    private String vbdef37;

    /** @return vbdef37 */
    public String getVbdef37() {
      return vbdef37;
    }

    /** @param value vbdef37 */
    public void setVbdef37(String value) {
      this.vbdef37 = value;
    }

    /** BIP field vbdef38. */
    @JsonProperty("vbdef38")
    private String vbdef38;

    /** @return vbdef38 */
    public String getVbdef38() {
      return vbdef38;
    }

    /** @param value vbdef38 */
    public void setVbdef38(String value) {
      this.vbdef38 = value;
    }

    /** BIP field vbdef39. */
    @JsonProperty("vbdef39")
    private String vbdef39;

    /** @return vbdef39 */
    public String getVbdef39() {
      return vbdef39;
    }

    /** @param value vbdef39 */
    public void setVbdef39(String value) {
      this.vbdef39 = value;
    }

    /** BIP field vbdef4. */
    @JsonProperty("vbdef4")
    private String vbdef4;

    /** @return vbdef4 */
    public String getVbdef4() {
      return vbdef4;
    }

    /** @param value vbdef4 */
    public void setVbdef4(String value) {
      this.vbdef4 = value;
    }

    /** BIP field vbdef40. */
    @JsonProperty("vbdef40")
    private String vbdef40;

    /** @return vbdef40 */
    public String getVbdef40() {
      return vbdef40;
    }

    /** @param value vbdef40 */
    public void setVbdef40(String value) {
      this.vbdef40 = value;
    }

    /** BIP field vbdef41. */
    @JsonProperty("vbdef41")
    private String vbdef41;

    /** @return vbdef41 */
    public String getVbdef41() {
      return vbdef41;
    }

    /** @param value vbdef41 */
    public void setVbdef41(String value) {
      this.vbdef41 = value;
    }

    /** BIP field vbdef42. */
    @JsonProperty("vbdef42")
    private String vbdef42;

    /** @return vbdef42 */
    public String getVbdef42() {
      return vbdef42;
    }

    /** @param value vbdef42 */
    public void setVbdef42(String value) {
      this.vbdef42 = value;
    }

    /** BIP field vbdef43. */
    @JsonProperty("vbdef43")
    private String vbdef43;

    /** @return vbdef43 */
    public String getVbdef43() {
      return vbdef43;
    }

    /** @param value vbdef43 */
    public void setVbdef43(String value) {
      this.vbdef43 = value;
    }

    /** BIP field vbdef44. */
    @JsonProperty("vbdef44")
    private String vbdef44;

    /** @return vbdef44 */
    public String getVbdef44() {
      return vbdef44;
    }

    /** @param value vbdef44 */
    public void setVbdef44(String value) {
      this.vbdef44 = value;
    }

    /** BIP field vbdef45. */
    @JsonProperty("vbdef45")
    private String vbdef45;

    /** @return vbdef45 */
    public String getVbdef45() {
      return vbdef45;
    }

    /** @param value vbdef45 */
    public void setVbdef45(String value) {
      this.vbdef45 = value;
    }

    /** BIP field vbdef46. */
    @JsonProperty("vbdef46")
    private String vbdef46;

    /** @return vbdef46 */
    public String getVbdef46() {
      return vbdef46;
    }

    /** @param value vbdef46 */
    public void setVbdef46(String value) {
      this.vbdef46 = value;
    }

    /** BIP field vbdef47. */
    @JsonProperty("vbdef47")
    private String vbdef47;

    /** @return vbdef47 */
    public String getVbdef47() {
      return vbdef47;
    }

    /** @param value vbdef47 */
    public void setVbdef47(String value) {
      this.vbdef47 = value;
    }

    /** BIP field vbdef48. */
    @JsonProperty("vbdef48")
    private String vbdef48;

    /** @return vbdef48 */
    public String getVbdef48() {
      return vbdef48;
    }

    /** @param value vbdef48 */
    public void setVbdef48(String value) {
      this.vbdef48 = value;
    }

    /** BIP field vbdef49. */
    @JsonProperty("vbdef49")
    private String vbdef49;

    /** @return vbdef49 */
    public String getVbdef49() {
      return vbdef49;
    }

    /** @param value vbdef49 */
    public void setVbdef49(String value) {
      this.vbdef49 = value;
    }

    /** BIP field vbdef5. */
    @JsonProperty("vbdef5")
    private String vbdef5;

    /** @return vbdef5 */
    public String getVbdef5() {
      return vbdef5;
    }

    /** @param value vbdef5 */
    public void setVbdef5(String value) {
      this.vbdef5 = value;
    }

    /** BIP field vbdef50. */
    @JsonProperty("vbdef50")
    private String vbdef50;

    /** @return vbdef50 */
    public String getVbdef50() {
      return vbdef50;
    }

    /** @param value vbdef50 */
    public void setVbdef50(String value) {
      this.vbdef50 = value;
    }

    /** BIP field vbdef6. */
    @JsonProperty("vbdef6")
    private String vbdef6;

    /** @return vbdef6 */
    public String getVbdef6() {
      return vbdef6;
    }

    /** @param value vbdef6 */
    public void setVbdef6(String value) {
      this.vbdef6 = value;
    }

    /** BIP field vbdef7. */
    @JsonProperty("vbdef7")
    private String vbdef7;

    /** @return vbdef7 */
    public String getVbdef7() {
      return vbdef7;
    }

    /** @param value vbdef7 */
    public void setVbdef7(String value) {
      this.vbdef7 = value;
    }

    /** BIP field vbdef8. */
    @JsonProperty("vbdef8")
    private String vbdef8;

    /** @return vbdef8 */
    public String getVbdef8() {
      return vbdef8;
    }

    /** @param value vbdef8 */
    public void setVbdef8(String value) {
      this.vbdef8 = value;
    }

    /** BIP field vbdef9. */
    @JsonProperty("vbdef9")
    private String vbdef9;

    /** @return vbdef9 */
    public String getVbdef9() {
      return vbdef9;
    }

    /** @param value vbdef9 */
    public void setVbdef9(String value) {
      this.vbdef9 = value;
    }

    /** BIP field vbmemo. */
    @JsonProperty("vbmemo")
    private String vbmemo;

    /** @return vbmemo */
    public String getVbmemo() {
      return vbmemo;
    }

    /** @param value vbmemo */
    public void setVbmemo(String value) {
      this.vbmemo = value;
    }

    /** BIP field vchangerate. */
    @JsonProperty("vchangerate")
    private String vchangerate;

    /** @return vchangerate */
    public String getVchangerate() {
      return vchangerate;
    }

    /** @param value vchangerate */
    public void setVchangerate(String value) {
      this.vchangerate = value;
    }

    /** BIP field vfirstcode. */
    @JsonProperty("vfirstcode")
    private String vfirstcode;

    /** @return vfirstcode */
    public String getVfirstcode() {
      return vfirstcode;
    }

    /** @param value vfirstcode */
    public void setVfirstcode(String value) {
      this.vfirstcode = value;
    }

    /** BIP field vfirstrowno. */
    @JsonProperty("vfirstrowno")
    private String vfirstrowno;

    /** @return vfirstrowno */
    public String getVfirstrowno() {
      return vfirstrowno;
    }

    /** @param value vfirstrowno */
    public void setVfirstrowno(String value) {
      this.vfirstrowno = value;
    }

    /** BIP field vfirsttrantype. */
    @JsonProperty("vfirsttrantype")
    private String vfirsttrantype;

    /** @return vfirsttrantype */
    public String getVfirsttrantype() {
      return vfirsttrantype;
    }

    /** @param value vfirsttrantype */
    public void setVfirsttrantype(String value) {
      this.vfirsttrantype = value;
    }

    /** BIP field vfree1. */
    @JsonProperty("vfree1")
    private String vfree1;

    /** @return vfree1 */
    public String getVfree1() {
      return vfree1;
    }

    /** @param value vfree1 */
    public void setVfree1(String value) {
      this.vfree1 = value;
    }

    /** BIP field vfree10. */
    @JsonProperty("vfree10")
    private String vfree10;

    /** @return vfree10 */
    public String getVfree10() {
      return vfree10;
    }

    /** @param value vfree10 */
    public void setVfree10(String value) {
      this.vfree10 = value;
    }

    /** BIP field vfree2. */
    @JsonProperty("vfree2")
    private String vfree2;

    /** @return vfree2 */
    public String getVfree2() {
      return vfree2;
    }

    /** @param value vfree2 */
    public void setVfree2(String value) {
      this.vfree2 = value;
    }

    /** BIP field vfree3. */
    @JsonProperty("vfree3")
    private String vfree3;

    /** @return vfree3 */
    public String getVfree3() {
      return vfree3;
    }

    /** @param value vfree3 */
    public void setVfree3(String value) {
      this.vfree3 = value;
    }

    /** BIP field vfree4. */
    @JsonProperty("vfree4")
    private String vfree4;

    /** @return vfree4 */
    public String getVfree4() {
      return vfree4;
    }

    /** @param value vfree4 */
    public void setVfree4(String value) {
      this.vfree4 = value;
    }

    /** BIP field vfree5. */
    @JsonProperty("vfree5")
    private String vfree5;

    /** @return vfree5 */
    public String getVfree5() {
      return vfree5;
    }

    /** @param value vfree5 */
    public void setVfree5(String value) {
      this.vfree5 = value;
    }

    /** BIP field vfree6. */
    @JsonProperty("vfree6")
    private String vfree6;

    /** @return vfree6 */
    public String getVfree6() {
      return vfree6;
    }

    /** @param value vfree6 */
    public void setVfree6(String value) {
      this.vfree6 = value;
    }

    /** BIP field vfree7. */
    @JsonProperty("vfree7")
    private String vfree7;

    /** @return vfree7 */
    public String getVfree7() {
      return vfree7;
    }

    /** @param value vfree7 */
    public void setVfree7(String value) {
      this.vfree7 = value;
    }

    /** BIP field vfree8. */
    @JsonProperty("vfree8")
    private String vfree8;

    /** @return vfree8 */
    public String getVfree8() {
      return vfree8;
    }

    /** @param value vfree8 */
    public void setVfree8(String value) {
      this.vfree8 = value;
    }

    /** BIP field vfree9. */
    @JsonProperty("vfree9")
    private String vfree9;

    /** @return vfree9 */
    public String getVfree9() {
      return vfree9;
    }

    /** @param value vfree9 */
    public void setVfree9(String value) {
      this.vfree9 = value;
    }

    /** BIP field vsourcecode. */
    @JsonProperty("vsourcecode")
    private String vsourcecode;

    /** @return vsourcecode */
    public String getVsourcecode() {
      return vsourcecode;
    }

    /** @param value vsourcecode */
    public void setVsourcecode(String value) {
      this.vsourcecode = value;
    }

    /** BIP field vsourcerowno. */
    @JsonProperty("vsourcerowno")
    private String vsourcerowno;

    /** @return vsourcerowno */
    public String getVsourcerowno() {
      return vsourcerowno;
    }

    /** @param value vsourcerowno */
    public void setVsourcerowno(String value) {
      this.vsourcerowno = value;
    }

    /** BIP field vsrctrantypecode. */
    @JsonProperty("vsrctrantypecode")
    private String vsrctrantypecode;

    /** @return vsrctrantypecode */
    public String getVsrctrantypecode() {
      return vsrctrantypecode;
    }

    /** @param value vsrctrantypecode */
    public void setVsrctrantypecode(String value) {
      this.vsrctrantypecode = value;
    }

    /** Tax-inclusive unit price in the original currency. */
    @JsonProperty("nastorigtaxprice")
    private BigDecimal nastorigtaxprice;

    /** @return nastorigtaxprice */
    public BigDecimal getNastorigtaxprice() {
      return nastorigtaxprice;
    }

    /** @param value nastorigtaxprice */
    public void setNastorigtaxprice(BigDecimal value) {
      this.nastorigtaxprice = value;
    }
  }
}
