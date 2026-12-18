package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One employee rule result with the documented nested result array rather than flattened amounts.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CostRuleResult {
  /** Rule code. */
  private String ruleCode;

  /** Biz code. */
  private String bizCode;

  /** Employee. */
  private CostEmployee employee;

  /** Result. */
  private List<CostRuleAmount> result;

  /**
   * @return Rule code.
   */
  @JsonProperty("ruleCode")
  public String getRuleCode() {
    return ruleCode;
  }

  /**
   * @param value Rule code.
   */
  @JsonProperty("ruleCode")
  public void setRuleCode(String value) {
    this.ruleCode = value;
  }

  /**
   * @return Biz code.
   */
  @JsonProperty("bizCode")
  public String getBizCode() {
    return bizCode;
  }

  /**
   * @param value Biz code.
   */
  @JsonProperty("bizCode")
  public void setBizCode(String value) {
    this.bizCode = value;
  }

  /**
   * @return Employee.
   */
  @JsonProperty("employee")
  public CostEmployee getEmployee() {
    return employee;
  }

  /**
   * @param value Employee.
   */
  @JsonProperty("employee")
  public void setEmployee(CostEmployee value) {
    this.employee = value;
  }

  /**
   * @return Result.
   */
  @JsonProperty("result")
  public List<CostRuleAmount> getResult() {
    return result;
  }

  /**
   * @param value Result.
   */
  @JsonProperty("result")
  public void setResult(List<CostRuleAmount> value) {
    this.result = value;
  }
}
