package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Deposit ledger page with explicit next-page flag.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepositBookPage {
  /** Has next page. */
  private Boolean hasNextPage;

  /** List. */
  private List<DepositBookRecord> list;

  /**
   * @return Has next page.
   */
  @JsonProperty("hasNextPage")
  public Boolean getHasNextPage() {
    return hasNextPage;
  }

  /**
   * @param value Has next page.
   */
  @JsonProperty("hasNextPage")
  public void setHasNextPage(Boolean value) {
    this.hasNextPage = value;
  }

  /**
   * @return List.
   */
  @JsonProperty("list")
  public List<DepositBookRecord> getList() {
    return list;
  }

  /**
   * @param value List.
   */
  @JsonProperty("list")
  public void setList(List<DepositBookRecord> value) {
    this.list = value;
  }
}
