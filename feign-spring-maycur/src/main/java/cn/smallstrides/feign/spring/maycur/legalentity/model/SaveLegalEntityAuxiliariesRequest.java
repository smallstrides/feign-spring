package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * One company and up to 50 auxiliary titles; at most 20 company records per import.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SaveLegalEntityAuxiliariesRequest {
  /** Legal entity biz code. */
  private String legalEntityBizCode;

  /** Legal entity auxiliaries. */
  private List<LegalEntityAuxiliary> legalEntityAuxiliaries;

  /**
   * @return Legal entity biz code.
   */
  public String getLegalEntityBizCode() {
    return legalEntityBizCode;
  }

  /**
   * @param value Legal entity biz code.
   */
  public void setLegalEntityBizCode(String value) {
    this.legalEntityBizCode = value;
  }

  /**
   * @return Legal entity auxiliaries.
   */
  public List<LegalEntityAuxiliary> getLegalEntityAuxiliaries() {
    return legalEntityAuxiliaries;
  }

  /**
   * @param value Legal entity auxiliaries.
   */
  public void setLegalEntityAuxiliaries(List<LegalEntityAuxiliary> value) {
    this.legalEntityAuxiliaries = value;
  }
}
