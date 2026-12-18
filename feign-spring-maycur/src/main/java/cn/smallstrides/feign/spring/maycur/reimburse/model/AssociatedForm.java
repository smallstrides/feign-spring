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
public class AssociatedForm {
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

  /** Maycur formType value. */
  @JsonProperty("formType")
  private String formType;

  /**
   * Returns formType.
   *
   * @return Maycur formType value.
   */
  public String getFormType() {
    return formType;
  }

  /**
   * Sets formType.
   *
   * @param value Maycur formType value.
   */
  public void setFormType(String value) {
    this.formType = value;
  }

  /** Maycur formSubTypeBizCode value. */
  @JsonProperty("formSubTypeBizCode")
  private String formSubTypeBizCode;

  /**
   * Returns formSubTypeBizCode.
   *
   * @return Maycur formSubTypeBizCode value.
   */
  public String getFormSubTypeBizCode() {
    return formSubTypeBizCode;
  }

  /**
   * Sets formSubTypeBizCode.
   *
   * @param value Maycur formSubTypeBizCode value.
   */
  public void setFormSubTypeBizCode(String value) {
    this.formSubTypeBizCode = value;
  }

  /** Maycur formSubTypeName value. */
  @JsonProperty("formSubTypeName")
  private String formSubTypeName;

  /**
   * Returns formSubTypeName.
   *
   * @return Maycur formSubTypeName value.
   */
  public String getFormSubTypeName() {
    return formSubTypeName;
  }

  /**
   * Sets formSubTypeName.
   *
   * @param value Maycur formSubTypeName value.
   */
  public void setFormSubTypeName(String value) {
    this.formSubTypeName = value;
  }

  /**
   * The reference table specifies String while its example uses boolean; either wire representation
   * is retained.
   */
  @JsonProperty("isMine")
  private Object isMine;

  /**
   * Returns isMine.
   *
   * @return The reference table specifies String while its example uses boolean; either wire
   *     representation is retained.
   */
  public Object getIsMine() {
    return isMine;
  }

  /**
   * Sets isMine.
   *
   * @param value The reference table specifies String while its example uses boolean; either wire
   *     representation is retained.
   */
  public void setIsMine(Object value) {
    this.isMine = value;
  }
}
