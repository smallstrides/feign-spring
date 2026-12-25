package cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for AssignSupplierBaseInfoBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssignSupplierBaseInfoBipRequest {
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
    /** Wire field code. */
    @JsonProperty("code")
    private List<String> code;

    /**
     * @return code
     */
    @JsonProperty("code")
    public List<String> getCode() {
      return code;
    }

    /**
     * @param value code
     */
    @JsonProperty("code")
    public void setCode(List<String> value) {
      this.code = value;
    }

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
  }
}
