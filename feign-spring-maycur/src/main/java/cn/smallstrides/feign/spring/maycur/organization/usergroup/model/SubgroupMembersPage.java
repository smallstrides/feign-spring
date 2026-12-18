package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Legacy subgroup members with every documented pagination field.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubgroupMembersPage {
  /** Name. */
  private String name;

  /** Employees. */
  private List<GroupEmployee> employees;

  /** Page num. */
  private Integer pageNum;

  /** Page size. */
  private Integer pageSize;

  /** Size. */
  private Integer size;

  /** Total. */
  private Integer total;

  /** Pages. */
  private Integer pages;

  /** First page. */
  private Integer firstPage;

  /** Pre page. */
  private Integer prePage;

  /** Next page. */
  private Integer nextPage;

  /** Last page. */
  private Integer lastPage;

  /** Navigate pages. */
  private Integer navigatePages;

  /** Start row. */
  private Integer startRow;

  /** End row. */
  private Integer endRow;

  /** Is first page. */
  private Boolean isFirstPage;

  /** Is last page. */
  private Boolean isLastPage;

  /** Has previous page. */
  private Boolean hasPreviousPage;

  /** Has next page. */
  private Boolean hasNextPage;

  /** Has more. */
  private Boolean hasMore;

  /**
   * @return Name.
   */
  public String getName() {
    return name;
  }

  /**
   * @param value Name.
   */
  public void setName(String value) {
    this.name = value;
  }

  /**
   * @return Employees.
   */
  public List<GroupEmployee> getEmployees() {
    return employees;
  }

  /**
   * @param value Employees.
   */
  public void setEmployees(List<GroupEmployee> value) {
    this.employees = value;
  }

  /**
   * @return Page num.
   */
  public Integer getPageNum() {
    return pageNum;
  }

  /**
   * @param value Page num.
   */
  public void setPageNum(Integer value) {
    this.pageNum = value;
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
   * @return Size.
   */
  public Integer getSize() {
    return size;
  }

  /**
   * @param value Size.
   */
  public void setSize(Integer value) {
    this.size = value;
  }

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
   * @return Pages.
   */
  public Integer getPages() {
    return pages;
  }

  /**
   * @param value Pages.
   */
  public void setPages(Integer value) {
    this.pages = value;
  }

  /**
   * @return First page.
   */
  public Integer getFirstPage() {
    return firstPage;
  }

  /**
   * @param value First page.
   */
  public void setFirstPage(Integer value) {
    this.firstPage = value;
  }

  /**
   * @return Pre page.
   */
  public Integer getPrePage() {
    return prePage;
  }

  /**
   * @param value Pre page.
   */
  public void setPrePage(Integer value) {
    this.prePage = value;
  }

  /**
   * @return Next page.
   */
  public Integer getNextPage() {
    return nextPage;
  }

  /**
   * @param value Next page.
   */
  public void setNextPage(Integer value) {
    this.nextPage = value;
  }

  /**
   * @return Last page.
   */
  public Integer getLastPage() {
    return lastPage;
  }

  /**
   * @param value Last page.
   */
  public void setLastPage(Integer value) {
    this.lastPage = value;
  }

  /**
   * @return Navigate pages.
   */
  public Integer getNavigatePages() {
    return navigatePages;
  }

  /**
   * @param value Navigate pages.
   */
  public void setNavigatePages(Integer value) {
    this.navigatePages = value;
  }

  /**
   * @return Start row.
   */
  public Integer getStartRow() {
    return startRow;
  }

  /**
   * @param value Start row.
   */
  public void setStartRow(Integer value) {
    this.startRow = value;
  }

  /**
   * @return End row.
   */
  public Integer getEndRow() {
    return endRow;
  }

  /**
   * @param value End row.
   */
  public void setEndRow(Integer value) {
    this.endRow = value;
  }

  /**
   * @return Is first page.
   */
  @JsonProperty("isFirstPage")
  public Boolean getIsFirstPage() {
    return isFirstPage;
  }

  /**
   * @param value Is first page.
   */
  @JsonProperty("isFirstPage")
  public void setIsFirstPage(Boolean value) {
    this.isFirstPage = value;
  }

  /**
   * @return Is last page.
   */
  @JsonProperty("isLastPage")
  public Boolean getIsLastPage() {
    return isLastPage;
  }

  /**
   * @param value Is last page.
   */
  @JsonProperty("isLastPage")
  public void setIsLastPage(Boolean value) {
    this.isLastPage = value;
  }

  /**
   * @return Has previous page.
   */
  public Boolean getHasPreviousPage() {
    return hasPreviousPage;
  }

  /**
   * @param value Has previous page.
   */
  public void setHasPreviousPage(Boolean value) {
    this.hasPreviousPage = value;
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
   * @return Has more.
   */
  public Boolean getHasMore() {
    return hasMore;
  }

  /**
   * @param value Has more.
   */
  public void setHasMore(Boolean value) {
    this.hasMore = value;
  }
}
