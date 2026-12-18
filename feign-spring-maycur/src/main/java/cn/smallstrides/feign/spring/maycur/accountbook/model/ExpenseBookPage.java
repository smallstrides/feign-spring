package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Expense ledger page, including metadata only present in the sample.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExpenseBookPage {
  /** Has next page. */
  private Boolean hasNextPage;

  /** List. */
  private List<ExpenseBookRecord> list;

  /** Sample-only total count. */
  private Long total;

  /** Sample-only result offset. */
  private Integer offset;

  /** Sample-only page size. */
  private Integer pageSize;

  /**
   * @return Has next page.
   */
  @JsonProperty("hasNextPage")
  public Boolean getHasNextPage() {
    return hasNextPage;
  }

  /**
   * @param value Has next page.
   */
  @JsonProperty("hasNextPage")
  public void setHasNextPage(Boolean value) {
    this.hasNextPage = value;
  }

  /**
   * @return List.
   */
  @JsonProperty("list")
  public List<ExpenseBookRecord> getList() {
    return list;
  }

  /**
   * @param value List.
   */
  @JsonProperty("list")
  public void setList(List<ExpenseBookRecord> value) {
    this.list = value;
  }

  /**
   * @return Sample-only total count.
   */
  @JsonProperty("total")
  public Long getTotal() {
    return total;
  }

  /**
   * @param value Sample-only total count.
   */
  @JsonProperty("total")
  public void setTotal(Long value) {
    this.total = value;
  }

  /**
   * @return Sample-only result offset.
   */
  @JsonProperty("offset")
  public Integer getOffset() {
    return offset;
  }

  /**
   * @param value Sample-only result offset.
   */
  @JsonProperty("offset")
  public void setOffset(Integer value) {
    this.offset = value;
  }

  /**
   * @return Sample-only page size.
   */
  @JsonProperty("pageSize")
  public Integer getPageSize() {
    return pageSize;
  }

  /**
   * @param value Sample-only page size.
   */
  @JsonProperty("pageSize")
  public void setPageSize(Integer value) {
    this.pageSize = value;
  }
}
