package cn.smallstrides.feign.spring.maycur.location.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Address hierarchy with the service-provided ordered parent path.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PlaceHierarchy {
  /** Full code. */
  private String fullCode;

  /** Dh code. */
  private String dhCode;

  /** Full codes. */
  private List<String> fullCodes;

  /**
   * @return Full code.
   */
  @JsonProperty("fullCode")
  public String getFullCode() {
    return fullCode;
  }

  /**
   * @param value Full code.
   */
  @JsonProperty("fullCode")
  public void setFullCode(String value) {
    this.fullCode = value;
  }

  /**
   * @return Dh code.
   */
  @JsonProperty("dhCode")
  public String getDhCode() {
    return dhCode;
  }

  /**
   * @param value Dh code.
   */
  @JsonProperty("dhCode")
  public void setDhCode(String value) {
    this.dhCode = value;
  }

  /**
   * @return Full codes.
   */
  @JsonProperty("fullCodes")
  public List<String> getFullCodes() {
    return fullCodes;
  }

  /**
   * @param value Full codes.
   */
  @JsonProperty("fullCodes")
  public void setFullCodes(List<String> value) {
    this.fullCodes = value;
  }
}
