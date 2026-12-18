package cn.smallstrides.feign.spring.maycur;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Enterprise batch details. Successful responses may have null data.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MaycurBatchResult {
  /** Failed batch items when reported by the service. */
  private List<MaycurBatchError> errorData;

  /**
   * @return Failed batch items when reported by the service.
   */
  public List<MaycurBatchError> getErrorData() {
    return errorData;
  }

  /**
   * @param value Failed batch items when reported by the service.
   */
  public void setErrorData(List<MaycurBatchError> value) {
    this.errorData = value;
  }
}
