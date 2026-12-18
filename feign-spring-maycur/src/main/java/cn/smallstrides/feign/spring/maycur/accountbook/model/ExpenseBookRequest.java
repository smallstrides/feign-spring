package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Expense ledger query with required creation bounds; page size defaults to 50 and is at most 100.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExpenseBookRequest {
  /** Start create date. */
  private Long startCreateDate;

  /** End create date. */
  private Long endCreateDate;

  /** Page no. */
  private Integer pageNo;

  /** Page size. */
  private Integer pageSize;

  /** Employee ids. */
  private List<String> employeeIds;

  /** Expense statuses. */
  private List<String> expenseStatuses;

  /**
   * @return Start create date.
   */
  @JsonProperty("startCreateDate")
  public Long getStartCreateDate() {
    return startCreateDate;
  }

  /**
   * @param value Start create date.
   */
  @JsonProperty("startCreateDate")
  public void setStartCreateDate(Long value) {
    this.startCreateDate = value;
  }

  /**
   * @return End create date.
   */
  @JsonProperty("endCreateDate")
  public Long getEndCreateDate() {
    return endCreateDate;
  }

  /**
   * @param value End create date.
   */
  @JsonProperty("endCreateDate")
  public void setEndCreateDate(Long value) {
    this.endCreateDate = value;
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
   * @return Employee ids.
   */
  @JsonProperty("employeeIds")
  public List<String> getEmployeeIds() {
    return employeeIds;
  }

  /**
   * @param value Employee ids.
   */
  @JsonProperty("employeeIds")
  public void setEmployeeIds(List<String> value) {
    this.employeeIds = value;
  }

  /**
   * @return Expense statuses.
   */
  @JsonProperty("expenseStatuses")
  public List<String> getExpenseStatuses() {
    return expenseStatuses;
  }

  /**
   * @param value Expense statuses.
   */
  @JsonProperty("expenseStatuses")
  public void setExpenseStatuses(List<String> value) {
    this.expenseStatuses = value;
  }
}
