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
public class TravelRoute {
  /** Maycur travelCities value. */
  @JsonProperty("travelCities")
  private TravelCities travelCities;

  /**
   * Returns travelCities.
   *
   * @return Maycur travelCities value.
   */
  public TravelCities getTravelCities() {
    return travelCities;
  }

  /**
   * Sets travelCities.
   *
   * @param value Maycur travelCities value.
   */
  public void setTravelCities(TravelCities value) {
    this.travelCities = value;
  }

  /** Maycur travelCitiesPFC value. */
  @JsonProperty("travelCitiesPFC")
  private TravelCities travelCitiesPFC;

  /**
   * Returns travelCitiesPFC.
   *
   * @return Maycur travelCitiesPFC value.
   */
  public TravelCities getTravelCitiesPFC() {
    return travelCitiesPFC;
  }

  /**
   * Sets travelCitiesPFC.
   *
   * @param value Maycur travelCitiesPFC value.
   */
  public void setTravelCitiesPFC(TravelCities value) {
    this.travelCitiesPFC = value;
  }

  /** Maycur travelTimeRange value. */
  @JsonProperty("travelTimeRange")
  private TravelTimeRange travelTimeRange;

  /**
   * Returns travelTimeRange.
   *
   * @return Maycur travelTimeRange value.
   */
  public TravelTimeRange getTravelTimeRange() {
    return travelTimeRange;
  }

  /**
   * Sets travelTimeRange.
   *
   * @param value Maycur travelTimeRange value.
   */
  public void setTravelTimeRange(TravelTimeRange value) {
    this.travelTimeRange = value;
  }

  /** Maycur travelDays value. */
  @JsonProperty("travelDays")
  private BigDecimal travelDays;

  /**
   * Returns travelDays.
   *
   * @return Maycur travelDays value.
   */
  public BigDecimal getTravelDays() {
    return travelDays;
  }

  /**
   * Sets travelDays.
   *
   * @param value Maycur travelDays value.
   */
  public void setTravelDays(BigDecimal value) {
    this.travelDays = value;
  }

  /** Maycur tripWay value. */
  @JsonProperty("tripWay")
  private String tripWay;

  /**
   * Returns tripWay.
   *
   * @return Maycur tripWay value.
   */
  public String getTripWay() {
    return tripWay;
  }

  /**
   * Sets tripWay.
   *
   * @param value Maycur tripWay value.
   */
  public void setTripWay(String value) {
    this.tripWay = value;
  }

  /** Maycur travelPartnerInfo value. */
  @JsonProperty("travelPartnerInfo")
  private TravelPartnerInfo travelPartnerInfo;

  /**
   * Returns travelPartnerInfo.
   *
   * @return Maycur travelPartnerInfo value.
   */
  public TravelPartnerInfo getTravelPartnerInfo() {
    return travelPartnerInfo;
  }

  /**
   * Sets travelPartnerInfo.
   *
   * @param value Maycur travelPartnerInfo value.
   */
  public void setTravelPartnerInfo(TravelPartnerInfo value) {
    this.travelPartnerInfo = value;
  }

  /** Maycur customObject value. */
  @JsonProperty("customObject")
  private Map<String, Object> customObject;

  /**
   * Returns customObject.
   *
   * @return Maycur customObject value.
   */
  public Map<String, Object> getCustomObject() {
    return customObject;
  }

  /**
   * Sets customObject.
   *
   * @param value Maycur customObject value.
   */
  public void setCustomObject(Map<String, Object> value) {
    this.customObject = value;
  }

  /** Maycur applicationExpenseCodeList value. */
  @JsonProperty("applicationExpenseCodeList")
  private List<String> applicationExpenseCodeList;

  /**
   * Returns applicationExpenseCodeList.
   *
   * @return Maycur applicationExpenseCodeList value.
   */
  public List<String> getApplicationExpenseCodeList() {
    return applicationExpenseCodeList;
  }

  /**
   * Sets applicationExpenseCodeList.
   *
   * @param value Maycur applicationExpenseCodeList value.
   */
  public void setApplicationExpenseCodeList(List<String> value) {
    this.applicationExpenseCodeList = value;
  }
}
