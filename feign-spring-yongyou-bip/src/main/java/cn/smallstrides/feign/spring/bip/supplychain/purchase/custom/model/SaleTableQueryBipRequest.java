package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for SaleTableQueryBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SaleTableQueryBipRequest {
  /** Wire field pk_org. */
  @JsonProperty("pk_org")
  private List<String> pk_org;

  /**
   * @return pk_org
   */
  @JsonProperty("pk_org")
  public List<String> getPk_org() {
    return pk_org;
  }

  /**
   * @param value pk_org
   */
  @JsonProperty("pk_org")
  public void setPk_org(List<String> value) {
    this.pk_org = value;
  }

  /** Wire field pk_group. */
  @JsonProperty("pk_group")
  private String pk_group;

  /**
   * @return pk_group
   */
  @JsonProperty("pk_group")
  public String getPk_group() {
    return pk_group;
  }

  /**
   * @param value pk_group
   */
  @JsonProperty("pk_group")
  public void setPk_group(String value) {
    this.pk_group = value;
  }

  /** Wire field tariffcode. */
  @JsonProperty("tariffcode")
  private List<String> tariffcode;

  /**
   * @return tariffcode
   */
  @JsonProperty("tariffcode")
  public List<String> getTariffcode() {
    return tariffcode;
  }

  /**
   * @param value tariffcode
   */
  @JsonProperty("tariffcode")
  public void setTariffcode(List<String> value) {
    this.tariffcode = value;
  }

  /** Wire field materialcode. */
  @JsonProperty("materialcode")
  private List<String> materialcode;

  /**
   * @return materialcode
   */
  @JsonProperty("materialcode")
  public List<String> getMaterialcode() {
    return materialcode;
  }

  /**
   * @param value materialcode
   */
  @JsonProperty("materialcode")
  public void setMaterialcode(List<String> value) {
    this.materialcode = value;
  }

  /** Wire field customercode. */
  @JsonProperty("customercode")
  private List<String> customercode;

  /**
   * @return customercode
   */
  @JsonProperty("customercode")
  public List<String> getCustomercode() {
    return customercode;
  }

  /**
   * @param value customercode
   */
  @JsonProperty("customercode")
  public void setCustomercode(List<String> value) {
    this.customercode = value;
  }

  /** Wire field ts. */
  @JsonProperty("ts")
  private String ts;

  /**
   * @return ts
   */
  @JsonProperty("ts")
  public String getTs() {
    return ts;
  }

  /**
   * @param value ts
   */
  @JsonProperty("ts")
  public void setTs(String value) {
    this.ts = value;
  }
}
