package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Successfully updated voucher row. idx is explicitly zero-based on this operation.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepositVoucherSuccess {
  /** Idx. */
  private Integer idx;

  /** Reimburse code. */
  private String reimburseCode;

  /** Deposit no. */
  private String depositNo;

  /** External voucher no. */
  private String externalVoucherNo;

  /**
   * @return Idx.
   */
  @JsonProperty("idx")
  public Integer getIdx() {
    return idx;
  }

  /**
   * @param value Idx.
   */
  @JsonProperty("idx")
  public void setIdx(Integer value) {
    this.idx = value;
  }

  /**
   * @return Reimburse code.
   */
  @JsonProperty("reimburseCode")
  public String getReimburseCode() {
    return reimburseCode;
  }

  /**
   * @param value Reimburse code.
   */
  @JsonProperty("reimburseCode")
  public void setReimburseCode(String value) {
    this.reimburseCode = value;
  }

  /**
   * @return Deposit no.
   */
  @JsonProperty("depositNo")
  public String getDepositNo() {
    return depositNo;
  }

  /**
   * @param value Deposit no.
   */
  @JsonProperty("depositNo")
  public void setDepositNo(String value) {
    this.depositNo = value;
  }

  /**
   * @return External voucher no.
   */
  @JsonProperty("externalVoucherNo")
  public String getExternalVoucherNo() {
    return externalVoucherNo;
  }

  /**
   * @param value External voucher no.
   */
  @JsonProperty("externalVoucherNo")
  public void setExternalVoucherNo(String value) {
    this.externalVoucherNo = value;
  }
}
