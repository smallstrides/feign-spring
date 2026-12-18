package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Removes only explicit visibility subjects from the selected company title.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteLegalEntityVisibilityRequest {
  /** Biz code. */
  private String bizCode;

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
