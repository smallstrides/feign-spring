package cn.smallstrides.feign.spring.maycur.exchangerate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Required object wrapper around the custom-rate array.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RateSaveRequest {
  /** Data. */
  private List<RateInput> data;

  /**
   * @return Data.
   */
  @JsonProperty("data")
  public List<RateInput> getData() {
    return data;
  }

  /**
   * @param value Data.
   */
  @JsonProperty("data")
  public void setData(List<RateInput> value) {
    this.data = value;
  }
}
