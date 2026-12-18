package cn.smallstrides.feign.spring.maycur.account.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One employee and payment accounts to synchronize; request root is an array, maximum 100 employee
 * records.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PersonalAccountImportRequest {
  /** Emp id. */
  private String empId;

  /** Account list. */
  private List<PersonalAccountInput> accountList;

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
   * @return Account list.
   */
  @JsonProperty("accountList")
  public List<PersonalAccountInput> getAccountList() {
    return accountList;
  }

  /**
   * @param value Account list.
   */
  @JsonProperty("accountList")
  public void setAccountList(List<PersonalAccountInput> value) {
    this.accountList = value;
  }
}
