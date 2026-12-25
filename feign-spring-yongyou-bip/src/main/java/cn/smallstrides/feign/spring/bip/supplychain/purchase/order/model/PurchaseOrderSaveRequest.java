package cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * One purchase order inside the required data array.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderSaveRequest {

  /** Purchase order header. */
  @JsonProperty("po_order")
  private PurchaseOrderSaveHeader header;

  /** @return po_order */
  public PurchaseOrderSaveHeader getHeader() {
    return header;
  }

  /** @param value po_order */
  public void setHeader(PurchaseOrderSaveHeader value) {
    this.header = value;
  }

  /** Purchase order lines. */
  @JsonProperty("po_order_b")
  private List<PurchaseOrderSaveLine> lines;

  /** @return po_order_b */
  public List<PurchaseOrderSaveLine> getLines() {
    return lines;
  }

  /** @param value po_order_b */
  public void setLines(List<PurchaseOrderSaveLine> value) {
    this.lines = value;
  }
}
