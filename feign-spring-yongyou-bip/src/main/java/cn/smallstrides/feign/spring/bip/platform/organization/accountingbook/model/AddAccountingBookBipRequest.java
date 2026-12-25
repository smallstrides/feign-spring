package cn.smallstrides.feign.spring.bip.platform.organization.accountingbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for AddAccountingBookBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AddAccountingBookBipRequest {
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
    /** Wire field pk_relorg. */
    @JsonProperty("pk_relorg")
    private String pk_relorg;

    /**
     * @return pk_relorg
     */
    @JsonProperty("pk_relorg")
    public String getPk_relorg() {
      return pk_relorg;
    }

    /**
     * @param value pk_relorg
     */
    @JsonProperty("pk_relorg")
    public void setPk_relorg(String value) {
      this.pk_relorg = value;
    }

    /** Wire field pk_setofbook. */
    @JsonProperty("pk_setofbook")
    private String pk_setofbook;

    /**
     * @return pk_setofbook
     */
    @JsonProperty("pk_setofbook")
    public String getPk_setofbook() {
      return pk_setofbook;
    }

    /**
     * @param value pk_setofbook
     */
    @JsonProperty("pk_setofbook")
    public void setPk_setofbook(String value) {
      this.pk_setofbook = value;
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

    /** Wire field accounttype. */
    @JsonProperty("accounttype")
    private String accounttype;

    /**
     * @return accounttype
     */
    @JsonProperty("accounttype")
    public String getAccounttype() {
      return accounttype;
    }

    /**
     * @param value accounttype
     */
    @JsonProperty("accounttype")
    public void setAccounttype(String value) {
      this.accounttype = value;
    }
  }
}
