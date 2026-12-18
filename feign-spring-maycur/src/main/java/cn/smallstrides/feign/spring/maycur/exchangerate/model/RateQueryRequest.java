package cn.smallstrides.feign.spring.maycur.exchangerate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Required object wrapper around a single rate lookup.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RateQueryRequest {
  /** Data. */
  private RateQuery data;

  /**
   * @return Data.
   */
  @JsonProperty("data")
  public RateQuery getData() {
    return data;
  }

  /**
   * @param value Data.
   */
  @JsonProperty("data")
  public void setData(RateQuery value) {
    this.data = value;
  }
}
