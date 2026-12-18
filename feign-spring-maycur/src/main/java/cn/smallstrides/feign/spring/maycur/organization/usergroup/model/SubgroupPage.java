package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * User subgroup result page.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubgroupPage {
  /** Has next page. */
  private Boolean hasNextPage;

  /** List. */
  private List<SubgroupRecord> list;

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
  public List<SubgroupRecord> getList() {
    return list;
  }

  /**
   * @param value List.
   */
  public void setList(List<SubgroupRecord> value) {
    this.list = value;
  }
}
