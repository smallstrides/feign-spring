package cn.smallstrides.feign.spring.maycur;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import feign.Request;
import feign.Response;
import feign.Util;
import feign.slf4j.Slf4jLogger;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import org.slf4j.LoggerFactory;

/**
 * Logs HTTP exchanges through SLF4J, masking credentials only in logging copies.
 *
 * @author smallstrides
 */
public class MaycurSlf4jLogger extends Slf4jLogger {
  /** Dedicated DEBUG category, independently controlled by the application backend. */
  public static final String CATEGORY = "cn.smallstrides.feign.spring.maycur.http";

  private final ObjectMapper mapper = new ObjectMapper();

  /** Creates a logger whose backend is chosen by the application. */
  public MaycurSlf4jLogger() {
    super(CATEGORY);
  }

  /** Logs a redacted request copy while leaving the actual outgoing body unchanged. */
  @Override
  protected void logRequest(String key, Level level, Request request) {
    if (!LoggerFactory.getLogger(CATEGORY).isDebugEnabled()) return;
    if (level == Level.FULL && request.body() != null) {
      Request copy =
          Request.create(
              request.httpMethod(),
              request.url(),
              request.headers(),
              redact(request.body()),
              StandardCharsets.UTF_8);
      super.logRequest(key, level, copy);
    } else super.logRequest(key, level, request);
  }

  /** Logs redacted JSON and returns the original body bytes for normal decoding. */
  @Override
  protected Response logAndRebufferResponse(
      String key, Level level, Response response, long elapsed) throws IOException {
    if (!LoggerFactory.getLogger(CATEGORY).isDebugEnabled()) return response;
    if (level != Level.FULL || response.body() == null)
      return super.logAndRebufferResponse(key, level, response, elapsed);
    byte[] original;
    try (java.io.InputStream input = response.body().asInputStream()) {
      original = Util.toByteArray(input);
    }
    Response logged = response.toBuilder().body(redact(original)).build();
    super.logAndRebufferResponse(key, level, logged, elapsed).close();
    return response.toBuilder().body(original).build();
  }

  /** Removes authentication headers from request log output. */
  @Override
  protected boolean shouldLogRequestHeader(String name) {
    return !sensitive(name);
  }

  /** Removes authentication headers from response log output. */
  @Override
  protected boolean shouldLogResponseHeader(String name) {
    return !sensitive(name);
  }

  /** Creates a JSON logging copy; unreadable bodies are omitted rather than exposed. */
  private byte[] redact(byte[] bytes) {
    if (bytes.length == 0) return bytes;
    try {
      JsonNode tree = mapper.readTree(bytes);
      if (tree == null || !tree.isContainerNode()) return omitted();
      mask(tree);
      return mapper.writeValueAsBytes(tree);
    } catch (IOException malformed) {
      return omitted();
    }
  }

  /** Redacts credential fields recursively, including nested login envelopes. */
  private void mask(JsonNode node) {
    if (node.isObject()) {
      ObjectNode object = (ObjectNode) node;
      List<String> names = new ArrayList<>();
      object.fieldNames().forEachRemaining(names::add);
      for (String name : names) {
        if (sensitive(name) || name.equals("response_message") && object.has("access_token"))
          object.put(name, "<REDACTED>");
        else mask(object.get(name));
      }
    } else if (node.isArray()) node.forEach(this::mask);
  }

  /** Matches credential names regardless of case, underscores or hyphens. */
  private boolean sensitive(String name) {
    String key = name.toLowerCase(Locale.ROOT).replace("-", "").replace("_", "");
    return Arrays.asList(
            "secret",
            "appsecret",
            "platformsecret",
            "signature",
            "token",
            "tokenid",
            "accesstoken",
            "refreshtoken",
            "refreshtokenid",
            "authorization",
            "proxyauthorization",
            "cookie",
            "setcookie",
            "password")
        .contains(key);
  }

  /** Explains omitted non-JSON body content without logging its bytes. */
  private byte[] omitted() {
    return "[non-JSON body omitted]".getBytes(StandardCharsets.UTF_8);
  }
}
