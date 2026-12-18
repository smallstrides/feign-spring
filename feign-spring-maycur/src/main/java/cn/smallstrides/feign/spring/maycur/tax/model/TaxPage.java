package cn.smallstrides.feign.spring.maycur.tax.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Tax query data object with its own nested data array.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaxPage {
  /** Total. */
  private Long total;

  /** Data. */
  private List<TaxQueryRow> data;

  /**
   * @return Total.
   */
  @JsonProperty("total")
  public Long getTotal() {
    return total;
  }

  /**
   * @param value Total.
   */
  @JsonProperty("total")
  public void setTotal(Long value) {
    this.total = value;
  }

  /**
   * @return Data.
   */
  @JsonProperty("data")
  public List<TaxQueryRow> getData() {
    return data;
  }

  /**
   * @param value Data.
   */
  @JsonProperty("data")
  public void setData(List<TaxQueryRow> value) {
    this.data = value;
  }
}
