package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for UapbdGeneralnabPriceQueryPriceBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UapbdGeneralnabPriceQueryPriceBipRequest {
  /** Wire field costregioncode. */
  @JsonProperty("costregioncode")
  private List<String> costregioncode;

  /**
   * @return costregioncode
   */
  @JsonProperty("costregioncode")
  public List<String> getCostregioncode() {
    return costregioncode;
  }

  /**
   * @param value costregioncode
   */
  @JsonProperty("costregioncode")
  public void setCostregioncode(List<String> value) {
    this.costregioncode = value;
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

  /** Wire field orgcode. */
  @JsonProperty("orgcode")
  private List<String> orgcode;

  /**
   * @return orgcode
   */
  @JsonProperty("orgcode")
  public List<String> getOrgcode() {
    return orgcode;
  }

  /**
   * @param value orgcode
   */
  @JsonProperty("orgcode")
  public void setOrgcode(List<String> value) {
    this.orgcode = value;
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
