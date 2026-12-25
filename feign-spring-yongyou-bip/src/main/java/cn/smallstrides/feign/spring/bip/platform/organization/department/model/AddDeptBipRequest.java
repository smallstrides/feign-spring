package cn.smallstrides.feign.spring.bip.platform.organization.department.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for AddDeptBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AddDeptBipRequest {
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
  }
}
