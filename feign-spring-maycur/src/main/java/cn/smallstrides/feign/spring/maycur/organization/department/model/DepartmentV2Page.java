package cn.smallstrides.feign.spring.maycur.organization.department.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * V2 department page with explicit next-page flag.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepartmentV2Page {
  /** Has next page. */
  private Boolean hasNextPage;

  /** List. */
  private List<DepartmentRecord> list;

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
