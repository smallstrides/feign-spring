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
public class TravelPartnerInfo {
  /** Maycur internalTravelPartner value. */
  @JsonProperty("internalTravelPartner")
  private List<TravelPartner> internalTravelPartner;

  /**
   * Returns internalTravelPartner.
   *
   * @return Maycur internalTravelPartner value.
   */
  public List<TravelPartner> getInternalTravelPartner() {
    return internalTravelPartner;
  }

  /**
   * Sets internalTravelPartner.
   *
   * @param value Maycur internalTravelPartner value.
   */
  public void setInternalTravelPartner(List<TravelPartner> value) {
    this.internalTravelPartner = value;
  }

  /** Maycur externalTravelPartner value. */
  @JsonProperty("externalTravelPartner")
  private List<TravelPartner> externalTravelPartner;

  /**
   * Returns externalTravelPartner.
   *
   * @return Maycur externalTravelPartner value.
   */
  public List<TravelPartner> getExternalTravelPartner() {
    return externalTravelPartner;
  }

  /**
   * Sets externalTravelPartner.
   *
   * @param value Maycur externalTravelPartner value.
   */
  public void setExternalTravelPartner(List<TravelPartner> value) {
    this.externalTravelPartner = value;
  }
}
