package cn.smallstrides.feign.spring.bip.finance.inventoryaccounting.report.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for SumGatherCommonQueryRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SumGatherCommonQueryRequest {
  /** Wire field pk_org. */
  @JsonProperty("pk_org")
  private String pk_org;

  /**
   * @return pk_org
   */
  @JsonProperty("pk_org")
  public String getPk_org() {
    return pk_org;
  }

  /**
   * @param value pk_org
   */
  @JsonProperty("pk_org")
  public void setPk_org(String value) {
    this.pk_org = value;
  }

  /** Wire field code. */
  @JsonProperty("code")
  private List<String> code;

  /**
   * @return code
   */
  @JsonProperty("code")
  public List<String> getCode() {
    return code;
  }

  /**
   * @param value code
   */
  @JsonProperty("code")
  public void setCode(List<String> value) {
    this.code = value;
  }

  /** Wire field dbilldate. */
  @JsonProperty("dbilldate")
  private List<String> dbilldate;

  /**
   * @return dbilldate
   */
  @JsonProperty("dbilldate")
  public List<String> getDbilldate() {
    return dbilldate;
  }

  /**
   * @param value dbilldate
   */
  @JsonProperty("dbilldate")
  public void setDbilldate(List<String> value) {
    this.dbilldate = value;
  }

  /** Wire field caccountperiod. */
  @JsonProperty("caccountperiod")
  private List<String> caccountperiod;

  /**
   * @return caccountperiod
   */
  @JsonProperty("caccountperiod")
  public List<String> getCaccountperiod() {
    return caccountperiod;
  }

  /**
   * @param value caccountperiod
   */
  @JsonProperty("caccountperiod")
  public void setCaccountperiod(List<String> value) {
    this.caccountperiod = value;
  }

  /** Wire field binclnoaudit. */
  @JsonProperty("binclnoaudit")
  private String binclnoaudit;

  /**
   * @return binclnoaudit
   */
  @JsonProperty("binclnoaudit")
  public String getBinclnoaudit() {
    return binclnoaudit;
  }

  /**
   * @param value binclnoaudit
   */
  @JsonProperty("binclnoaudit")
  public void setBinclnoaudit(String value) {
    this.binclnoaudit = value;
  }

  /** Wire field pk_marhbasclass. */
  @JsonProperty("pk_marhbasclass")
  private List<String> pk_marhbasclass;

  /**
   * @return pk_marhbasclass
   */
  @JsonProperty("pk_marhbasclass")
  public List<String> getPk_marhbasclass() {
    return pk_marhbasclass;
  }

  /**
   * @param value pk_marhbasclass
   */
  @JsonProperty("pk_marhbasclass")
  public void setPk_marhbasclass(List<String> value) {
    this.pk_marhbasclass = value;
  }

  /** Wire field translate. */
  @JsonProperty("translate")
  private String translate;

  /**
   * @return translate
   */
  @JsonProperty("translate")
  public String getTranslate() {
    return translate;
  }

  /**
   * @param value translate
   */
  @JsonProperty("translate")
  public void setTranslate(String value) {
    this.translate = value;
  }
}
