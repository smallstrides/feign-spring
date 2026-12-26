package cn.smallstrides.feign.spring.bip;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.regex.Pattern;

/**
 * Sanitized transport/business failure. Original structured details are available explicitly.
 *
 * @author smallstrides
 */
public final class BipException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  // Omit the whole message when a server echoes credentials in free text.
  private static final Pattern SENSITIVE =
      Pattern.compile(
          "(?i)password|passwd|secret|token|signature|authorization|bearer\\s|cookie|"
              + "(?:client|app)[_ -]?id|user[_ -]?code|biz[_ -]?center|"
              + "(?:security|private|pub(?:lic)?|api)[_ -]?key|密码|密钥|令牌");

  /** Sanitized business or transport label. */
  private final String code;

  /** Original structured failure details, accessed explicitly. */
  private final JsonNode details;

  /**
   * @param code business or transport label
   * @param details complete business envelope, null for sensitive login/transport failures
   */
  public BipException(String code, JsonNode details) {
    super(failureMessage(code, details));
    this.code = code;
    this.details = details == null ? null : details.deepCopy();
  }

  private static String failureMessage(String code, JsonNode details) {
    String prefix = "BIP request failed (" + code + ")";
    if (details == null || "LOGIN_REJECTED".equals(code)) return prefix;
    String message = details.path("message").textValue();
    if (message == null) return prefix;
    message = message.replaceAll("[\\p{Cntrl}\\p{Zl}\\p{Zp}]+", " ").trim();
    if (message.isEmpty() || SENSITIVE.matcher(message).find()) return prefix;
    return prefix + ": " + message;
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
