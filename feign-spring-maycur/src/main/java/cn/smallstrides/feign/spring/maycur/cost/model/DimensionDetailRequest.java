package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Dimension group detail query; PLACE is the documented dimension type.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DimensionDetailRequest {
  /** Dimension type. */
  private String dimensionType;

  /** Dim group code. */
  private String dimGroupCode;

  /**
   * @return Dimension type.
   */
  @JsonProperty("dimensionType")
  public String getDimensionType() {
    return dimensionType;
  }

  /**
   * @param value Dimension type.
   */
  @JsonProperty("dimensionType")
  public void setDimensionType(String value) {
    this.dimensionType = value;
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
}
