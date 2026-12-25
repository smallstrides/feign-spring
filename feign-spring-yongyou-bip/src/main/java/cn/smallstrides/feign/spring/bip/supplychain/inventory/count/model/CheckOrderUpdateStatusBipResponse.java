package cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for CheckOrderUpdateStatusBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CheckOrderUpdateStatusBipResponse {
  /** Wire field cspecialhid. */
  @JsonProperty("cspecialhid")
  private String cspecialhid;

  /**
   * @return cspecialhid
   */
  @JsonProperty("cspecialhid")
  public String getCspecialhid() {
    return cspecialhid;
  }

  /**
   * @param value cspecialhid
   */
  @JsonProperty("cspecialhid")
  public void setCspecialhid(String value) {
    this.cspecialhid = value;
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
