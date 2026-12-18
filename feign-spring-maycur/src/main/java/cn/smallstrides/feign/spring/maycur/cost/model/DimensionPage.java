package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Dimension page with explicit total and page metadata.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DimensionPage {
  /** Items. */
  private List<DimensionGroup> items;

  /** Page no. */
  private Integer pageNo;

  /** Page size. */
  private Integer pageSize;

  /** Total. */
  private Integer total;

  /**
   * @return Items.
   */
  @JsonProperty("items")
  public List<DimensionGroup> getItems() {
    return items;
  }

  /**
   * @param value Items.
   */
  @JsonProperty("items")
  public void setItems(List<DimensionGroup> value) {
    this.items = value;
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

  /**
   * @return Total.
   */
  @JsonProperty("total")
  public Integer getTotal() {
    return total;
  }

  /**
   * @param value Total.
   */
  @JsonProperty("total")
  public void setTotal(Integer value) {
    this.total = value;
  }
}
