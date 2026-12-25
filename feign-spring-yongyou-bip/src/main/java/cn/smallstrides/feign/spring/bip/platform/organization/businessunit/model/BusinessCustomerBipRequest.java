package cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for BusinessCustomerBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BusinessCustomerBipRequest {
  /** Wire field ufinterface. */
  @JsonProperty("ufinterface")
  private QueryBody ufinterface;

  /**
   * @return ufinterface
   */
  @JsonProperty("ufinterface")
  public QueryBody getUfinterface() {
    return ufinterface;
  }

  /**
   * @param value ufinterface
   */
  @JsonProperty("ufinterface")
  public void setUfinterface(QueryBody value) {
    this.ufinterface = value;
  }

  /**
   * Wire model for QueryBody.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class QueryBody {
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
    private QueryCondition data;

    /**
     * @return data
     */
    @JsonProperty("data")
    public QueryCondition getData() {
      return data;
    }

    /**
     * @param value data
     */
    @JsonProperty("data")
    public void setData(QueryCondition value) {
      this.data = value;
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
  }

  /**
   * Wire model for QueryCondition.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class QueryCondition {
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

    /** Wire field taxpayerid. */
    @JsonProperty("taxpayerid")
    private List<String> taxpayerid;

    /**
     * @return taxpayerid
     */
    @JsonProperty("taxpayerid")
    public List<String> getTaxpayerid() {
      return taxpayerid;
    }

    /**
     * @param value taxpayerid
     */
    @JsonProperty("taxpayerid")
    public void setTaxpayerid(List<String> value) {
      this.taxpayerid = value;
    }

    /** Wire field pk_custclass. */
    @JsonProperty("pk_custclass")
    private List<String> pk_custclass;

    /**
     * @return pk_custclass
     */
    @JsonProperty("pk_custclass")
    public List<String> getPk_custclass() {
      return pk_custclass;
    }

    /**
     * @param value pk_custclass
     */
    @JsonProperty("pk_custclass")
    public void setPk_custclass(List<String> value) {
      this.pk_custclass = value;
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
    private Long pageIndex;

    /**
     * @return pageIndex
     */
    @JsonProperty("pageIndex")
    public Long getPageIndex() {
      return pageIndex;
    }

    /**
     * @param value pageIndex
     */
    @JsonProperty("pageIndex")
    public void setPageIndex(Long value) {
      this.pageIndex = value;
    }

    /** Wire field pageSize. */
    @JsonProperty("pageSize")
    private Long pageSize;

    /**
     * @return pageSize
     */
    @JsonProperty("pageSize")
    public Long getPageSize() {
      return pageSize;
    }

    /**
     * @param value pageSize
     */
    @JsonProperty("pageSize")
    public void setPageSize(Long value) {
      this.pageSize = value;
    }
  }
}
