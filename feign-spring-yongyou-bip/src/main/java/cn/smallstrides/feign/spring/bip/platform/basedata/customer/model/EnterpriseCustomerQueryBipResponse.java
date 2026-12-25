package cn.smallstrides.feign.spring.bip.platform.basedata.customer.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Wire model for EnterpriseCustomerQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class EnterpriseCustomerQueryBipResponse {
  /** Wire field pk_customer. */
  @JsonProperty("pk_customer")
  private String pk_customer;

  /**
   * @return pk_customer
   */
  @JsonProperty("pk_customer")
  public String getPk_customer() {
    return pk_customer;
  }

  /**
   * @param value pk_customer
   */
  @JsonProperty("pk_customer")
  public void setPk_customer(String value) {
    this.pk_customer = value;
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
}
