package cn.smallstrides.feign.spring.bip;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for BipPageRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BipPageRequest {
  /** Wire field pageIndex. */
  @JsonProperty("pageIndex")
  private int pageIndex = 0;

  /**
   * @return pageIndex
   */
  @JsonProperty("pageIndex")
  public int getPageIndex() {
    return pageIndex;
  }

  /**
   * @param value pageIndex
   */
  @JsonProperty("pageIndex")
  public void setPageIndex(int value) {
    this.pageIndex = value;
  }

  /** Wire field pageSize. */
  @JsonProperty("pageSize")
  private int pageSize = 200;

  /**
   * @return pageSize
   */
  @JsonProperty("pageSize")
  public int getPageSize() {
    return pageSize;
  }

  /**
   * @param value pageSize
   */
  @JsonProperty("pageSize")
  public void setPageSize(int value) {
    this.pageSize = value;
  }
}
