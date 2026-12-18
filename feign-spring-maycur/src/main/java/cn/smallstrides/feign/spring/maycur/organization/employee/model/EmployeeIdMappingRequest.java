package cn.smallstrides.feign.spring.maycur.organization.employee.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Up to five employee or DingTalk user IDs, interpreted according to the idType query parameter.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EmployeeIdMappingRequest {
  /** Ids. */
  private List<String> ids;

  /**
   * @return Ids.
   */
  public List<String> getIds() {
    return ids;
  }

  /**
   * @param value Ids.
   */
  public void setIds(List<String> value) {
    this.ids = value;
  }
}
