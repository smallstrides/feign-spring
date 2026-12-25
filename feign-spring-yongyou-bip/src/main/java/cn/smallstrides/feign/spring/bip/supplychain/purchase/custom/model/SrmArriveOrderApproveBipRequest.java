package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for SrmArriveOrderApproveBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SrmArriveOrderApproveBipRequest {
  /** Wire field pk_arriveorder. */
  @JsonProperty("pk_arriveorder")
  private String pk_arriveorder;

  /**
   * @return pk_arriveorder
   */
  @JsonProperty("pk_arriveorder")
  public String getPk_arriveorder() {
    return pk_arriveorder;
  }

  /**
   * @param value pk_arriveorder
   */
  @JsonProperty("pk_arriveorder")
  public void setPk_arriveorder(String value) {
    this.pk_arriveorder = value;
  }
}
