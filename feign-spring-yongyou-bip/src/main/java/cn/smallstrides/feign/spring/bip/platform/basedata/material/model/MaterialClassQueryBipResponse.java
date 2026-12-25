package cn.smallstrides.feign.spring.bip.platform.basedata.material.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for MaterialClassQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class MaterialClassQueryBipResponse {
  /** Wire field pk_marbasclass. */
  @JsonProperty("pk_marbasclass")
  private String pk_marbasclass;

  /**
   * @return pk_marbasclass
   */
  @JsonProperty("pk_marbasclass")
  public String getPk_marbasclass() {
    return pk_marbasclass;
  }

  /**
   * @param value pk_marbasclass
   */
  @JsonProperty("pk_marbasclass")
  public void setPk_marbasclass(String value) {
    this.pk_marbasclass = value;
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

  /** Wire field materialjc. */
  @JsonProperty("materialjc")
  private String materialjc;

  /**
   * @return materialjc
   */
  @JsonProperty("materialjc")
  public String getMaterialjc() {
    return materialjc;
  }

  /**
   * @param value materialjc
   */
  @JsonProperty("materialjc")
  public void setMaterialjc(String value) {
    this.materialjc = value;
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

  /** Wire field parentmaterialcode. */
  @JsonProperty("parentmaterialcode")
  private String parentmaterialcode;

  /**
   * @return parentmaterialcode
   */
  @JsonProperty("parentmaterialcode")
  public String getParentmaterialcode() {
    return parentmaterialcode;
  }

  /**
   * @param value parentmaterialcode
   */
  @JsonProperty("parentmaterialcode")
  public void setParentmaterialcode(String value) {
    this.parentmaterialcode = value;
  }

  /** Wire field pk_parent. */
  @JsonProperty("pk_parent")
  private String pk_parent;

  /**
   * @return pk_parent
   */
  @JsonProperty("pk_parent")
  public String getPk_parent() {
    return pk_parent;
  }

  /**
   * @param value pk_parent
   */
  @JsonProperty("pk_parent")
  public void setPk_parent(String value) {
    this.pk_parent = value;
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
