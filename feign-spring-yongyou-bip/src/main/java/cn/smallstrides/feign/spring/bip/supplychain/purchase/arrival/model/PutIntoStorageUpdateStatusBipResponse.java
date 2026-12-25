package cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for PutIntoStorageUpdateStatusBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStorageUpdateStatusBipResponse {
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
