package cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for AddSupplierBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AddSupplierBipRequest {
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

    /** Wire field supprop. */
    @JsonProperty("supprop")
    private String supprop;

    /**
     * @return supprop
     */
    @JsonProperty("supprop")
    public String getSupprop() {
      return supprop;
    }

    /**
     * @param value supprop
     */
    @JsonProperty("supprop")
    public void setSupprop(String value) {
      this.supprop = value;
    }

    /** Wire field pk_supplierclass. */
    @JsonProperty("pk_supplierclass")
    private String pk_supplierclass;

    /**
     * @return pk_supplierclass
     */
    @JsonProperty("pk_supplierclass")
    public String getPk_supplierclass() {
      return pk_supplierclass;
    }

    /**
     * @param value pk_supplierclass
     */
    @JsonProperty("pk_supplierclass")
    public void setPk_supplierclass(String value) {
      this.pk_supplierclass = value;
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

    /** Wire field pk_respdept. */
    @JsonProperty("pk_respdept")
    private String pk_respdept;

    /**
     * @return pk_respdept
     */
    @JsonProperty("pk_respdept")
    public String getPk_respdept() {
      return pk_respdept;
    }

    /**
     * @param value pk_respdept
     */
    @JsonProperty("pk_respdept")
    public void setPk_respdept(String value) {
      this.pk_respdept = value;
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

    /** Wire field creditbound. */
    @JsonProperty("creditbound")
    private String creditbound;

    /**
     * @return creditbound
     */
    @JsonProperty("creditbound")
    public String getCreditbound() {
      return creditbound;
    }

    /**
     * @param value creditbound
     */
    @JsonProperty("creditbound")
    public void setCreditbound(String value) {
      this.creditbound = value;
    }

    /** Wire field makeoutfreezeflag. */
    @JsonProperty("makeoutfreezeflag")
    private String makeoutfreezeflag;

    /**
     * @return makeoutfreezeflag
     */
    @JsonProperty("makeoutfreezeflag")
    public String getMakeoutfreezeflag() {
      return makeoutfreezeflag;
    }

    /**
     * @param value makeoutfreezeflag
     */
    @JsonProperty("makeoutfreezeflag")
    public void setMakeoutfreezeflag(String value) {
      this.makeoutfreezeflag = value;
    }

    /** Wire field grade. */
    @JsonProperty("grade")
    private String grade;

    /**
     * @return grade
     */
    @JsonProperty("grade")
    public String getGrade() {
      return grade;
    }

    /**
     * @param value grade
     */
    @JsonProperty("grade")
    public void setGrade(String value) {
      this.grade = value;
    }

    /** Wire field paypriority. */
    @JsonProperty("paypriority")
    private String paypriority;

    /**
     * @return paypriority
     */
    @JsonProperty("paypriority")
    public String getPaypriority() {
      return paypriority;
    }

    /**
     * @param value paypriority
     */
    @JsonProperty("paypriority")
    public void setPaypriority(String value) {
      this.paypriority = value;
    }

    /** Wire field corcustomer. */
    @JsonProperty("corcustomer")
    private String corcustomer;

    /**
     * @return corcustomer
     */
    @JsonProperty("corcustomer")
    public String getCorcustomer() {
      return corcustomer;
    }

    /**
     * @param value corcustomer
     */
    @JsonProperty("corcustomer")
    public void setCorcustomer(String value) {
      this.corcustomer = value;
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

    /** Wire field suplinkman. */
    @JsonProperty("suplinkman")
    private SupLinkMan suplinkman;

    /**
     * @return suplinkman
     */
    @JsonProperty("suplinkman")
    public SupLinkMan getSuplinkman() {
      return suplinkman;
    }

    /**
     * @param value suplinkman
     */
    @JsonProperty("suplinkman")
    public void setSuplinkman(SupLinkMan value) {
      this.suplinkman = value;
    }

    /** Wire field corpaddress. */
    @JsonProperty("corpaddress")
    private CorpAddress corpaddress;

    /**
     * @return corpaddress
     */
    @JsonProperty("corpaddress")
    public CorpAddress getCorpaddress() {
      return corpaddress;
    }

    /**
     * @param value corpaddress
     */
    @JsonProperty("corpaddress")
    public void setCorpaddress(CorpAddress value) {
      this.corpaddress = value;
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
  }

  /**
   * Wire model for SupLinkMan.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class SupLinkMan {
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
   * Wire model for CorpAddress.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class CorpAddress {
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
   * Wire model for SupFinance.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class SupFinance {}
}
