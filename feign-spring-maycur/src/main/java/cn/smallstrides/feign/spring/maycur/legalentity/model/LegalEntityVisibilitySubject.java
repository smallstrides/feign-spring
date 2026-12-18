package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Returned visibility subject; includeChildDept is meaningful for departments only.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LegalEntityVisibilitySubject {
  /** Biz code. */
  private String bizCode;

  /** Type. */
  private String type;

  /** Name. */
  private String name;

  /** Name en. */
  private String nameEn;

  /** Include child dept. */
  private Boolean includeChildDept;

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

  /**
   * @return Name.
   */
  public String getName() {
    return name;
  }

  /**
   * @param value Name.
   */
  public void setName(String value) {
    this.name = value;
  }

  /**
   * @return Name en.
   */
  public String getNameEn() {
    return nameEn;
  }

  /**
   * @param value Name en.
   */
  public void setNameEn(String value) {
    this.nameEn = value;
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
}
