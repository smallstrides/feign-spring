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
public class TravelTimeRange {
  /** Milliseconds or a currentTime object; the reference table and example differ. */
  @JsonProperty("startDate")
  private Object startDate;

  /**
   * Returns startDate.
   *
   * @return Milliseconds or a currentTime object; the reference table and example differ.
   */
  public Object getStartDate() {
    return startDate;
  }

  /**
   * Sets startDate.
   *
   * @param value Milliseconds or a currentTime object; the reference table and example differ.
   */
  public void setStartDate(Object value) {
    this.startDate = value;
  }

  /** Milliseconds or a currentTime object; the reference table and example differ. */
  @JsonProperty("endDate")
  private Object endDate;

  /**
   * Returns endDate.
   *
   * @return Milliseconds or a currentTime object; the reference table and example differ.
   */
  public Object getEndDate() {
    return endDate;
  }

  /**
   * Sets endDate.
   *
   * @param value Milliseconds or a currentTime object; the reference table and example differ.
   */
  public void setEndDate(Object value) {
    this.endDate = value;
  }
}
