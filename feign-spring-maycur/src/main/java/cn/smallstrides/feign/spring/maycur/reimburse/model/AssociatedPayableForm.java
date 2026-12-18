package cn.smallstrides.feign.spring.maycur.reimburse.model;

import com.fasterxml.jackson.annotation.*;
import java.math.BigDecimal;
import java.util.*;

/**
 * Request model for the documented Maycur reimbursement import contract. Optional fields are
 * omitted when null.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssociatedPayableForm {
  /** Maycur formCategoryName value. */
  @JsonProperty("formCategoryName")
  private String formCategoryName;

  /**
   * Returns formCategoryName.
   *
   * @return Maycur formCategoryName value.
   */
  public String getFormCategoryName() {
    return formCategoryName;
  }

  /**
   * Sets formCategoryName.
   *
   * @param value Maycur formCategoryName value.
   */
  public void setFormCategoryName(String value) {
    this.formCategoryName = value;
  }

  /** Maycur formBizCode value. */
  @JsonProperty("formBizCode")
  private String formBizCode;

  /**
   * Returns formBizCode.
   *
   * @return Maycur formBizCode value.
   */
  public String getFormBizCode() {
    return formBizCode;
  }

  /**
   * Sets formBizCode.
   *
   * @param value Maycur formBizCode value.
   */
  public void setFormBizCode(String value) {
    this.formBizCode = value;
  }

  /** Maycur formCategory value. */
  @JsonProperty("formCategory")
  private String formCategory;

  /**
   * Returns formCategory.
   *
   * @return Maycur formCategory value.
   */
  public String getFormCategory() {
    return formCategory;
  }

  /**
   * Sets formCategory.
   *
   * @param value Maycur formCategory value.
   */
  public void setFormCategory(String value) {
    this.formCategory = value;
  }

  /** Maycur formCode value. */
  @JsonProperty("formCode")
  private String formCode;

  /**
   * Returns formCode.
   *
   * @return Maycur formCode value.
   */
  public String getFormCode() {
    return formCode;
  }

  /**
   * Sets formCode.
   *
   * @param value Maycur formCode value.
   */
  public void setFormCode(String value) {
    this.formCode = value;
  }

  /** Maycur currency value. */
  @JsonProperty("currency")
  private String currency;

  /**
   * Returns currency.
   *
   * @return Maycur currency value.
   */
  public String getCurrency() {
    return currency;
  }

  /**
   * Sets currency.
   *
   * @param value Maycur currency value.
   */
  public void setCurrency(String value) {
    this.currency = value;
  }

  /** Maycur amount value. */
  @JsonProperty("amount")
  private BigDecimal amount;

  /**
   * Returns amount.
   *
   * @return Maycur amount value.
   */
  public BigDecimal getAmount() {
    return amount;
  }

  /**
   * Sets amount.
   *
   * @param value Maycur amount value.
   */
  public void setAmount(BigDecimal value) {
    this.amount = value;
  }

  /** Maycur submitAt value. */
  @JsonProperty("submitAt")
  private Long submitAt;

  /**
   * Returns submitAt.
   *
   * @return Maycur submitAt value.
   */
  public Long getSubmitAt() {
    return submitAt;
  }

  /**
   * Sets submitAt.
   *
   * @param value Maycur submitAt value.
   */
  public void setSubmitAt(Long value) {
    this.submitAt = value;
  }
}
