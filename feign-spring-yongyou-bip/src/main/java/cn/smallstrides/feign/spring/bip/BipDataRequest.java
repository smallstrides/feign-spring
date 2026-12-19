package cn.smallstrides.feign.spring.bip;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for BipDataRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BipDataRequest<T> {
  /** Wire field data. */
  @JsonProperty("data")
  private List<T> data;

  /**
   * @return data
   */
  @JsonProperty("data")
  public List<T> getData() {
    return data;
  }

  /**
   * @param value data
   */
  @JsonProperty("data")
  public void setData(List<T> value) {
    this.data = value;
  }
}
