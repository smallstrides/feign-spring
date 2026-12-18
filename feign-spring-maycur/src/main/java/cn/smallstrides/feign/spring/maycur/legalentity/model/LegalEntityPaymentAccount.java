package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * One default payment account by legal entity, account type and settlement target.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LegalEntityPaymentAccount {
  /** Legal entity biz code. */
  private String legalEntityBizCode;

  /** Legal entity name. */
  private String legalEntityName;

  /** Account type. */
  private String accountType;

  /** Settlement type. */
  private String settlementType;

  /** Account. */
  private DefaultPaymentAccount account;

  /**
   * @return Legal entity biz code.
   */
  public String getLegalEntityBizCode() {
    return legalEntityBizCode;
  }

  /**
   * @param value Legal entity biz code.
   */
  public void setLegalEntityBizCode(String value) {
    this.legalEntityBizCode = value;
  }

  /**
   * @return Legal entity name.
   */
  public String getLegalEntityName() {
    return legalEntityName;
  }

  /**
   * @param value Legal entity name.
   */
  public void setLegalEntityName(String value) {
    this.legalEntityName = value;
  }

  /**
   * @return Account type.
   */
  public String getAccountType() {
    return accountType;
  }

  /**
   * @param value Account type.
   */
  public void setAccountType(String value) {
    this.accountType = value;
  }

  /**
   * @return Settlement type.
   */
  public String getSettlementType() {
    return settlementType;
  }

  /**
   * @param value Settlement type.
   */
  public void setSettlementType(String value) {
    this.settlementType = value;
  }

  /**
   * @return Account.
   */
  public DefaultPaymentAccount getAccount() {
    return account;
  }

  /**
   * @param value Account.
   */
  public void setAccount(DefaultPaymentAccount value) {
    this.account = value;
  }
}
