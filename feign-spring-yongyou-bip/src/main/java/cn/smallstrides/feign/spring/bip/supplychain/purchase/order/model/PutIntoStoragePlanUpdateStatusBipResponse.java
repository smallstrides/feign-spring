package cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for PutIntoStoragePlanUpdateStatusBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStoragePlanUpdateStatusBipResponse {
  /** Wire field pk_order. */
  @JsonProperty("pk_order")
  private String pk_order;

  /**
   * @return pk_order
   */
  @JsonProperty("pk_order")
  public String getPk_order() {
    return pk_order;
  }

  /**
   * @param value pk_order
   */
  @JsonProperty("pk_order")
  public void setPk_order(String value) {
    this.pk_order = value;
  }

  /** Wire field status. */
  @JsonProperty("status")
  private String status;

  /**
   * @return status
   */
  @JsonProperty("status")
  public String getStatus() {
    return status;
  }

  /**
   * @param value status
   */
  @JsonProperty("status")
  public void setStatus(String value) {
    this.status = value;
  }

  /** Wire field message. */
  @JsonProperty("message")
  private String message;

  /**
   * @return message
   */
  @JsonProperty("message")
  public String getMessage() {
    return message;
  }

  /**
   * @param value message
   */
  @JsonProperty("message")
  public void setMessage(String value) {
    this.message = value;
  }
}
