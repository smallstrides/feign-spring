package cn.smallstrides.feign.spring.bip.platform.basedata.warehouse.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for AddStoreDocBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AddStoreDocBipRequest {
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
    /** Wire field isatpaffected. */
    @JsonProperty("isatpaffected")
    private String isatpaffected;

    /**
     * @return isatpaffected
     */
    @JsonProperty("isatpaffected")
    public String getIsatpaffected() {
      return isatpaffected;
    }

    /**
     * @param value isatpaffected
     */
    @JsonProperty("isatpaffected")
    public void setIsatpaffected(String value) {
      this.isatpaffected = value;
    }

    /** Wire field iscalculatedinvcost. */
    @JsonProperty("iscalculatedinvcost")
    private String iscalculatedinvcost;

    /**
     * @return iscalculatedinvcost
     */
    @JsonProperty("iscalculatedinvcost")
    public String getIscalculatedinvcost() {
      return iscalculatedinvcost;
    }

    /**
     * @param value iscalculatedinvcost
     */
    @JsonProperty("iscalculatedinvcost")
    public void setIscalculatedinvcost(String value) {
      this.iscalculatedinvcost = value;
    }

    /** Wire field iscommissionout. */
    @JsonProperty("iscommissionout")
    private String iscommissionout;

    /**
     * @return iscommissionout
     */
    @JsonProperty("iscommissionout")
    public String getIscommissionout() {
      return iscommissionout;
    }

    /**
     * @param value iscommissionout
     */
    @JsonProperty("iscommissionout")
    public void setIscommissionout(String value) {
      this.iscommissionout = value;
    }

    /** Wire field isdirectstore. */
    @JsonProperty("isdirectstore")
    private String isdirectstore;

    /**
     * @return isdirectstore
     */
    @JsonProperty("isdirectstore")
    public String getIsdirectstore() {
      return isdirectstore;
    }

    /**
     * @param value isdirectstore
     */
    @JsonProperty("isdirectstore")
    public void setIsdirectstore(String value) {
      this.isdirectstore = value;
    }

    /** Wire field iskptaxstore. */
    @JsonProperty("iskptaxstore")
    private String iskptaxstore;

    /**
     * @return iskptaxstore
     */
    @JsonProperty("iskptaxstore")
    public String getIskptaxstore() {
      return iskptaxstore;
    }

    /**
     * @param value iskptaxstore
     */
    @JsonProperty("iskptaxstore")
    public void setIskptaxstore(String value) {
      this.iskptaxstore = value;
    }

    /** Wire field isobligate. */
    @JsonProperty("isobligate")
    private String isobligate;

    /**
     * @return isobligate
     */
    @JsonProperty("isobligate")
    public String getIsobligate() {
      return isobligate;
    }

    /**
     * @param value isobligate
     */
    @JsonProperty("isobligate")
    public void setIsobligate(String value) {
      this.isobligate = value;
    }

    /** Wire field isretail. */
    @JsonProperty("isretail")
    private String isretail;

    /**
     * @return isretail
     */
    @JsonProperty("isretail")
    public String getIsretail() {
      return isretail;
    }

    /**
     * @param value isretail
     */
    @JsonProperty("isretail")
    public void setIsretail(String value) {
      this.isretail = value;
    }

    /** Wire field isstoreontheway. */
    @JsonProperty("isstoreontheway")
    private String isstoreontheway;

    /**
     * @return isstoreontheway
     */
    @JsonProperty("isstoreontheway")
    public String getIsstoreontheway() {
      return isstoreontheway;
    }

    /**
     * @param value isstoreontheway
     */
    @JsonProperty("isstoreontheway")
    public void setIsstoreontheway(String value) {
      this.isstoreontheway = value;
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

    /** Wire field mrpflag. */
    @JsonProperty("mrpflag")
    private String mrpflag;

    /**
     * @return mrpflag
     */
    @JsonProperty("mrpflag")
    public String getMrpflag() {
      return mrpflag;
    }

    /**
     * @param value mrpflag
     */
    @JsonProperty("mrpflag")
    public void setMrpflag(String value) {
      this.mrpflag = value;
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

    /** Wire field operatesupplier. */
    @JsonProperty("operatesupplier")
    private String operatesupplier;

    /**
     * @return operatesupplier
     */
    @JsonProperty("operatesupplier")
    public String getOperatesupplier() {
      return operatesupplier;
    }

    /**
     * @param value operatesupplier
     */
    @JsonProperty("operatesupplier")
    public void setOperatesupplier(String value) {
      this.operatesupplier = value;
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

    /** Wire field principalcode. */
    @JsonProperty("principalcode")
    private String principalcode;

    /**
     * @return principalcode
     */
    @JsonProperty("principalcode")
    public String getPrincipalcode() {
      return principalcode;
    }

    /**
     * @param value principalcode
     */
    @JsonProperty("principalcode")
    public void setPrincipalcode(String value) {
      this.principalcode = value;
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
}
