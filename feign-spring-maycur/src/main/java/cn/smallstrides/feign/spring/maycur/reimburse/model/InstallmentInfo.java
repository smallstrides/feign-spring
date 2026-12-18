package cn.smallstrides.feign.spring.maycur.reimburse.model;

import com.fasterxml.jackson.annotation.*;
import java.util.*;

/**
 * Request model for the documented Maycur reimbursement import contract. Optional fields are
 * omitted when null.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstallmentInfo {
  /** Maycur installmentExpectDate value. */
  @JsonProperty("installmentExpectDate")
  private Long installmentExpectDate;

  /**
   * Returns installmentExpectDate.
   *
   * @return Maycur installmentExpectDate value.
   */
  public Long getInstallmentExpectDate() {
    return installmentExpectDate;
  }

  /**
   * Sets installmentExpectDate.
   *
   * @param value Maycur installmentExpectDate value.
   */
  public void setInstallmentExpectDate(Long value) {
    this.installmentExpectDate = value;
  }

  /** Maycur installmentExpectDateZoneId value. */
  @JsonProperty("installmentExpectDateZoneId")
  private String installmentExpectDateZoneId;

  /**
   * Returns installmentExpectDateZoneId.
   *
   * @return Maycur installmentExpectDateZoneId value.
   */
  public String getInstallmentExpectDateZoneId() {
    return installmentExpectDateZoneId;
  }

  /**
   * Sets installmentExpectDateZoneId.
   *
   * @param value Maycur installmentExpectDateZoneId value.
   */
  public void setInstallmentExpectDateZoneId(String value) {
    this.installmentExpectDateZoneId = value;
  }
}
