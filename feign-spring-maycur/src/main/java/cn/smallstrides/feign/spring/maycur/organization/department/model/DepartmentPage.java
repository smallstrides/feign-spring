package cn.smallstrides.feign.spring.maycur.organization.department.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * V1 department result including offset and total count.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepartmentPage {
  /** Total. */
  private Integer total;

  /** Offset. */
  private Integer offset;

  /** Page size. */
  private Integer pageSize;

  /** Has next page. */
  private Boolean hasNextPage;

  /** List. */
  private List<DepartmentRecord> list;

  /**
   * @return Total.
   */
  public Integer getTotal() {
    return total;
  }

  /**
   * @param value Total.
   */
  public void setTotal(Integer value) {
    this.total = value;
  }

  /**
   * @return Offset.
   */
  public Integer getOffset() {
    return offset;
  }

  /**
   * @param value Offset.
   */
  public void setOffset(Integer value) {
    this.offset = value;
  }

  /**
   * @return Page size.
   */
  public Integer getPageSize() {
    return pageSize;
  }

  /**
   * @param value Page size.
   */
  public void setPageSize(Integer value) {
    this.pageSize = value;
  }

  /**
   * @return Has next page.
   */
  public Boolean getHasNextPage() {
    return hasNextPage;
  }

  /**
   * @param value Has next page.
   */
  public void setHasNextPage(Boolean value) {
    this.hasNextPage = value;
  }

  /**
   * @return List.
   */
  public List<DepartmentRecord> getList() {
    return list;
  }

  /**
   * @param value List.
   */
  public void setList(List<DepartmentRecord> value) {
    this.list = value;
  }
}
