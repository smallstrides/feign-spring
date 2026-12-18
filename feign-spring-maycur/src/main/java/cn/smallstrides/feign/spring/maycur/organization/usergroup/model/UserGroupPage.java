package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Legacy user group page with total, offset and sample-only next-page flag.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserGroupPage {
  /** Total. */
  private Integer total;

  /** Offset. */
  private Integer offset;

  /** Page size. */
  private Integer pageSize;

  /** List. */
  private List<UserGroupRecord> list;

  /** Next-page flag present in the example but absent from the table. */
  private Boolean hasNextPage;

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
   * @return List.
   */
  public List<UserGroupRecord> getList() {
    return list;
  }

  /**
   * @param value List.
   */
  public void setList(List<UserGroupRecord> value) {
    this.list = value;
  }

  /**
   * @return Next-page flag present in the example but absent from the table.
   */
  public Boolean getHasNextPage() {
    return hasNextPage;
  }

  /**
   * @param value Next-page flag present in the example but absent from the table.
   */
  public void setHasNextPage(Boolean value) {
    this.hasNextPage = value;
  }
}
