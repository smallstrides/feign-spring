package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Required details wrapper around expense-standard queries.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CostRuleRequest {
  /** Details. */
  private List<CostRuleQuery> details;

  /**
   * @return Details.
   */
  @JsonProperty("details")
  public List<CostRuleQuery> getDetails() {
    return details;
  }

  /**
   * @param value Details.
   */
  @JsonProperty("details")
  public void setDetails(List<CostRuleQuery> value) {
    this.details = value;
  }
}
