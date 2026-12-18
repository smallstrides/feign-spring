package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Place condition with explicit descendant inclusion.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DimensionPlace {
  /** Condition code. */
  private String conditionCode;

  /** Code. */
  private String code;

  /** Name. */
  private String name;

  /** Include child place. */
  private Boolean includeChildPlace;

  /**
   * @return Condition code.
   */
  @JsonProperty("conditionCode")
  public String getConditionCode() {
    return conditionCode;
  }

  /**
   * @param value Condition code.
   */
  @JsonProperty("conditionCode")
  public void setConditionCode(String value) {
    this.conditionCode = value;
  }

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
   * @return Include child place.
   */
  @JsonProperty("includeChildPlace")
  public Boolean getIncludeChildPlace() {
    return includeChildPlace;
  }

  /**
   * @param value Include child place.
   */
  @JsonProperty("includeChildPlace")
  public void setIncludeChildPlace(Boolean value) {
    this.includeChildPlace = value;
  }
}
