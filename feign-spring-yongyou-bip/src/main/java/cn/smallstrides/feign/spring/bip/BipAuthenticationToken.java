package cn.smallstrides.feign.spring.bip;

import cn.smallstrides.feign.spring.authentication.*;
import java.time.*;

/**
 * Immutable, safely published BIP token with a server-derived expiry boundary.
 *
 * @author smallstrides
 */
public final class BipAuthenticationToken implements AuthenticationToken {
  private final String clientId;
  private final String token;
  private final Instant expires;
  private final Clock clock;

  BipAuthenticationToken(String clientId, String token, Instant expires, Clock clock) {
    this.clientId = clientId;
    this.token = token;
    this.expires = expires;
    this.clock = clock;
  }

  @Override
  public Principal principal() {
    return () -> clientId;
  }

  @Override
  public Credentials credentials() {
    return () -> token;
  }

  @Override
  public Boolean checkValid() {
    return clock.instant().isBefore(expires);
  }
}
