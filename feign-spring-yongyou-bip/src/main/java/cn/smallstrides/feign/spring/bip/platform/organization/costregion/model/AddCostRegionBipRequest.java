package cn.smallstrides.feign.spring.bip.platform.organization.costregion.model;

import cn.smallstrides.feign.spring.bip.platform.model.BillItem;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for AddCostRegionBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AddCostRegionBipRequest {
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

    /** Wire field layertype. */
    @JsonProperty("layertype")
    private String layertype;

    /**
     * @return layertype
     */
    @JsonProperty("layertype")
    public String getLayertype() {
      return layertype;
    }

    /**
     * @param value layertype
     */
    @JsonProperty("layertype")
    public void setLayertype(String value) {
      this.layertype = value;
    }

    /** Wire field type. */
    @JsonProperty("type")
    private String type;

    /**
     * @return type
     */
    @JsonProperty("type")
    public String getType() {
      return type;
    }

    /**
     * @param value type
     */
    @JsonProperty("type")
    public void setType(String value) {
      this.type = value;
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

    /** Wire field relstockorgs. */
    @JsonProperty("relstockorgs")
    private RelStockOrgs relstockorgs;

    /**
     * @return relstockorgs
     */
    @JsonProperty("relstockorgs")
    public RelStockOrgs getRelstockorgs() {
      return relstockorgs;
    }

    /**
     * @param value relstockorgs
     */
    @JsonProperty("relstockorgs")
    public void setRelstockorgs(RelStockOrgs value) {
      this.relstockorgs = value;
    }

    /** Wire field relstockstorages. */
    @JsonProperty("relstockstorages")
    private BillItem<RelStockStorages> relstockstorages;

    /**
     * @return relstockstorages
     */
    @JsonProperty("relstockstorages")
    public BillItem<RelStockStorages> getRelstockstorages() {
      return relstockstorages;
    }

    /**
     * @param value relstockstorages
     */
    @JsonProperty("relstockstorages")
    public void setRelstockstorages(BillItem<RelStockStorages> value) {
      this.relstockstorages = value;
    }
  }

  /**
   * Wire model for RelStockOrgs.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class RelStockOrgs {
    /** Wire field pk_rel. */
    @JsonProperty("pk_rel")
    private String pk_rel;

    /**
     * @return pk_rel
     */
    @JsonProperty("pk_rel")
    public String getPk_rel() {
      return pk_rel;
    }

    /**
     * @param value pk_rel
     */
    @JsonProperty("pk_rel")
    public void setPk_rel(String value) {
      this.pk_rel = value;
    }

    /** Wire field pk_stockorg. */
    @JsonProperty("pk_stockorg")
    private String pk_stockorg;

    /**
     * @return pk_stockorg
     */
    @JsonProperty("pk_stockorg")
    public String getPk_stockorg() {
      return pk_stockorg;
    }

    /**
     * @param value pk_stockorg
     */
    @JsonProperty("pk_stockorg")
    public void setPk_stockorg(String value) {
      this.pk_stockorg = value;
    }
  }

  /**
   * Wire model for RelStockStorages.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class RelStockStorages {
    /** Wire field pk_rel. */
    @JsonProperty("pk_rel")
    private String pk_rel;

    /**
     * @return pk_rel
     */
    @JsonProperty("pk_rel")
    public String getPk_rel() {
      return pk_rel;
    }

    /**
     * @param value pk_rel
     */
    @JsonProperty("pk_rel")
    public void setPk_rel(String value) {
      this.pk_rel = value;
    }

    /** Wire field pk_stockorg. */
    @JsonProperty("pk_stockorg")
    private String pk_stockorg;

    /**
     * @return pk_stockorg
     */
    @JsonProperty("pk_stockorg")
    public String getPk_stockorg() {
      return pk_stockorg;
    }

    /**
     * @param value pk_stockorg
     */
    @JsonProperty("pk_stockorg")
    public void setPk_stockorg(String value) {
      this.pk_stockorg = value;
    }

    /** Wire field pk_storage. */
    @JsonProperty("pk_storage")
    private String pk_storage;

    /**
     * @return pk_storage
     */
    @JsonProperty("pk_storage")
    public String getPk_storage() {
      return pk_storage;
    }

    /**
     * @param value pk_storage
     */
    @JsonProperty("pk_storage")
    public void setPk_storage(String value) {
      this.pk_storage = value;
    }
  }
}
