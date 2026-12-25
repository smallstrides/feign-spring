package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for BillTraceQueryByBohNoBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BillTraceQueryByBohNoBipResponse {
  /** Wire field bohbillcode. */
  @JsonProperty("bohbillcode")
  private String bohbillcode;

  /**
   * @return bohbillcode
   */
  @JsonProperty("bohbillcode")
  public String getBohbillcode() {
    return bohbillcode;
  }

  /**
   * @param value bohbillcode
   */
  @JsonProperty("bohbillcode")
  public void setBohbillcode(String value) {
    this.bohbillcode = value;
  }

  /** Wire field body. */
  @JsonProperty("body")
  private List<A> body;

  /**
   * @return body
   */
  @JsonProperty("body")
  public List<A> getBody() {
    return body;
  }

  /**
   * @param value body
   */
  @JsonProperty("body")
  public void setBody(List<A> value) {
    this.body = value;
  }

  /**
   * Wire model for A.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class A {
    /** Wire field id. */
    @JsonProperty("id")
    private String id;

    /**
     * @return id
     */
    @JsonProperty("id")
    public String getId() {
      return id;
    }

    /**
     * @param value id
     */
    @JsonProperty("id")
    public void setId(String value) {
      this.id = value;
    }

    /** Wire field materialcode. */
    @JsonProperty("materialcode")
    private String materialcode;

    /**
     * @return materialcode
     */
    @JsonProperty("materialcode")
    public String getMaterialcode() {
      return materialcode;
    }

    /**
     * @param value materialcode
     */
    @JsonProperty("materialcode")
    public void setMaterialcode(String value) {
      this.materialcode = value;
    }

    /** Wire field materialname. */
    @JsonProperty("materialname")
    private String materialname;

    /**
     * @return materialname
     */
    @JsonProperty("materialname")
    public String getMaterialname() {
      return materialname;
    }

    /**
     * @param value materialname
     */
    @JsonProperty("materialname")
    public void setMaterialname(String value) {
      this.materialname = value;
    }

    /** Wire field nabprice. */
    @JsonProperty("nabprice")
    private String nabprice;

    /**
     * @return nabprice
     */
    @JsonProperty("nabprice")
    public String getNabprice() {
      return nabprice;
    }

    /**
     * @param value nabprice
     */
    @JsonProperty("nabprice")
    public void setNabprice(String value) {
      this.nabprice = value;
    }
  }
}
