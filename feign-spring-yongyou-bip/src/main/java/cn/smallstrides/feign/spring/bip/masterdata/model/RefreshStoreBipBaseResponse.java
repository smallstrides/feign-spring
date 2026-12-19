package cn.smallstrides.feign.spring.bip.masterdata.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for RefreshStoreBipBaseResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RefreshStoreBipBaseResponse<T> {
  /** Wire field ufinterface. */
  @JsonProperty("ufinterface")
  private T ufinterface;

  /**
   * @return ufinterface
   */
  @JsonProperty("ufinterface")
  public T getUfinterface() {
    return ufinterface;
  }

  /**
   * @param value ufinterface
   */
  @JsonProperty("ufinterface")
  public void setUfinterface(T value) {
    this.ufinterface = value;
  }
}
