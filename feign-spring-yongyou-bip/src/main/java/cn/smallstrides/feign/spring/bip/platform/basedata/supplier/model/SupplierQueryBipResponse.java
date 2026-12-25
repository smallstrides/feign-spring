package cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model;

import cn.smallstrides.feign.spring.bip.BipResponseMetadata;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Wire model for SupplierQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplierQueryBipResponse extends BipResponseMetadata {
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

  /** Wire field dr. */
  @JsonProperty("dr")
  private String dr;

  /**
   * @return dr
   */
  @JsonProperty("dr")
  public String getDr() {
    return dr;
  }

  /**
   * @param value dr
   */
  @JsonProperty("dr")
  public void setDr(String value) {
    this.dr = value;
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

  /** Wire field supstate. */
  @JsonProperty("supstate")
  private String supstate;

  /**
   * @return supstate
   */
  @JsonProperty("supstate")
  public String getSupstate() {
    return supstate;
  }

  /**
   * @param value supstate
   */
  @JsonProperty("supstate")
  public void setSupstate(String value) {
    this.supstate = value;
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

  /** Wire field innerprofitcenter. */
  @JsonProperty("innerprofitcenter")
  private String innerprofitcenter;

  /**
   * @return innerprofitcenter
   */
  @JsonProperty("innerprofitcenter")
  public String getInnerprofitcenter() {
    return innerprofitcenter;
  }

  /**
   * @param value innerprofitcenter
   */
  @JsonProperty("innerprofitcenter")
  public void setInnerprofitcenter(String value) {
    this.innerprofitcenter = value;
  }

  /** Wire field isoutcheck. */
  @JsonProperty("isoutcheck")
  private String isoutcheck;

  /**
   * @return isoutcheck
   */
  @JsonProperty("isoutcheck")
  public String getIsoutcheck() {
    return isoutcheck;
  }

  /**
   * @param value isoutcheck
   */
  @JsonProperty("isoutcheck")
  public void setIsoutcheck(String value) {
    this.isoutcheck = value;
  }

  /** Wire field ismobilecoopertive. */
  @JsonProperty("ismobilecoopertive")
  private String ismobilecoopertive;

  /**
   * @return ismobilecoopertive
   */
  @JsonProperty("ismobilecoopertive")
  public String getIsmobilecoopertive() {
    return ismobilecoopertive;
  }

  /**
   * @param value ismobilecoopertive
   */
  @JsonProperty("ismobilecoopertive")
  public void setIsmobilecoopertive(String value) {
    this.ismobilecoopertive = value;
  }

  /** Wire field iscarrier. */
  @JsonProperty("iscarrier")
  private String iscarrier;

  /**
   * @return iscarrier
   */
  @JsonProperty("iscarrier")
  public String getIscarrier() {
    return iscarrier;
  }

  /**
   * @param value iscarrier
   */
  @JsonProperty("iscarrier")
  public void setIscarrier(String value) {
    this.iscarrier = value;
  }

  /** Wire field iscustomer. */
  @JsonProperty("iscustomer")
  private String iscustomer;

  /**
   * @return iscustomer
   */
  @JsonProperty("iscustomer")
  public String getIscustomer() {
    return iscustomer;
  }

  /**
   * @param value iscustomer
   */
  @JsonProperty("iscustomer")
  public void setIscustomer(String value) {
    this.iscustomer = value;
  }

  /** Wire field blacklist. */
  @JsonProperty("blacklist")
  private String blacklist;

  /**
   * @return blacklist
   */
  @JsonProperty("blacklist")
  public String getBlacklist() {
    return blacklist;
  }

  /**
   * @param value blacklist
   */
  @JsonProperty("blacklist")
  public void setBlacklist(String value) {
    this.blacklist = value;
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

  /** Wire field pk_country. */
  @JsonProperty("pk_country")
  private JsonNode pk_country;

  /**
   * @return pk_country
   */
  @JsonProperty("pk_country")
  public JsonNode getPk_country() {
    return pk_country;
  }

  /**
   * @param value pk_country
   */
  @JsonProperty("pk_country")
  public void setPk_country(JsonNode value) {
    this.pk_country = value;
  }

  /** Wire field pk_format. */
  @JsonProperty("pk_format")
  private Format pk_format;

  /**
   * @return pk_format
   */
  @JsonProperty("pk_format")
  public Format getPk_format() {
    return pk_format;
  }

  /**
   * @param value pk_format
   */
  @JsonProperty("pk_format")
  public void setPk_format(Format value) {
    this.pk_format = value;
  }

  /** Wire field pk_supplierclass. */
  @JsonProperty("pk_supplierclass")
  private SupplierClass pk_supplierclass;

  /**
   * @return pk_supplierclass
   */
  @JsonProperty("pk_supplierclass")
  public SupplierClass getPk_supplierclass() {
    return pk_supplierclass;
  }

  /**
   * @param value pk_supplierclass
   */
  @JsonProperty("pk_supplierclass")
  public void setPk_supplierclass(SupplierClass value) {
    this.pk_supplierclass = value;
  }

  /** Wire field pk_suptaxes. */
  @JsonProperty("pk_suptaxes")
  private SupplierTax pk_suptaxes;

  /**
   * @return pk_suptaxes
   */
  @JsonProperty("pk_suptaxes")
  public SupplierTax getPk_suptaxes() {
    return pk_suptaxes;
  }

  /**
   * @param value pk_suptaxes
   */
  @JsonProperty("pk_suptaxes")
  public void setPk_suptaxes(SupplierTax value) {
    this.pk_suptaxes = value;
  }

  /** Wire field linkman. */
  @JsonProperty("linkman")
  private String linkman;

  /**
   * @return linkman
   */
  @JsonProperty("linkman")
  public String getLinkman() {
    return linkman;
  }

  /**
   * @param value linkman
   */
  @JsonProperty("linkman")
  public void setLinkman(String value) {
    this.linkman = value;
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

  /** Wire field supplierdept. */
  @JsonProperty("supplierdept")
  private String supplierdept;

  /**
   * @return supplierdept
   */
  @JsonProperty("supplierdept")
  public String getSupplierdept() {
    return supplierdept;
  }

  /**
   * @param value supplierdept
   */
  @JsonProperty("supplierdept")
  public void setSupplierdept(String value) {
    this.supplierdept = value;
  }

  /** Wire field ts. */
  @JsonProperty("ts")
  private String ts;

  /**
   * @return ts
   */
  @JsonProperty("ts")
  public String getTs() {
    return ts;
  }

  /**
   * @param value ts
   */
  @JsonProperty("ts")
  public void setTs(String value) {
    this.ts = value;
  }

  /**
   * Wire model for Currency.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Currency {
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

    /** Wire field pk. */
    @JsonProperty("pk")
    private String pk;

    /**
     * @return pk
     */
    @JsonProperty("pk")
    public String getPk() {
      return pk;
    }

    /**
     * @param value pk
     */
    @JsonProperty("pk")
    public void setPk(String value) {
      this.pk = value;
    }
  }

  /**
   * Wire model for Format.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Format {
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

    /** Wire field pk. */
    @JsonProperty("pk")
    private String pk;

    /**
     * @return pk
     */
    @JsonProperty("pk")
    public String getPk() {
      return pk;
    }

    /**
     * @param value pk
     */
    @JsonProperty("pk")
    public void setPk(String value) {
      this.pk = value;
    }
  }

  /**
   * Wire model for SupplierClass.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class SupplierClass {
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

    /** Wire field pk. */
    @JsonProperty("pk")
    private String pk;

    /**
     * @return pk
     */
    @JsonProperty("pk")
    public String getPk() {
      return pk;
    }

    /**
     * @param value pk
     */
    @JsonProperty("pk")
    public void setPk(String value) {
      this.pk = value;
    }
  }

  /**
   * Wire model for SupplierTax.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class SupplierTax {}
}
