package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * V2 user group page with explicit next-page flag.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserGroupV2Page {
  /** Has next page. */
  private Boolean hasNextPage;

  /** List. */
  private List<UserGroupRecord> list;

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
  public List<UserGroupRecord> getList() {
    return list;
  }

  /**
   * @param value List.
   */
  public void setList(List<UserGroupRecord> value) {
    this.list = value;
  }
}
