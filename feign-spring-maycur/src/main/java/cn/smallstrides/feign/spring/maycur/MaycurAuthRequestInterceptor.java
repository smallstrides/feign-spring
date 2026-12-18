package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.authentication.*;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import java.util.Objects;

/**
 * Resolves a cached enterprise/token pair for business calls only.
 *
 * @author smallstrides
 */
public final class MaycurAuthRequestInterceptor implements RequestInterceptor {
  private final DefaultAuthenticationTokenManager manager;
  private final MaycurProperties properties;

  /**
   * Creates a business interceptor.
   *
   * @param manager shared token manager
   * @param properties stable account configuration
   */
  public MaycurAuthRequestInterceptor(
      DefaultAuthenticationTokenManager manager, MaycurProperties properties) {
    this.manager = Objects.requireNonNull(manager, "manager");
    this.properties = Objects.requireNonNull(properties, "properties");
  }

  @Override
  public void apply(RequestTemplate template) {
    AuthenticationToken token = manager.authenticationCredential(properties);
    template.removeHeader("entCode");
    template.removeHeader("tokenId");
    template.header("entCode", token.principal().principal());
    template.header("tokenId", token.credentials().credentials());
  }
}
