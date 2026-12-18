package cn.smallstrides.feign.spring.maycur.tax.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Tax authority to synchronize; fullCode refers to a supported non-China location.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaxAuthorityInput {
  /** Authority code. */
  private String authorityCode;

  /** Name zh. */
  private String nameZh;

  /** Name en. */
  private String nameEn;

  /** Full code. */
  private String fullCode;

  /** Org codes. */
  private List<String> orgCodes;

  /** Tax types. */
  private List<TaxTypeInput> taxTypes;

  /**
   * @return Authority code.
   */
  @JsonProperty("authorityCode")
  public String getAuthorityCode() {
    return authorityCode;
  }

  /**
   * @param value Authority code.
   */
  @JsonProperty("authorityCode")
  public void setAuthorityCode(String value) {
    this.authorityCode = value;
  }

  /**
   * @return Name zh.
   */
  @JsonProperty("nameZh")
  public String getNameZh() {
    return nameZh;
  }

  /**
   * @param value Name zh.
   */
  @JsonProperty("nameZh")
  public void setNameZh(String value) {
    this.nameZh = value;
  }

  /**
   * @return Name en.
   */
  @JsonProperty("nameEn")
  public String getNameEn() {
    return nameEn;
  }

  /**
   * @param value Name en.
   */
  @JsonProperty("nameEn")
  public void setNameEn(String value) {
    this.nameEn = value;
  }

  /**
   * @return Full code.
   */
  @JsonProperty("fullCode")
  public String getFullCode() {
    return fullCode;
  }

  /**
   * @param value Full code.
   */
  @JsonProperty("fullCode")
  public void setFullCode(String value) {
    this.fullCode = value;
  }

  /**
   * @return Org codes.
   */
  @JsonProperty("orgCodes")
  public List<String> getOrgCodes() {
    return orgCodes;
  }

  /**
   * @param value Org codes.
   */
  @JsonProperty("orgCodes")
  public void setOrgCodes(List<String> value) {
    this.orgCodes = value;
  }

  /**
   * @return Tax types.
   */
  @JsonProperty("taxTypes")
  public List<TaxTypeInput> getTaxTypes() {
    return taxTypes;
  }

  /**
   * @param value Tax types.
   */
  @JsonProperty("taxTypes")
  public void setTaxTypes(List<TaxTypeInput> value) {
    this.taxTypes = value;
  }
}
