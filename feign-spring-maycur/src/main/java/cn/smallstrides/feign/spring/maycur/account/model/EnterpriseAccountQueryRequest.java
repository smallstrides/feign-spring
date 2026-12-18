package cn.smallstrides.feign.spring.maycur.account.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Optional keyword matching enterprise account name, number or bank.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EnterpriseAccountQueryRequest {
  /** Keyword. */
  private String keyword;

  /**
   * @return Keyword.
   */
  @JsonProperty("keyword")
  public String getKeyword() {
    return keyword;
  }

  /**
   * @param value Keyword.
   */
  @JsonProperty("keyword")
  public void setKeyword(String value) {
    this.keyword = value;
  }
}
