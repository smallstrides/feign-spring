package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;

/**
 * Voucher outcomes. OpenApiErrorData has no published fields or nonempty example and is retained as
 * raw JSON without invention.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DepositVoucherResult {
  /** Success data. */
  private List<DepositVoucherSuccess> successData;

  /** Error data. */
  private List<JsonNode> errorData;

  /**
   * @return Success data.
   */
  @JsonProperty("successData")
  public List<DepositVoucherSuccess> getSuccessData() {
    return successData;
  }

  /**
   * @param value Success data.
   */
  @JsonProperty("successData")
  public void setSuccessData(List<DepositVoucherSuccess> value) {
    this.successData = value;
  }

  /**
   * @return Error data.
   */
  @JsonProperty("errorData")
  public List<JsonNode> getErrorData() {
    return errorData;
  }

  /**
   * @param value Error data.
   */
  @JsonProperty("errorData")
  public void setErrorData(List<JsonNode> value) {
    this.errorData = value;
  }
}
