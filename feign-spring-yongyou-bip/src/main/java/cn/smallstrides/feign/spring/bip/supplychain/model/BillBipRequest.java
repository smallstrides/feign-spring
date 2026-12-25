package cn.smallstrides.feign.spring.bip.supplychain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for BillBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BillBipRequest<T> {
  /** Wire field billhead. */
  @JsonProperty("billhead")
  private T billhead;

  /**
   * @return billhead
   */
  @JsonProperty("billhead")
  public T getBillhead() {
    return billhead;
  }

  /**
   * @param value billhead
   */
  @JsonProperty("billhead")
  public void setBillhead(T value) {
    this.billhead = value;
  }
}
