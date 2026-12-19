package cn.smallstrides.feign.spring.bip;

import cn.smallstrides.feign.spring.authentication.*;
import feign.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Binds one API group to a stable configuration and signs the exact final encoded JSON bytes.
 *
 * @author smallstrides
 */
public final class BipAuthRequestInterceptor implements RequestInterceptor {
  private final DefaultAuthenticationTokenManager manager;
  private final BipPropertiesDao dao;
  private final String configNo;

  /**
   * @param manager shared core token manager implementation, isolated in this group context
   * @param dao caller-owned configuration resolver
   * @param configNo account number fixed for this API group
   */
  public BipAuthRequestInterceptor(
      DefaultAuthenticationTokenManager manager, BipPropertiesDao dao, String configNo) {
    this.manager = Objects.requireNonNull(manager, "manager");
    this.dao = Objects.requireNonNull(dao, "dao");
    this.configNo = Objects.requireNonNull(configNo, "configNo");
  }

  @Override
  public void apply(RequestTemplate template) {
    BipProperties properties = dao.authenticationProperties(configNo);
    if (properties == null) throw new IllegalStateException("BIP configuration is unavailable");
    if (!configNo.equals(properties.configNo()))
      throw new IllegalArgumentException("Resolved BIP configuration number differs");
    AuthenticationToken token = manager.authenticationCredential(properties);
    String body =
        template.body() == null ? "" : new String(template.body(), StandardCharsets.UTF_8);
    replace(template, "access_token", token.credentials().credentials());
    replace(template, "client_id", properties.clientId());
    replace(
        template,
        "signature",
        BipCryptography.sign(
            properties.clientId() + body + properties.publicKey(), properties.publicKey()));
  }

  /** Replaces all case variants rather than sending multiple authentication values. */
  private void replace(RequestTemplate template, String name, String value) {
    for (String existing : new ArrayList<>(template.headers().keySet()))
      if (existing.equalsIgnoreCase(name)) template.removeHeader(existing);
    template.header(name, value);
  }
}
