package cn.smallstrides.feign.spring.maycur.organization.role.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Role assignment page retaining all documented totals.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoleAssignmentPage {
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

  /** Role assignment datas. */
  private List<RoleAssignmentData> roleAssignmentDatas;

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
   * @return Role assignment datas.
   */
  public List<RoleAssignmentData> getRoleAssignmentDatas() {
    return roleAssignmentDatas;
  }

  /**
   * @param value Role assignment datas.
   */
  public void setRoleAssignmentDatas(List<RoleAssignmentData> value) {
    this.roleAssignmentDatas = value;
  }
}
