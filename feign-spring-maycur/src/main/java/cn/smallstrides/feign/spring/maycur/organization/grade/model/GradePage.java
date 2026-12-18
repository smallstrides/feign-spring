package cn.smallstrides.feign.spring.maycur.organization.grade.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Typed grade result page; pagination is explicit.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GradePage {
  /** Current page of records. */
  private List<GradeRecord> list;

  /** Next-page flag supplied by the source example. */
  private Boolean hasNextPage;

  /**
   * @return Current page of records.
   */
  public List<GradeRecord> getList() {
    return list;
  }

  /**
   * @param value Current page of records.
   */
  public void setList(List<GradeRecord> value) {
    this.list = value;
  }

  /**
   * @return Next-page flag supplied by the source example.
   */
  public Boolean getHasNextPage() {
    return hasNextPage;
  }

  /**
   * @param value Next-page flag supplied by the source example.
   */
  public void setHasNextPage(Boolean value) {
    this.hasNextPage = value;
  }
}
