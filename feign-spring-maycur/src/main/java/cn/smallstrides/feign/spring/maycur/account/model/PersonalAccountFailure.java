package cn.smallstrides.feign.spring.maycur.account.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One employee import failure with every returned message retained.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PersonalAccountFailure {
  /** Emp id. */
  private String empId;

  /** Error msg. */
  private List<String> errorMsg;

  /**
   * @return Emp id.
   */
  @JsonProperty("empId")
  public String getEmpId() {
    return empId;
  }

  /**
   * @param value Emp id.
   */
  @JsonProperty("empId")
  public void setEmpId(String value) {
    this.empId = value;
  }

  /**
   * @return Error msg.
   */
  @JsonProperty("errorMsg")
  public List<String> getErrorMsg() {
    return errorMsg;
  }

  /**
   * @param value Error msg.
   */
  @JsonProperty("errorMsg")
  public void setErrorMsg(List<String> value) {
    this.errorMsg = value;
  }
}
