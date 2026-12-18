package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.authentication.*;
import com.fasterxml.jackson.databind.*;
import feign.*;
import java.util.*;

/**
 * Applies a platform access token and the request-specific enterprise scope.
 *
 * @author smallstrides
 */
public final class MaycurPlatformAuthRequestInterceptor implements RequestInterceptor {
  private final DefaultAuthenticationTokenManager manager;
  private final MaycurPlatformProperties properties;
  private final ObjectMapper mapper = new ObjectMapper();

  /**
   * Creates a platform-only interceptor.
   *
   * @param manager platform-only token cache
   * @param properties platform account configuration
   */
  public MaycurPlatformAuthRequestInterceptor(
      DefaultAuthenticationTokenManager manager, MaycurPlatformProperties properties) {
    this.manager = Objects.requireNonNull(manager, "manager");
    this.properties = Objects.requireNonNull(properties, "properties");
  }

  @Override
  public void apply(RequestTemplate template) {
    String enterprise = enterprise(template);
    AuthenticationToken token = manager.authenticationCredential(properties);
    template.removeHeader("tokenId");
    template.removeHeader("entCode");
    template.header("tokenId", token.credentials().credentials());
    template.header("entCode", enterprise);
  }

  /** Resolves enterprise scope from this request, never from the platform account identity. */
  private String enterprise(RequestTemplate template) {
    String header =
        template.headers().entrySet().stream()
            .filter(e -> e.getKey().equalsIgnoreCase("entCode"))
            .flatMap(e -> e.getValue().stream())
            .findFirst()
            .orElse(null);
    String body = null;
    if (template.body() != null) {
      try {
        JsonNode value = mapper.readTree(template.body()).path("entCode");
        if (value.isTextual()) body = value.asText();
      } catch (java.io.IOException malformed) {
        throw new IllegalArgumentException("Platform request body must be valid JSON");
      }
    }
    if (header != null && body != null && !header.equals(body))
      throw new IllegalArgumentException("Conflicting platform enterprise scope");
    String result = header != null ? header : body;
    if (result == null || result.trim().isEmpty())
      throw new IllegalArgumentException("Platform request requires entCode");
    return result;
  }
}
