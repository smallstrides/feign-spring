package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for StoreQueryBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class StoreQueryBipRequest {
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

  /** Wire field name. */
  @JsonProperty("name")
  private List<String> name;

  /**
   * @return name
   */
  @JsonProperty("name")
  public List<String> getName() {
    return name;
  }

  /**
   * @param value name
   */
  @JsonProperty("name")
  public void setName(List<String> value) {
    this.name = value;
  }

  /** Wire field enablestate. */
  @JsonProperty("enablestate")
  private String enablestate;

  /**
   * @return enablestate
   */
  @JsonProperty("enablestate")
  public String getEnablestate() {
    return enablestate;
  }

  /**
   * @param value enablestate
   */
  @JsonProperty("enablestate")
  public void setEnablestate(String value) {
    this.enablestate = value;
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

  /** Wire field pageInfo. */
  @JsonProperty("pageInfo")
  private PageInfo pageInfo;

  /**
   * @return pageInfo
   */
  @JsonProperty("pageInfo")
  public PageInfo getPageInfo() {
    return pageInfo;
  }

  /**
   * @param value pageInfo
   */
  @JsonProperty("pageInfo")
  public void setPageInfo(PageInfo value) {
    this.pageInfo = value;
  }

  /**
   * Wire model for PageInfo.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PageInfo {
    /** Wire field pageIndex. */
    @JsonProperty("pageIndex")
    private String pageIndex;

    /**
     * @return pageIndex
     */
    @JsonProperty("pageIndex")
    public String getPageIndex() {
      return pageIndex;
    }

    /**
     * @param value pageIndex
     */
    @JsonProperty("pageIndex")
    public void setPageIndex(String value) {
      this.pageIndex = value;
    }

    /** Wire field pageSize. */
    @JsonProperty("pageSize")
    private String pageSize;

    /**
     * @return pageSize
     */
    @JsonProperty("pageSize")
    public String getPageSize() {
      return pageSize;
    }

    /**
     * @param value pageSize
     */
    @JsonProperty("pageSize")
    public void setPageSize(String value) {
      this.pageSize = value;
    }
  }
}
