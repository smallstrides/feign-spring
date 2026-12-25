package cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for SupplierBaseInfoQueryBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplierBaseInfoQueryBipRequest {
  /** Wire field pk_org. */
  @JsonProperty("pk_org")
  private List<String> pk_org;

  /**
   * @return pk_org
   */
  @JsonProperty("pk_org")
  public List<String> getPk_org() {
    return pk_org;
  }

  /**
   * @param value pk_org
   */
  @JsonProperty("pk_org")
  public void setPk_org(List<String> value) {
    this.pk_org = value;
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

  /** Wire field code. */
  @JsonProperty("code")
  private java.util.List<String> code;

  /**
   * @return code
   */
  @JsonProperty("code")
  public java.util.List<String> getCode() {
    return code;
  }

  /**
   * @param value code
   */
  @JsonProperty("code")
  public void setCode(java.util.List<String> value) {
    this.code = value;
  }

  /** Wire field name. */
  @JsonProperty("name")
  private java.util.List<String> name;

  /**
   * @return name
   */
  @JsonProperty("name")
  public java.util.List<String> getName() {
    return name;
  }

  /**
   * @param value name
   */
  @JsonProperty("name")
  public void setName(java.util.List<String> value) {
    this.name = value;
  }

  /** Wire field taxpayerid. */
  @JsonProperty("taxpayerid")
  private java.util.List<String> taxpayerid;

  /**
   * @return taxpayerid
   */
  @JsonProperty("taxpayerid")
  public java.util.List<String> getTaxpayerid() {
    return taxpayerid;
  }

  /**
   * @param value taxpayerid
   */
  @JsonProperty("taxpayerid")
  public void setTaxpayerid(java.util.List<String> value) {
    this.taxpayerid = value;
  }

  /** Wire field pk_supplierclass. */
  @JsonProperty("pk_supplierclass")
  private java.util.List<String> pk_supplierclass;

  /**
   * @return pk_supplierclass
   */
  @JsonProperty("pk_supplierclass")
  public java.util.List<String> getPk_supplierclass() {
    return pk_supplierclass;
  }

  /**
   * @param value pk_supplierclass
   */
  @JsonProperty("pk_supplierclass")
  public void setPk_supplierclass(java.util.List<String> value) {
    this.pk_supplierclass = value;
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
