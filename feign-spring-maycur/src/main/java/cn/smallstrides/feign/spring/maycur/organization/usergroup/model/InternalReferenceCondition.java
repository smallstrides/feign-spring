package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Internal reference scope; conflicting table and example field names are preserved separately.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InternalReferenceCondition {
  /** Biz code. */
  private String bizCode;

  /** Detail biz codes. */
  private List<String> detailBizCodes;

  /** Sample-only alternative to detailBizCodes; acceptance must be confirmed with Maycur. */
  private List<String> details;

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
   * @return Detail biz codes.
   */
  public List<String> getDetailBizCodes() {
    return detailBizCodes;
  }

  /**
   * @param value Detail biz codes.
   */
  public void setDetailBizCodes(List<String> value) {
    this.detailBizCodes = value;
  }

  /**
   * @return Sample-only alternative to detailBizCodes; acceptance must be confirmed with Maycur.
   */
  public List<String> getDetails() {
    return details;
  }

  /**
   * @param value Sample-only alternative to detailBizCodes; acceptance must be confirmed with
   *     Maycur.
   */
  public void setDetails(List<String> value) {
    this.details = value;
  }
}
