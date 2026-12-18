package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Incremental dimension query; no undocumented page-size cap or defaults are imposed.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DimensionQueryRequest {
  /** Dimension type. */
  private String dimensionType;

  /** Since updated at. */
  private Long sinceUpdatedAt;

  /** Enabled only. */
  private Boolean enabledOnly;

  /** Page no. */
  private Integer pageNo;

  /** Page size. */
  private Integer pageSize;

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
   * @return Since updated at.
   */
  @JsonProperty("sinceUpdatedAt")
  public Long getSinceUpdatedAt() {
    return sinceUpdatedAt;
  }

  /**
   * @param value Since updated at.
   */
  @JsonProperty("sinceUpdatedAt")
  public void setSinceUpdatedAt(Long value) {
    this.sinceUpdatedAt = value;
  }

  /**
   * @return Enabled only.
   */
  @JsonProperty("enabledOnly")
  public Boolean getEnabledOnly() {
    return enabledOnly;
  }

  /**
   * @param value Enabled only.
   */
  @JsonProperty("enabledOnly")
  public void setEnabledOnly(Boolean value) {
    this.enabledOnly = value;
  }

  /**
   * @return Page no.
   */
  @JsonProperty("pageNo")
  public Integer getPageNo() {
    return pageNo;
  }

  /**
   * @param value Page no.
   */
  @JsonProperty("pageNo")
  public void setPageNo(Integer value) {
    this.pageNo = value;
  }

  /**
   * @return Page size.
   */
  @JsonProperty("pageSize")
  public Integer getPageSize() {
    return pageSize;
  }

  /**
   * @param value Page size.
   */
  @JsonProperty("pageSize")
  public void setPageSize(Integer value) {
    this.pageSize = value;
  }
}
