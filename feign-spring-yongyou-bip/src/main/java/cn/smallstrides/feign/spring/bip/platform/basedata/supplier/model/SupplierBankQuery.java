package cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for SupplierBankQuery.
 *
 * @author smallstrides
 */
@com.fasterxml.jackson.annotation.JsonInclude(
    com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL)
public class SupplierBankQuery {
  /** Wire field supp_code. */
  @JsonProperty("supp_code")
  private String supp_code;

  /**
   * @return supp_code
   */
  @JsonProperty("supp_code")
  public String getSupp_code() {
    return supp_code;
  }

  /**
   * @param value supp_code
   */
  @JsonProperty("supp_code")
  public void setSupp_code(String value) {
    this.supp_code = value;
  }

  /** Wire field supp_name. */
  @JsonProperty("supp_name")
  private String supp_name;

  /**
   * @return supp_name
   */
  @JsonProperty("supp_name")
  public String getSupp_name() {
    return supp_name;
  }

  /**
   * @param value supp_name
   */
  @JsonProperty("supp_name")
  public void setSupp_name(String value) {
    this.supp_name = value;
  }

  /** Wire field startdate. */
  @JsonProperty("startdate")
  private String startdate;

  /**
   * @return startdate
   */
  @JsonProperty("startdate")
  public String getStartdate() {
    return startdate;
  }

  /**
   * @param value startdate
   */
  @JsonProperty("startdate")
  public void setStartdate(String value) {
    this.startdate = value;
  }

  /** Wire field enddate. */
  @JsonProperty("enddate")
  private String enddate;

  /**
   * @return enddate
   */
  @JsonProperty("enddate")
  public String getEnddate() {
    return enddate;
  }

  /**
   * @param value enddate
   */
  @JsonProperty("enddate")
  public void setEnddate(String value) {
    this.enddate = value;
  }
}
