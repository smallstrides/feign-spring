package cn.smallstrides.feign.spring.maycur.account.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Personal deletion result; a successful response may be an empty object.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PersonalAccountDeleteResult {
  /** Failed deletion rows when supplied by the service. */
  private List<PersonalAccountDeleteError> errorData;

  /**
   * @return Failed deletion rows when supplied by the service.
   */
  @JsonProperty("errorData")
  public List<PersonalAccountDeleteError> getErrorData() {
    return errorData;
  }

  /**
   * @param value Failed deletion rows when supplied by the service.
   */
  @JsonProperty("errorData")
  public void setErrorData(List<PersonalAccountDeleteError> value) {
    this.errorData = value;
  }
}
