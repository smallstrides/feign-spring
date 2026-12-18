package cn.smallstrides.feign.spring.maycur.platform.formsubtype.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;

/**
 * Platform form-subtype page.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PlatformFormSubTypePage {
  /** Whether another page exists. */
  @JsonProperty("hasNextPage")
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

  /** Employee-visible form subtypes for this page. */
  @JsonProperty("list")
  private List<PlatformFormSubType> list;

  /**
   * @return Employee-visible form subtypes for this page.
   */
  public List<PlatformFormSubType> getList() {
    return list;
  }

  /**
   * @param value Employee-visible form subtypes for this page.
   */
  public void setList(List<PlatformFormSubType> value) {
    list = value;
  }
}
