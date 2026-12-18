package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Adds visibility incrementally without deleting existing subjects; at most 50 subjects.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AddLegalEntityVisibilityRequest {
  /** Biz code. */
  private String bizCode;

  /** Include child dept. */
  private Boolean includeChildDept;

  /** Data authz. */
  private List<VisibilitySubject> dataAuthz;

  /**
   * @return Biz code.
   */
  public String getBizCode() {
    return bizCode;
  }

  /**
   * @param value Biz code.
   */
  public void setBizCode(String value) {
    this.bizCode = value;
  }

  /**
   * @return Include child dept.
   */
  public Boolean getIncludeChildDept() {
    return includeChildDept;
  }

  /**
   * @param value Include child dept.
   */
  public void setIncludeChildDept(Boolean value) {
    this.includeChildDept = value;
  }

  /**
   * @return Data authz.
   */
  public List<VisibilitySubject> getDataAuthz() {
    return dataAuthz;
  }

  /**
   * @param value Data authz.
   */
  public void setDataAuthz(List<VisibilitySubject> value) {
    this.dataAuthz = value;
  }
}
