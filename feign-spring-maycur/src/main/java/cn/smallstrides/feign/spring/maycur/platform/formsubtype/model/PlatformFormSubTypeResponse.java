package cn.smallstrides.feign.spring.maycur.platform.formsubtype.model;

import com.fasterxml.jackson.annotation.*;

/**
 * Platform form-subtype business response; this endpoint uses ACK/NACK rather than response_code.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PlatformFormSubTypeResponse {
  /** ACK on success or NACK on failure. */
  @JsonProperty("code")
  private String code;

  /**
   * @return ACK on success or NACK on failure.
   */
  public String getCode() {
    return code;
  }

  /**
   * @param value ACK on success or NACK on failure.
   */
  public void setCode(String value) {
    code = value;
  }

  /** Business response message. */
  @JsonProperty("message")
  private String message;

  /**
   * @return Business response message.
   */
  public String getMessage() {
    return message;
  }

  /**
   * @param value Business response message.
   */
  public void setMessage(String value) {
    message = value;
  }

  /** Page data on success. */
  @JsonProperty("data")
  private PlatformFormSubTypePage data;

  /**
   * @return Page data on success.
   */
  public PlatformFormSubTypePage getData() {
    return data;
  }

  /**
   * @param value Page data on success.
   */
  public void setData(PlatformFormSubTypePage value) {
    data = value;
  }
}
