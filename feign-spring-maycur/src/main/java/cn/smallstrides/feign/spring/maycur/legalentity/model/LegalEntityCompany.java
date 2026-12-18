package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Affiliated company returned by company title lookup.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LegalEntityCompany {
  /** Affiliated department company business code. */
  private String bizCode;

  /** Company display name from the query example. */
  private String name;

  /**
   * @return Affiliated department company business code.
   */
  public String getBizCode() {
    return bizCode;
  }

  /**
   * @param value Affiliated department company business code.
   */
  public void setBizCode(String value) {
    this.bizCode = value;
  }

  /**
   * @return Company display name from the query example.
   */
  public String getName() {
    return name;
  }

  /**
   * @param value Company display name from the query example.
   */
  public void setName(String value) {
    this.name = value;
  }
}
