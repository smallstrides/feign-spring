package cn.smallstrides.feign.spring.bip.supplychain.sales.order.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for SaveSaleOrderOperationRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SaveSaleOrderOperationRequest {
  /** Wire field pushNo. */
  @JsonProperty("pushNo")
  private String pushNo;

  /**
   * @return pushNo
   */
  @JsonProperty("pushNo")
  public String getPushNo() {
    return pushNo;
  }

  /**
   * @param value pushNo
   */
  @JsonProperty("pushNo")
  public void setPushNo(String value) {
    this.pushNo = value;
  }

  /** Wire field array. */
  @JsonProperty("array")
  private List<SaveSaleOrderOperationParameter> array;

  /**
   * @return array
   */
  @JsonProperty("array")
  public List<SaveSaleOrderOperationParameter> getArray() {
    return array;
  }

  /**
   * @param value array
   */
  @JsonProperty("array")
  public void setArray(List<SaveSaleOrderOperationParameter> value) {
    this.array = value;
  }
}
