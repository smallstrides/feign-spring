package cn.smallstrides.feign.spring.maycur.sign.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;

/**
 * Page of completed signing records.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SmartSignPage {
  /** Whether another page exists. */
  private Boolean hasNextPage;

  /**
   * @return Whether another page exists.
   */
  public Boolean getHasNextPage() {
    return hasNextPage;
  }

  /**
   * @param value Whether another page exists.
   */
  public void setHasNextPage(Boolean value) {
    hasNextPage = value;
  }

  /** Records returned for this page. */
  private List<SmartSignRecord> list;

  /**
   * @return Records returned for this page.
   */
  public List<SmartSignRecord> getList() {
    return list;
  }

  /**
   * @param value Records returned for this page.
   */
  public void setList(List<SmartSignRecord> value) {
    list = value;
  }
}
