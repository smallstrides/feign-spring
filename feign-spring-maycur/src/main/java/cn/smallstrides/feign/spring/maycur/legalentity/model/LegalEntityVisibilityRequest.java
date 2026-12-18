package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Visibility lookup by company and subject type with page size at most 50.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LegalEntityVisibilityRequest {
  /** Biz code. */
  private String bizCode;

  /** Type. */
  private String type;

  /** Page no. */
  private Integer pageNo;

  /** Page size. */
  private Integer pageSize;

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
   * @return Page no.
   */
  public Integer getPageNo() {
    return pageNo;
  }

  /**
   * @param value Page no.
   */
  public void setPageNo(Integer value) {
    this.pageNo = value;
  }

  /**
   * @return Page size.
   */
  public Integer getPageSize() {
    return pageSize;
  }

  /**
   * @param value Page size.
   */
  public void setPageSize(Integer value) {
    this.pageSize = value;
  }
}
