package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Optional inclusive update-time bounds encoded as GET query parameters.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LegalEntityQueryRequest {
  /** Update start. */
  private Long updateStart;

  /** Update end. */
  private Long updateEnd;

  /**
   * @return Update start.
   */
  public Long getUpdateStart() {
    return updateStart;
  }

  /**
   * @param value Update start.
   */
  public void setUpdateStart(Long value) {
    this.updateStart = value;
  }

  /**
   * @return Update end.
   */
  public Long getUpdateEnd() {
    return updateEnd;
  }

  /**
   * @param value Update end.
   */
  public void setUpdateEnd(Long value) {
    this.updateEnd = value;
  }
}
