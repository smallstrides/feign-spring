package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Explicit voucher update batch of at most 50 items.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepositVoucherRequest {
  /** Items. */
  private List<DepositVoucherItem> items;

  /**
   * @return Items.
   */
  @JsonProperty("items")
  public List<DepositVoucherItem> getItems() {
    return items;
  }

  /**
   * @param value Items.
   */
  @JsonProperty("items")
  public void setItems(List<DepositVoucherItem> value) {
    this.items = value;
  }
}
