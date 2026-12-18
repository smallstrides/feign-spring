package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One typed dynamic filter. The owning search family determines which values apply.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepositBookSearch {
  /** Field. */
  private String field;

  /** Search code list. */
  private List<String> searchCodeList;

  /** Search text. */
  private String searchText;

  /** Min. */
  private java.math.BigDecimal min;

  /** Max. */
  private java.math.BigDecimal max;

  /** Start time. */
  private Long startTime;

  /** End time. */
  private Long endTime;

  /**
   * @return Field.
   */
  @JsonProperty("field")
  public String getField() {
    return field;
  }

  /**
   * @param value Field.
   */
  @JsonProperty("field")
  public void setField(String value) {
    this.field = value;
  }

  /**
   * @return Search code list.
   */
  @JsonProperty("searchCodeList")
  public List<String> getSearchCodeList() {
    return searchCodeList;
  }

  /**
   * @param value Search code list.
   */
  @JsonProperty("searchCodeList")
  public void setSearchCodeList(List<String> value) {
    this.searchCodeList = value;
  }

  /**
   * @return Search text.
   */
  @JsonProperty("searchText")
  public String getSearchText() {
    return searchText;
  }

  /**
   * @param value Search text.
   */
  @JsonProperty("searchText")
  public void setSearchText(String value) {
    this.searchText = value;
  }

  /**
   * @return Min.
   */
  @JsonProperty("min")
  public java.math.BigDecimal getMin() {
    return min;
  }

  /**
   * @param value Min.
   */
  @JsonProperty("min")
  public void setMin(java.math.BigDecimal value) {
    this.min = value;
  }

  /**
   * @return Max.
   */
  @JsonProperty("max")
  public java.math.BigDecimal getMax() {
    return max;
  }

  /**
   * @param value Max.
   */
  @JsonProperty("max")
  public void setMax(java.math.BigDecimal value) {
    this.max = value;
  }

  /**
   * @return Start time.
   */
  @JsonProperty("startTime")
  public Long getStartTime() {
    return startTime;
  }

  /**
   * @param value Start time.
   */
  @JsonProperty("startTime")
  public void setStartTime(Long value) {
    this.startTime = value;
  }

  /**
   * @return End time.
   */
  @JsonProperty("endTime")
  public Long getEndTime() {
    return endTime;
  }

  /**
   * @param value End time.
   */
  @JsonProperty("endTime")
  public void setEndTime(Long value) {
    this.endTime = value;
  }
}
