package cn.smallstrides.feign.spring.bip.supplychain.sales.order.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

/**
 * Wire model for SaveSaleOrderOperationParameter.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SaveSaleOrderOperationParameter {
  /** Wire field so_saleorder. */
  @JsonProperty("so_saleorder")
  private SoSaleOrder so_saleorder;

  /**
   * @return so_saleorder
   */
  @JsonProperty("so_saleorder")
  public SoSaleOrder getSo_saleorder() {
    return so_saleorder;
  }

  /**
   * @param value so_saleorder
   */
  @JsonProperty("so_saleorder")
  public void setSo_saleorder(SoSaleOrder value) {
    this.so_saleorder = value;
  }

  /** Wire field so_saleorder_b. */
  @JsonProperty("so_saleorder_b")
  private java.util.List<SoSaleOrderB> so_saleorder_b;

  /**
   * @return so_saleorder_b
   */
  @JsonProperty("so_saleorder_b")
  public java.util.List<SoSaleOrderB> getSo_saleorder_b() {
    return so_saleorder_b;
  }

  /**
   * @param value so_saleorder_b
   */
  @JsonProperty("so_saleorder_b")
  public void setSo_saleorder_b(java.util.List<SoSaleOrderB> value) {
    this.so_saleorder_b = value;
  }

  /**
   * Wire model for SoSaleOrder.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class SoSaleOrder {
    /** Wire field vcreditnum. */
    @JsonProperty("vcreditnum")
    private String vcreditnum;

    /**
     * @return vcreditnum
     */
    @JsonProperty("vcreditnum")
    public String getVcreditnum() {
      return vcreditnum;
    }

    /**
     * @param value vcreditnum
     */
    @JsonProperty("vcreditnum")
    public void setVcreditnum(String value) {
      this.vcreditnum = value;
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

    /** Wire field vnote. */
    @JsonProperty("vnote")
    private String vnote;

    /**
     * @return vnote
     */
    @JsonProperty("vnote")
    public String getVnote() {
      return vnote;
    }

    /**
     * @param value vnote
     */
    @JsonProperty("vnote")
    public void setVnote(String value) {
      this.vnote = value;
    }

    /** Wire field vrevisereason. */
    @JsonProperty("vrevisereason")
    private String vrevisereason;

    /**
     * @return vrevisereason
     */
    @JsonProperty("vrevisereason")
    public String getVrevisereason() {
      return vrevisereason;
    }

    /**
     * @param value vrevisereason
     */
    @JsonProperty("vrevisereason")
    public void setVrevisereason(String value) {
      this.vrevisereason = value;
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

    /** Wire field ccustomerid. */
    @JsonProperty("ccustomerid")
    private String ccustomerid;

    /**
     * @return ccustomerid
     */
    @JsonProperty("ccustomerid")
    public String getCcustomerid() {
      return ccustomerid;
    }

    /**
     * @param value ccustomerid
     */
    @JsonProperty("ccustomerid")
    public void setCcustomerid(String value) {
      this.ccustomerid = value;
    }

    /** Wire field ccustomervid. */
    @JsonProperty("ccustomervid")
    private String ccustomervid;

    /**
     * @return ccustomervid
     */
    @JsonProperty("ccustomervid")
    public String getCcustomervid() {
      return ccustomervid;
    }

    /**
     * @param value ccustomervid
     */
    @JsonProperty("ccustomervid")
    public void setCcustomervid(String value) {
      this.ccustomervid = value;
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

    /** Wire field badvfeeflag. */
    @JsonProperty("badvfeeflag")
    private Boolean badvfeeflag;

    /**
     * @return badvfeeflag
     */
    @JsonProperty("badvfeeflag")
    public Boolean getBadvfeeflag() {
      return badvfeeflag;
    }

    /**
     * @param value badvfeeflag
     */
    @JsonProperty("badvfeeflag")
    public void setBadvfeeflag(Boolean value) {
      this.badvfeeflag = value;
    }

    /** Wire field barsettleflag. */
    @JsonProperty("barsettleflag")
    private Boolean barsettleflag;

    /**
     * @return barsettleflag
     */
    @JsonProperty("barsettleflag")
    public Boolean getBarsettleflag() {
      return barsettleflag;
    }

    /**
     * @param value barsettleflag
     */
    @JsonProperty("barsettleflag")
    public void setBarsettleflag(Boolean value) {
      this.barsettleflag = value;
    }

    /** Wire field bcooptopoflag. */
    @JsonProperty("bcooptopoflag")
    private Boolean bcooptopoflag;

    /**
     * @return bcooptopoflag
     */
    @JsonProperty("bcooptopoflag")
    public Boolean getBcooptopoflag() {
      return bcooptopoflag;
    }

    /**
     * @param value bcooptopoflag
     */
    @JsonProperty("bcooptopoflag")
    public void setBcooptopoflag(Boolean value) {
      this.bcooptopoflag = value;
    }

    /** Wire field bcostsettleflag. */
    @JsonProperty("bcostsettleflag")
    private Boolean bcostsettleflag;

    /**
     * @return bcostsettleflag
     */
    @JsonProperty("bcostsettleflag")
    public Boolean getBcostsettleflag() {
      return bcostsettleflag;
    }

    /**
     * @param value bcostsettleflag
     */
    @JsonProperty("bcostsettleflag")
    public void setBcostsettleflag(Boolean value) {
      this.bcostsettleflag = value;
    }

    /** Wire field bfreecustflag. */
    @JsonProperty("bfreecustflag")
    private Boolean bfreecustflag;

    /**
     * @return bfreecustflag
     */
    @JsonProperty("bfreecustflag")
    public Boolean getBfreecustflag() {
      return bfreecustflag;
    }

    /**
     * @param value bfreecustflag
     */
    @JsonProperty("bfreecustflag")
    public void setBfreecustflag(Boolean value) {
      this.bfreecustflag = value;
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

    /** Wire field binvoicendflag. */
    @JsonProperty("binvoicendflag")
    private Boolean binvoicendflag;

    /**
     * @return binvoicendflag
     */
    @JsonProperty("binvoicendflag")
    public Boolean getBinvoicendflag() {
      return binvoicendflag;
    }

    /**
     * @param value binvoicendflag
     */
    @JsonProperty("binvoicendflag")
    public void setBinvoicendflag(Boolean value) {
      this.binvoicendflag = value;
    }

    /** Wire field boffsetflag. */
    @JsonProperty("boffsetflag")
    private Boolean boffsetflag;

    /**
     * @return boffsetflag
     */
    @JsonProperty("boffsetflag")
    public Boolean getBoffsetflag() {
      return boffsetflag;
    }

    /**
     * @param value boffsetflag
     */
    @JsonProperty("boffsetflag")
    public void setBoffsetflag(Boolean value) {
      this.boffsetflag = value;
    }

    /** Wire field boutendflag. */
    @JsonProperty("boutendflag")
    private Boolean boutendflag;

    /**
     * @return boutendflag
     */
    @JsonProperty("boutendflag")
    public Boolean getBoutendflag() {
      return boutendflag;
    }

    /**
     * @param value boutendflag
     */
    @JsonProperty("boutendflag")
    public void setBoutendflag(Boolean value) {
      this.boutendflag = value;
    }

    /** Wire field bpocooptomeflag. */
    @JsonProperty("bpocooptomeflag")
    private Boolean bpocooptomeflag;

    /**
     * @return bpocooptomeflag
     */
    @JsonProperty("bpocooptomeflag")
    public Boolean getBpocooptomeflag() {
      return bpocooptomeflag;
    }

    /**
     * @param value bpocooptomeflag
     */
    @JsonProperty("bpocooptomeflag")
    public void setBpocooptomeflag(Boolean value) {
      this.bpocooptomeflag = value;
    }

    /** Wire field bpreceiveflag. */
    @JsonProperty("bpreceiveflag")
    private Boolean bpreceiveflag;

    /**
     * @return bpreceiveflag
     */
    @JsonProperty("bpreceiveflag")
    public Boolean getBpreceiveflag() {
      return bpreceiveflag;
    }

    /**
     * @param value bpreceiveflag
     */
    @JsonProperty("bpreceiveflag")
    public void setBpreceiveflag(Boolean value) {
      this.bpreceiveflag = value;
    }

    /** Wire field bsendendflag. */
    @JsonProperty("bsendendflag")
    private Boolean bsendendflag;

    /**
     * @return bsendendflag
     */
    @JsonProperty("bsendendflag")
    public Boolean getBsendendflag() {
      return bsendendflag;
    }

    /**
     * @param value bsendendflag
     */
    @JsonProperty("bsendendflag")
    public void setBsendendflag(Boolean value) {
      this.bsendendflag = value;
    }

    /** Wire field carsubtypeid. */
    @JsonProperty("carsubtypeid")
    private String carsubtypeid;

    /**
     * @return carsubtypeid
     */
    @JsonProperty("carsubtypeid")
    public String getCarsubtypeid() {
      return carsubtypeid;
    }

    /**
     * @param value carsubtypeid
     */
    @JsonProperty("carsubtypeid")
    public void setCarsubtypeid(String value) {
      this.carsubtypeid = value;
    }

    /** Wire field cbalancetypeid. */
    @JsonProperty("cbalancetypeid")
    private String cbalancetypeid;

    /**
     * @return cbalancetypeid
     */
    @JsonProperty("cbalancetypeid")
    public String getCbalancetypeid() {
      return cbalancetypeid;
    }

    /**
     * @param value cbalancetypeid
     */
    @JsonProperty("cbalancetypeid")
    public void setCbalancetypeid(String value) {
      this.cbalancetypeid = value;
    }

    /** Wire field cbillsrcid. */
    @JsonProperty("cbillsrcid")
    private String cbillsrcid;

    /**
     * @return cbillsrcid
     */
    @JsonProperty("cbillsrcid")
    public String getCbillsrcid() {
      return cbillsrcid;
    }

    /**
     * @param value cbillsrcid
     */
    @JsonProperty("cbillsrcid")
    public void setCbillsrcid(String value) {
      this.cbillsrcid = value;
    }

    /** Wire field cbiztypeid. */
    @JsonProperty("cbiztypeid")
    private String cbiztypeid;

    /**
     * @return cbiztypeid
     */
    @JsonProperty("cbiztypeid")
    public String getCbiztypeid() {
      return cbiztypeid;
    }

    /**
     * @param value cbiztypeid
     */
    @JsonProperty("cbiztypeid")
    public void setCbiztypeid(String value) {
      this.cbiztypeid = value;
    }

    /** Wire field cchanneltypeid. */
    @JsonProperty("cchanneltypeid")
    private String cchanneltypeid;

    /**
     * @return cchanneltypeid
     */
    @JsonProperty("cchanneltypeid")
    public String getCchanneltypeid() {
      return cchanneltypeid;
    }

    /**
     * @param value cchanneltypeid
     */
    @JsonProperty("cchanneltypeid")
    public void setCchanneltypeid(String value) {
      this.cchanneltypeid = value;
    }

    /** Wire field ccustbankaccid. */
    @JsonProperty("ccustbankaccid")
    private String ccustbankaccid;

    /**
     * @return ccustbankaccid
     */
    @JsonProperty("ccustbankaccid")
    public String getCcustbankaccid() {
      return ccustbankaccid;
    }

    /**
     * @param value ccustbankaccid
     */
    @JsonProperty("ccustbankaccid")
    public void setCcustbankaccid(String value) {
      this.ccustbankaccid = value;
    }

    /** Wire field ccustbankid. */
    @JsonProperty("ccustbankid")
    private String ccustbankid;

    /**
     * @return ccustbankid
     */
    @JsonProperty("ccustbankid")
    public String getCcustbankid() {
      return ccustbankid;
    }

    /**
     * @param value ccustbankid
     */
    @JsonProperty("ccustbankid")
    public void setCcustbankid(String value) {
      this.ccustbankid = value;
    }

    /** Wire field cdeptid. */
    @JsonProperty("cdeptid")
    private String cdeptid;

    /**
     * @return cdeptid
     */
    @JsonProperty("cdeptid")
    public String getCdeptid() {
      return cdeptid;
    }

    /**
     * @param value cdeptid
     */
    @JsonProperty("cdeptid")
    public void setCdeptid(String value) {
      this.cdeptid = value;
    }

    /** Wire field cdeptvid. */
    @JsonProperty("cdeptvid")
    private String cdeptvid;

    /**
     * @return cdeptvid
     */
    @JsonProperty("cdeptvid")
    public String getCdeptvid() {
      return cdeptvid;
    }

    /**
     * @param value cdeptvid
     */
    @JsonProperty("cdeptvid")
    public void setCdeptvid(String value) {
      this.cdeptvid = value;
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

    /** Wire field cfreecustid. */
    @JsonProperty("cfreecustid")
    private String cfreecustid;

    /**
     * @return cfreecustid
     */
    @JsonProperty("cfreecustid")
    public String getCfreecustid() {
      return cfreecustid;
    }

    /**
     * @param value cfreecustid
     */
    @JsonProperty("cfreecustid")
    public void setCfreecustid(String value) {
      this.cfreecustid = value;
    }

    /** Wire field chreceiveaddid. */
    @JsonProperty("chreceiveaddid")
    private String chreceiveaddid;

    /**
     * @return chreceiveaddid
     */
    @JsonProperty("chreceiveaddid")
    public String getChreceiveaddid() {
      return chreceiveaddid;
    }

    /**
     * @param value chreceiveaddid
     */
    @JsonProperty("chreceiveaddid")
    public void setChreceiveaddid(String value) {
      this.chreceiveaddid = value;
    }

    /** Wire field chreceivecustid. */
    @JsonProperty("chreceivecustid")
    private String chreceivecustid;

    /**
     * @return chreceivecustid
     */
    @JsonProperty("chreceivecustid")
    public String getChreceivecustid() {
      return chreceivecustid;
    }

    /**
     * @param value chreceivecustid
     */
    @JsonProperty("chreceivecustid")
    public void setChreceivecustid(String value) {
      this.chreceivecustid = value;
    }

    /** Wire field cinvoicecustid. */
    @JsonProperty("cinvoicecustid")
    private String cinvoicecustid;

    /**
     * @return cinvoicecustid
     */
    @JsonProperty("cinvoicecustid")
    public String getCinvoicecustid() {
      return cinvoicecustid;
    }

    /**
     * @param value cinvoicecustid
     */
    @JsonProperty("cinvoicecustid")
    public void setCinvoicecustid(String value) {
      this.cinvoicecustid = value;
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

    /** Wire field cpaytermid. */
    @JsonProperty("cpaytermid")
    private String cpaytermid;

    /**
     * @return cpaytermid
     */
    @JsonProperty("cpaytermid")
    public String getCpaytermid() {
      return cpaytermid;
    }

    /**
     * @param value cpaytermid
     */
    @JsonProperty("cpaytermid")
    public void setCpaytermid(String value) {
      this.cpaytermid = value;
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

    /** Wire field creviserid. */
    @JsonProperty("creviserid")
    private String creviserid;

    /**
     * @return creviserid
     */
    @JsonProperty("creviserid")
    public String getCreviserid() {
      return creviserid;
    }

    /**
     * @param value creviserid
     */
    @JsonProperty("creviserid")
    public void setCreviserid(String value) {
      this.creviserid = value;
    }

    /** Wire field csaleorderid. */
    @JsonProperty("csaleorderid")
    private String csaleorderid;

    /**
     * @return csaleorderid
     */
    @JsonProperty("csaleorderid")
    public String getCsaleorderid() {
      return csaleorderid;
    }

    /**
     * @param value csaleorderid
     */
    @JsonProperty("csaleorderid")
    public void setCsaleorderid(String value) {
      this.csaleorderid = value;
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

    /** Wire field ctransporttypeid. */
    @JsonProperty("ctransporttypeid")
    private String ctransporttypeid;

    /**
     * @return ctransporttypeid
     */
    @JsonProperty("ctransporttypeid")
    public String getCtransporttypeid() {
      return ctransporttypeid;
    }

    /**
     * @param value ctransporttypeid
     */
    @JsonProperty("ctransporttypeid")
    public void setCtransporttypeid(String value) {
      this.ctransporttypeid = value;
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

    /** Wire field dest_pk_org. */
    @JsonProperty("dest_pk_org")
    private String dest_pk_org;

    /**
     * @return dest_pk_org
     */
    @JsonProperty("dest_pk_org")
    public String getDest_pk_org() {
      return dest_pk_org;
    }

    /**
     * @param value dest_pk_org
     */
    @JsonProperty("dest_pk_org")
    public void setDest_pk_org(String value) {
      this.dest_pk_org = value;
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

    /** Wire field fpfstatusflag. */
    @JsonProperty("fpfstatusflag")
    private Integer fpfstatusflag;

    /**
     * @return fpfstatusflag
     */
    @JsonProperty("fpfstatusflag")
    public Integer getFpfstatusflag() {
      return fpfstatusflag;
    }

    /**
     * @param value fpfstatusflag
     */
    @JsonProperty("fpfstatusflag")
    public void setFpfstatusflag(Integer value) {
      this.fpfstatusflag = value;
    }

    /** Wire field fstatusflag. */
    @JsonProperty("fstatusflag")
    private Integer fstatusflag;

    /**
     * @return fstatusflag
     */
    @JsonProperty("fstatusflag")
    public Integer getFstatusflag() {
      return fstatusflag;
    }

    /**
     * @param value fstatusflag
     */
    @JsonProperty("fstatusflag")
    public void setFstatusflag(Integer value) {
      this.fstatusflag = value;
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

    /** Wire field iversion. */
    @JsonProperty("iversion")
    private Integer iversion;

    /**
     * @return iversion
     */
    @JsonProperty("iversion")
    public Integer getIversion() {
      return iversion;
    }

    /**
     * @param value iversion
     */
    @JsonProperty("iversion")
    public void setIversion(Integer value) {
      this.iversion = value;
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

    /** Wire field ndiscountrate. */
    @JsonProperty("ndiscountrate")
    private Double ndiscountrate;

    /**
     * @return ndiscountrate
     */
    @JsonProperty("ndiscountrate")
    public Double getNdiscountrate() {
      return ndiscountrate;
    }

    /**
     * @param value ndiscountrate
     */
    @JsonProperty("ndiscountrate")
    public void setNdiscountrate(Double value) {
      this.ndiscountrate = value;
    }

    /** Wire field nlrgtotalorigmny. */
    @JsonProperty("nlrgtotalorigmny")
    private Double nlrgtotalorigmny;

    /**
     * @return nlrgtotalorigmny
     */
    @JsonProperty("nlrgtotalorigmny")
    public Double getNlrgtotalorigmny() {
      return nlrgtotalorigmny;
    }

    /**
     * @param value nlrgtotalorigmny
     */
    @JsonProperty("nlrgtotalorigmny")
    public void setNlrgtotalorigmny(Double value) {
      this.nlrgtotalorigmny = value;
    }

    /** Wire field npreceivemny. */
    @JsonProperty("npreceivemny")
    private Double npreceivemny;

    /**
     * @return npreceivemny
     */
    @JsonProperty("npreceivemny")
    public Double getNpreceivemny() {
      return npreceivemny;
    }

    /**
     * @param value npreceivemny
     */
    @JsonProperty("npreceivemny")
    public void setNpreceivemny(Double value) {
      this.npreceivemny = value;
    }

    /** Wire field npreceivequota. */
    @JsonProperty("npreceivequota")
    private Double npreceivequota;

    /**
     * @return npreceivequota
     */
    @JsonProperty("npreceivequota")
    public Double getNpreceivequota() {
      return npreceivequota;
    }

    /**
     * @param value npreceivequota
     */
    @JsonProperty("npreceivequota")
    public void setNpreceivequota(Double value) {
      this.npreceivequota = value;
    }

    /** Wire field npreceiverate. */
    @JsonProperty("npreceiverate")
    private Double npreceiverate;

    /**
     * @return npreceiverate
     */
    @JsonProperty("npreceiverate")
    public Double getNpreceiverate() {
      return npreceiverate;
    }

    /**
     * @param value npreceiverate
     */
    @JsonProperty("npreceiverate")
    public void setNpreceiverate(Double value) {
      this.npreceiverate = value;
    }

    /** Wire field nreceivedmny. */
    @JsonProperty("nreceivedmny")
    private Double nreceivedmny;

    /**
     * @return nreceivedmny
     */
    @JsonProperty("nreceivedmny")
    public Double getNreceivedmny() {
      return nreceivedmny;
    }

    /**
     * @param value nreceivedmny
     */
    @JsonProperty("nreceivedmny")
    public void setNreceivedmny(Double value) {
      this.nreceivedmny = value;
    }

    /** Wire field nthisreceivemny. */
    @JsonProperty("nthisreceivemny")
    private Double nthisreceivemny;

    /**
     * @return nthisreceivemny
     */
    @JsonProperty("nthisreceivemny")
    public Double getNthisreceivemny() {
      return nthisreceivemny;
    }

    /**
     * @param value nthisreceivemny
     */
    @JsonProperty("nthisreceivemny")
    public void setNthisreceivemny(Double value) {
      this.nthisreceivemny = value;
    }

    /** Wire field ntotalmny. */
    @JsonProperty("ntotalmny")
    private Double ntotalmny;

    /**
     * @return ntotalmny
     */
    @JsonProperty("ntotalmny")
    public Double getNtotalmny() {
      return ntotalmny;
    }

    /**
     * @param value ntotalmny
     */
    @JsonProperty("ntotalmny")
    public void setNtotalmny(Double value) {
      this.ntotalmny = value;
    }

    /** Wire field ntotalnum. */
    @JsonProperty("ntotalnum")
    private Double ntotalnum;

    /**
     * @return ntotalnum
     */
    @JsonProperty("ntotalnum")
    public Double getNtotalnum() {
      return ntotalnum;
    }

    /**
     * @param value ntotalnum
     */
    @JsonProperty("ntotalnum")
    public void setNtotalnum(Double value) {
      this.ntotalnum = value;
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

    /** Wire field ntotalorigsubmny. */
    @JsonProperty("ntotalorigsubmny")
    private Double ntotalorigsubmny;

    /**
     * @return ntotalorigsubmny
     */
    @JsonProperty("ntotalorigsubmny")
    public Double getNtotalorigsubmny() {
      return ntotalorigsubmny;
    }

    /**
     * @param value ntotalorigsubmny
     */
    @JsonProperty("ntotalorigsubmny")
    public void setNtotalorigsubmny(Double value) {
      this.ntotalorigsubmny = value;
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

    /** Wire field trevisetime. */
    @JsonProperty("trevisetime")
    private String trevisetime;

    /**
     * @return trevisetime
     */
    @JsonProperty("trevisetime")
    public String getTrevisetime() {
      return trevisetime;
    }

    /**
     * @param value trevisetime
     */
    @JsonProperty("trevisetime")
    public void setTrevisetime(String value) {
      this.trevisetime = value;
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

    /** Wire field vbillsrctype. */
    @JsonProperty("vbillsrctype")
    private String vbillsrctype;

    /**
     * @return vbillsrctype
     */
    @JsonProperty("vbillsrctype")
    public String getVbillsrctype() {
      return vbillsrctype;
    }

    /**
     * @param value vbillsrctype
     */
    @JsonProperty("vbillsrctype")
    public void setVbillsrctype(String value) {
      this.vbillsrctype = value;
    }

    /** Wire field vcooppohcode. */
    @JsonProperty("vcooppohcode")
    private String vcooppohcode;

    /**
     * @return vcooppohcode
     */
    @JsonProperty("vcooppohcode")
    public String getVcooppohcode() {
      return vcooppohcode;
    }

    /**
     * @param value vcooppohcode
     */
    @JsonProperty("vcooppohcode")
    public void setVcooppohcode(String value) {
      this.vcooppohcode = value;
    }
  }

  /**
   * Wire model for SoSaleOrderB.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class SoSaleOrderB {
    /** Wire field cbuypromottypeid. */
    @JsonProperty("cbuypromottypeid")
    private String cbuypromottypeid;

    /**
     * @return cbuypromottypeid
     */
    @JsonProperty("cbuypromottypeid")
    public String getCbuypromottypeid() {
      return cbuypromottypeid;
    }

    /**
     * @param value cbuypromottypeid
     */
    @JsonProperty("cbuypromottypeid")
    public void setCbuypromottypeid(String value) {
      this.cbuypromottypeid = value;
    }

    /** Wire field cctmanagebid. */
    @JsonProperty("cctmanagebid")
    private String cctmanagebid;

    /**
     * @return cctmanagebid
     */
    @JsonProperty("cctmanagebid")
    public String getCctmanagebid() {
      return cctmanagebid;
    }

    /**
     * @param value cctmanagebid
     */
    @JsonProperty("cctmanagebid")
    public void setCctmanagebid(String value) {
      this.cctmanagebid = value;
    }

    /** Wire field cctmanageid. */
    @JsonProperty("cctmanageid")
    private String cctmanageid;

    /**
     * @return cctmanageid
     */
    @JsonProperty("cctmanageid")
    public String getCctmanageid() {
      return cctmanageid;
    }

    /**
     * @param value cctmanageid
     */
    @JsonProperty("cctmanageid")
    public void setCctmanageid(String value) {
      this.cctmanageid = value;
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

    /** Wire field ccustmaterialid. */
    @JsonProperty("ccustmaterialid")
    private String ccustmaterialid;

    /**
     * @return ccustmaterialid
     */
    @JsonProperty("ccustmaterialid")
    public String getCcustmaterialid() {
      return ccustmaterialid;
    }

    /**
     * @param value ccustmaterialid
     */
    @JsonProperty("ccustmaterialid")
    public void setCcustmaterialid(String value) {
      this.ccustmaterialid = value;
    }

    /** Wire field cexchangesrcretid. */
    @JsonProperty("cexchangesrcretid")
    private String cexchangesrcretid;

    /**
     * @return cexchangesrcretid
     */
    @JsonProperty("cexchangesrcretid")
    public String getCexchangesrcretid() {
      return cexchangesrcretid;
    }

    /**
     * @param value cexchangesrcretid
     */
    @JsonProperty("cexchangesrcretid")
    public void setCexchangesrcretid(String value) {
      this.cexchangesrcretid = value;
    }

    /** Wire field cfactoryid. */
    @JsonProperty("cfactoryid")
    private String cfactoryid;

    /**
     * @return cfactoryid
     */
    @JsonProperty("cfactoryid")
    public String getCfactoryid() {
      return cfactoryid;
    }

    /**
     * @param value cfactoryid
     */
    @JsonProperty("cfactoryid")
    public void setCfactoryid(String value) {
      this.cfactoryid = value;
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

    /** Wire field clargesssrcid. */
    @JsonProperty("clargesssrcid")
    private String clargesssrcid;

    /**
     * @return clargesssrcid
     */
    @JsonProperty("clargesssrcid")
    public String getClargesssrcid() {
      return clargesssrcid;
    }

    /**
     * @param value clargesssrcid
     */
    @JsonProperty("clargesssrcid")
    public void setClargesssrcid(String value) {
      this.clargesssrcid = value;
    }

    /** Wire field cmaterialid. */
    @JsonProperty("cmaterialid")
    private String cmaterialid;

    /**
     * @return cmaterialid
     */
    @JsonProperty("cmaterialid")
    public String getCmaterialid() {
      return cmaterialid;
    }

    /**
     * @param value cmaterialid
     */
    @JsonProperty("cmaterialid")
    public void setCmaterialid(String value) {
      this.cmaterialid = value;
    }

    /** Wire field cmffileid. */
    @JsonProperty("cmffileid")
    private String cmffileid;

    /**
     * @return cmffileid
     */
    @JsonProperty("cmffileid")
    public String getCmffileid() {
      return cmffileid;
    }

    /**
     * @param value cmffileid
     */
    @JsonProperty("cmffileid")
    public void setCmffileid(String value) {
      this.cmffileid = value;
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

    /** Wire field cprcpromottypeid. */
    @JsonProperty("cprcpromottypeid")
    private String cprcpromottypeid;

    /**
     * @return cprcpromottypeid
     */
    @JsonProperty("cprcpromottypeid")
    public String getCprcpromottypeid() {
      return cprcpromottypeid;
    }

    /**
     * @param value cprcpromottypeid
     */
    @JsonProperty("cprcpromottypeid")
    public void setCprcpromottypeid(String value) {
      this.cprcpromottypeid = value;
    }

    /** Wire field cpriceformid. */
    @JsonProperty("cpriceformid")
    private String cpriceformid;

    /**
     * @return cpriceformid
     */
    @JsonProperty("cpriceformid")
    public String getCpriceformid() {
      return cpriceformid;
    }

    /**
     * @param value cpriceformid
     */
    @JsonProperty("cpriceformid")
    public void setCpriceformid(String value) {
      this.cpriceformid = value;
    }

    /** Wire field cpriceitemid. */
    @JsonProperty("cpriceitemid")
    private String cpriceitemid;

    /**
     * @return cpriceitemid
     */
    @JsonProperty("cpriceitemid")
    public String getCpriceitemid() {
      return cpriceitemid;
    }

    /**
     * @param value cpriceitemid
     */
    @JsonProperty("cpriceitemid")
    public void setCpriceitemid(String value) {
      this.cpriceitemid = value;
    }

    /** Wire field cpriceitemtableid. */
    @JsonProperty("cpriceitemtableid")
    private String cpriceitemtableid;

    /**
     * @return cpriceitemtableid
     */
    @JsonProperty("cpriceitemtableid")
    public String getCpriceitemtableid() {
      return cpriceitemtableid;
    }

    /**
     * @param value cpriceitemtableid
     */
    @JsonProperty("cpriceitemtableid")
    public void setCpriceitemtableid(String value) {
      this.cpriceitemtableid = value;
    }

    /** Wire field cpricepolicyid. */
    @JsonProperty("cpricepolicyid")
    private String cpricepolicyid;

    /**
     * @return cpricepolicyid
     */
    @JsonProperty("cpricepolicyid")
    public String getCpricepolicyid() {
      return cpricepolicyid;
    }

    /**
     * @param value cpricepolicyid
     */
    @JsonProperty("cpricepolicyid")
    public void setCpricepolicyid(String value) {
      this.cpricepolicyid = value;
    }

    /** Wire field cpricepromtactid. */
    @JsonProperty("cpricepromtactid")
    private String cpricepromtactid;

    /**
     * @return cpricepromtactid
     */
    @JsonProperty("cpricepromtactid")
    public String getCpricepromtactid() {
      return cpricepromtactid;
    }

    /**
     * @param value cpricepromtactid
     */
    @JsonProperty("cpricepromtactid")
    public void setCpricepromtactid(String value) {
      this.cpricepromtactid = value;
    }

    /** Wire field cprodlineid. */
    @JsonProperty("cprodlineid")
    private String cprodlineid;

    /**
     * @return cprodlineid
     */
    @JsonProperty("cprodlineid")
    public String getCprodlineid() {
      return cprodlineid;
    }

    /**
     * @param value cprodlineid
     */
    @JsonProperty("cprodlineid")
    public void setCprodlineid(String value) {
      this.cprodlineid = value;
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

    /** Wire field cprofitcenterid. */
    @JsonProperty("cprofitcenterid")
    private String cprofitcenterid;

    /**
     * @return cprofitcenterid
     */
    @JsonProperty("cprofitcenterid")
    public String getCprofitcenterid() {
      return cprofitcenterid;
    }

    /**
     * @param value cprofitcenterid
     */
    @JsonProperty("cprofitcenterid")
    public void setCprofitcenterid(String value) {
      this.cprofitcenterid = value;
    }

    /** Wire field cprofitcentervid. */
    @JsonProperty("cprofitcentervid")
    private String cprofitcentervid;

    /**
     * @return cprofitcentervid
     */
    @JsonProperty("cprofitcentervid")
    public String getCprofitcentervid() {
      return cprofitcentervid;
    }

    /**
     * @param value cprofitcentervid
     */
    @JsonProperty("cprofitcentervid")
    public void setCprofitcentervid(String value) {
      this.cprofitcentervid = value;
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

    /** Wire field cpromotpriceid. */
    @JsonProperty("cpromotpriceid")
    private String cpromotpriceid;

    /**
     * @return cpromotpriceid
     */
    @JsonProperty("cpromotpriceid")
    public String getCpromotpriceid() {
      return cpromotpriceid;
    }

    /**
     * @param value cpromotpriceid
     */
    @JsonProperty("cpromotpriceid")
    public void setCpromotpriceid(String value) {
      this.cpromotpriceid = value;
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

    /** Wire field creceiveadddocid. */
    @JsonProperty("creceiveadddocid")
    private String creceiveadddocid;

    /**
     * @return creceiveadddocid
     */
    @JsonProperty("creceiveadddocid")
    public String getCreceiveadddocid() {
      return creceiveadddocid;
    }

    /**
     * @param value creceiveadddocid
     */
    @JsonProperty("creceiveadddocid")
    public void setCreceiveadddocid(String value) {
      this.creceiveadddocid = value;
    }

    /** Wire field creceiveaddrid. */
    @JsonProperty("creceiveaddrid")
    private String creceiveaddrid;

    /**
     * @return creceiveaddrid
     */
    @JsonProperty("creceiveaddrid")
    public String getCreceiveaddrid() {
      return creceiveaddrid;
    }

    /**
     * @param value creceiveaddrid
     */
    @JsonProperty("creceiveaddrid")
    public void setCreceiveaddrid(String value) {
      this.creceiveaddrid = value;
    }

    /** Wire field creceiveareaid. */
    @JsonProperty("creceiveareaid")
    private String creceiveareaid;

    /**
     * @return creceiveareaid
     */
    @JsonProperty("creceiveareaid")
    public String getCreceiveareaid() {
      return creceiveareaid;
    }

    /**
     * @param value creceiveareaid
     */
    @JsonProperty("creceiveareaid")
    public void setCreceiveareaid(String value) {
      this.creceiveareaid = value;
    }

    /** Wire field creceivecustid. */
    @JsonProperty("creceivecustid")
    private String creceivecustid;

    /**
     * @return creceivecustid
     */
    @JsonProperty("creceivecustid")
    public String getCreceivecustid() {
      return creceivecustid;
    }

    /**
     * @param value creceivecustid
     */
    @JsonProperty("creceivecustid")
    public void setCreceivecustid(String value) {
      this.creceivecustid = value;
    }

    /** Wire field cretpolicyid. */
    @JsonProperty("cretpolicyid")
    private String cretpolicyid;

    /**
     * @return cretpolicyid
     */
    @JsonProperty("cretpolicyid")
    public String getCretpolicyid() {
      return cretpolicyid;
    }

    /**
     * @param value cretpolicyid
     */
    @JsonProperty("cretpolicyid")
    public void setCretpolicyid(String value) {
      this.cretpolicyid = value;
    }

    /** Wire field cretreasonid. */
    @JsonProperty("cretreasonid")
    private String cretreasonid;

    /**
     * @return cretreasonid
     */
    @JsonProperty("cretreasonid")
    public String getCretreasonid() {
      return cretreasonid;
    }

    /**
     * @param value cretreasonid
     */
    @JsonProperty("cretreasonid")
    public void setCretreasonid(String value) {
      this.cretreasonid = value;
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

    /** Wire field csaleorderbid. */
    @JsonProperty("csaleorderbid")
    private String csaleorderbid;

    /**
     * @return csaleorderbid
     */
    @JsonProperty("csaleorderbid")
    public String getCsaleorderbid() {
      return csaleorderbid;
    }

    /**
     * @param value csaleorderbid
     */
    @JsonProperty("csaleorderbid")
    public void setCsaleorderbid(String value) {
      this.csaleorderbid = value;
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

    /** Wire field csendstockorgid. */
    @JsonProperty("csendstockorgid")
    private String csendstockorgid;

    /**
     * @return csendstockorgid
     */
    @JsonProperty("csendstockorgid")
    public String getCsendstockorgid() {
      return csendstockorgid;
    }

    /**
     * @param value csendstockorgid
     */
    @JsonProperty("csendstockorgid")
    public void setCsendstockorgid(String value) {
      this.csendstockorgid = value;
    }

    /** Wire field csendstockorgvid. */
    @JsonProperty("csendstockorgvid")
    private String csendstockorgvid;

    /**
     * @return csendstockorgvid
     */
    @JsonProperty("csendstockorgvid")
    public String getCsendstockorgvid() {
      return csendstockorgvid;
    }

    /**
     * @param value csendstockorgvid
     */
    @JsonProperty("csendstockorgvid")
    public void setCsendstockorgvid(String value) {
      this.csendstockorgvid = value;
    }

    /** Wire field csendstordocid. */
    @JsonProperty("csendstordocid")
    private String csendstordocid;

    /**
     * @return csendstordocid
     */
    @JsonProperty("csendstordocid")
    public String getCsendstordocid() {
      return csendstordocid;
    }

    /**
     * @param value csendstordocid
     */
    @JsonProperty("csendstordocid")
    public void setCsendstordocid(String value) {
      this.csendstordocid = value;
    }

    /** Wire field csettleorgid. */
    @JsonProperty("csettleorgid")
    private String csettleorgid;

    /**
     * @return csettleorgid
     */
    @JsonProperty("csettleorgid")
    public String getCsettleorgid() {
      return csettleorgid;
    }

    /**
     * @param value csettleorgid
     */
    @JsonProperty("csettleorgid")
    public void setCsettleorgid(String value) {
      this.csettleorgid = value;
    }

    /** Wire field csettleorgvid. */
    @JsonProperty("csettleorgvid")
    private String csettleorgvid;

    /**
     * @return csettleorgvid
     */
    @JsonProperty("csettleorgvid")
    public String getCsettleorgvid() {
      return csettleorgvid;
    }

    /**
     * @param value csettleorgvid
     */
    @JsonProperty("csettleorgvid")
    public void setCsettleorgvid(String value) {
      this.csettleorgvid = value;
    }

    /** Wire field csprofitcenterid. */
    @JsonProperty("csprofitcenterid")
    private String csprofitcenterid;

    /**
     * @return csprofitcenterid
     */
    @JsonProperty("csprofitcenterid")
    public String getCsprofitcenterid() {
      return csprofitcenterid;
    }

    /**
     * @param value csprofitcenterid
     */
    @JsonProperty("csprofitcenterid")
    public void setCsprofitcenterid(String value) {
      this.csprofitcenterid = value;
    }

    /** Wire field csprofitcentervid. */
    @JsonProperty("csprofitcentervid")
    private String csprofitcentervid;

    /**
     * @return csprofitcentervid
     */
    @JsonProperty("csprofitcentervid")
    public String getCsprofitcentervid() {
      return csprofitcentervid;
    }

    /**
     * @param value csprofitcentervid
     */
    @JsonProperty("csprofitcentervid")
    public void setCsprofitcentervid(String value) {
      this.csprofitcentervid = value;
    }

    /** Wire field csrcbid. */
    @JsonProperty("csrcbid")
    private String csrcbid;

    /**
     * @return csrcbid
     */
    @JsonProperty("csrcbid")
    public String getCsrcbid() {
      return csrcbid;
    }

    /**
     * @param value csrcbid
     */
    @JsonProperty("csrcbid")
    public void setCsrcbid(String value) {
      this.csrcbid = value;
    }

    /** Wire field csrcid. */
    @JsonProperty("csrcid")
    private String csrcid;

    /**
     * @return csrcid
     */
    @JsonProperty("csrcid")
    public String getCsrcid() {
      return csrcid;
    }

    /**
     * @param value csrcid
     */
    @JsonProperty("csrcid")
    public void setCsrcid(String value) {
      this.csrcid = value;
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

    /** Wire field ctrafficorgid. */
    @JsonProperty("ctrafficorgid")
    private String ctrafficorgid;

    /**
     * @return ctrafficorgid
     */
    @JsonProperty("ctrafficorgid")
    public String getCtrafficorgid() {
      return ctrafficorgid;
    }

    /**
     * @param value ctrafficorgid
     */
    @JsonProperty("ctrafficorgid")
    public void setCtrafficorgid(String value) {
      this.ctrafficorgid = value;
    }

    /** Wire field ctrafficorgvid. */
    @JsonProperty("ctrafficorgvid")
    private String ctrafficorgvid;

    /**
     * @return ctrafficorgvid
     */
    @JsonProperty("ctrafficorgvid")
    public String getCtrafficorgvid() {
      return ctrafficorgvid;
    }

    /**
     * @param value ctrafficorgvid
     */
    @JsonProperty("ctrafficorgvid")
    public void setCtrafficorgvid(String value) {
      this.ctrafficorgvid = value;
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

    /** Wire field cvendorid. */
    @JsonProperty("cvendorid")
    private String cvendorid;

    /**
     * @return cvendorid
     */
    @JsonProperty("cvendorid")
    public String getCvendorid() {
      return cvendorid;
    }

    /**
     * @param value cvendorid
     */
    @JsonProperty("cvendorid")
    public void setCvendorid(String value) {
      this.cvendorid = value;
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

    /** Wire field dreceivedate. */
    @JsonProperty("dreceivedate")
    private String dreceivedate;

    /**
     * @return dreceivedate
     */
    @JsonProperty("dreceivedate")
    public String getDreceivedate() {
      return dreceivedate;
    }

    /**
     * @param value dreceivedate
     */
    @JsonProperty("dreceivedate")
    public void setDreceivedate(String value) {
      this.dreceivedate = value;
    }

    /** Wire field dsenddate. */
    @JsonProperty("dsenddate")
    private String dsenddate;

    /**
     * @return dsenddate
     */
    @JsonProperty("dsenddate")
    public String getDsenddate() {
      return dsenddate;
    }

    /**
     * @param value dsenddate
     */
    @JsonProperty("dsenddate")
    public void setDsenddate(String value) {
      this.dsenddate = value;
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

    /** Wire field flargesstypeflag. */
    @JsonProperty("flargesstypeflag")
    private Integer flargesstypeflag;

    /**
     * @return flargesstypeflag
     */
    @JsonProperty("flargesstypeflag")
    public Integer getFlargesstypeflag() {
      return flargesstypeflag;
    }

    /**
     * @param value flargesstypeflag
     */
    @JsonProperty("flargesstypeflag")
    public void setFlargesstypeflag(Integer value) {
      this.flargesstypeflag = value;
    }

    /** Wire field fretexchange. */
    @JsonProperty("fretexchange")
    private Integer fretexchange;

    /**
     * @return fretexchange
     */
    @JsonProperty("fretexchange")
    public Integer getFretexchange() {
      return fretexchange;
    }

    /**
     * @param value fretexchange
     */
    @JsonProperty("fretexchange")
    public void setFretexchange(Integer value) {
      this.fretexchange = value;
    }

    /** Wire field frowstatus. */
    @JsonProperty("frowstatus")
    private Integer frowstatus;

    /**
     * @return frowstatus
     */
    @JsonProperty("frowstatus")
    public Integer getFrowstatus() {
      return frowstatus;
    }

    /**
     * @param value frowstatus
     */
    @JsonProperty("frowstatus")
    public void setFrowstatus(Integer value) {
      this.frowstatus = value;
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

    /** Wire field naccprice. */
    @JsonProperty("naccprice")
    private Double naccprice;

    /**
     * @return naccprice
     */
    @JsonProperty("naccprice")
    public Double getNaccprice() {
      return naccprice;
    }

    /**
     * @param value naccprice
     */
    @JsonProperty("naccprice")
    public void setNaccprice(Double value) {
      this.naccprice = value;
    }

    /** Wire field narrangeitcnum. */
    @JsonProperty("narrangeitcnum")
    private Double narrangeitcnum;

    /**
     * @return narrangeitcnum
     */
    @JsonProperty("narrangeitcnum")
    public Double getNarrangeitcnum() {
      return narrangeitcnum;
    }

    /**
     * @param value narrangeitcnum
     */
    @JsonProperty("narrangeitcnum")
    public void setNarrangeitcnum(Double value) {
      this.narrangeitcnum = value;
    }

    /** Wire field narrangemonum. */
    @JsonProperty("narrangemonum")
    private Double narrangemonum;

    /**
     * @return narrangemonum
     */
    @JsonProperty("narrangemonum")
    public Double getNarrangemonum() {
      return narrangemonum;
    }

    /**
     * @param value narrangemonum
     */
    @JsonProperty("narrangemonum")
    public void setNarrangemonum(Double value) {
      this.narrangemonum = value;
    }

    /** Wire field narrangepoappnum. */
    @JsonProperty("narrangepoappnum")
    private Double narrangepoappnum;

    /**
     * @return narrangepoappnum
     */
    @JsonProperty("narrangepoappnum")
    public Double getNarrangepoappnum() {
      return narrangepoappnum;
    }

    /**
     * @param value narrangepoappnum
     */
    @JsonProperty("narrangepoappnum")
    public void setNarrangepoappnum(Double value) {
      this.narrangepoappnum = value;
    }

    /** Wire field narrangeponum. */
    @JsonProperty("narrangeponum")
    private Double narrangeponum;

    /**
     * @return narrangeponum
     */
    @JsonProperty("narrangeponum")
    public Double getNarrangeponum() {
      return narrangeponum;
    }

    /**
     * @param value narrangeponum
     */
    @JsonProperty("narrangeponum")
    public void setNarrangeponum(Double value) {
      this.narrangeponum = value;
    }

    /** Wire field narrangescornum. */
    @JsonProperty("narrangescornum")
    private Double narrangescornum;

    /**
     * @return narrangescornum
     */
    @JsonProperty("narrangescornum")
    public Double getNarrangescornum() {
      return narrangescornum;
    }

    /**
     * @param value narrangescornum
     */
    @JsonProperty("narrangescornum")
    public void setNarrangescornum(Double value) {
      this.narrangescornum = value;
    }

    /** Wire field narrangetoappnum. */
    @JsonProperty("narrangetoappnum")
    private Double narrangetoappnum;

    /**
     * @return narrangetoappnum
     */
    @JsonProperty("narrangetoappnum")
    public Double getNarrangetoappnum() {
      return narrangetoappnum;
    }

    /**
     * @param value narrangetoappnum
     */
    @JsonProperty("narrangetoappnum")
    public void setNarrangetoappnum(Double value) {
      this.narrangetoappnum = value;
    }

    /** Wire field narrangetoornum. */
    @JsonProperty("narrangetoornum")
    private Double narrangetoornum;

    /**
     * @return narrangetoornum
     */
    @JsonProperty("narrangetoornum")
    public Double getNarrangetoornum() {
      return narrangetoornum;
    }

    /**
     * @param value narrangetoornum
     */
    @JsonProperty("narrangetoornum")
    public void setNarrangetoornum(Double value) {
      this.narrangetoornum = value;
    }

    /** Wire field naskqtorignetprice. */
    @JsonProperty("naskqtorignetprice")
    private Double naskqtorignetprice;

    /**
     * @return naskqtorignetprice
     */
    @JsonProperty("naskqtorignetprice")
    public Double getNaskqtorignetprice() {
      return naskqtorignetprice;
    }

    /**
     * @param value naskqtorignetprice
     */
    @JsonProperty("naskqtorignetprice")
    public void setNaskqtorignetprice(Double value) {
      this.naskqtorignetprice = value;
    }

    /** Wire field naskqtorigprice. */
    @JsonProperty("naskqtorigprice")
    private Double naskqtorigprice;

    /**
     * @return naskqtorigprice
     */
    @JsonProperty("naskqtorigprice")
    public Double getNaskqtorigprice() {
      return naskqtorigprice;
    }

    /**
     * @param value naskqtorigprice
     */
    @JsonProperty("naskqtorigprice")
    public void setNaskqtorigprice(Double value) {
      this.naskqtorigprice = value;
    }

    /** Wire field naskqtorigtaxprc. */
    @JsonProperty("naskqtorigtaxprc")
    private Double naskqtorigtaxprc;

    /**
     * @return naskqtorigtaxprc
     */
    @JsonProperty("naskqtorigtaxprc")
    public Double getNaskqtorigtaxprc() {
      return naskqtorigtaxprc;
    }

    /**
     * @param value naskqtorigtaxprc
     */
    @JsonProperty("naskqtorigtaxprc")
    public void setNaskqtorigtaxprc(Double value) {
      this.naskqtorigtaxprc = value;
    }

    /** Wire field naskqtorigtxntprc. */
    @JsonProperty("naskqtorigtxntprc")
    private Double naskqtorigtxntprc;

    /**
     * @return naskqtorigtxntprc
     */
    @JsonProperty("naskqtorigtxntprc")
    public Double getNaskqtorigtxntprc() {
      return naskqtorigtxntprc;
    }

    /**
     * @param value naskqtorigtxntprc
     */
    @JsonProperty("naskqtorigtxntprc")
    public void setNaskqtorigtxntprc(Double value) {
      this.naskqtorigtxntprc = value;
    }

    /** Wire field nastnum. */
    @JsonProperty("nastnum")
    private BigDecimal nastnum;

    /**
     * @return nastnum
     */
    @JsonProperty("nastnum")
    public BigDecimal getNastnum() {
      return nastnum;
    }

    /**
     * @param value nastnum
     */
    @JsonProperty("nastnum")
    public void setNastnum(BigDecimal value) {
      this.nastnum = value;
    }

    /** Wire field nbforigsubmny. */
    @JsonProperty("nbforigsubmny")
    private Double nbforigsubmny;

    /**
     * @return nbforigsubmny
     */
    @JsonProperty("nbforigsubmny")
    public Double getNbforigsubmny() {
      return nbforigsubmny;
    }

    /**
     * @param value nbforigsubmny
     */
    @JsonProperty("nbforigsubmny")
    public void setNbforigsubmny(Double value) {
      this.nbforigsubmny = value;
    }

    /** Wire field ncaltaxmny. */
    @JsonProperty("ncaltaxmny")
    private Double ncaltaxmny;

    /**
     * @return ncaltaxmny
     */
    @JsonProperty("ncaltaxmny")
    public Double getNcaltaxmny() {
      return ncaltaxmny;
    }

    /**
     * @param value ncaltaxmny
     */
    @JsonProperty("ncaltaxmny")
    public void setNcaltaxmny(Double value) {
      this.ncaltaxmny = value;
    }

    /** Wire field ndiscount. */
    @JsonProperty("ndiscount")
    private Double ndiscount;

    /**
     * @return ndiscount
     */
    @JsonProperty("ndiscount")
    public Double getNdiscount() {
      return ndiscount;
    }

    /**
     * @param value ndiscount
     */
    @JsonProperty("ndiscount")
    public void setNdiscount(Double value) {
      this.ndiscount = value;
    }

    /** Wire field ndiscountrate. */
    @JsonProperty("ndiscountrate")
    private Double ndiscountrate;

    /**
     * @return ndiscountrate
     */
    @JsonProperty("ndiscountrate")
    public Double getNdiscountrate() {
      return ndiscountrate;
    }

    /**
     * @param value ndiscountrate
     */
    @JsonProperty("ndiscountrate")
    public void setNdiscountrate(Double value) {
      this.ndiscountrate = value;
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

    /** Wire field nglobalexchgrate. */
    @JsonProperty("nglobalexchgrate")
    private Double nglobalexchgrate;

    /**
     * @return nglobalexchgrate
     */
    @JsonProperty("nglobalexchgrate")
    public Double getNglobalexchgrate() {
      return nglobalexchgrate;
    }

    /**
     * @param value nglobalexchgrate
     */
    @JsonProperty("nglobalexchgrate")
    public void setNglobalexchgrate(Double value) {
      this.nglobalexchgrate = value;
    }

    /** Wire field nglobalmny. */
    @JsonProperty("nglobalmny")
    private Double nglobalmny;

    /**
     * @return nglobalmny
     */
    @JsonProperty("nglobalmny")
    public Double getNglobalmny() {
      return nglobalmny;
    }

    /**
     * @param value nglobalmny
     */
    @JsonProperty("nglobalmny")
    public void setNglobalmny(Double value) {
      this.nglobalmny = value;
    }

    /** Wire field nglobaltaxmny. */
    @JsonProperty("nglobaltaxmny")
    private Double nglobaltaxmny;

    /**
     * @return nglobaltaxmny
     */
    @JsonProperty("nglobaltaxmny")
    public Double getNglobaltaxmny() {
      return nglobaltaxmny;
    }

    /**
     * @param value nglobaltaxmny
     */
    @JsonProperty("nglobaltaxmny")
    public void setNglobaltaxmny(Double value) {
      this.nglobaltaxmny = value;
    }

    /** Wire field ngroupexchgrate. */
    @JsonProperty("ngroupexchgrate")
    private Double ngroupexchgrate;

    /**
     * @return ngroupexchgrate
     */
    @JsonProperty("ngroupexchgrate")
    public Double getNgroupexchgrate() {
      return ngroupexchgrate;
    }

    /**
     * @param value ngroupexchgrate
     */
    @JsonProperty("ngroupexchgrate")
    public void setNgroupexchgrate(Double value) {
      this.ngroupexchgrate = value;
    }

    /** Wire field ngroupmny. */
    @JsonProperty("ngroupmny")
    private Double ngroupmny;

    /**
     * @return ngroupmny
     */
    @JsonProperty("ngroupmny")
    public Double getNgroupmny() {
      return ngroupmny;
    }

    /**
     * @param value ngroupmny
     */
    @JsonProperty("ngroupmny")
    public void setNgroupmny(Double value) {
      this.ngroupmny = value;
    }

    /** Wire field ngrouptaxmny. */
    @JsonProperty("ngrouptaxmny")
    private Double ngrouptaxmny;

    /**
     * @return ngrouptaxmny
     */
    @JsonProperty("ngrouptaxmny")
    public Double getNgrouptaxmny() {
      return ngrouptaxmny;
    }

    /**
     * @param value ngrouptaxmny
     */
    @JsonProperty("ngrouptaxmny")
    public void setNgrouptaxmny(Double value) {
      this.ngrouptaxmny = value;
    }

    /** Wire field ninvoiceauditnum. */
    @JsonProperty("ninvoiceauditnum")
    private Double ninvoiceauditnum;

    /**
     * @return ninvoiceauditnum
     */
    @JsonProperty("ninvoiceauditnum")
    public Double getNinvoiceauditnum() {
      return ninvoiceauditnum;
    }

    /**
     * @param value ninvoiceauditnum
     */
    @JsonProperty("ninvoiceauditnum")
    public void setNinvoiceauditnum(Double value) {
      this.ninvoiceauditnum = value;
    }

    /** Wire field ninvunfinisednum. */
    @JsonProperty("ninvunfinisednum")
    private Double ninvunfinisednum;

    /**
     * @return ninvunfinisednum
     */
    @JsonProperty("ninvunfinisednum")
    public Double getNinvunfinisednum() {
      return ninvunfinisednum;
    }

    /**
     * @param value ninvunfinisednum
     */
    @JsonProperty("ninvunfinisednum")
    public void setNinvunfinisednum(Double value) {
      this.ninvunfinisednum = value;
    }

    /** Wire field nitemdiscountrate. */
    @JsonProperty("nitemdiscountrate")
    private Double nitemdiscountrate;

    /**
     * @return nitemdiscountrate
     */
    @JsonProperty("nitemdiscountrate")
    public Double getNitemdiscountrate() {
      return nitemdiscountrate;
    }

    /**
     * @param value nitemdiscountrate
     */
    @JsonProperty("nitemdiscountrate")
    public void setNitemdiscountrate(Double value) {
      this.nitemdiscountrate = value;
    }

    /** Wire field nlargessmny. */
    @JsonProperty("nlargessmny")
    private Double nlargessmny;

    /**
     * @return nlargessmny
     */
    @JsonProperty("nlargessmny")
    public Double getNlargessmny() {
      return nlargessmny;
    }

    /**
     * @param value nlargessmny
     */
    @JsonProperty("nlargessmny")
    public void setNlargessmny(Double value) {
      this.nlargessmny = value;
    }

    /** Wire field nlargesstaxmny. */
    @JsonProperty("nlargesstaxmny")
    private Double nlargesstaxmny;

    /**
     * @return nlargesstaxmny
     */
    @JsonProperty("nlargesstaxmny")
    public Double getNlargesstaxmny() {
      return nlargesstaxmny;
    }

    /**
     * @param value nlargesstaxmny
     */
    @JsonProperty("nlargesstaxmny")
    public void setNlargesstaxmny(Double value) {
      this.nlargesstaxmny = value;
    }

    /** Wire field nlossnotauditnum. */
    @JsonProperty("nlossnotauditnum")
    private Double nlossnotauditnum;

    /**
     * @return nlossnotauditnum
     */
    @JsonProperty("nlossnotauditnum")
    public Double getNlossnotauditnum() {
      return nlossnotauditnum;
    }

    /**
     * @param value nlossnotauditnum
     */
    @JsonProperty("nlossnotauditnum")
    public void setNlossnotauditnum(Double value) {
      this.nlossnotauditnum = value;
    }

    /** Wire field nmffileprice. */
    @JsonProperty("nmffileprice")
    private Double nmffileprice;

    /**
     * @return nmffileprice
     */
    @JsonProperty("nmffileprice")
    public Double getNmffileprice() {
      return nmffileprice;
    }

    /**
     * @param value nmffileprice
     */
    @JsonProperty("nmffileprice")
    public void setNmffileprice(Double value) {
      this.nmffileprice = value;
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

    /** Wire field nnetprice. */
    @JsonProperty("nnetprice")
    private Double nnetprice;

    /**
     * @return nnetprice
     */
    @JsonProperty("nnetprice")
    public Double getNnetprice() {
      return nnetprice;
    }

    /**
     * @param value nnetprice
     */
    @JsonProperty("nnetprice")
    public void setNnetprice(Double value) {
      this.nnetprice = value;
    }

    /** Wire field nnotarnum. */
    @JsonProperty("nnotarnum")
    private Double nnotarnum;

    /**
     * @return nnotarnum
     */
    @JsonProperty("nnotarnum")
    public Double getNnotarnum() {
      return nnotarnum;
    }

    /**
     * @param value nnotarnum
     */
    @JsonProperty("nnotarnum")
    public void setNnotarnum(Double value) {
      this.nnotarnum = value;
    }

    /** Wire field nnotcostnum. */
    @JsonProperty("nnotcostnum")
    private Double nnotcostnum;

    /**
     * @return nnotcostnum
     */
    @JsonProperty("nnotcostnum")
    public Double getNnotcostnum() {
      return nnotcostnum;
    }

    /**
     * @param value nnotcostnum
     */
    @JsonProperty("nnotcostnum")
    public void setNnotcostnum(Double value) {
      this.nnotcostnum = value;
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

    /** Wire field norigdiscount. */
    @JsonProperty("norigdiscount")
    private Double norigdiscount;

    /**
     * @return norigdiscount
     */
    @JsonProperty("norigdiscount")
    public Double getNorigdiscount() {
      return norigdiscount;
    }

    /**
     * @param value norigdiscount
     */
    @JsonProperty("norigdiscount")
    public void setNorigdiscount(Double value) {
      this.norigdiscount = value;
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

    /** Wire field norignetprice. */
    @JsonProperty("norignetprice")
    private Double norignetprice;

    /**
     * @return norignetprice
     */
    @JsonProperty("norignetprice")
    public Double getNorignetprice() {
      return norignetprice;
    }

    /**
     * @param value norignetprice
     */
    @JsonProperty("norignetprice")
    public void setNorignetprice(Double value) {
      this.norignetprice = value;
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

    /** Wire field norigsubmny. */
    @JsonProperty("norigsubmny")
    private Double norigsubmny;

    /**
     * @return norigsubmny
     */
    @JsonProperty("norigsubmny")
    public Double getNorigsubmny() {
      return norigsubmny;
    }

    /**
     * @param value norigsubmny
     */
    @JsonProperty("norigsubmny")
    public void setNorigsubmny(Double value) {
      this.norigsubmny = value;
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

    /** Wire field norigtaxnetprice. */
    @JsonProperty("norigtaxnetprice")
    private Double norigtaxnetprice;

    /**
     * @return norigtaxnetprice
     */
    @JsonProperty("norigtaxnetprice")
    public Double getNorigtaxnetprice() {
      return norigtaxnetprice;
    }

    /**
     * @param value norigtaxnetprice
     */
    @JsonProperty("norigtaxnetprice")
    public void setNorigtaxnetprice(Double value) {
      this.norigtaxnetprice = value;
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

    /** Wire field noutauditnum. */
    @JsonProperty("noutauditnum")
    private Double noutauditnum;

    /**
     * @return noutauditnum
     */
    @JsonProperty("noutauditnum")
    public Double getNoutauditnum() {
      return noutauditnum;
    }

    /**
     * @param value noutauditnum
     */
    @JsonProperty("noutauditnum")
    public void setNoutauditnum(Double value) {
      this.noutauditnum = value;
    }

    /** Wire field noutnotauditnum. */
    @JsonProperty("noutnotauditnum")
    private Double noutnotauditnum;

    /**
     * @return noutnotauditnum
     */
    @JsonProperty("noutnotauditnum")
    public Double getNoutnotauditnum() {
      return noutnotauditnum;
    }

    /**
     * @param value noutnotauditnum
     */
    @JsonProperty("noutnotauditnum")
    public void setNoutnotauditnum(Double value) {
      this.noutnotauditnum = value;
    }

    /** Wire field noutunfinisednum. */
    @JsonProperty("noutunfinisednum")
    private Double noutunfinisednum;

    /**
     * @return noutunfinisednum
     */
    @JsonProperty("noutunfinisednum")
    public Double getNoutunfinisednum() {
      return noutunfinisednum;
    }

    /**
     * @param value noutunfinisednum
     */
    @JsonProperty("noutunfinisednum")
    public void setNoutunfinisednum(Double value) {
      this.noutunfinisednum = value;
    }

    /** Wire field npiece. */
    @JsonProperty("npiece")
    private Double npiece;

    /**
     * @return npiece
     */
    @JsonProperty("npiece")
    public Double getNpiece() {
      return npiece;
    }

    /**
     * @param value npiece
     */
    @JsonProperty("npiece")
    public void setNpiece(Double value) {
      this.npiece = value;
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

    /** Wire field nqtnetprice. */
    @JsonProperty("nqtnetprice")
    private Double nqtnetprice;

    /**
     * @return nqtnetprice
     */
    @JsonProperty("nqtnetprice")
    public Double getNqtnetprice() {
      return nqtnetprice;
    }

    /**
     * @param value nqtnetprice
     */
    @JsonProperty("nqtnetprice")
    public void setNqtnetprice(Double value) {
      this.nqtnetprice = value;
    }

    /** Wire field nqtorignetprice. */
    @JsonProperty("nqtorignetprice")
    private Double nqtorignetprice;

    /**
     * @return nqtorignetprice
     */
    @JsonProperty("nqtorignetprice")
    public Double getNqtorignetprice() {
      return nqtorignetprice;
    }

    /**
     * @param value nqtorignetprice
     */
    @JsonProperty("nqtorignetprice")
    public void setNqtorignetprice(Double value) {
      this.nqtorignetprice = value;
    }

    /** Wire field nqtorigprice. */
    @JsonProperty("nqtorigprice")
    private Double nqtorigprice;

    /**
     * @return nqtorigprice
     */
    @JsonProperty("nqtorigprice")
    public Double getNqtorigprice() {
      return nqtorigprice;
    }

    /**
     * @param value nqtorigprice
     */
    @JsonProperty("nqtorigprice")
    public void setNqtorigprice(Double value) {
      this.nqtorigprice = value;
    }

    /** Wire field nqtorigtaxnetprc. */
    @JsonProperty("nqtorigtaxnetprc")
    private Double nqtorigtaxnetprc;

    /**
     * @return nqtorigtaxnetprc
     */
    @JsonProperty("nqtorigtaxnetprc")
    public Double getNqtorigtaxnetprc() {
      return nqtorigtaxnetprc;
    }

    /**
     * @param value nqtorigtaxnetprc
     */
    @JsonProperty("nqtorigtaxnetprc")
    public void setNqtorigtaxnetprc(Double value) {
      this.nqtorigtaxnetprc = value;
    }

    /** Wire field nqtprice. */
    @JsonProperty("nqtprice")
    private Double nqtprice;

    /**
     * @return nqtprice
     */
    @JsonProperty("nqtprice")
    public Double getNqtprice() {
      return nqtprice;
    }

    /**
     * @param value nqtprice
     */
    @JsonProperty("nqtprice")
    public void setNqtprice(Double value) {
      this.nqtprice = value;
    }

    /** Wire field nqttaxnetprice. */
    @JsonProperty("nqttaxnetprice")
    private Double nqttaxnetprice;

    /**
     * @return nqttaxnetprice
     */
    @JsonProperty("nqttaxnetprice")
    public Double getNqttaxnetprice() {
      return nqttaxnetprice;
    }

    /**
     * @param value nqttaxnetprice
     */
    @JsonProperty("nqttaxnetprice")
    public void setNqttaxnetprice(Double value) {
      this.nqttaxnetprice = value;
    }

    /** Wire field nqttaxprice. */
    @JsonProperty("nqttaxprice")
    private Double nqttaxprice;

    /**
     * @return nqttaxprice
     */
    @JsonProperty("nqttaxprice")
    public Double getNqttaxprice() {
      return nqttaxprice;
    }

    /**
     * @param value nqttaxprice
     */
    @JsonProperty("nqttaxprice")
    public void setNqttaxprice(Double value) {
      this.nqttaxprice = value;
    }

    /** Wire field nreqrsnum. */
    @JsonProperty("nreqrsnum")
    private Double nreqrsnum;

    /**
     * @return nreqrsnum
     */
    @JsonProperty("nreqrsnum")
    public Double getNreqrsnum() {
      return nreqrsnum;
    }

    /**
     * @param value nreqrsnum
     */
    @JsonProperty("nreqrsnum")
    public void setNreqrsnum(Double value) {
      this.nreqrsnum = value;
    }

    /** Wire field nsendauditnum. */
    @JsonProperty("nsendauditnum")
    private Double nsendauditnum;

    /**
     * @return nsendauditnum
     */
    @JsonProperty("nsendauditnum")
    public Double getNsendauditnum() {
      return nsendauditnum;
    }

    /**
     * @param value nsendauditnum
     */
    @JsonProperty("nsendauditnum")
    public void setNsendauditnum(Double value) {
      this.nsendauditnum = value;
    }

    /** Wire field nsendunfinisednum. */
    @JsonProperty("nsendunfinisednum")
    private Double nsendunfinisednum;

    /**
     * @return nsendunfinisednum
     */
    @JsonProperty("nsendunfinisednum")
    public Double getNsendunfinisednum() {
      return nsendunfinisednum;
    }

    /**
     * @param value nsendunfinisednum
     */
    @JsonProperty("nsendunfinisednum")
    public void setNsendunfinisednum(Double value) {
      this.nsendunfinisednum = value;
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

    /** Wire field ntaxnetprice. */
    @JsonProperty("ntaxnetprice")
    private Double ntaxnetprice;

    /**
     * @return ntaxnetprice
     */
    @JsonProperty("ntaxnetprice")
    public Double getNtaxnetprice() {
      return ntaxnetprice;
    }

    /**
     * @param value ntaxnetprice
     */
    @JsonProperty("ntaxnetprice")
    public void setNtaxnetprice(Double value) {
      this.ntaxnetprice = value;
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

    /** Wire field ntotalarmny. */
    @JsonProperty("ntotalarmny")
    private Double ntotalarmny;

    /**
     * @return ntotalarmny
     */
    @JsonProperty("ntotalarmny")
    public Double getNtotalarmny() {
      return ntotalarmny;
    }

    /**
     * @param value ntotalarmny
     */
    @JsonProperty("ntotalarmny")
    public void setNtotalarmny(Double value) {
      this.ntotalarmny = value;
    }

    /** Wire field ntotalarnum. */
    @JsonProperty("ntotalarnum")
    private Double ntotalarnum;

    /**
     * @return ntotalarnum
     */
    @JsonProperty("ntotalarnum")
    public Double getNtotalarnum() {
      return ntotalarnum;
    }

    /**
     * @param value ntotalarnum
     */
    @JsonProperty("ntotalarnum")
    public void setNtotalarnum(Double value) {
      this.ntotalarnum = value;
    }

    /** Wire field ntotalcostnum. */
    @JsonProperty("ntotalcostnum")
    private Double ntotalcostnum;

    /**
     * @return ntotalcostnum
     */
    @JsonProperty("ntotalcostnum")
    public Double getNtotalcostnum() {
      return ntotalcostnum;
    }

    /**
     * @param value ntotalcostnum
     */
    @JsonProperty("ntotalcostnum")
    public void setNtotalcostnum(Double value) {
      this.ntotalcostnum = value;
    }

    /** Wire field ntotalestarmny. */
    @JsonProperty("ntotalestarmny")
    private Double ntotalestarmny;

    /**
     * @return ntotalestarmny
     */
    @JsonProperty("ntotalestarmny")
    public Double getNtotalestarmny() {
      return ntotalestarmny;
    }

    /**
     * @param value ntotalestarmny
     */
    @JsonProperty("ntotalestarmny")
    public void setNtotalestarmny(Double value) {
      this.ntotalestarmny = value;
    }

    /** Wire field ntotalestarnum. */
    @JsonProperty("ntotalestarnum")
    private Double ntotalestarnum;

    /**
     * @return ntotalestarnum
     */
    @JsonProperty("ntotalestarnum")
    public Double getNtotalestarnum() {
      return ntotalestarnum;
    }

    /**
     * @param value ntotalestarnum
     */
    @JsonProperty("ntotalestarnum")
    public void setNtotalestarnum(Double value) {
      this.ntotalestarnum = value;
    }

    /** Wire field ntotalinvoicenum. */
    @JsonProperty("ntotalinvoicenum")
    private Double ntotalinvoicenum;

    /**
     * @return ntotalinvoicenum
     */
    @JsonProperty("ntotalinvoicenum")
    public Double getNtotalinvoicenum() {
      return ntotalinvoicenum;
    }

    /**
     * @param value ntotalinvoicenum
     */
    @JsonProperty("ntotalinvoicenum")
    public void setNtotalinvoicenum(Double value) {
      this.ntotalinvoicenum = value;
    }

    /** Wire field ntotalnotoutnum. */
    @JsonProperty("ntotalnotoutnum")
    private Double ntotalnotoutnum;

    /**
     * @return ntotalnotoutnum
     */
    @JsonProperty("ntotalnotoutnum")
    public Double getNtotalnotoutnum() {
      return ntotalnotoutnum;
    }

    /**
     * @param value ntotalnotoutnum
     */
    @JsonProperty("ntotalnotoutnum")
    public void setNtotalnotoutnum(Double value) {
      this.ntotalnotoutnum = value;
    }

    /** Wire field ntotaloutnum. */
    @JsonProperty("ntotaloutnum")
    private Double ntotaloutnum;

    /**
     * @return ntotaloutnum
     */
    @JsonProperty("ntotaloutnum")
    public Double getNtotaloutnum() {
      return ntotaloutnum;
    }

    /**
     * @param value ntotaloutnum
     */
    @JsonProperty("ntotaloutnum")
    public void setNtotaloutnum(Double value) {
      this.ntotaloutnum = value;
    }

    /** Wire field ntotalpaymny. */
    @JsonProperty("ntotalpaymny")
    private Double ntotalpaymny;

    /**
     * @return ntotalpaymny
     */
    @JsonProperty("ntotalpaymny")
    public Double getNtotalpaymny() {
      return ntotalpaymny;
    }

    /**
     * @param value ntotalpaymny
     */
    @JsonProperty("ntotalpaymny")
    public void setNtotalpaymny(Double value) {
      this.ntotalpaymny = value;
    }

    /** Wire field ntotalplonum. */
    @JsonProperty("ntotalplonum")
    private Double ntotalplonum;

    /**
     * @return ntotalplonum
     */
    @JsonProperty("ntotalplonum")
    public Double getNtotalplonum() {
      return ntotalplonum;
    }

    /**
     * @param value ntotalplonum
     */
    @JsonProperty("ntotalplonum")
    public void setNtotalplonum(Double value) {
      this.ntotalplonum = value;
    }

    /** Wire field ntotalreturnnum. */
    @JsonProperty("ntotalreturnnum")
    private Double ntotalreturnnum;

    /**
     * @return ntotalreturnnum
     */
    @JsonProperty("ntotalreturnnum")
    public Double getNtotalreturnnum() {
      return ntotalreturnnum;
    }

    /**
     * @param value ntotalreturnnum
     */
    @JsonProperty("ntotalreturnnum")
    public void setNtotalreturnnum(Double value) {
      this.ntotalreturnnum = value;
    }

    /** Wire field ntotalrushnum. */
    @JsonProperty("ntotalrushnum")
    private Double ntotalrushnum;

    /**
     * @return ntotalrushnum
     */
    @JsonProperty("ntotalrushnum")
    public Double getNtotalrushnum() {
      return ntotalrushnum;
    }

    /**
     * @param value ntotalrushnum
     */
    @JsonProperty("ntotalrushnum")
    public void setNtotalrushnum(Double value) {
      this.ntotalrushnum = value;
    }

    /** Wire field ntotalsendnum. */
    @JsonProperty("ntotalsendnum")
    private Double ntotalsendnum;

    /**
     * @return ntotalsendnum
     */
    @JsonProperty("ntotalsendnum")
    public Double getNtotalsendnum() {
      return ntotalsendnum;
    }

    /**
     * @param value ntotalsendnum
     */
    @JsonProperty("ntotalsendnum")
    public void setNtotalsendnum(Double value) {
      this.ntotalsendnum = value;
    }

    /** Wire field ntotalsignnum. */
    @JsonProperty("ntotalsignnum")
    private Double ntotalsignnum;

    /**
     * @return ntotalsignnum
     */
    @JsonProperty("ntotalsignnum")
    public Double getNtotalsignnum() {
      return ntotalsignnum;
    }

    /**
     * @param value ntotalsignnum
     */
    @JsonProperty("ntotalsignnum")
    public void setNtotalsignnum(Double value) {
      this.ntotalsignnum = value;
    }

    /** Wire field ntotaltradenum. */
    @JsonProperty("ntotaltradenum")
    private Double ntotaltradenum;

    /**
     * @return ntotaltradenum
     */
    @JsonProperty("ntotaltradenum")
    public Double getNtotaltradenum() {
      return ntotaltradenum;
    }

    /**
     * @param value ntotaltradenum
     */
    @JsonProperty("ntotaltradenum")
    public void setNtotaltradenum(Double value) {
      this.ntotaltradenum = value;
    }

    /** Wire field ntranslossnum. */
    @JsonProperty("ntranslossnum")
    private Double ntranslossnum;

    /**
     * @return ntranslossnum
     */
    @JsonProperty("ntranslossnum")
    public Double getNtranslossnum() {
      return ntranslossnum;
    }

    /**
     * @param value ntranslossnum
     */
    @JsonProperty("ntranslossnum")
    public void setNtranslossnum(Double value) {
      this.ntranslossnum = value;
    }

    /** Wire field nvolume. */
    @JsonProperty("nvolume")
    private Double nvolume;

    /**
     * @return nvolume
     */
    @JsonProperty("nvolume")
    public Double getNvolume() {
      return nvolume;
    }

    /**
     * @param value nvolume
     */
    @JsonProperty("nvolume")
    public void setNvolume(Double value) {
      this.nvolume = value;
    }

    /** Wire field nweight. */
    @JsonProperty("nweight")
    private Double nweight;

    /**
     * @return nweight
     */
    @JsonProperty("nweight")
    public Double getNweight() {
      return nweight;
    }

    /**
     * @param value nweight
     */
    @JsonProperty("nweight")
    public void setNweight(Double value) {
      this.nweight = value;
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

    /** Wire field srcbts. */
    @JsonProperty("srcbts")
    private String srcbts;

    /**
     * @return srcbts
     */
    @JsonProperty("srcbts")
    public String getSrcbts() {
      return srcbts;
    }

    /**
     * @param value srcbts
     */
    @JsonProperty("srcbts")
    public void setSrcbts(String value) {
      this.srcbts = value;
    }

    /** Wire field srcorgid. */
    @JsonProperty("srcorgid")
    private String srcorgid;

    /**
     * @return srcorgid
     */
    @JsonProperty("srcorgid")
    public String getSrcorgid() {
      return srcorgid;
    }

    /**
     * @param value srcorgid
     */
    @JsonProperty("srcorgid")
    public void setSrcorgid(String value) {
      this.srcorgid = value;
    }

    /** Wire field srcts. */
    @JsonProperty("srcts")
    private String srcts;

    /**
     * @return srcts
     */
    @JsonProperty("srcts")
    public String getSrcts() {
      return srcts;
    }

    /**
     * @param value srcts
     */
    @JsonProperty("srcts")
    public void setSrcts(String value) {
      this.srcts = value;
    }

    /** Wire field tlastarrangetime. */
    @JsonProperty("tlastarrangetime")
    private String tlastarrangetime;

    /**
     * @return tlastarrangetime
     */
    @JsonProperty("tlastarrangetime")
    public String getTlastarrangetime() {
      return tlastarrangetime;
    }

    /**
     * @param value tlastarrangetime
     */
    @JsonProperty("tlastarrangetime")
    public void setTlastarrangetime(String value) {
      this.tlastarrangetime = value;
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

    /** Wire field vbrevisereason. */
    @JsonProperty("vbrevisereason")
    private String vbrevisereason;

    /**
     * @return vbrevisereason
     */
    @JsonProperty("vbrevisereason")
    public String getVbrevisereason() {
      return vbrevisereason;
    }

    /**
     * @param value vbrevisereason
     */
    @JsonProperty("vbrevisereason")
    public void setVbrevisereason(String value) {
      this.vbrevisereason = value;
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

    /** Wire field vclosereason. */
    @JsonProperty("vclosereason")
    private String vclosereason;

    /**
     * @return vclosereason
     */
    @JsonProperty("vclosereason")
    public String getVclosereason() {
      return vclosereason;
    }

    /**
     * @param value vclosereason
     */
    @JsonProperty("vclosereason")
    public void setVclosereason(String value) {
      this.vclosereason = value;
    }

    /** Wire field vctcode. */
    @JsonProperty("vctcode")
    private String vctcode;

    /**
     * @return vctcode
     */
    @JsonProperty("vctcode")
    public String getVctcode() {
      return vctcode;
    }

    /**
     * @param value vctcode
     */
    @JsonProperty("vctcode")
    public void setVctcode(String value) {
      this.vctcode = value;
    }

    /** Wire field vcttype. */
    @JsonProperty("vcttype")
    private String vcttype;

    /**
     * @return vcttype
     */
    @JsonProperty("vcttype")
    public String getVcttype() {
      return vcttype;
    }

    /**
     * @param value vcttype
     */
    @JsonProperty("vcttype")
    public void setVcttype(String value) {
      this.vcttype = value;
    }

    /** Wire field vcustombillcode. */
    @JsonProperty("vcustombillcode")
    private String vcustombillcode;

    /**
     * @return vcustombillcode
     */
    @JsonProperty("vcustombillcode")
    public String getVcustombillcode() {
      return vcustombillcode;
    }

    /**
     * @param value vcustombillcode
     */
    @JsonProperty("vcustombillcode")
    public void setVcustombillcode(String value) {
      this.vcustombillcode = value;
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

    /** Wire field vfirsttype. */
    @JsonProperty("vfirsttype")
    private String vfirsttype;

    /**
     * @return vfirsttype
     */
    @JsonProperty("vfirsttype")
    public String getVfirsttype() {
      return vfirsttype;
    }

    /**
     * @param value vfirsttype
     */
    @JsonProperty("vfirsttype")
    public void setVfirsttype(String value) {
      this.vfirsttype = value;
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

    /** Wire field vreturnmode. */
    @JsonProperty("vreturnmode")
    private String vreturnmode;

    /**
     * @return vreturnmode
     */
    @JsonProperty("vreturnmode")
    public String getVreturnmode() {
      return vreturnmode;
    }

    /**
     * @param value vreturnmode
     */
    @JsonProperty("vreturnmode")
    public void setVreturnmode(String value) {
      this.vreturnmode = value;
    }

    /** Wire field vrownote. */
    @JsonProperty("vrownote")
    private String vrownote;

    /**
     * @return vrownote
     */
    @JsonProperty("vrownote")
    public String getVrownote() {
      return vrownote;
    }

    /**
     * @param value vrownote
     */
    @JsonProperty("vrownote")
    public void setVrownote(String value) {
      this.vrownote = value;
    }

    /** Wire field vsrccode. */
    @JsonProperty("vsrccode")
    private String vsrccode;

    /**
     * @return vsrccode
     */
    @JsonProperty("vsrccode")
    public String getVsrccode() {
      return vsrccode;
    }

    /**
     * @param value vsrccode
     */
    @JsonProperty("vsrccode")
    public void setVsrccode(String value) {
      this.vsrccode = value;
    }

    /** Wire field vsrcrowno. */
    @JsonProperty("vsrcrowno")
    private String vsrcrowno;

    /**
     * @return vsrcrowno
     */
    @JsonProperty("vsrcrowno")
    public String getVsrcrowno() {
      return vsrcrowno;
    }

    /**
     * @param value vsrcrowno
     */
    @JsonProperty("vsrcrowno")
    public void setVsrcrowno(String value) {
      this.vsrcrowno = value;
    }

    /** Wire field vsrctrantype. */
    @JsonProperty("vsrctrantype")
    private String vsrctrantype;

    /**
     * @return vsrctrantype
     */
    @JsonProperty("vsrctrantype")
    public String getVsrctrantype() {
      return vsrctrantype;
    }

    /**
     * @param value vsrctrantype
     */
    @JsonProperty("vsrctrantype")
    public void setVsrctrantype(String value) {
      this.vsrctrantype = value;
    }

    /** Wire field vsrctype. */
    @JsonProperty("vsrctype")
    private String vsrctype;

    /**
     * @return vsrctype
     */
    @JsonProperty("vsrctype")
    public String getVsrctype() {
      return vsrctype;
    }

    /**
     * @param value vsrctype
     */
    @JsonProperty("vsrctype")
    public void setVsrctype(String value) {
      this.vsrctype = value;
    }

    /** Wire field cmaterialvid. */
    @JsonProperty("cmaterialvid")
    private String cmaterialvid;

    /**
     * @return cmaterialvid
     */
    @JsonProperty("cmaterialvid")
    public String getCmaterialvid() {
      return cmaterialvid;
    }

    /**
     * @param value cmaterialvid
     */
    @JsonProperty("cmaterialvid")
    public void setCmaterialvid(String value) {
      this.cmaterialvid = value;
    }

    /** Wire field nqtunitnum. */
    @JsonProperty("nqtunitnum")
    private BigDecimal nqtunitnum;

    /**
     * @return nqtunitnum
     */
    @JsonProperty("nqtunitnum")
    public BigDecimal getNqtunitnum() {
      return nqtunitnum;
    }

    /**
     * @param value nqtunitnum
     */
    @JsonProperty("nqtunitnum")
    public void setNqtunitnum(BigDecimal value) {
      this.nqtunitnum = value;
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

    /** Wire field barrangedflag. */
    @JsonProperty("barrangedflag")
    private Boolean barrangedflag;

    /**
     * @return barrangedflag
     */
    @JsonProperty("barrangedflag")
    public Boolean getBarrangedflag() {
      return barrangedflag;
    }

    /**
     * @param value barrangedflag
     */
    @JsonProperty("barrangedflag")
    public void setBarrangedflag(Boolean value) {
      this.barrangedflag = value;
    }

    /** Wire field bbarsettleflag. */
    @JsonProperty("bbarsettleflag")
    private Boolean bbarsettleflag;

    /**
     * @return bbarsettleflag
     */
    @JsonProperty("bbarsettleflag")
    public Boolean getBbarsettleflag() {
      return bbarsettleflag;
    }

    /**
     * @param value bbarsettleflag
     */
    @JsonProperty("bbarsettleflag")
    public void setBbarsettleflag(Boolean value) {
      this.bbarsettleflag = value;
    }

    /** Wire field bbcostsettleflag. */
    @JsonProperty("bbcostsettleflag")
    private Boolean bbcostsettleflag;

    /**
     * @return bbcostsettleflag
     */
    @JsonProperty("bbcostsettleflag")
    public Boolean getBbcostsettleflag() {
      return bbcostsettleflag;
    }

    /**
     * @param value bbcostsettleflag
     */
    @JsonProperty("bbcostsettleflag")
    public void setBbcostsettleflag(Boolean value) {
      this.bbcostsettleflag = value;
    }

    /** Wire field bbindflag. */
    @JsonProperty("bbindflag")
    private Boolean bbindflag;

    /**
     * @return bbindflag
     */
    @JsonProperty("bbindflag")
    public Boolean getBbindflag() {
      return bbindflag;
    }

    /**
     * @param value bbindflag
     */
    @JsonProperty("bbindflag")
    public void setBbindflag(Boolean value) {
      this.bbindflag = value;
    }

    /** Wire field bbinvoicendflag. */
    @JsonProperty("bbinvoicendflag")
    private Boolean bbinvoicendflag;

    /**
     * @return bbinvoicendflag
     */
    @JsonProperty("bbinvoicendflag")
    public Boolean getBbinvoicendflag() {
      return bbinvoicendflag;
    }

    /**
     * @param value bbinvoicendflag
     */
    @JsonProperty("bbinvoicendflag")
    public void setBbinvoicendflag(Boolean value) {
      this.bbinvoicendflag = value;
    }

    /** Wire field bboutendflag. */
    @JsonProperty("bboutendflag")
    private Boolean bboutendflag;

    /**
     * @return bboutendflag
     */
    @JsonProperty("bboutendflag")
    public Boolean getBboutendflag() {
      return bboutendflag;
    }

    /**
     * @param value bboutendflag
     */
    @JsonProperty("bboutendflag")
    public void setBboutendflag(Boolean value) {
      this.bboutendflag = value;
    }

    /** Wire field bbsendendflag. */
    @JsonProperty("bbsendendflag")
    private Boolean bbsendendflag;

    /**
     * @return bbsendendflag
     */
    @JsonProperty("bbsendendflag")
    public Boolean getBbsendendflag() {
      return bbsendendflag;
    }

    /**
     * @param value bbsendendflag
     */
    @JsonProperty("bbsendendflag")
    public void setBbsendendflag(Boolean value) {
      this.bbsendendflag = value;
    }

    /** Wire field bbsettleendflag. */
    @JsonProperty("bbsettleendflag")
    private Boolean bbsettleendflag;

    /**
     * @return bbsettleendflag
     */
    @JsonProperty("bbsettleendflag")
    public Boolean getBbsettleendflag() {
      return bbsettleendflag;
    }

    /**
     * @param value bbsettleendflag
     */
    @JsonProperty("bbsettleendflag")
    public void setBbsettleendflag(Boolean value) {
      this.bbsettleendflag = value;
    }

    /** Wire field bdiscountflag. */
    @JsonProperty("bdiscountflag")
    private Boolean bdiscountflag;

    /**
     * @return bdiscountflag
     */
    @JsonProperty("bdiscountflag")
    public Boolean getBdiscountflag() {
      return bdiscountflag;
    }

    /**
     * @param value bdiscountflag
     */
    @JsonProperty("bdiscountflag")
    public void setBdiscountflag(Boolean value) {
      this.bdiscountflag = value;
    }

    /** Wire field bjczxsflag. */
    @JsonProperty("bjczxsflag")
    private Boolean bjczxsflag;

    /**
     * @return bjczxsflag
     */
    @JsonProperty("bjczxsflag")
    public Boolean getBjczxsflag() {
      return bjczxsflag;
    }

    /**
     * @param value bjczxsflag
     */
    @JsonProperty("bjczxsflag")
    public void setBjczxsflag(Boolean value) {
      this.bjczxsflag = value;
    }

    /** Wire field blaborflag. */
    @JsonProperty("blaborflag")
    private Boolean blaborflag;

    /**
     * @return blaborflag
     */
    @JsonProperty("blaborflag")
    public Boolean getBlaborflag() {
      return blaborflag;
    }

    /**
     * @param value blaborflag
     */
    @JsonProperty("blaborflag")
    public void setBlaborflag(Boolean value) {
      this.blaborflag = value;
    }

    /** Wire field blargessflag. */
    @JsonProperty("blargessflag")
    private Boolean blargessflag;

    /**
     * @return blargessflag
     */
    @JsonProperty("blargessflag")
    public Boolean getBlargessflag() {
      return blargessflag;
    }

    /**
     * @param value blargessflag
     */
    @JsonProperty("blargessflag")
    public void setBlargessflag(Boolean value) {
      this.blargessflag = value;
    }

    /** Wire field blrgcashflag. */
    @JsonProperty("blrgcashflag")
    private Boolean blrgcashflag;

    /**
     * @return blrgcashflag
     */
    @JsonProperty("blrgcashflag")
    public Boolean getBlrgcashflag() {
      return blrgcashflag;
    }

    /**
     * @param value blrgcashflag
     */
    @JsonProperty("blrgcashflag")
    public void setBlrgcashflag(Boolean value) {
      this.blrgcashflag = value;
    }

    /** Wire field bprerowcloseflag. */
    @JsonProperty("bprerowcloseflag")
    private Boolean bprerowcloseflag;

    /**
     * @return bprerowcloseflag
     */
    @JsonProperty("bprerowcloseflag")
    public Boolean getBprerowcloseflag() {
      return bprerowcloseflag;
    }

    /**
     * @param value bprerowcloseflag
     */
    @JsonProperty("bprerowcloseflag")
    public void setBprerowcloseflag(Boolean value) {
      this.bprerowcloseflag = value;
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

    /** Wire field carorgid. */
    @JsonProperty("carorgid")
    private String carorgid;

    /**
     * @return carorgid
     */
    @JsonProperty("carorgid")
    public String getCarorgid() {
      return carorgid;
    }

    /**
     * @param value carorgid
     */
    @JsonProperty("carorgid")
    public void setCarorgid(String value) {
      this.carorgid = value;
    }

    /** Wire field carorgvid. */
    @JsonProperty("carorgvid")
    private String carorgvid;

    /**
     * @return carorgvid
     */
    @JsonProperty("carorgvid")
    public String getCarorgvid() {
      return carorgvid;
    }

    /**
     * @param value carorgvid
     */
    @JsonProperty("carorgvid")
    public void setCarorgvid(String value) {
      this.carorgvid = value;
    }

    /** Wire field carrangepersonid. */
    @JsonProperty("carrangepersonid")
    private String carrangepersonid;

    /**
     * @return carrangepersonid
     */
    @JsonProperty("carrangepersonid")
    public String getCarrangepersonid() {
      return carrangepersonid;
    }

    /**
     * @param value carrangepersonid
     */
    @JsonProperty("carrangepersonid")
    public void setCarrangepersonid(String value) {
      this.carrangepersonid = value;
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

    /** Wire field cbindsrcid. */
    @JsonProperty("cbindsrcid")
    private String cbindsrcid;

    /**
     * @return cbindsrcid
     */
    @JsonProperty("cbindsrcid")
    public String getCbindsrcid() {
      return cbindsrcid;
    }

    /**
     * @param value cbindsrcid
     */
    @JsonProperty("cbindsrcid")
    public void setCbindsrcid(String value) {
      this.cbindsrcid = value;
    }

    /** Wire field cbuylargessactid. */
    @JsonProperty("cbuylargessactid")
    private String cbuylargessactid;

    /**
     * @return cbuylargessactid
     */
    @JsonProperty("cbuylargessactid")
    public String getCbuylargessactid() {
      return cbuylargessactid;
    }

    /**
     * @param value cbuylargessactid
     */
    @JsonProperty("cbuylargessactid")
    public void setCbuylargessactid(String value) {
      this.cbuylargessactid = value;
    }

    /** Wire field cbuylargessid. */
    @JsonProperty("cbuylargessid")
    private String cbuylargessid;

    /**
     * @return cbuylargessid
     */
    @JsonProperty("cbuylargessid")
    public String getCbuylargessid() {
      return cbuylargessid;
    }

    /**
     * @param value cbuylargessid
     */
    @JsonProperty("cbuylargessid")
    public void setCbuylargessid(String value) {
      this.cbuylargessid = value;
    }

    /** Wire field f. */
    @JsonProperty("f")
    private String f;

    /**
     * @return f
     */
    @JsonProperty("f")
    public String getF() {
      return f;
    }

    /**
     * @param value f
     */
    @JsonProperty("f")
    public void setF(String value) {
      this.f = value;
    }
  }
}
