package cn.smallstrides.feign.spring.maycur.account.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Account deletion identity. Country and account-type rules remain server-side.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PersonalAccountIdentity {
  /** Payment type. */
  private String paymentType;

  /** Account name. */
  private String accountName;

  /** Account number. */
  private String accountNumber;

  /**
   * @return Payment type.
   */
  @JsonProperty("paymentType")
  public String getPaymentType() {
    return paymentType;
  }

  /**
   * @param value Payment type.
   */
  @JsonProperty("paymentType")
  public void setPaymentType(String value) {
    this.paymentType = value;
  }

  /**
   * @return Account name.
   */
  @JsonProperty("accountName")
  public String getAccountName() {
    return accountName;
  }

  /**
   * @param value Account name.
   */
  @JsonProperty("accountName")
  public void setAccountName(String value) {
    this.accountName = value;
  }

  /**
   * @return Account number.
   */
  @JsonProperty("accountNumber")
  public String getAccountNumber() {
    return accountNumber;
  }

  /**
   * @param value Account number.
   */
  @JsonProperty("accountNumber")
  public void setAccountNumber(String value) {
    this.accountNumber = value;
  }
}
