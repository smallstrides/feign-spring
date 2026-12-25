package cn.smallstrides.feign.spring.bip.supplychain.sales.order.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for ApproveSaleOrderOperationRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApproveSaleOrderOperationRequest {
  /** Wire field pushNo. */
  @JsonProperty("pushNo")
  private String pushNo;

  /**
   * @return pushNo
   */
  @JsonProperty("pushNo")
  public String getPushNo() {
    return pushNo;
  }

  /**
   * @param value pushNo
   */
  @JsonProperty("pushNo")
  public void setPushNo(String value) {
    this.pushNo = value;
  }

  /** Wire field csaleorderid. */
  @JsonProperty("csaleorderid")
  private List<String> csaleorderid;

  /**
   * @return csaleorderid
   */
  @JsonProperty("csaleorderid")
  public List<String> getCsaleorderid() {
    return csaleorderid;
  }

  /**
   * @param value csaleorderid
   */
  @JsonProperty("csaleorderid")
  public void setCsaleorderid(List<String> value) {
    this.csaleorderid = value;
  }
}
