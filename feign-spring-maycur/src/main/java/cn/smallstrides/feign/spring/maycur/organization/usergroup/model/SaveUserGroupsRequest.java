package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Required top-level userGroups wrapper, as specified by the request example.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SaveUserGroupsRequest {
  /** Groups to create or update; source limit is 10 per call. */
  private List<UserGroupInput> userGroups;

  /**
   * @return Groups to create or update; source limit is 10 per call.
   */
  public List<UserGroupInput> getUserGroups() {
    return userGroups;
  }

  /**
   * @param value Groups to create or update; source limit is 10 per call.
   */
  public void setUserGroups(List<UserGroupInput> value) {
    this.userGroups = value;
  }
}
