package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Required data wrapper for at most 10 explicit default membership overwrites.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateDefaultGroupMembersRequest {
  /** Data. */
  private List<DefaultGroupMembersInput> data;

  /**
   * @return Data.
   */
  public List<DefaultGroupMembersInput> getData() {
    return data;
  }

  /**
   * @param value Data.
   */
  public void setData(List<DefaultGroupMembersInput> value) {
    this.data = value;
  }
}
