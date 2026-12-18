package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Employee, department or user-group visibility identity; preserve USER_GROUP with its underscore.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class VisibilitySubject {
  /** Biz code. */
  private String bizCode;

  /** Type. */
  private String type;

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
}
