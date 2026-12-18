package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.authentication.*;
import java.time.Clock;
import java.time.Instant;

/**
 * Immutable enterprise/token pair published by the token manager.
 *
 * @author smallstrides
 */
public final class MaycurAuthenticationToken implements AuthenticationToken {
  private final String entCode;
  private final String tokenId;
  private final Instant expiresAt;
  private final Clock clock;

  MaycurAuthenticationToken(String entCode, String tokenId, Instant expiresAt, Clock clock) {
    this.entCode = entCode;
    this.tokenId = tokenId;
    this.expiresAt = expiresAt;
    this.clock = clock;
  }

  @Override
  public Principal principal() {
    return () -> entCode;
  }

  @Override
  public Credentials credentials() {
    return () -> tokenId;
  }

  @Override
  public Boolean checkValid() {
    return clock.instant().isBefore(expiresAt);
  }
}
