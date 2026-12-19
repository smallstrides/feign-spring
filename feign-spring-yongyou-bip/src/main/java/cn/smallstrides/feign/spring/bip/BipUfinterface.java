package cn.smallstrides.feign.spring.bip;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for BipUfinterface.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BipUfinterface<T> {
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
  private T data;

  /**
   * @return data
   */
  @JsonProperty("data")
  public T getData() {
    return data;
  }

  /**
   * @param value data
   */
  @JsonProperty("data")
  public void setData(T value) {
    this.data = value;
  }

  /** Wire field pageInfo. */
  @JsonProperty("pageInfo")
  private BipPageRequest pageInfo;

  /**
   * @return pageInfo
   */
  @JsonProperty("pageInfo")
  public BipPageRequest getPageInfo() {
    return pageInfo;
  }

  /**
   * @param value pageInfo
   */
  @JsonProperty("pageInfo")
  public void setPageInfo(BipPageRequest value) {
    this.pageInfo = value;
  }
}
