package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Departure and destination city dimensions.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CostRuleCity {
  /** Departure. */
  private String departure;

  /** Destination. */
  private String destination;

  /**
   * @return Departure.
   */
  @JsonProperty("departure")
  public String getDeparture() {
    return departure;
  }

  /**
   * @param value Departure.
   */
  @JsonProperty("departure")
  public void setDeparture(String value) {
    this.departure = value;
  }

  /**
   * @return Destination.
   */
  @JsonProperty("destination")
  public String getDestination() {
    return destination;
  }

  /**
   * @param value Destination.
   */
  @JsonProperty("destination")
  public void setDestination(String value) {
    this.destination = value;
  }
}
