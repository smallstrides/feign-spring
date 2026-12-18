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
public class IdInfo {
  /** Maycur idType value. */
  @JsonProperty("idType")
  private String idType;

  /**
   * Returns idType.
   *
   * @return Maycur idType value.
   */
  public String getIdType() {
    return idType;
  }

  /**
   * Sets idType.
   *
   * @param value Maycur idType value.
   */
  public void setIdType(String value) {
    this.idType = value;
  }

  /** Maycur idNumber value. */
  @JsonProperty("idNumber")
  private String idNumber;

  /**
   * Returns idNumber.
   *
   * @return Maycur idNumber value.
   */
  public String getIdNumber() {
    return idNumber;
  }

  /**
   * Sets idNumber.
   *
   * @param value Maycur idNumber value.
   */
  public void setIdNumber(String value) {
    this.idNumber = value;
  }
}
