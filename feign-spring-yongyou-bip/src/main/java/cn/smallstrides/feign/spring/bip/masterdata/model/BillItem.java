package cn.smallstrides.feign.spring.bip.masterdata.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for BillItem.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BillItem<T> {
  /** Wire field item. */
  @JsonProperty("item")
  private List<T> item;

  /**
   * @return item
   */
  @JsonProperty("item")
  public List<T> getItem() {
    return item;
  }

  /**
   * @param value item
   */
  @JsonProperty("item")
  public void setItem(List<T> value) {
    this.item = value;
  }
}
