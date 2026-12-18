package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Affiliated company input uses businessCode, unlike the query result bizCode.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LegalEntityCompanyInput {
  /** Business code. */
  private String businessCode;

  /**
   * @return Business code.
   */
  public String getBusinessCode() {
    return businessCode;
  }

  /**
   * @param value Business code.
   */
  public void setBusinessCode(String value) {
    this.businessCode = value;
  }
}
