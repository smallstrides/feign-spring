package cn.smallstrides.feign.spring.bip.platform.basedata.material.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for AssignMaterialBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssignMaterialBipRequest {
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
    private String code;

    /**
     * @return code
     */
    @JsonProperty("code")
    public String getCode() {
      return code;
    }

    /**
     * @param value code
     */
    @JsonProperty("code")
    public void setCode(String value) {
      this.code = value;
    }

    /** Wire field assignorgs. */
    @JsonProperty("assignorgs")
    private List<String> assignorgs;

    /**
     * @return assignorgs
     */
    @JsonProperty("assignorgs")
    public List<String> getAssignorgs() {
      return assignorgs;
    }

    /**
     * @param value assignorgs
     */
    @JsonProperty("assignorgs")
    public void setAssignorgs(List<String> value) {
      this.assignorgs = value;
    }

    /** Wire field version. */
    @JsonProperty("version")
    private String version;

    /**
     * @return version
     */
    @JsonProperty("version")
    public String getVersion() {
      return version;
    }

    /**
     * @param value version
     */
    @JsonProperty("version")
    public void setVersion(String value) {
      this.version = value;
    }

    /** Wire field pk_org. */
    @JsonProperty("pk_org")
    private String pk_org;

    /**
     * @return pk_org
     */
    @JsonProperty("pk_org")
    public String getPk_org() {
      return pk_org;
    }

    /**
     * @param value pk_org
     */
    @JsonProperty("pk_org")
    public void setPk_org(String value) {
      this.pk_org = value;
    }
  }
}
