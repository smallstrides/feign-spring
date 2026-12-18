package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One dimension option and its place restrictions.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DimensionOption {
  /** Code. */
  private String code;

  /** Name. */
  private String name;

  /** Dim type. */
  private String dimType;

  /** Dim group code. */
  private String dimGroupCode;

  /** Currency. */
  private String currency;

  /** Is default. */
  private Boolean isDefault;

  /** Deleted. */
  private Boolean deleted;

  /** Remark. */
  private String remark;

  /** Places. */
  private List<DimensionPlace> places;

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
   * @return Dim group code.
   */
  @JsonProperty("dimGroupCode")
  public String getDimGroupCode() {
    return dimGroupCode;
  }

  /**
   * @param value Dim group code.
   */
  @JsonProperty("dimGroupCode")
  public void setDimGroupCode(String value) {
    this.dimGroupCode = value;
  }

  /**
   * @return Currency.
   */
  @JsonProperty("currency")
  public String getCurrency() {
    return currency;
  }

  /**
   * @param value Currency.
   */
  @JsonProperty("currency")
  public void setCurrency(String value) {
    this.currency = value;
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
   * @return Deleted.
   */
  @JsonProperty("deleted")
  public Boolean getDeleted() {
    return deleted;
  }

  /**
   * @param value Deleted.
   */
  @JsonProperty("deleted")
  public void setDeleted(Boolean value) {
    this.deleted = value;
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
   * @return Places.
   */
  @JsonProperty("places")
  public List<DimensionPlace> getPlaces() {
    return places;
  }

  /**
   * @param value Places.
   */
  @JsonProperty("places")
  public void setPlaces(List<DimensionPlace> value) {
    this.places = value;
  }
}
