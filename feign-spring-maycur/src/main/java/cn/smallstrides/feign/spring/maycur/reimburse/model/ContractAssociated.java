package cn.smallstrides.feign.spring.maycur.reimburse.model;

import com.fasterxml.jackson.annotation.*;
import java.util.*;

/**
 * Request model for the documented Maycur reimbursement import contract. Optional fields are
 * omitted when null.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContractAssociated {
  /** Maycur contractCode value. */
  @JsonProperty("contractCode")
  private String contractCode;

  /**
   * Returns contractCode.
   *
   * @return Maycur contractCode value.
   */
  public String getContractCode() {
    return contractCode;
  }

  /**
   * Sets contractCode.
   *
   * @param value Maycur contractCode value.
   */
  public void setContractCode(String value) {
    this.contractCode = value;
  }

  /** Maycur contractPaymentPlans value. */
  @JsonProperty("contractPaymentPlans")
  private List<ContractPaymentPlan> contractPaymentPlans;

  /**
   * Returns contractPaymentPlans.
   *
   * @return Maycur contractPaymentPlans value.
   */
  public List<ContractPaymentPlan> getContractPaymentPlans() {
    return contractPaymentPlans;
  }

  /**
   * Sets contractPaymentPlans.
   *
   * @param value Maycur contractPaymentPlans value.
   */
  public void setContractPaymentPlans(List<ContractPaymentPlan> value) {
    this.contractPaymentPlans = value;
  }

  /** Maycur contractPayRecords value. */
  @JsonProperty("contractPayRecords")
  private List<ContractPayRecord> contractPayRecords;

  /**
   * Returns contractPayRecords.
   *
   * @return Maycur contractPayRecords value.
   */
  public List<ContractPayRecord> getContractPayRecords() {
    return contractPayRecords;
  }

  /**
   * Sets contractPayRecords.
   *
   * @param value Maycur contractPayRecords value.
   */
  public void setContractPayRecords(List<ContractPayRecord> value) {
    this.contractPayRecords = value;
  }
}
