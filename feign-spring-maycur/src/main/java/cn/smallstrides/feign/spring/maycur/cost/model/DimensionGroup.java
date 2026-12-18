package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Dimension group summary.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DimensionGroup {
  /** Code. */
  private String code;

  /** Name. */
  private String name;

  /** Dim type. */
  private String dimType;

  /** Is default. */
  private Boolean isDefault;

  /** Enabled. */
  private Boolean enabled;

  /** Version. */
  private Integer version;

  /** Remark. */
  private String remark;

  /** Updated at. */
  private Long updatedAt;

  /** Option count. */
  private Integer optionCount;

  /**
   * @return Code.
   */
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  /**
   * @param value Code.
   */
  @JsonProperty("code")
  public void setCode(String value) {
    this.code = value;
  }

  /**
   * @return Name.
   */
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  /**
   * @param value Name.
   */
  @JsonProperty("name")
  public void setName(String value) {
    this.name = value;
  }

  /**
   * @return Dim type.
   */
  @JsonProperty("dimType")
  public String getDimType() {
    return dimType;
  }

  /**
   * @param value Dim type.
   */
  @JsonProperty("dimType")
  public void setDimType(String value) {
    this.dimType = value;
  }

  /**
   * @return Is default.
   */
  @JsonProperty("isDefault")
  public Boolean getIsDefault() {
    return isDefault;
  }

  /**
   * @param value Is default.
   */
  @JsonProperty("isDefault")
  public void setIsDefault(Boolean value) {
    this.isDefault = value;
  }

  /**
   * @return Enabled.
   */
  @JsonProperty("enabled")
  public Boolean getEnabled() {
    return enabled;
  }

  /**
   * @param value Enabled.
   */
  @JsonProperty("enabled")
  public void setEnabled(Boolean value) {
    this.enabled = value;
  }

  /**
   * @return Version.
   */
  @JsonProperty("version")
  public Integer getVersion() {
    return version;
  }

  /**
   * @param value Version.
   */
  @JsonProperty("version")
  public void setVersion(Integer value) {
    this.version = value;
  }

  /**
   * @return Remark.
   */
  @JsonProperty("remark")
  public String getRemark() {
    return remark;
  }

  /**
   * @param value Remark.
   */
  @JsonProperty("remark")
  public void setRemark(String value) {
    this.remark = value;
  }

  /**
   * @return Updated at.
   */
  @JsonProperty("updatedAt")
  public Long getUpdatedAt() {
    return updatedAt;
  }

  /**
   * @param value Updated at.
   */
  @JsonProperty("updatedAt")
  public void setUpdatedAt(Long value) {
    this.updatedAt = value;
  }

  /**
   * @return Option count.
   */
  @JsonProperty("optionCount")
  public Integer getOptionCount() {
    return optionCount;
  }

  /**
   * @param value Option count.
   */
  @JsonProperty("optionCount")
  public void setOptionCount(Integer value) {
    this.optionCount = value;
  }
}
