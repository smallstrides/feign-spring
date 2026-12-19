package cn.smallstrides.feign.spring.bip;

import com.fasterxml.jackson.databind.JsonNode;

/**
 * Sanitized transport/business failure. Original structured details are available explicitly.
 *
 * @author smallstrides
 */
public final class BipException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  /** Sanitized business or transport label. */
  private final String code;

  /** Original structured failure details, accessed explicitly. */
  private final JsonNode details;

  /**
   * @param code business or transport label
   * @param details complete business envelope, null for sensitive login/transport failures
   */
  public BipException(String code, JsonNode details) {
    super("BIP request failed (" + code + ")");
    this.code = code;
    this.details = details == null ? null : details.deepCopy();
  }

  /**
   * @return result code or transport label
   */
  public String getCode() {
    return code;
  }

  /**
   * @return defensive copy of structured details, possibly null
   */
  public JsonNode getDetails() {
    return details == null ? null : details.deepCopy();
  }
}
