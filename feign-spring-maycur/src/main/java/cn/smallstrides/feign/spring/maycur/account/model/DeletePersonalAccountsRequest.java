package cn.smallstrides.feign.spring.maycur.account.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Explicit employee and account identities to delete, at most 100 accounts per call.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeletePersonalAccountsRequest {
  /** Employee id. */
  private String employeeId;

  /** Accounts. */
  private List<PersonalAccountIdentity> accounts;

  /**
   * @return Employee id.
   */
  @JsonProperty("employeeId")
  public String getEmployeeId() {
    return employeeId;
  }

  /**
   * @param value Employee id.
   */
  @JsonProperty("employeeId")
  public void setEmployeeId(String value) {
    this.employeeId = value;
  }

  /**
   * @return Accounts.
   */
  @JsonProperty("accounts")
  public List<PersonalAccountIdentity> getAccounts() {
    return accounts;
  }

  /**
   * @param value Accounts.
   */
  @JsonProperty("accounts")
  public void setAccounts(List<PersonalAccountIdentity> value) {
    this.accounts = value;
  }
}
