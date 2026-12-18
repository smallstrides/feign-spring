package cn.smallstrides.feign.spring.maycur.credit.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Current exact credit score, rank and optional adjustment details.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreditDetail {
  /** Credit score. */
  private java.math.BigDecimal creditScore;

  /** Credit rank. */
  private String creditRank;

  /** Credit adjust details. */
  private List<CreditAdjustmentDetail> creditAdjustDetails;

  /**
   * @return Credit score.
   */
  @JsonProperty("creditScore")
  public java.math.BigDecimal getCreditScore() {
    return creditScore;
  }

  /**
   * @param value Credit score.
   */
  @JsonProperty("creditScore")
  public void setCreditScore(java.math.BigDecimal value) {
    this.creditScore = value;
  }

  /**
   * @return Credit rank.
   */
  @JsonProperty("creditRank")
  public String getCreditRank() {
    return creditRank;
  }

  /**
   * @param value Credit rank.
   */
  @JsonProperty("creditRank")
  public void setCreditRank(String value) {
    this.creditRank = value;
  }

  /**
   * @return Credit adjust details.
   */
  @JsonProperty("creditAdjustDetails")
  public List<CreditAdjustmentDetail> getCreditAdjustDetails() {
    return creditAdjustDetails;
  }

  /**
   * @param value Credit adjust details.
   */
  @JsonProperty("creditAdjustDetails")
  public void setCreditAdjustDetails(List<CreditAdjustmentDetail> value) {
    this.creditAdjustDetails = value;
  }
}
