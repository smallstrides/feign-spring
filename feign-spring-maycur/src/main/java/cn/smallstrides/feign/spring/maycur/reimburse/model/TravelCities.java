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
public class TravelCities {
  /** Maycur departure value. */
  @JsonProperty("departure")
  private String departure;

  /**
   * Returns departure.
   *
   * @return Maycur departure value.
   */
  public String getDeparture() {
    return departure;
  }

  /**
   * Sets departure.
   *
   * @param value Maycur departure value.
   */
  public void setDeparture(String value) {
    this.departure = value;
  }

  /** Maycur destination value. */
  @JsonProperty("destination")
  private List<String> destination;

  /**
   * Returns destination.
   *
   * @return Maycur destination value.
   */
  public List<String> getDestination() {
    return destination;
  }

  /**
   * Sets destination.
   *
   * @param value Maycur destination value.
   */
  public void setDestination(List<String> value) {
    this.destination = value;
  }
}
