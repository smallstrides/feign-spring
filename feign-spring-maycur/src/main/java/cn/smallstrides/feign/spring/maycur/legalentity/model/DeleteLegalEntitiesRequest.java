package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Explicit company title business codes to delete.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteLegalEntitiesRequest {
  /** Biz codes. */
  private List<String> bizCodes;

  /**
   * @return Biz codes.
   */
  public List<String> getBizCodes() {
    return bizCodes;
  }

  /**
   * @param value Biz codes.
   */
  public void setBizCodes(List<String> value) {
    this.bizCodes = value;
  }
}
