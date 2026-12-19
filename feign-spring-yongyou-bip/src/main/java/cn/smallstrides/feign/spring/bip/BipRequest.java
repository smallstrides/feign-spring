package cn.smallstrides.feign.spring.bip;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for BipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BipRequest<T> {
  /** Wire field ufinterface. */
  @JsonProperty("ufinterface")
  private BipUfinterface<T> ufinterface;

  /**
   * @return ufinterface
   */
  @JsonProperty("ufinterface")
  public BipUfinterface<T> getUfinterface() {
    return ufinterface;
  }

  /**
   * @param value ufinterface
   */
  @JsonProperty("ufinterface")
  public void setUfinterface(BipUfinterface<T> value) {
    this.ufinterface = value;
  }
}
