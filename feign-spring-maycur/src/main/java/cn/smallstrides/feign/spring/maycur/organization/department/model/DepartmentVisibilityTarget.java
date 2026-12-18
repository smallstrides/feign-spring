package cn.smallstrides.feign.spring.maycur.organization.department.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * An explicitly visible employee or department identified by type and business code.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepartmentVisibilityTarget {
  /** Type. */
  private String type;

  /** Biz code. */
  private String bizCode;

  /**
   * @return Type.
   */
  public String getType() {
    return type;
  }

  /**
   * @param value Type.
   */
  public void setType(String value) {
    this.type = value;
  }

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
}
