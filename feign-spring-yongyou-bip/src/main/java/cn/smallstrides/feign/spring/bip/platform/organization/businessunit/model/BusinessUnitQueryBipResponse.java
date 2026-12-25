package cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for BusinessUnitQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BusinessUnitQueryBipResponse {
  /** Wire field code. */
  @JsonProperty("code")
  private String code;

  /**
   * @return code
   */
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  /**
   * @param value code
   */
  @JsonProperty("code")
  public void setCode(String value) {
    this.code = value;
  }
}
