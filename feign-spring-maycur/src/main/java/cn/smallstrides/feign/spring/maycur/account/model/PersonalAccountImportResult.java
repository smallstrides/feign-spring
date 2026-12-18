package cn.smallstrides.feign.spring.maycur.account.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Personal import outcome. hasErrorMsg can be true under outer ACK and success=true.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PersonalAccountImportResult {
  /** Has error msg. */
  private Boolean hasErrorMsg;

  /** Error msg detail. */
  private List<PersonalAccountFailure> errorMsgDetail;

  /**
   * @return Has error msg.
   */
  @JsonProperty("hasErrorMsg")
  public Boolean getHasErrorMsg() {
    return hasErrorMsg;
  }

  /**
   * @param value Has error msg.
   */
  @JsonProperty("hasErrorMsg")
  public void setHasErrorMsg(Boolean value) {
    this.hasErrorMsg = value;
  }

  /**
   * @return Error msg detail.
   */
  @JsonProperty("errorMsgDetail")
  public List<PersonalAccountFailure> getErrorMsgDetail() {
    return errorMsgDetail;
  }

  /**
   * @param value Error msg detail.
   */
  @JsonProperty("errorMsgDetail")
  public void setErrorMsgDetail(List<PersonalAccountFailure> value) {
    this.errorMsgDetail = value;
  }
}
