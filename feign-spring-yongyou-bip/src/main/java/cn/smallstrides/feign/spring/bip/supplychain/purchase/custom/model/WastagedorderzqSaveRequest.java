package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for WastagedorderzqSaveRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class WastagedorderzqSaveRequest {
  /** Wire field bohbillno. */
  @JsonProperty("bohbillno")
  private String bohbillno;

  /**
   * @return bohbillno
   */
  @JsonProperty("bohbillno")
  public String getBohbillno() {
    return bohbillno;
  }

  /**
   * @param value bohbillno
   */
  @JsonProperty("bohbillno")
  public void setBohbillno(String value) {
    this.bohbillno = value;
  }

  /** Wire field signtime. */
  @JsonProperty("signtime")
  private String signtime;

  /**
   * @return signtime
   */
  @JsonProperty("signtime")
  public String getSigntime() {
    return signtime;
  }

  /**
   * @param value signtime
   */
  @JsonProperty("signtime")
  public void setSigntime(String value) {
    this.signtime = value;
  }
}
