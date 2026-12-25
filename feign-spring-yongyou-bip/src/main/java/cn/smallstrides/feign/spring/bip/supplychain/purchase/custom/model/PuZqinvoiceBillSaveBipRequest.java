package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Wire model for PuZqinvoiceBillSaveBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PuZqinvoiceBillSaveBipRequest {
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

  /** Wire field ntax. */
  @JsonProperty("ntax")
  private String ntax;

  /**
   * @return ntax
   */
  @JsonProperty("ntax")
  public String getNtax() {
    return ntax;
  }

  /**
   * @param value ntax
   */
  @JsonProperty("ntax")
  public void setNtax(String value) {
    this.ntax = value;
  }

  /** Wire field dbilldate. */
  @JsonProperty("dbilldate")
  private String dbilldate;

  /**
   * @return dbilldate
   */
  @JsonProperty("dbilldate")
  public String getDbilldate() {
    return dbilldate;
  }

  /**
   * @param value dbilldate
   */
  @JsonProperty("dbilldate")
  public void setDbilldate(String value) {
    this.dbilldate = value;
  }

  /** Wire field vdef5. */
  @JsonProperty("vdef5")
  private String vdef5;

  /**
   * @return vdef5
   */
  @JsonProperty("vdef5")
  public String getVdef5() {
    return vdef5;
  }

  /**
   * @param value vdef5
   */
  @JsonProperty("vdef5")
  public void setVdef5(String value) {
    this.vdef5 = value;
  }

  /** Wire field vmemo. */
  @JsonProperty("vmemo")
  private String vmemo;

  /**
   * @return vmemo
   */
  @JsonProperty("vmemo")
  public String getVmemo() {
    return vmemo;
  }

  /**
   * @param value vmemo
   */
  @JsonProperty("vmemo")
  public void setVmemo(String value) {
    this.vmemo = value;
  }

  /** Wire field vdef1. */
  @JsonProperty("vdef1")
  private String vdef1;

  /**
   * @return vdef1
   */
  @JsonProperty("vdef1")
  public String getVdef1() {
    return vdef1;
  }

  /**
   * @param value vdef1
   */
  @JsonProperty("vdef1")
  public void setVdef1(String value) {
    this.vdef1 = value;
  }
}
