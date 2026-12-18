package cn.smallstrides.feign.spring.maycur.tax.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Committed authority count and node errors. The source does not require an outer success flag.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaxSyncResult {
  /** Succeeded. */
  private Integer succeeded;

  /** Errors. */
  private List<TaxSyncError> errors;

  /**
   * @return Succeeded.
   */
  @JsonProperty("succeeded")
  public Integer getSucceeded() {
    return succeeded;
  }

  /**
   * @param value Succeeded.
   */
  @JsonProperty("succeeded")
  public void setSucceeded(Integer value) {
    this.succeeded = value;
  }

  /**
   * @return Errors.
   */
  @JsonProperty("errors")
  public List<TaxSyncError> getErrors() {
    return errors;
  }

  /**
   * @param value Errors.
   */
  @JsonProperty("errors")
  public void setErrors(List<TaxSyncError> value) {
    this.errors = value;
  }
}
