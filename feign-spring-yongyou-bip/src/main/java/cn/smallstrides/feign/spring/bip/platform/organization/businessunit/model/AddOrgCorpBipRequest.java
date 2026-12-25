package cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for AddOrgCorpBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AddOrgCorpBipRequest {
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

  /** Wire field roottag. */
  @JsonProperty("roottag")
  private String roottag;

  /**
   * @return roottag
   */
  @JsonProperty("roottag")
  public String getRoottag() {
    return roottag;
  }

  /**
   * @param value roottag
   */
  @JsonProperty("roottag")
  public void setRoottag(String value) {
    this.roottag = value;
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

  /** Wire field orgcode. */
  @JsonProperty("orgcode")
  private String orgcode;

  /**
   * @return orgcode
   */
  @JsonProperty("orgcode")
  public String getOrgcode() {
    return orgcode;
  }

  /**
   * @param value orgcode
   */
  @JsonProperty("orgcode")
  public void setOrgcode(String value) {
    this.orgcode = value;
  }

  /** Wire field id. */
  @JsonProperty("id")
  private String id;

  /**
   * @return id
   */
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  /**
   * @param value id
   */
  @JsonProperty("id")
  public void setId(String value) {
    this.id = value;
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
    /** Wire field id. */
    @JsonProperty("id")
    private String id;

    /**
     * @return id
     */
    @JsonProperty("id")
    public String getId() {
      return id;
    }

    /**
     * @param value id
     */
    @JsonProperty("id")
    public void setId(String value) {
      this.id = value;
    }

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
    /** Wire field financeorg. */
    @JsonProperty("financeorg")
    private FinanceOrg financeorg;

    /**
     * @return financeorg
     */
    @JsonProperty("financeorg")
    public FinanceOrg getFinanceorg() {
      return financeorg;
    }

    /**
     * @param value financeorg
     */
    @JsonProperty("financeorg")
    public void setFinanceorg(FinanceOrg value) {
      this.financeorg = value;
    }

    /** Wire field adminorg. */
    @JsonProperty("adminorg")
    private Adminorg adminorg;

    /**
     * @return adminorg
     */
    @JsonProperty("adminorg")
    public Adminorg getAdminorg() {
      return adminorg;
    }

    /**
     * @param value adminorg
     */
    @JsonProperty("adminorg")
    public void setAdminorg(Adminorg value) {
      this.adminorg = value;
    }

    /** Wire field address. */
    @JsonProperty("address")
    private Address address;

    /**
     * @return address
     */
    @JsonProperty("address")
    public Address getAddress() {
      return address;
    }

    /**
     * @param value address
     */
    @JsonProperty("address")
    public void setAddress(Address value) {
      this.address = value;
    }

    /** Wire field orgvo. */
    @JsonProperty("orgvo")
    private Orgvo orgvo;

    /**
     * @return orgvo
     */
    @JsonProperty("orgvo")
    public Orgvo getOrgvo() {
      return orgvo;
    }

    /**
     * @param value orgvo
     */
    @JsonProperty("orgvo")
    public void setOrgvo(Orgvo value) {
      this.orgvo = value;
    }

    /** Wire field corp. */
    @JsonProperty("corp")
    private Corp corp;

    /**
     * @return corp
     */
    @JsonProperty("corp")
    public Corp getCorp() {
      return corp;
    }

    /**
     * @param value corp
     */
    @JsonProperty("corp")
    public void setCorp(Corp value) {
      this.corp = value;
    }

    /** Wire field stockorg. */
    @JsonProperty("stockorg")
    private StockOrg stockorg;

    /**
     * @return stockorg
     */
    @JsonProperty("stockorg")
    public StockOrg getStockorg() {
      return stockorg;
    }

    /**
     * @param value stockorg
     */
    @JsonProperty("stockorg")
    public void setStockorg(StockOrg value) {
      this.stockorg = value;
    }

    /** Wire field salesorg. */
    @JsonProperty("salesorg")
    private SalesOrg salesorg;

    /**
     * @return salesorg
     */
    @JsonProperty("salesorg")
    public SalesOrg getSalesorg() {
      return salesorg;
    }

    /**
     * @param value salesorg
     */
    @JsonProperty("salesorg")
    public void setSalesorg(SalesOrg value) {
      this.salesorg = value;
    }

    /** Wire field purchaseorg. */
    @JsonProperty("purchaseorg")
    private PurchaseOrg purchaseorg;

    /**
     * @return purchaseorg
     */
    @JsonProperty("purchaseorg")
    public PurchaseOrg getPurchaseorg() {
      return purchaseorg;
    }

    /**
     * @param value purchaseorg
     */
    @JsonProperty("purchaseorg")
    public void setPurchaseorg(PurchaseOrg value) {
      this.purchaseorg = value;
    }

    /** Wire field fundorg. */
    @JsonProperty("fundorg")
    private FundOrg fundorg;

    /**
     * @return fundorg
     */
    @JsonProperty("fundorg")
    public FundOrg getFundorg() {
      return fundorg;
    }

    /**
     * @param value fundorg
     */
    @JsonProperty("fundorg")
    public void setFundorg(FundOrg value) {
      this.fundorg = value;
    }

    /** Wire field trafficorg. */
    @JsonProperty("trafficorg")
    private TrafficOrg trafficorg;

    /**
     * @return trafficorg
     */
    @JsonProperty("trafficorg")
    public TrafficOrg getTrafficorg() {
      return trafficorg;
    }

    /**
     * @param value trafficorg
     */
    @JsonProperty("trafficorg")
    public void setTrafficorg(TrafficOrg value) {
      this.trafficorg = value;
    }
  }

  /**
   * Wire model for Adminorg.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Adminorg {
    /** Wire field pk_fatherorg. */
    @JsonProperty("pk_fatherorg")
    private String pk_fatherorg;

    /**
     * @return pk_fatherorg
     */
    @JsonProperty("pk_fatherorg")
    public String getPk_fatherorg() {
      return pk_fatherorg;
    }

    /**
     * @param value pk_fatherorg
     */
    @JsonProperty("pk_fatherorg")
    public void setPk_fatherorg(String value) {
      this.pk_fatherorg = value;
    }
  }

  /**
   * Wire model for Address.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Address {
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
  }

  /**
   * Wire model for Orgvo.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Orgvo {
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

    /** Wire field countryzone. */
    @JsonProperty("countryzone")
    private String countryzone;

    /**
     * @return countryzone
     */
    @JsonProperty("countryzone")
    public String getCountryzone() {
      return countryzone;
    }

    /**
     * @param value countryzone
     */
    @JsonProperty("countryzone")
    public void setCountryzone(String value) {
      this.countryzone = value;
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

    /** Wire field ncindustry. */
    @JsonProperty("ncindustry")
    private String ncindustry;

    /**
     * @return ncindustry
     */
    @JsonProperty("ncindustry")
    public String getNcindustry() {
      return ncindustry;
    }

    /**
     * @param value ncindustry
     */
    @JsonProperty("ncindustry")
    public void setNcindustry(String value) {
      this.ncindustry = value;
    }

    /** Wire field pk_fatherorg. */
    @JsonProperty("pk_fatherorg")
    private String pk_fatherorg;

    /**
     * @return pk_fatherorg
     */
    @JsonProperty("pk_fatherorg")
    public String getPk_fatherorg() {
      return pk_fatherorg;
    }

    /**
     * @param value pk_fatherorg
     */
    @JsonProperty("pk_fatherorg")
    public void setPk_fatherorg(String value) {
      this.pk_fatherorg = value;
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

    /** Wire field principal. */
    @JsonProperty("principal")
    private String principal;

    /**
     * @return principal
     */
    @JsonProperty("principal")
    public String getPrincipal() {
      return principal;
    }

    /**
     * @param value principal
     */
    @JsonProperty("principal")
    public void setPrincipal(String value) {
      this.principal = value;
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

    /** Wire field tel. */
    @JsonProperty("tel")
    private String tel;

    /**
     * @return tel
     */
    @JsonProperty("tel")
    public String getTel() {
      return tel;
    }

    /**
     * @param value tel
     */
    @JsonProperty("tel")
    public void setTel(String value) {
      this.tel = value;
    }

    /** Wire field pk_accperiodscheme. */
    @JsonProperty("pk_accperiodscheme")
    private String pk_accperiodscheme;

    /**
     * @return pk_accperiodscheme
     */
    @JsonProperty("pk_accperiodscheme")
    public String getPk_accperiodscheme() {
      return pk_accperiodscheme;
    }

    /**
     * @param value pk_accperiodscheme
     */
    @JsonProperty("pk_accperiodscheme")
    public void setPk_accperiodscheme(String value) {
      this.pk_accperiodscheme = value;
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

    /** Wire field pk_exratescheme. */
    @JsonProperty("pk_exratescheme")
    private String pk_exratescheme;

    /**
     * @return pk_exratescheme
     */
    @JsonProperty("pk_exratescheme")
    public String getPk_exratescheme() {
      return pk_exratescheme;
    }

    /**
     * @param value pk_exratescheme
     */
    @JsonProperty("pk_exratescheme")
    public void setPk_exratescheme(String value) {
      this.pk_exratescheme = value;
    }
  }

  /**
   * Wire model for Corp.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Corp {
    /** Wire field email3. */
    @JsonProperty("email3")
    private String email3;

    /**
     * @return email3
     */
    @JsonProperty("email3")
    public String getEmail3() {
      return email3;
    }

    /**
     * @param value email3
     */
    @JsonProperty("email3")
    public void setEmail3(String value) {
      this.email3 = value;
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

    /** Wire field enddate. */
    @JsonProperty("enddate")
    private String enddate;

    /**
     * @return enddate
     */
    @JsonProperty("enddate")
    public String getEnddate() {
      return enddate;
    }

    /**
     * @param value enddate
     */
    @JsonProperty("enddate")
    public void setEnddate(String value) {
      this.enddate = value;
    }

    /** Wire field fax1. */
    @JsonProperty("fax1")
    private String fax1;

    /**
     * @return fax1
     */
    @JsonProperty("fax1")
    public String getFax1() {
      return fax1;
    }

    /**
     * @param value fax1
     */
    @JsonProperty("fax1")
    public void setFax1(String value) {
      this.fax1 = value;
    }

    /** Wire field fax2. */
    @JsonProperty("fax2")
    private String fax2;

    /**
     * @return fax2
     */
    @JsonProperty("fax2")
    public String getFax2() {
      return fax2;
    }

    /**
     * @param value fax2
     */
    @JsonProperty("fax2")
    public void setFax2(String value) {
      this.fax2 = value;
    }

    /** Wire field idnumber. */
    @JsonProperty("idnumber")
    private String idnumber;

    /**
     * @return idnumber
     */
    @JsonProperty("idnumber")
    public String getIdnumber() {
      return idnumber;
    }

    /**
     * @param value idnumber
     */
    @JsonProperty("idnumber")
    public void setIdnumber(String value) {
      this.idnumber = value;
    }

    /** Wire field industry. */
    @JsonProperty("industry")
    private String industry;

    /**
     * @return industry
     */
    @JsonProperty("industry")
    public String getIndustry() {
      return industry;
    }

    /**
     * @param value industry
     */
    @JsonProperty("industry")
    public void setIndustry(String value) {
      this.industry = value;
    }

    /** Wire field innercode. */
    @JsonProperty("innercode")
    private String innercode;

    /**
     * @return innercode
     */
    @JsonProperty("innercode")
    public String getInnercode() {
      return innercode;
    }

    /**
     * @param value innercode
     */
    @JsonProperty("innercode")
    public void setInnercode(String value) {
      this.innercode = value;
    }

    /** Wire field isgroupcorp. */
    @JsonProperty("isgroupcorp")
    private String isgroupcorp;

    /**
     * @return isgroupcorp
     */
    @JsonProperty("isgroupcorp")
    public String getIsgroupcorp() {
      return isgroupcorp;
    }

    /**
     * @param value isgroupcorp
     */
    @JsonProperty("isgroupcorp")
    public void setIsgroupcorp(String value) {
      this.isgroupcorp = value;
    }

    /** Wire field legalbodycode. */
    @JsonProperty("legalbodycode")
    private String legalbodycode;

    /**
     * @return legalbodycode
     */
    @JsonProperty("legalbodycode")
    public String getLegalbodycode() {
      return legalbodycode;
    }

    /**
     * @param value legalbodycode
     */
    @JsonProperty("legalbodycode")
    public void setLegalbodycode(String value) {
      this.legalbodycode = value;
    }

    /** Wire field linkman1. */
    @JsonProperty("linkman1")
    private String linkman1;

    /**
     * @return linkman1
     */
    @JsonProperty("linkman1")
    public String getLinkman1() {
      return linkman1;
    }

    /**
     * @param value linkman1
     */
    @JsonProperty("linkman1")
    public void setLinkman1(String value) {
      this.linkman1 = value;
    }

    /** Wire field linkman2. */
    @JsonProperty("linkman2")
    private String linkman2;

    /**
     * @return linkman2
     */
    @JsonProperty("linkman2")
    public String getLinkman2() {
      return linkman2;
    }

    /**
     * @param value linkman2
     */
    @JsonProperty("linkman2")
    public void setLinkman2(String value) {
      this.linkman2 = value;
    }

    /** Wire field linkman3. */
    @JsonProperty("linkman3")
    private String linkman3;

    /**
     * @return linkman3
     */
    @JsonProperty("linkman3")
    public String getLinkman3() {
      return linkman3;
    }

    /**
     * @param value linkman3
     */
    @JsonProperty("linkman3")
    public void setLinkman3(String value) {
      this.linkman3 = value;
    }

    /** Wire field maxinnercode. */
    @JsonProperty("maxinnercode")
    private String maxinnercode;

    /**
     * @return maxinnercode
     */
    @JsonProperty("maxinnercode")
    public String getMaxinnercode() {
      return maxinnercode;
    }

    /**
     * @param value maxinnercode
     */
    @JsonProperty("maxinnercode")
    public void setMaxinnercode(String value) {
      this.maxinnercode = value;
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

    /** Wire field ownersharerate. */
    @JsonProperty("ownersharerate")
    private String ownersharerate;

    /**
     * @return ownersharerate
     */
    @JsonProperty("ownersharerate")
    public String getOwnersharerate() {
      return ownersharerate;
    }

    /**
     * @param value ownersharerate
     */
    @JsonProperty("ownersharerate")
    public void setOwnersharerate(String value) {
      this.ownersharerate = value;
    }

    /** Wire field phone1. */
    @JsonProperty("phone1")
    private String phone1;

    /**
     * @return phone1
     */
    @JsonProperty("phone1")
    public String getPhone1() {
      return phone1;
    }

    /**
     * @param value phone1
     */
    @JsonProperty("phone1")
    public void setPhone1(String value) {
      this.phone1 = value;
    }

    /** Wire field phone2. */
    @JsonProperty("phone2")
    private String phone2;

    /**
     * @return phone2
     */
    @JsonProperty("phone2")
    public String getPhone2() {
      return phone2;
    }

    /**
     * @param value phone2
     */
    @JsonProperty("phone2")
    public void setPhone2(String value) {
      this.phone2 = value;
    }

    /** Wire field phone3. */
    @JsonProperty("phone3")
    private String phone3;

    /**
     * @return phone3
     */
    @JsonProperty("phone3")
    public String getPhone3() {
      return phone3;
    }

    /**
     * @param value phone3
     */
    @JsonProperty("phone3")
    public void setPhone3(String value) {
      this.phone3 = value;
    }

    /** Wire field pk_corpkind. */
    @JsonProperty("pk_corpkind")
    private String pk_corpkind;

    /**
     * @return pk_corpkind
     */
    @JsonProperty("pk_corpkind")
    public String getPk_corpkind() {
      return pk_corpkind;
    }

    /**
     * @param value pk_corpkind
     */
    @JsonProperty("pk_corpkind")
    public void setPk_corpkind(String value) {
      this.pk_corpkind = value;
    }

    /** Wire field pk_fatherorg. */
    @JsonProperty("pk_fatherorg")
    private String pk_fatherorg;

    /**
     * @return pk_fatherorg
     */
    @JsonProperty("pk_fatherorg")
    public String getPk_fatherorg() {
      return pk_fatherorg;
    }

    /**
     * @param value pk_fatherorg
     */
    @JsonProperty("pk_fatherorg")
    public void setPk_fatherorg(String value) {
      this.pk_fatherorg = value;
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

    /** Wire field pk_vid. */
    @JsonProperty("pk_vid")
    private String pk_vid;

    /**
     * @return pk_vid
     */
    @JsonProperty("pk_vid")
    public String getPk_vid() {
      return pk_vid;
    }

    /**
     * @param value pk_vid
     */
    @JsonProperty("pk_vid")
    public void setPk_vid(String value) {
      this.pk_vid = value;
    }

    /** Wire field postaddr. */
    @JsonProperty("postaddr")
    private String postaddr;

    /**
     * @return postaddr
     */
    @JsonProperty("postaddr")
    public String getPostaddr() {
      return postaddr;
    }

    /**
     * @param value postaddr
     */
    @JsonProperty("postaddr")
    public void setPostaddr(String value) {
      this.postaddr = value;
    }

    /** Wire field regcapital. */
    @JsonProperty("regcapital")
    private String regcapital;

    /**
     * @return regcapital
     */
    @JsonProperty("regcapital")
    public String getRegcapital() {
      return regcapital;
    }

    /**
     * @param value regcapital
     */
    @JsonProperty("regcapital")
    public void setRegcapital(String value) {
      this.regcapital = value;
    }

    /** Wire field region. */
    @JsonProperty("region")
    private String region;

    /**
     * @return region
     */
    @JsonProperty("region")
    public String getRegion() {
      return region;
    }

    /**
     * @param value region
     */
    @JsonProperty("region")
    public void setRegion(String value) {
      this.region = value;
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

    /** Wire field taxpayertype. */
    @JsonProperty("taxpayertype")
    private String taxpayertype;

    /**
     * @return taxpayertype
     */
    @JsonProperty("taxpayertype")
    public String getTaxpayertype() {
      return taxpayertype;
    }

    /**
     * @param value taxpayertype
     */
    @JsonProperty("taxpayertype")
    public void setTaxpayertype(String value) {
      this.taxpayertype = value;
    }

    /** Wire field unitdistinction. */
    @JsonProperty("unitdistinction")
    private String unitdistinction;

    /**
     * @return unitdistinction
     */
    @JsonProperty("unitdistinction")
    public String getUnitdistinction() {
      return unitdistinction;
    }

    /**
     * @param value unitdistinction
     */
    @JsonProperty("unitdistinction")
    public void setUnitdistinction(String value) {
      this.unitdistinction = value;
    }

    /** Wire field url. */
    @JsonProperty("url")
    private String url;

    /**
     * @return url
     */
    @JsonProperty("url")
    public String getUrl() {
      return url;
    }

    /**
     * @param value url
     */
    @JsonProperty("url")
    public void setUrl(String value) {
      this.url = value;
    }

    /** Wire field venddate. */
    @JsonProperty("venddate")
    private String venddate;

    /**
     * @return venddate
     */
    @JsonProperty("venddate")
    public String getVenddate() {
      return venddate;
    }

    /**
     * @param value venddate
     */
    @JsonProperty("venddate")
    public void setVenddate(String value) {
      this.venddate = value;
    }

    /** Wire field vname. */
    @JsonProperty("vname")
    private String vname;

    /**
     * @return vname
     */
    @JsonProperty("vname")
    public String getVname() {
      return vname;
    }

    /**
     * @param value vname
     */
    @JsonProperty("vname")
    public void setVname(String value) {
      this.vname = value;
    }

    /** Wire field vno. */
    @JsonProperty("vno")
    private String vno;

    /**
     * @return vno
     */
    @JsonProperty("vno")
    public String getVno() {
      return vno;
    }

    /**
     * @param value vno
     */
    @JsonProperty("vno")
    public void setVno(String value) {
      this.vno = value;
    }

    /** Wire field vstartdate. */
    @JsonProperty("vstartdate")
    private String vstartdate;

    /**
     * @return vstartdate
     */
    @JsonProperty("vstartdate")
    public String getVstartdate() {
      return vstartdate;
    }

    /**
     * @param value vstartdate
     */
    @JsonProperty("vstartdate")
    public void setVstartdate(String value) {
      this.vstartdate = value;
    }

    /** Wire field zipcode. */
    @JsonProperty("zipcode")
    private String zipcode;

    /**
     * @return zipcode
     */
    @JsonProperty("zipcode")
    public String getZipcode() {
      return zipcode;
    }

    /**
     * @param value zipcode
     */
    @JsonProperty("zipcode")
    public void setZipcode(String value) {
      this.zipcode = value;
    }

    /** Wire field begindate. */
    @JsonProperty("begindate")
    private String begindate;

    /**
     * @return begindate
     */
    @JsonProperty("begindate")
    public String getBegindate() {
      return begindate;
    }

    /**
     * @param value begindate
     */
    @JsonProperty("begindate")
    public void setBegindate(String value) {
      this.begindate = value;
    }

    /** Wire field briefintro. */
    @JsonProperty("briefintro")
    private String briefintro;

    /**
     * @return briefintro
     */
    @JsonProperty("briefintro")
    public String getBriefintro() {
      return briefintro;
    }

    /**
     * @param value briefintro
     */
    @JsonProperty("briefintro")
    public void setBriefintro(String value) {
      this.briefintro = value;
    }

    /** Wire field chargedeptcode. */
    @JsonProperty("chargedeptcode")
    private String chargedeptcode;

    /**
     * @return chargedeptcode
     */
    @JsonProperty("chargedeptcode")
    public String getChargedeptcode() {
      return chargedeptcode;
    }

    /**
     * @param value chargedeptcode
     */
    @JsonProperty("chargedeptcode")
    public void setChargedeptcode(String value) {
      this.chargedeptcode = value;
    }

    /** Wire field chargedeptname. */
    @JsonProperty("chargedeptname")
    private String chargedeptname;

    /**
     * @return chargedeptname
     */
    @JsonProperty("chargedeptname")
    public String getChargedeptname() {
      return chargedeptname;
    }

    /**
     * @param value chargedeptname
     */
    @JsonProperty("chargedeptname")
    public void setChargedeptname(String value) {
      this.chargedeptname = value;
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

    /** Wire field corptype. */
    @JsonProperty("corptype")
    private String corptype;

    /**
     * @return corptype
     */
    @JsonProperty("corptype")
    public String getCorptype() {
      return corptype;
    }

    /**
     * @param value corptype
     */
    @JsonProperty("corptype")
    public void setCorptype(String value) {
      this.corptype = value;
    }

    /** Wire field createdate. */
    @JsonProperty("createdate")
    private String createdate;

    /**
     * @return createdate
     */
    @JsonProperty("createdate")
    public String getCreatedate() {
      return createdate;
    }

    /**
     * @param value createdate
     */
    @JsonProperty("createdate")
    public void setCreatedate(String value) {
      this.createdate = value;
    }

    /** Wire field disorder. */
    @JsonProperty("disorder")
    private String disorder;

    /**
     * @return disorder
     */
    @JsonProperty("disorder")
    public String getDisorder() {
      return disorder;
    }

    /**
     * @param value disorder
     */
    @JsonProperty("disorder")
    public void setDisorder(String value) {
      this.disorder = value;
    }

    /** Wire field ecotype. */
    @JsonProperty("ecotype")
    private String ecotype;

    /**
     * @return ecotype
     */
    @JsonProperty("ecotype")
    public String getEcotype() {
      return ecotype;
    }

    /**
     * @param value ecotype
     */
    @JsonProperty("ecotype")
    public void setEcotype(String value) {
      this.ecotype = value;
    }

    /** Wire field email1. */
    @JsonProperty("email1")
    private String email1;

    /**
     * @return email1
     */
    @JsonProperty("email1")
    public String getEmail1() {
      return email1;
    }

    /**
     * @param value email1
     */
    @JsonProperty("email1")
    public void setEmail1(String value) {
      this.email1 = value;
    }

    /** Wire field email2. */
    @JsonProperty("email2")
    private String email2;

    /**
     * @return email2
     */
    @JsonProperty("email2")
    public String getEmail2() {
      return email2;
    }

    /**
     * @param value email2
     */
    @JsonProperty("email2")
    public void setEmail2(String value) {
      this.email2 = value;
    }
  }

  /**
   * Wire model for StockOrg.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class StockOrg {
    /** Wire field isfactory. */
    @JsonProperty("isfactory")
    private String isfactory;

    /**
     * @return isfactory
     */
    @JsonProperty("isfactory")
    public String getIsfactory() {
      return isfactory;
    }

    /**
     * @param value isfactory
     */
    @JsonProperty("isfactory")
    public void setIsfactory(String value) {
      this.isfactory = value;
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
  }

  /**
   * Wire model for SalesOrg.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class SalesOrg {
    /** Wire field pk_fatherorg. */
    @JsonProperty("pk_fatherorg")
    private String pk_fatherorg;

    /**
     * @return pk_fatherorg
     */
    @JsonProperty("pk_fatherorg")
    public String getPk_fatherorg() {
      return pk_fatherorg;
    }

    /**
     * @param value pk_fatherorg
     */
    @JsonProperty("pk_fatherorg")
    public void setPk_fatherorg(String value) {
      this.pk_fatherorg = value;
    }
  }

  /**
   * Wire model for PurchaseOrg.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PurchaseOrg {
    /** Wire field isbidding. */
    @JsonProperty("isbidding")
    private String isbidding;

    /**
     * @return isbidding
     */
    @JsonProperty("isbidding")
    public String getIsbidding() {
      return isbidding;
    }

    /**
     * @param value isbidding
     */
    @JsonProperty("isbidding")
    public void setIsbidding(String value) {
      this.isbidding = value;
    }
  }

  /**
   * Wire model for FundOrg.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class FundOrg {
    /** Wire field pk_fatherorg. */
    @JsonProperty("pk_fatherorg")
    private String pk_fatherorg;

    /**
     * @return pk_fatherorg
     */
    @JsonProperty("pk_fatherorg")
    public String getPk_fatherorg() {
      return pk_fatherorg;
    }

    /**
     * @param value pk_fatherorg
     */
    @JsonProperty("pk_fatherorg")
    public void setPk_fatherorg(String value) {
      this.pk_fatherorg = value;
    }

    /** Wire field isfinancecorp. */
    @JsonProperty("isfinancecorp")
    private String isfinancecorp;

    /**
     * @return isfinancecorp
     */
    @JsonProperty("isfinancecorp")
    public String getIsfinancecorp() {
      return isfinancecorp;
    }

    /**
     * @param value isfinancecorp
     */
    @JsonProperty("isfinancecorp")
    public void setIsfinancecorp(String value) {
      this.isfinancecorp = value;
    }

    /** Wire field issettlecenter. */
    @JsonProperty("issettlecenter")
    private String issettlecenter;

    /**
     * @return issettlecenter
     */
    @JsonProperty("issettlecenter")
    public String getIssettlecenter() {
      return issettlecenter;
    }

    /**
     * @param value issettlecenter
     */
    @JsonProperty("issettlecenter")
    public void setIssettlecenter(String value) {
      this.issettlecenter = value;
    }
  }

  /**
   * Wire model for TrafficOrg.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class TrafficOrg {
    /** Wire field balancetype. */
    @JsonProperty("balancetype")
    private String balancetype;

    /**
     * @return balancetype
     */
    @JsonProperty("balancetype")
    public String getBalancetype() {
      return balancetype;
    }

    /**
     * @param value balancetype
     */
    @JsonProperty("balancetype")
    public void setBalancetype(String value) {
      this.balancetype = value;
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

    /** Wire field sendflag. */
    @JsonProperty("sendflag")
    private String sendflag;

    /**
     * @return sendflag
     */
    @JsonProperty("sendflag")
    public String getSendflag() {
      return sendflag;
    }

    /**
     * @param value sendflag
     */
    @JsonProperty("sendflag")
    public void setSendflag(String value) {
      this.sendflag = value;
    }

    /** Wire field pk_area. */
    @JsonProperty("pk_area")
    private String pk_area;

    /**
     * @return pk_area
     */
    @JsonProperty("pk_area")
    public String getPk_area() {
      return pk_area;
    }

    /**
     * @param value pk_area
     */
    @JsonProperty("pk_area")
    public void setPk_area(String value) {
      this.pk_area = value;
    }

    /** Wire field pk_liacenter. */
    @JsonProperty("pk_liacenter")
    private String pk_liacenter;

    /**
     * @return pk_liacenter
     */
    @JsonProperty("pk_liacenter")
    public String getPk_liacenter() {
      return pk_liacenter;
    }

    /**
     * @param value pk_liacenter
     */
    @JsonProperty("pk_liacenter")
    public void setPk_liacenter(String value) {
      this.pk_liacenter = value;
    }

    /** Wire field consignunit. */
    @JsonProperty("consignunit")
    private String consignunit;

    /**
     * @return consignunit
     */
    @JsonProperty("consignunit")
    public String getConsignunit() {
      return consignunit;
    }

    /**
     * @param value consignunit
     */
    @JsonProperty("consignunit")
    public void setConsignunit(String value) {
      this.consignunit = value;
    }
  }

  /**
   * Wire model for FinanceOrg.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class FinanceOrg {
    /** Wire field pk_costregion. */
    @JsonProperty("pk_costregion")
    private String pk_costregion;

    /**
     * @return pk_costregion
     */
    @JsonProperty("pk_costregion")
    public String getPk_costregion() {
      return pk_costregion;
    }

    /**
     * @param value pk_costregion
     */
    @JsonProperty("pk_costregion")
    public void setPk_costregion(String value) {
      this.pk_costregion = value;
    }
  }
}
