package cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Saved purchase order returned in the response data object.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderSaveResult {

  /** Purchase order header. */
  @JsonProperty("pu.po_order")
  private PurchaseOrderSaveHeader header;

  /** @return pu.po_order */
  public PurchaseOrderSaveHeader getHeader() {
    return header;
  }

  /** @param value pu.po_order */
  public void setHeader(PurchaseOrderSaveHeader value) {
    this.header = value;
  }

  /** Purchase order lines. */
  @JsonProperty("pu.po_order_b")
  private List<PurchaseOrderSaveLine> lines;

  /** @return pu.po_order_b */
  public List<PurchaseOrderSaveLine> getLines() {
    return lines;
  }

  /** @param value pu.po_order_b */
  public void setLines(List<PurchaseOrderSaveLine> value) {
    this.lines = value;
  }
}
