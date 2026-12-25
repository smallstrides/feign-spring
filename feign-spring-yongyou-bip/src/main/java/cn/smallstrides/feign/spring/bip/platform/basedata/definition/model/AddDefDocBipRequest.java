package cn.smallstrides.feign.spring.bip.platform.basedata.definition.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for AddDefDocBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AddDefDocBipRequest {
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

    /** Wire field pid. */
    @JsonProperty("pid")
    private String pid;

    /**
     * @return pid
     */
    @JsonProperty("pid")
    public String getPid() {
      return pid;
    }

    /**
     * @param value pid
     */
    @JsonProperty("pid")
    public void setPid(String value) {
      this.pid = value;
    }

    /** Wire field pk_defdoclist. */
    @JsonProperty("pk_defdoclist")
    private String pk_defdoclist;

    /**
     * @return pk_defdoclist
     */
    @JsonProperty("pk_defdoclist")
    public String getPk_defdoclist() {
      return pk_defdoclist;
    }

    /**
     * @param value pk_defdoclist
     */
    @JsonProperty("pk_defdoclist")
    public void setPk_defdoclist(String value) {
      this.pk_defdoclist = value;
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
  }
}
