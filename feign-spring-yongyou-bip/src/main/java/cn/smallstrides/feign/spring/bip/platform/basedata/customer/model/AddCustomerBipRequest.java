package cn.smallstrides.feign.spring.bip.platform.basedata.customer.model;

import cn.smallstrides.feign.spring.bip.platform.model.BillItem;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for AddCustomerBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AddCustomerBipRequest {
  /** Wire field account. */
  @JsonProperty("account")
  private String account;

  /**
   * @return account
   */
  @JsonProperty("account")
  public String getAccount() {
    return account;
  }

  /**
   * @param value account
   */
  @JsonProperty("account")
  public void setAccount(String value) {
    this.account = value;
  }

  /** Wire field groupcode. */
  @JsonProperty("groupcode")
  private String groupcode;

  /**
   * @return groupcode
   */
  @JsonProperty("groupcode")
  public String getGroupcode() {
    return groupcode;
  }

  /**
   * @param value groupcode
   */
  @JsonProperty("groupcode")
  public void setGroupcode(String value) {
    this.groupcode = value;
  }

  /** Wire field billtype. */
  @JsonProperty("billtype")
  private String billtype;

  /**
   * @return billtype
   */
  @JsonProperty("billtype")
  public String getBilltype() {
    return billtype;
  }

  /**
   * @param value billtype
   */
  @JsonProperty("billtype")
  public void setBilltype(String value) {
    this.billtype = value;
  }

  /** Wire field isexchange. */
  @JsonProperty("isexchange")
  private String isexchange;

  /**
   * @return isexchange
   */
  @JsonProperty("isexchange")
  public String getIsexchange() {
    return isexchange;
  }

  /**
   * @param value isexchange
   */
  @JsonProperty("isexchange")
  public void setIsexchange(String value) {
    this.isexchange = value;
  }

  /** Wire field replace. */
  @JsonProperty("replace")
  private String replace;

  /**
   * @return replace
   */
  @JsonProperty("replace")
  public String getReplace() {
    return replace;
  }

  /**
   * @param value replace
   */
  @JsonProperty("replace")
  public void setReplace(String value) {
    this.replace = value;
  }

  /** Wire field sender. */
  @JsonProperty("sender")
  private String sender;

  /**
   * @return sender
   */
  @JsonProperty("sender")
  public String getSender() {
    return sender;
  }

  /**
   * @param value sender
   */
  @JsonProperty("sender")
  public void setSender(String value) {
    this.sender = value;
  }

  /** Wire field bill. */
  @JsonProperty("bill")
  private Bill bill;

  /**
   * @return bill
   */
  @JsonProperty("bill")
  public Bill getBill() {
    return bill;
  }

  /**
   * @param value bill
   */
  @JsonProperty("bill")
  public void setBill(Bill value) {
    this.bill = value;
  }

  /**
   * Wire model for Bill.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Bill {
    /** Wire field billhead. */
    @JsonProperty("billhead")
    private BillHeader billhead;

    /**
     * @return billhead
     */
    @JsonProperty("billhead")
    public BillHeader getBillhead() {
      return billhead;
    }

    /**
     * @param value billhead
     */
    @JsonProperty("billhead")
    public void setBillhead(BillHeader value) {
      this.billhead = value;
    }
  }

  /**
   * Wire model for BillHeader.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class BillHeader {
    /** Wire field finances. */
    @JsonProperty("finances")
    private BillItem<FinancesItem> finances;

    /**
     * @return finances
     */
    @JsonProperty("finances")
    public BillItem<FinancesItem> getFinances() {
      return finances;
    }

    /**
     * @param value finances
     */
    @JsonProperty("finances")
    public void setFinances(BillItem<FinancesItem> value) {
      this.finances = value;
    }

    /** Wire field code. */
    @JsonProperty("code")
    private String code;

    /**
     * @return code
     */
    @JsonProperty("code")
    public String getCode() {
      return code;
    }

    /**
     * @param value code
     */
    @JsonProperty("code")
    public void setCode(String value) {
      this.code = value;
    }

    /** Wire field custprop. */
    @JsonProperty("custprop")
    private String custprop;

    /**
     * @return custprop
     */
    @JsonProperty("custprop")
    public String getCustprop() {
      return custprop;
    }

    /**
     * @param value custprop
     */
    @JsonProperty("custprop")
    public void setCustprop(String value) {
      this.custprop = value;
    }

    /** Wire field custstate. */
    @JsonProperty("custstate")
    private String custstate;

    /**
     * @return custstate
     */
    @JsonProperty("custstate")
    public String getCuststate() {
      return custstate;
    }

    /**
     * @param value custstate
     */
    @JsonProperty("custstate")
    public void setCuststate(String value) {
      this.custstate = value;
    }

    /** Wire field ecotypesincevfive. */
    @JsonProperty("ecotypesincevfive")
    private String ecotypesincevfive;

    /**
     * @return ecotypesincevfive
     */
    @JsonProperty("ecotypesincevfive")
    public String getEcotypesincevfive() {
      return ecotypesincevfive;
    }

    /**
     * @param value ecotypesincevfive
     */
    @JsonProperty("ecotypesincevfive")
    public void setEcotypesincevfive(String value) {
      this.ecotypesincevfive = value;
    }

    /** Wire field email. */
    @JsonProperty("email")
    private String email;

    /**
     * @return email
     */
    @JsonProperty("email")
    public String getEmail() {
      return email;
    }

    /**
     * @param value email
     */
    @JsonProperty("email")
    public void setEmail(String value) {
      this.email = value;
    }

    /** Wire field enablestate. */
    @JsonProperty("enablestate")
    private String enablestate;

    /**
     * @return enablestate
     */
    @JsonProperty("enablestate")
    public String getEnablestate() {
      return enablestate;
    }

    /**
     * @param value enablestate
     */
    @JsonProperty("enablestate")
    public void setEnablestate(String value) {
      this.enablestate = value;
    }

    /** Wire field ename. */
    @JsonProperty("ename")
    private String ename;

    /**
     * @return ename
     */
    @JsonProperty("ename")
    public String getEname() {
      return ename;
    }

    /**
     * @param value ename
     */
    @JsonProperty("ename")
    public void setEname(String value) {
      this.ename = value;
    }

    /** Wire field frozenflag. */
    @JsonProperty("frozenflag")
    private String frozenflag;

    /**
     * @return frozenflag
     */
    @JsonProperty("frozenflag")
    public String getFrozenflag() {
      return frozenflag;
    }

    /**
     * @param value frozenflag
     */
    @JsonProperty("frozenflag")
    public void setFrozenflag(String value) {
      this.frozenflag = value;
    }

    /** Wire field isfreecust. */
    @JsonProperty("isfreecust")
    private String isfreecust;

    /**
     * @return isfreecust
     */
    @JsonProperty("isfreecust")
    public String getIsfreecust() {
      return isfreecust;
    }

    /**
     * @param value isfreecust
     */
    @JsonProperty("isfreecust")
    public void setIsfreecust(String value) {
      this.isfreecust = value;
    }

    /** Wire field isretailstore. */
    @JsonProperty("isretailstore")
    private String isretailstore;

    /**
     * @return isretailstore
     */
    @JsonProperty("isretailstore")
    public String getIsretailstore() {
      return isretailstore;
    }

    /**
     * @param value isretailstore
     */
    @JsonProperty("isretailstore")
    public void setIsretailstore(String value) {
      this.isretailstore = value;
    }

    /** Wire field issupplier. */
    @JsonProperty("issupplier")
    private String issupplier;

    /**
     * @return issupplier
     */
    @JsonProperty("issupplier")
    public String getIssupplier() {
      return issupplier;
    }

    /**
     * @param value issupplier
     */
    @JsonProperty("issupplier")
    public void setIssupplier(String value) {
      this.issupplier = value;
    }

    /** Wire field isvat. */
    @JsonProperty("isvat")
    private String isvat;

    /**
     * @return isvat
     */
    @JsonProperty("isvat")
    public String getIsvat() {
      return isvat;
    }

    /**
     * @param value isvat
     */
    @JsonProperty("isvat")
    public void setIsvat(String value) {
      this.isvat = value;
    }

    /** Wire field legalbody. */
    @JsonProperty("legalbody")
    private String legalbody;

    /**
     * @return legalbody
     */
    @JsonProperty("legalbody")
    public String getLegalbody() {
      return legalbody;
    }

    /**
     * @param value legalbody
     */
    @JsonProperty("legalbody")
    public void setLegalbody(String value) {
      this.legalbody = value;
    }

    /** Wire field memo. */
    @JsonProperty("memo")
    private String memo;

    /**
     * @return memo
     */
    @JsonProperty("memo")
    public String getMemo() {
      return memo;
    }

    /**
     * @param value memo
     */
    @JsonProperty("memo")
    public void setMemo(String value) {
      this.memo = value;
    }

    /** Wire field mnecode. */
    @JsonProperty("mnecode")
    private String mnecode;

    /**
     * @return mnecode
     */
    @JsonProperty("mnecode")
    public String getMnecode() {
      return mnecode;
    }

    /**
     * @param value mnecode
     */
    @JsonProperty("mnecode")
    public void setMnecode(String value) {
      this.mnecode = value;
    }

    /** Wire field name. */
    @JsonProperty("name")
    private String name;

    /**
     * @return name
     */
    @JsonProperty("name")
    public String getName() {
      return name;
    }

    /**
     * @param value name
     */
    @JsonProperty("name")
    public void setName(String value) {
      this.name = value;
    }

    /** Wire field pk_areacl. */
    @JsonProperty("pk_areacl")
    private String pk_areacl;

    /**
     * @return pk_areacl
     */
    @JsonProperty("pk_areacl")
    public String getPk_areacl() {
      return pk_areacl;
    }

    /**
     * @param value pk_areacl
     */
    @JsonProperty("pk_areacl")
    public void setPk_areacl(String value) {
      this.pk_areacl = value;
    }

    /** Wire field pk_billtypecode. */
    @JsonProperty("pk_billtypecode")
    private String pk_billtypecode;

    /**
     * @return pk_billtypecode
     */
    @JsonProperty("pk_billtypecode")
    public String getPk_billtypecode() {
      return pk_billtypecode;
    }

    /**
     * @param value pk_billtypecode
     */
    @JsonProperty("pk_billtypecode")
    public void setPk_billtypecode(String value) {
      this.pk_billtypecode = value;
    }

    /** Wire field pk_country. */
    @JsonProperty("pk_country")
    private String pk_country;

    /**
     * @return pk_country
     */
    @JsonProperty("pk_country")
    public String getPk_country() {
      return pk_country;
    }

    /**
     * @param value pk_country
     */
    @JsonProperty("pk_country")
    public void setPk_country(String value) {
      this.pk_country = value;
    }

    /** Wire field pk_custclass. */
    @JsonProperty("pk_custclass")
    private String pk_custclass;

    /**
     * @return pk_custclass
     */
    @JsonProperty("pk_custclass")
    public String getPk_custclass() {
      return pk_custclass;
    }

    /**
     * @param value pk_custclass
     */
    @JsonProperty("pk_custclass")
    public void setPk_custclass(String value) {
      this.pk_custclass = value;
    }

    /** Wire field pk_customer_main. */
    @JsonProperty("pk_customer_main")
    private String pk_customer_main;

    /**
     * @return pk_customer_main
     */
    @JsonProperty("pk_customer_main")
    public String getPk_customer_main() {
      return pk_customer_main;
    }

    /**
     * @param value pk_customer_main
     */
    @JsonProperty("pk_customer_main")
    public void setPk_customer_main(String value) {
      this.pk_customer_main = value;
    }

    /** Wire field pk_customerpf. */
    @JsonProperty("pk_customerpf")
    private String pk_customerpf;

    /**
     * @return pk_customerpf
     */
    @JsonProperty("pk_customerpf")
    public String getPk_customerpf() {
      return pk_customerpf;
    }

    /**
     * @param value pk_customerpf
     */
    @JsonProperty("pk_customerpf")
    public void setPk_customerpf(String value) {
      this.pk_customerpf = value;
    }

    /** Wire field pk_custtaxes. */
    @JsonProperty("pk_custtaxes")
    private String pk_custtaxes;

    /**
     * @return pk_custtaxes
     */
    @JsonProperty("pk_custtaxes")
    public String getPk_custtaxes() {
      return pk_custtaxes;
    }

    /**
     * @param value pk_custtaxes
     */
    @JsonProperty("pk_custtaxes")
    public void setPk_custtaxes(String value) {
      this.pk_custtaxes = value;
    }

    /** Wire field pk_financeorg. */
    @JsonProperty("pk_financeorg")
    private String pk_financeorg;

    /**
     * @return pk_financeorg
     */
    @JsonProperty("pk_financeorg")
    public String getPk_financeorg() {
      return pk_financeorg;
    }

    /**
     * @param value pk_financeorg
     */
    @JsonProperty("pk_financeorg")
    public void setPk_financeorg(String value) {
      this.pk_financeorg = value;
    }

    /** Wire field pk_format. */
    @JsonProperty("pk_format")
    private String pk_format;

    /**
     * @return pk_format
     */
    @JsonProperty("pk_format")
    public String getPk_format() {
      return pk_format;
    }

    /**
     * @param value pk_format
     */
    @JsonProperty("pk_format")
    public void setPk_format(String value) {
      this.pk_format = value;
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

    /** Wire field pk_timezone. */
    @JsonProperty("pk_timezone")
    private String pk_timezone;

    /**
     * @return pk_timezone
     */
    @JsonProperty("pk_timezone")
    public String getPk_timezone() {
      return pk_timezone;
    }

    /**
     * @param value pk_timezone
     */
    @JsonProperty("pk_timezone")
    public void setPk_timezone(String value) {
      this.pk_timezone = value;
    }

    /** Wire field registerfund. */
    @JsonProperty("registerfund")
    private String registerfund;

    /**
     * @return registerfund
     */
    @JsonProperty("registerfund")
    public String getRegisterfund() {
      return registerfund;
    }

    /**
     * @param value registerfund
     */
    @JsonProperty("registerfund")
    public void setRegisterfund(String value) {
      this.registerfund = value;
    }

    /** Wire field shortname. */
    @JsonProperty("shortname")
    private String shortname;

    /**
     * @return shortname
     */
    @JsonProperty("shortname")
    public String getShortname() {
      return shortname;
    }

    /**
     * @param value shortname
     */
    @JsonProperty("shortname")
    public void setShortname(String value) {
      this.shortname = value;
    }

    /** Wire field taxpayerid. */
    @JsonProperty("taxpayerid")
    private String taxpayerid;

    /**
     * @return taxpayerid
     */
    @JsonProperty("taxpayerid")
    public String getTaxpayerid() {
      return taxpayerid;
    }

    /**
     * @param value taxpayerid
     */
    @JsonProperty("taxpayerid")
    public void setTaxpayerid(String value) {
      this.taxpayerid = value;
    }

    /** Wire field tel1. */
    @JsonProperty("tel1")
    private String tel1;

    /**
     * @return tel1
     */
    @JsonProperty("tel1")
    public String getTel1() {
      return tel1;
    }

    /**
     * @param value tel1
     */
    @JsonProperty("tel1")
    public void setTel1(String value) {
      this.tel1 = value;
    }

    /** Wire field tel2. */
    @JsonProperty("tel2")
    private String tel2;

    /**
     * @return tel2
     */
    @JsonProperty("tel2")
    public String getTel2() {
      return tel2;
    }

    /**
     * @param value tel2
     */
    @JsonProperty("tel2")
    public void setTel2(String value) {
      this.tel2 = value;
    }

    /** Wire field tel3. */
    @JsonProperty("tel3")
    private String tel3;

    /**
     * @return tel3
     */
    @JsonProperty("tel3")
    public String getTel3() {
      return tel3;
    }

    /**
     * @param value tel3
     */
    @JsonProperty("tel3")
    public void setTel3(String value) {
      this.tel3 = value;
    }

    /** Wire field trade. */
    @JsonProperty("trade")
    private String trade;

    /**
     * @return trade
     */
    @JsonProperty("trade")
    public String getTrade() {
      return trade;
    }

    /**
     * @param value trade
     */
    @JsonProperty("trade")
    public void setTrade(String value) {
      this.trade = value;
    }

    /** Wire field custcontacts. */
    @JsonProperty("custcontacts")
    private BillItem<CustContactItem> custcontacts;

    /**
     * @return custcontacts
     */
    @JsonProperty("custcontacts")
    public BillItem<CustContactItem> getCustcontacts() {
      return custcontacts;
    }

    /**
     * @param value custcontacts
     */
    @JsonProperty("custcontacts")
    public void setCustcontacts(BillItem<CustContactItem> value) {
      this.custcontacts = value;
    }

    /** Wire field corpaddressvo. */
    @JsonProperty("corpaddressvo")
    private CorpAddResSvo corpaddressvo;

    /**
     * @return corpaddressvo
     */
    @JsonProperty("corpaddressvo")
    public CorpAddResSvo getCorpaddressvo() {
      return corpaddressvo;
    }

    /**
     * @param value corpaddressvo
     */
    @JsonProperty("corpaddressvo")
    public void setCorpaddressvo(CorpAddResSvo value) {
      this.corpaddressvo = value;
    }

    /** Wire field sales. */
    @JsonProperty("sales")
    private BillItem<SaleItem> sales;

    /**
     * @return sales
     */
    @JsonProperty("sales")
    public BillItem<SaleItem> getSales() {
      return sales;
    }

    /**
     * @param value sales
     */
    @JsonProperty("sales")
    public void setSales(BillItem<SaleItem> value) {
      this.sales = value;
    }

    /** Wire field creditctrls. */
    @JsonProperty("creditctrls")
    private BillItem<CreditCtrlItem> creditctrls;

    /**
     * @return creditctrls
     */
    @JsonProperty("creditctrls")
    public BillItem<CreditCtrlItem> getCreditctrls() {
      return creditctrls;
    }

    /**
     * @param value creditctrls
     */
    @JsonProperty("creditctrls")
    public void setCreditctrls(BillItem<CreditCtrlItem> value) {
      this.creditctrls = value;
    }
  }

  /**
   * Wire model for FinancesItem.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class FinancesItem {
    /** Wire field cooperateflag. */
    @JsonProperty("cooperateflag")
    private String cooperateflag;

    /**
     * @return cooperateflag
     */
    @JsonProperty("cooperateflag")
    public String getCooperateflag() {
      return cooperateflag;
    }

    /**
     * @param value cooperateflag
     */
    @JsonProperty("cooperateflag")
    public void setCooperateflag(String value) {
      this.cooperateflag = value;
    }

    /** Wire field innerctldeferdays. */
    @JsonProperty("innerctldeferdays")
    private String innerctldeferdays;

    /**
     * @return innerctldeferdays
     */
    @JsonProperty("innerctldeferdays")
    public String getInnerctldeferdays() {
      return innerctldeferdays;
    }

    /**
     * @param value innerctldeferdays
     */
    @JsonProperty("innerctldeferdays")
    public void setInnerctldeferdays(String value) {
      this.innerctldeferdays = value;
    }

    /** Wire field ispromtesettlement. */
    @JsonProperty("ispromtesettlement")
    private String ispromtesettlement;

    /**
     * @return ispromtesettlement
     */
    @JsonProperty("ispromtesettlement")
    public String getIspromtesettlement() {
      return ispromtesettlement;
    }

    /**
     * @param value ispromtesettlement
     */
    @JsonProperty("ispromtesettlement")
    public void setIspromtesettlement(String value) {
      this.ispromtesettlement = value;
    }

    /** Wire field pk_currtype1. */
    @JsonProperty("pk_currtype1")
    private String pk_currtype1;

    /**
     * @return pk_currtype1
     */
    @JsonProperty("pk_currtype1")
    public String getPk_currtype1() {
      return pk_currtype1;
    }

    /**
     * @param value pk_currtype1
     */
    @JsonProperty("pk_currtype1")
    public void setPk_currtype1(String value) {
      this.pk_currtype1 = value;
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

    /** Wire field pk_respdept1. */
    @JsonProperty("pk_respdept1")
    private String pk_respdept1;

    /**
     * @return pk_respdept1
     */
    @JsonProperty("pk_respdept1")
    public String getPk_respdept1() {
      return pk_respdept1;
    }

    /**
     * @param value pk_respdept1
     */
    @JsonProperty("pk_respdept1")
    public void setPk_respdept1(String value) {
      this.pk_respdept1 = value;
    }

    /** Wire field pk_resppsn1. */
    @JsonProperty("pk_resppsn1")
    private String pk_resppsn1;

    /**
     * @return pk_resppsn1
     */
    @JsonProperty("pk_resppsn1")
    public String getPk_resppsn1() {
      return pk_resppsn1;
    }

    /**
     * @param value pk_resppsn1
     */
    @JsonProperty("pk_resppsn1")
    public void setPk_resppsn1(String value) {
      this.pk_resppsn1 = value;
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
  }

  /**
   * Wire model for CustContactItem.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class CustContactItem {
    /** Wire field address. */
    @JsonProperty("address")
    private String address;

    /**
     * @return address
     */
    @JsonProperty("address")
    public String getAddress() {
      return address;
    }

    /**
     * @param value address
     */
    @JsonProperty("address")
    public void setAddress(String value) {
      this.address = value;
    }

    /** Wire field anniversary. */
    @JsonProperty("anniversary")
    private String anniversary;

    /**
     * @return anniversary
     */
    @JsonProperty("anniversary")
    public String getAnniversary() {
      return anniversary;
    }

    /**
     * @param value anniversary
     */
    @JsonProperty("anniversary")
    public void setAnniversary(String value) {
      this.anniversary = value;
    }

    /** Wire field birthday. */
    @JsonProperty("birthday")
    private String birthday;

    /**
     * @return birthday
     */
    @JsonProperty("birthday")
    public String getBirthday() {
      return birthday;
    }

    /**
     * @param value birthday
     */
    @JsonProperty("birthday")
    public void setBirthday(String value) {
      this.birthday = value;
    }

    /** Wire field cell. */
    @JsonProperty("cell")
    private String cell;

    /**
     * @return cell
     */
    @JsonProperty("cell")
    public String getCell() {
      return cell;
    }

    /**
     * @param value cell
     */
    @JsonProperty("cell")
    public void setCell(String value) {
      this.cell = value;
    }

    /** Wire field code. */
    @JsonProperty("code")
    private String code;

    /**
     * @return code
     */
    @JsonProperty("code")
    public String getCode() {
      return code;
    }

    /**
     * @param value code
     */
    @JsonProperty("code")
    public void setCode(String value) {
      this.code = value;
    }

    /** Wire field email. */
    @JsonProperty("email")
    private String email;

    /**
     * @return email
     */
    @JsonProperty("email")
    public String getEmail() {
      return email;
    }

    /**
     * @param value email
     */
    @JsonProperty("email")
    public void setEmail(String value) {
      this.email = value;
    }

    /** Wire field fax. */
    @JsonProperty("fax")
    private String fax;

    /**
     * @return fax
     */
    @JsonProperty("fax")
    public String getFax() {
      return fax;
    }

    /**
     * @param value fax
     */
    @JsonProperty("fax")
    public void setFax(String value) {
      this.fax = value;
    }

    /** Wire field isdefault. */
    @JsonProperty("isdefault")
    private String isdefault;

    /**
     * @return isdefault
     */
    @JsonProperty("isdefault")
    public String getIsdefault() {
      return isdefault;
    }

    /**
     * @param value isdefault
     */
    @JsonProperty("isdefault")
    public void setIsdefault(String value) {
      this.isdefault = value;
    }

    /** Wire field memo. */
    @JsonProperty("memo")
    private String memo;

    /**
     * @return memo
     */
    @JsonProperty("memo")
    public String getMemo() {
      return memo;
    }

    /**
     * @param value memo
     */
    @JsonProperty("memo")
    public void setMemo(String value) {
      this.memo = value;
    }

    /** Wire field name. */
    @JsonProperty("name")
    private String name;

    /**
     * @return name
     */
    @JsonProperty("name")
    public String getName() {
      return name;
    }

    /**
     * @param value name
     */
    @JsonProperty("name")
    public void setName(String value) {
      this.name = value;
    }

    /** Wire field name2. */
    @JsonProperty("name2")
    private String name2;

    /**
     * @return name2
     */
    @JsonProperty("name2")
    public String getName2() {
      return name2;
    }

    /**
     * @param value name2
     */
    @JsonProperty("name2")
    public void setName2(String value) {
      this.name2 = value;
    }

    /** Wire field name3. */
    @JsonProperty("name3")
    private String name3;

    /**
     * @return name3
     */
    @JsonProperty("name3")
    public String getName3() {
      return name3;
    }

    /**
     * @param value name3
     */
    @JsonProperty("name3")
    public void setName3(String value) {
      this.name3 = value;
    }

    /** Wire field phone. */
    @JsonProperty("phone")
    private String phone;

    /**
     * @return phone
     */
    @JsonProperty("phone")
    public String getPhone() {
      return phone;
    }

    /**
     * @param value phone
     */
    @JsonProperty("phone")
    public void setPhone(String value) {
      this.phone = value;
    }

    /** Wire field postcode. */
    @JsonProperty("postcode")
    private String postcode;

    /**
     * @return postcode
     */
    @JsonProperty("postcode")
    public String getPostcode() {
      return postcode;
    }

    /**
     * @param value postcode
     */
    @JsonProperty("postcode")
    public void setPostcode(String value) {
      this.postcode = value;
    }

    /** Wire field sex. */
    @JsonProperty("sex")
    private String sex;

    /**
     * @return sex
     */
    @JsonProperty("sex")
    public String getSex() {
      return sex;
    }

    /**
     * @param value sex
     */
    @JsonProperty("sex")
    public void setSex(String value) {
      this.sex = value;
    }

    /** Wire field vjob. */
    @JsonProperty("vjob")
    private String vjob;

    /**
     * @return vjob
     */
    @JsonProperty("vjob")
    public String getVjob() {
      return vjob;
    }

    /**
     * @param value vjob
     */
    @JsonProperty("vjob")
    public void setVjob(String value) {
      this.vjob = value;
    }

    /** Wire field webaddress. */
    @JsonProperty("webaddress")
    private String webaddress;

    /**
     * @return webaddress
     */
    @JsonProperty("webaddress")
    public String getWebaddress() {
      return webaddress;
    }

    /**
     * @param value webaddress
     */
    @JsonProperty("webaddress")
    public void setWebaddress(String value) {
      this.webaddress = value;
    }
  }

  /**
   * Wire model for CorpAddResSvo.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class CorpAddResSvo {
    /** Wire field city. */
    @JsonProperty("city")
    private String city;

    /**
     * @return city
     */
    @JsonProperty("city")
    public String getCity() {
      return city;
    }

    /**
     * @param value city
     */
    @JsonProperty("city")
    public void setCity(String value) {
      this.city = value;
    }

    /** Wire field code. */
    @JsonProperty("code")
    private String code;

    /**
     * @return code
     */
    @JsonProperty("code")
    public String getCode() {
      return code;
    }

    /**
     * @param value code
     */
    @JsonProperty("code")
    public void setCode(String value) {
      this.code = value;
    }

    /** Wire field country. */
    @JsonProperty("country")
    private String country;

    /**
     * @return country
     */
    @JsonProperty("country")
    public String getCountry() {
      return country;
    }

    /**
     * @param value country
     */
    @JsonProperty("country")
    public void setCountry(String value) {
      this.country = value;
    }

    /** Wire field detailinfo. */
    @JsonProperty("detailinfo")
    private String detailinfo;

    /**
     * @return detailinfo
     */
    @JsonProperty("detailinfo")
    public String getDetailinfo() {
      return detailinfo;
    }

    /**
     * @param value detailinfo
     */
    @JsonProperty("detailinfo")
    public void setDetailinfo(String value) {
      this.detailinfo = value;
    }

    /** Wire field postcode. */
    @JsonProperty("postcode")
    private String postcode;

    /**
     * @return postcode
     */
    @JsonProperty("postcode")
    public String getPostcode() {
      return postcode;
    }

    /**
     * @param value postcode
     */
    @JsonProperty("postcode")
    public void setPostcode(String value) {
      this.postcode = value;
    }

    /** Wire field province. */
    @JsonProperty("province")
    private String province;

    /**
     * @return province
     */
    @JsonProperty("province")
    public String getProvince() {
      return province;
    }

    /**
     * @param value province
     */
    @JsonProperty("province")
    public void setProvince(String value) {
      this.province = value;
    }

    /** Wire field vsection. */
    @JsonProperty("vsection")
    private String vsection;

    /**
     * @return vsection
     */
    @JsonProperty("vsection")
    public String getVsection() {
      return vsection;
    }

    /**
     * @param value vsection
     */
    @JsonProperty("vsection")
    public void setVsection(String value) {
      this.vsection = value;
    }
  }

  /**
   * Wire model for SaleItem.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class SaleItem {
    /** Wire field billingcust. */
    @JsonProperty("billingcust")
    private String billingcust;

    /**
     * @return billingcust
     */
    @JsonProperty("billingcust")
    public String getBillingcust() {
      return billingcust;
    }

    /**
     * @param value billingcust
     */
    @JsonProperty("billingcust")
    public void setBillingcust(String value) {
      this.billingcust = value;
    }

    /** Wire field channel. */
    @JsonProperty("channel")
    private String channel;

    /**
     * @return channel
     */
    @JsonProperty("channel")
    public String getChannel() {
      return channel;
    }

    /**
     * @param value channel
     */
    @JsonProperty("channel")
    public void setChannel(String value) {
      this.channel = value;
    }

    /** Wire field currencydefault. */
    @JsonProperty("currencydefault")
    private String currencydefault;

    /**
     * @return currencydefault
     */
    @JsonProperty("currencydefault")
    public String getCurrencydefault() {
      return currencydefault;
    }

    /**
     * @param value currencydefault
     */
    @JsonProperty("currencydefault")
    public void setCurrencydefault(String value) {
      this.currencydefault = value;
    }

    /** Wire field discountrate. */
    @JsonProperty("discountrate")
    private String discountrate;

    /**
     * @return discountrate
     */
    @JsonProperty("discountrate")
    public String getDiscountrate() {
      return discountrate;
    }

    /**
     * @param value discountrate
     */
    @JsonProperty("discountrate")
    public void setDiscountrate(String value) {
      this.discountrate = value;
    }

    /** Wire field issuecust. */
    @JsonProperty("issuecust")
    private String issuecust;

    /**
     * @return issuecust
     */
    @JsonProperty("issuecust")
    public String getIssuecust() {
      return issuecust;
    }

    /**
     * @param value issuecust
     */
    @JsonProperty("issuecust")
    public void setIssuecust(String value) {
      this.issuecust = value;
    }

    /** Wire field ordertypedefault. */
    @JsonProperty("ordertypedefault")
    private String ordertypedefault;

    /**
     * @return ordertypedefault
     */
    @JsonProperty("ordertypedefault")
    public String getOrdertypedefault() {
      return ordertypedefault;
    }

    /**
     * @param value ordertypedefault
     */
    @JsonProperty("ordertypedefault")
    public void setOrdertypedefault(String value) {
      this.ordertypedefault = value;
    }

    /** Wire field paytermdefault. */
    @JsonProperty("paytermdefault")
    private String paytermdefault;

    /**
     * @return paytermdefault
     */
    @JsonProperty("paytermdefault")
    public String getPaytermdefault() {
      return paytermdefault;
    }

    /**
     * @param value paytermdefault
     */
    @JsonProperty("paytermdefault")
    public void setPaytermdefault(String value) {
      this.paytermdefault = value;
    }

    /** Wire field pk_custsaleclass. */
    @JsonProperty("pk_custsaleclass")
    private String pk_custsaleclass;

    /**
     * @return pk_custsaleclass
     */
    @JsonProperty("pk_custsaleclass")
    public String getPk_custsaleclass() {
      return pk_custsaleclass;
    }

    /**
     * @param value pk_custsaleclass
     */
    @JsonProperty("pk_custsaleclass")
    public void setPk_custsaleclass(String value) {
      this.pk_custsaleclass = value;
    }

    /** Wire field pk_financeorg. */
    @JsonProperty("pk_financeorg")
    private String pk_financeorg;

    /**
     * @return pk_financeorg
     */
    @JsonProperty("pk_financeorg")
    public String getPk_financeorg() {
      return pk_financeorg;
    }

    /**
     * @param value pk_financeorg
     */
    @JsonProperty("pk_financeorg")
    public void setPk_financeorg(String value) {
      this.pk_financeorg = value;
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

    /** Wire field pk_liabilitycenter. */
    @JsonProperty("pk_liabilitycenter")
    private String pk_liabilitycenter;

    /**
     * @return pk_liabilitycenter
     */
    @JsonProperty("pk_liabilitycenter")
    public String getPk_liabilitycenter() {
      return pk_liabilitycenter;
    }

    /**
     * @param value pk_liabilitycenter
     */
    @JsonProperty("pk_liabilitycenter")
    public void setPk_liabilitycenter(String value) {
      this.pk_liabilitycenter = value;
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

    /** Wire field pk_paycust. */
    @JsonProperty("pk_paycust")
    private String pk_paycust;

    /**
     * @return pk_paycust
     */
    @JsonProperty("pk_paycust")
    public String getPk_paycust() {
      return pk_paycust;
    }

    /**
     * @param value pk_paycust
     */
    @JsonProperty("pk_paycust")
    public void setPk_paycust(String value) {
      this.pk_paycust = value;
    }

    /** Wire field pk_receiveorg. */
    @JsonProperty("pk_receiveorg")
    private String pk_receiveorg;

    /**
     * @return pk_receiveorg
     */
    @JsonProperty("pk_receiveorg")
    public String getPk_receiveorg() {
      return pk_receiveorg;
    }

    /**
     * @param value pk_receiveorg
     */
    @JsonProperty("pk_receiveorg")
    public void setPk_receiveorg(String value) {
      this.pk_receiveorg = value;
    }

    /** Wire field pk_tradeterm. */
    @JsonProperty("pk_tradeterm")
    private String pk_tradeterm;

    /**
     * @return pk_tradeterm
     */
    @JsonProperty("pk_tradeterm")
    public String getPk_tradeterm() {
      return pk_tradeterm;
    }

    /**
     * @param value pk_tradeterm
     */
    @JsonProperty("pk_tradeterm")
    public void setPk_tradeterm(String value) {
      this.pk_tradeterm = value;
    }

    /** Wire field prepaidratio. */
    @JsonProperty("prepaidratio")
    private String prepaidratio;

    /**
     * @return prepaidratio
     */
    @JsonProperty("prepaidratio")
    public String getPrepaidratio() {
      return prepaidratio;
    }

    /**
     * @param value prepaidratio
     */
    @JsonProperty("prepaidratio")
    public void setPrepaidratio(String value) {
      this.prepaidratio = value;
    }

    /** Wire field respdept. */
    @JsonProperty("respdept")
    private String respdept;

    /**
     * @return respdept
     */
    @JsonProperty("respdept")
    public String getRespdept() {
      return respdept;
    }

    /**
     * @param value respdept
     */
    @JsonProperty("respdept")
    public void setRespdept(String value) {
      this.respdept = value;
    }

    /** Wire field respperson. */
    @JsonProperty("respperson")
    private String respperson;

    /**
     * @return respperson
     */
    @JsonProperty("respperson")
    public String getRespperson() {
      return respperson;
    }

    /**
     * @param value respperson
     */
    @JsonProperty("respperson")
    public void setRespperson(String value) {
      this.respperson = value;
    }

    /** Wire field shippingtype. */
    @JsonProperty("shippingtype")
    private String shippingtype;

    /**
     * @return shippingtype
     */
    @JsonProperty("shippingtype")
    public String getShippingtype() {
      return shippingtype;
    }

    /**
     * @param value shippingtype
     */
    @JsonProperty("shippingtype")
    public void setShippingtype(String value) {
      this.shippingtype = value;
    }

    /** Wire field stockpriceratio. */
    @JsonProperty("stockpriceratio")
    private String stockpriceratio;

    /**
     * @return stockpriceratio
     */
    @JsonProperty("stockpriceratio")
    public String getStockpriceratio() {
      return stockpriceratio;
    }

    /**
     * @param value stockpriceratio
     */
    @JsonProperty("stockpriceratio")
    public void setStockpriceratio(String value) {
      this.stockpriceratio = value;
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
  }

  /**
   * Wire model for CreditCtrlItem.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class CreditCtrlItem {
    /** Wire field acclimitcontrol. */
    @JsonProperty("acclimitcontrol")
    private String acclimitcontrol;

    /**
     * @return acclimitcontrol
     */
    @JsonProperty("acclimitcontrol")
    public String getAcclimitcontrol() {
      return acclimitcontrol;
    }

    /**
     * @param value acclimitcontrol
     */
    @JsonProperty("acclimitcontrol")
    public void setAcclimitcontrol(String value) {
      this.acclimitcontrol = value;
    }

    /** Wire field creditlevel. */
    @JsonProperty("creditlevel")
    private String creditlevel;

    /**
     * @return creditlevel
     */
    @JsonProperty("creditlevel")
    public String getCreditlevel() {
      return creditlevel;
    }

    /**
     * @param value creditlevel
     */
    @JsonProperty("creditlevel")
    public void setCreditlevel(String value) {
      this.creditlevel = value;
    }

    /** Wire field freeofacclmtcheck. */
    @JsonProperty("freeofacclmtcheck")
    private String freeofacclmtcheck;

    /**
     * @return freeofacclmtcheck
     */
    @JsonProperty("freeofacclmtcheck")
    public String getFreeofacclmtcheck() {
      return freeofacclmtcheck;
    }

    /**
     * @param value freeofacclmtcheck
     */
    @JsonProperty("freeofacclmtcheck")
    public void setFreeofacclmtcheck(String value) {
      this.freeofacclmtcheck = value;
    }

    /** Wire field freeofcremnycheck. */
    @JsonProperty("freeofcremnycheck")
    private String freeofcremnycheck;

    /**
     * @return freeofcremnycheck
     */
    @JsonProperty("freeofcremnycheck")
    public String getFreeofcremnycheck() {
      return freeofcremnycheck;
    }

    /**
     * @param value freeofcremnycheck
     */
    @JsonProperty("freeofcremnycheck")
    public void setFreeofcremnycheck(String value) {
      this.freeofcremnycheck = value;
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
  }
}
