package cn.smallstrides.feign.spring.bip;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for BipBillQuery.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BipBillQuery {
  /** Wire field vdef10. */
  @JsonProperty("vdef10")
  private String vdef10;

  /**
   * @return vdef10
   */
  @JsonProperty("vdef10")
  public String getVdef10() {
    return vdef10;
  }

  /**
   * @param value vdef10
   */
  @JsonProperty("vdef10")
  public void setVdef10(String value) {
    this.vdef10 = value;
  }
}
