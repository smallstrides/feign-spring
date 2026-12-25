package cn.smallstrides.feign.spring.bip.platform.basedata.customer.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for AssignCustomerBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssignCustomerBipRequest {
  /** Wire field sender. */
  @JsonProperty("sender")
  private String sender;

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
  private AssignData data;

  /**
   * @return data
   */
  @JsonProperty("data")
  public AssignData getData() {
    return data;
  }

  /**
   * @param value data
   */
  @JsonProperty("data")
  public void setData(AssignData value) {
    this.data = value;
  }

  /**
   * Wire model for AssignData.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class AssignData {
    /** Wire field customer. */
    @JsonProperty("customer")
    private List<String> customer;

    /**
     * @return customer
     */
    @JsonProperty("customer")
    public List<String> getCustomer() {
      return customer;
    }

    /**
     * @param value customer
     */
    @JsonProperty("customer")
    public void setCustomer(List<String> value) {
      this.customer = value;
    }

    /** Wire field org. */
    @JsonProperty("org")
    private List<String> org;

    /**
     * @return org
     */
    @JsonProperty("org")
    public List<String> getOrg() {
      return org;
    }

    /**
     * @param value org
     */
    @JsonProperty("org")
    public void setOrg(List<String> value) {
      this.org = value;
    }
  }
}
