package cn.smallstrides.feign.spring.bip;

import com.fasterxml.jackson.annotation.*;
import java.util.*;

/**
 * Complete source response pagination, including its string page index.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BipPageInfo {
  /** Wire field pageIndex. */
  private String pageIndex;

  /** Wire field pageSize. */
  private Integer pageSize;

  /** Wire field total. */
  private Integer total;

  /** Wire field totalPage. */
  private Integer totalPage;

  /**
   * @return wire field pageIndex
   */
  @JsonProperty("pageIndex")
  public String getPageIndex() {
    return pageIndex;
  }

  /**
   * @param value wire field pageIndex
   */
  @JsonProperty("pageIndex")
  public void setPageIndex(String value) {
    pageIndex = value;
  }

  /**
   * @return wire field pageSize
   */
  @JsonProperty("pageSize")
  public Integer getPageSize() {
    return pageSize;
  }

  /**
   * @param value wire field pageSize
   */
  @JsonProperty("pageSize")
  public void setPageSize(Integer value) {
    pageSize = value;
  }

  /**
   * @return wire field total
   */
  @JsonProperty("total")
  public Integer getTotal() {
    return total;
  }

  /**
   * @param value wire field total
   */
  @JsonProperty("total")
  public void setTotal(Integer value) {
    total = value;
  }

  /**
   * @return wire field totalPage
   */
  @JsonProperty("totalPage")
  public Integer getTotalPage() {
    return totalPage;
  }

  /**
   * @param value wire field totalPage
   */
  @JsonProperty("totalPage")
  public void setTotalPage(Integer value) {
    totalPage = value;
  }
}
