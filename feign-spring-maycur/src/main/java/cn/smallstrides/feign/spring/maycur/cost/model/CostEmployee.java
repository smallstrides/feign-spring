package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Employee reference supplied by the cost-rule result example.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CostEmployee {
  /** User code. */
  private String userCode;

  /** Name. */
  private String name;

  /**
   * @return User code.
   */
  @JsonProperty("userCode")
  public String getUserCode() {
    return userCode;
  }

  /**
   * @param value User code.
   */
  @JsonProperty("userCode")
  public void setUserCode(String value) {
    this.userCode = value;
  }

  /**
   * @return Name.
   */
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  /**
   * @param value Name.
   */
  @JsonProperty("name")
  public void setName(String value) {
    this.name = value;
  }
}
