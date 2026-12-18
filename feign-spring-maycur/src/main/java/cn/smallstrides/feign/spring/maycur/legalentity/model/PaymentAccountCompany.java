package cn.smallstrides.feign.spring.maycur.legalentity.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Company business code in the standalone payment-account scope table.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PaymentAccountCompany {
  /** Biz code. */
  private String bizCode;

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
