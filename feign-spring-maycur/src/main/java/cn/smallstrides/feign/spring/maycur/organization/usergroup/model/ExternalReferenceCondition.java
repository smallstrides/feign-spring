package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * External reference scope with explicit option details.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExternalReferenceCondition {
  /** Biz code. */
  private String bizCode;

  /** Details. */
  private List<ExternalReferenceOption> details;

  /**
   * @return Biz code.
   */
  public String getBizCode() {
    return bizCode;
  }

  /**
   * @param value Biz code.
   */
  public void setBizCode(String value) {
    this.bizCode = value;
  }

  /**
   * @return Details.
   */
  public List<ExternalReferenceOption> getDetails() {
    return details;
  }

  /**
   * @param value Details.
   */
  public void setDetails(List<ExternalReferenceOption> value) {
    this.details = value;
  }
}
