package cn.smallstrides.feign.spring.bip.masterdata.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for RefreshStoreBipResultResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RefreshStoreBipResultResponse {
  /** Wire field filename. */
  @JsonProperty("filename")
  private String filename;

  /**
   * @return filename
   */
  @JsonProperty("filename")
  public String getFilename() {
    return filename;
  }

  /**
   * @param value filename
   */
  @JsonProperty("filename")
  public void setFilename(String value) {
    this.filename = value;
  }

  /** Wire field billtype. */
  @JsonProperty("billtype")
  private String billtype;

  /**
   * @return billtype
   */
  @JsonProperty("billtype")
  public String getBilltype() {
    return billtype;
  }

  /**
   * @param value billtype
   */
  @JsonProperty("billtype")
  public void setBilltype(String value) {
    this.billtype = value;
  }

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

  /** Wire field replace. */
  @JsonProperty("replace")
  private String replace;

  /**
   * @return replace
   */
  @JsonProperty("replace")
  public String getReplace() {
    return replace;
  }

  /**
   * @param value replace
   */
  @JsonProperty("replace")
  public void setReplace(String value) {
    this.replace = value;
  }

  /** Wire field sendresult. */
  @JsonProperty("sendresult")
  private List<Sendresult> sendresult;

  /**
   * @return sendresult
   */
  @JsonProperty("sendresult")
  public List<Sendresult> getSendresult() {
    return sendresult;
  }

  /**
   * @param value sendresult
   */
  @JsonProperty("sendresult")
  public void setSendresult(List<Sendresult> value) {
    this.sendresult = value;
  }

  /** Wire field successful. */
  @JsonProperty("successful")
  private String successful;

  /**
   * @return successful
   */
  @JsonProperty("successful")
  public String getSuccessful() {
    return successful;
  }

  /**
   * @param value successful
   */
  @JsonProperty("successful")
  public void setSuccessful(String value) {
    this.successful = value;
  }

  /**
   * Wire model for Sendresult.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Sendresult {
    /** Wire field resultdescription. */
    @JsonProperty("resultdescription")
    private String resultdescription;

    /**
     * @return resultdescription
     */
    @JsonProperty("resultdescription")
    public String getResultdescription() {
      return resultdescription;
    }

    /**
     * @param value resultdescription
     */
    @JsonProperty("resultdescription")
    public void setResultdescription(String value) {
      this.resultdescription = value;
    }
  }
}
