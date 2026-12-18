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
public class EnName {
  /** Maycur firstName value. */
  @JsonProperty("firstName")
  private String firstName;

  /**
   * Returns firstName.
   *
   * @return Maycur firstName value.
   */
  public String getFirstName() {
    return firstName;
  }

  /**
   * Sets firstName.
   *
   * @param value Maycur firstName value.
   */
  public void setFirstName(String value) {
    this.firstName = value;
  }

  /** Maycur middleName value. */
  @JsonProperty("middleName")
  private String middleName;

  /**
   * Returns middleName.
   *
   * @return Maycur middleName value.
   */
  public String getMiddleName() {
    return middleName;
  }

  /**
   * Sets middleName.
   *
   * @param value Maycur middleName value.
   */
  public void setMiddleName(String value) {
    this.middleName = value;
  }

  /** Maycur lastName value. */
  @JsonProperty("lastName")
  private String lastName;

  /**
   * Returns lastName.
   *
   * @return Maycur lastName value.
   */
  public String getLastName() {
    return lastName;
  }

  /**
   * Sets lastName.
   *
   * @param value Maycur lastName value.
   */
  public void setLastName(String value) {
    this.lastName = value;
  }
}
