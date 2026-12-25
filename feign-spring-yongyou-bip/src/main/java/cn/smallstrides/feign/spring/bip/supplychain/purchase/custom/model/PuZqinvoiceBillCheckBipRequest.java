package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for PuZqinvoiceBillCheckBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PuZqinvoiceBillCheckBipRequest {
  /** Wire field vdef2. */
  @JsonProperty("vdef2")
  private String vdef2;

  /**
   * @return vdef2
   */
  @JsonProperty("vdef2")
  public String getVdef2() {
    return vdef2;
  }

  /**
   * @param value vdef2
   */
  @JsonProperty("vdef2")
  public void setVdef2(String value) {
    this.vdef2 = value;
  }

  /** Wire field begin_dbilldate. */
  @JsonProperty("begin_dbilldate")
  private String begin_dbilldate;

  /**
   * @return begin_dbilldate
   */
  @JsonProperty("begin_dbilldate")
  public String getBegin_dbilldate() {
    return begin_dbilldate;
  }

  /**
   * @param value begin_dbilldate
   */
  @JsonProperty("begin_dbilldate")
  public void setBegin_dbilldate(String value) {
    this.begin_dbilldate = value;
  }

  /** Wire field end_dbilldate. */
  @JsonProperty("end_dbilldate")
  private String end_dbilldate;

  /**
   * @return end_dbilldate
   */
  @JsonProperty("end_dbilldate")
  public String getEnd_dbilldate() {
    return end_dbilldate;
  }

  /**
   * @param value end_dbilldate
   */
  @JsonProperty("end_dbilldate")
  public void setEnd_dbilldate(String value) {
    this.end_dbilldate = value;
  }

  /** Wire field ntotalorigmny. */
  @JsonProperty("ntotalorigmny")
  private String ntotalorigmny;

  /**
   * @return ntotalorigmny
   */
  @JsonProperty("ntotalorigmny")
  public String getNtotalorigmny() {
    return ntotalorigmny;
  }

  /**
   * @param value ntotalorigmny
   */
  @JsonProperty("ntotalorigmny")
  public void setNtotalorigmny(String value) {
    this.ntotalorigmny = value;
  }
}
