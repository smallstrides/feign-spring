package cn.smallstrides.feign.spring.maycur;

import com.fasterxml.jackson.databind.JsonNode;

/**
 * Business or HTTP failure retaining structured details without logging them automatically.
 *
 * @author smallstrides
 */
public final class MaycurException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  /** Business code or transport failure label. */
  private final String code;

  /** Complete business response, retained outside the exception message. */
  private final JsonNode details;

  /**
   * Creates a sanitized failure; details may contain personal information.
   *
   * @param code service business code or HTTP status label
   * @param details raw response envelope, or null for transport failures
   */
  public MaycurException(String code, JsonNode details) {
    super("Maycur request failed (" + code + ")");
    this.code = code;
    this.details = details == null ? null : details.deepCopy();
  }

  /**
   * @return service code or transport status label
   */
  public String getCode() {
    return code;
  }

  /**
   * @return a defensive copy of the complete business response, or null
   */
  public JsonNode getDetails() {
    return details == null ? null : details.deepCopy();
  }
}
