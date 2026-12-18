package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Receipt attachment with original and optional converted PDF URLs.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LedgerAttachment {
  /** Name. */
  private String name;

  /** Url. */
  private String url;

  /** Pdf url. */
  private String pdfUrl;

  /**
   * @return Name.
   */
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  /**
   * @param value Name.
   */
  @JsonProperty("name")
  public void setName(String value) {
    this.name = value;
  }

  /**
   * @return Url.
   */
  @JsonProperty("url")
  public String getUrl() {
    return url;
  }

  /**
   * @param value Url.
   */
  @JsonProperty("url")
  public void setUrl(String value) {
    this.url = value;
  }

  /**
   * @return Pdf url.
   */
  @JsonProperty("pdfUrl")
  public String getPdfUrl() {
    return pdfUrl;
  }

  /**
   * @param value Pdf url.
   */
  @JsonProperty("pdfUrl")
  public void setPdfUrl(String value) {
    this.pdfUrl = value;
  }
}
