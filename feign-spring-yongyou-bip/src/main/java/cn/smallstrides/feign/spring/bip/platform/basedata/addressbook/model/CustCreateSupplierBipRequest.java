package cn.smallstrides.feign.spring.bip.platform.basedata.addressbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for CustCreateSupplierBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CustCreateSupplierBipRequest {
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

  /** Wire field group_code. */
  @JsonProperty("group_code")
  private String group_code;

  /**
   * @return group_code
   */
  @JsonProperty("group_code")
  public String getGroup_code() {
    return group_code;
  }

  /**
   * @param value group_code
   */
  @JsonProperty("group_code")
  public void setGroup_code(String value) {
    this.group_code = value;
  }

  /** Wire field org_code. */
  @JsonProperty("org_code")
  private String org_code;

  /**
   * @return org_code
   */
  @JsonProperty("org_code")
  public String getOrg_code() {
    return org_code;
  }

  /**
   * @param value org_code
   */
  @JsonProperty("org_code")
  public void setOrg_code(String value) {
    this.org_code = value;
  }

  /** Wire field version. */
  @JsonProperty("version")
  private String version;

  /**
   * @return version
   */
  @JsonProperty("version")
  public String getVersion() {
    return version;
  }

  /**
   * @param value version
   */
  @JsonProperty("version")
  public void setVersion(String value) {
    this.version = value;
  }
}
