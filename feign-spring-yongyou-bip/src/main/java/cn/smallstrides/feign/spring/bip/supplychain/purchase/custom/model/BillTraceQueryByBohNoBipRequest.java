package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import java.util.Map;

/**
 * Wire model for BillTraceQueryByBohNoBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BillTraceQueryByBohNoBipRequest {
  /** Wire field ufinterface. */
  @JsonProperty("ufinterface")
  private Map<String, JsonNode> ufinterface;

  /**
   * @return ufinterface
   */
  @JsonProperty("ufinterface")
  public Map<String, JsonNode> getUfinterface() {
    return ufinterface;
  }

  /**
   * @param value ufinterface
   */
  @JsonProperty("ufinterface")
  public void setUfinterface(Map<String, JsonNode> value) {
    this.ufinterface = value;
  }

  /** Wire field sender. */
  @JsonProperty("sender")
  private String sender = "default";

  /**
   * @return sender
   */
  @JsonProperty("sender")
  public String getSender() {
    return sender;
  }

  /**
   * @param value sender
   */
  @JsonProperty("sender")
  public void setSender(String value) {
    this.sender = value;
  }

  /** Wire field data. */
  @JsonProperty("data")
  private Map<String, JsonNode> data;

  /**
   * @return data
   */
  @JsonProperty("data")
  public Map<String, JsonNode> getData() {
    return data;
  }

  /**
   * @param value data
   */
  @JsonProperty("data")
  public void setData(Map<String, JsonNode> value) {
    this.data = value;
  }

  /** Wire field bohbillcode. */
  @JsonProperty("bohbillcode")
  private List<String> bohbillcode;

  /**
   * @return bohbillcode
   */
  @JsonProperty("bohbillcode")
  public List<String> getBohbillcode() {
    return bohbillcode;
  }

  /**
   * @param value bohbillcode
   */
  @JsonProperty("bohbillcode")
  public void setBohbillcode(List<String> value) {
    this.bohbillcode = value;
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
