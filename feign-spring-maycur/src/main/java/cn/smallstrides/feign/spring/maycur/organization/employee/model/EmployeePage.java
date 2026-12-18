package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * V1 employee page shape from the source example, including metadata absent from the field table.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeePage {
  /** Total matching employees. */
  private Integer total;

  /** Current result offset. */
  private Integer offset;

  /** Requested page size. */
  private Integer pageSize;

  /** Current employee page. */
  private List<EmployeeSummary> list;

  /** Whether another page exists. */
  private Boolean hasNextPage;

  /**
   * @return Total matching employees.
   */
  public Integer getTotal() {
    return total;
  }

  /**
   * @param value Total matching employees.
   */
  public void setTotal(Integer value) {
    this.total = value;
  }

  /**
   * @return Current result offset.
   */
  public Integer getOffset() {
    return offset;
  }

  /**
   * @param value Current result offset.
   */
  public void setOffset(Integer value) {
    this.offset = value;
  }

  /**
   * @return Requested page size.
   */
  public Integer getPageSize() {
    return pageSize;
  }

  /**
   * @param value Requested page size.
   */
  public void setPageSize(Integer value) {
    this.pageSize = value;
  }

  /**
   * @return Current employee page.
   */
  public List<EmployeeSummary> getList() {
    return list;
  }

  /**
   * @param value Current employee page.
   */
  public void setList(List<EmployeeSummary> value) {
    this.list = value;
  }

  /**
   * @return Whether another page exists.
   */
  public Boolean getHasNextPage() {
    return hasNextPage;
  }

  /**
   * @param value Whether another page exists.
   */
  public void setHasNextPage(Boolean value) {
    this.hasNextPage = value;
  }
}
