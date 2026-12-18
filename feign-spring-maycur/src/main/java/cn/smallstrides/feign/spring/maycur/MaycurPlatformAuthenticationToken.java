package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.authentication.*;
import java.time.*;

/**
 * Immutable platform account/access-token pair with an explicit cache boundary.
 *
 * @author smallstrides
 */
public final class MaycurPlatformAuthenticationToken implements AuthenticationToken {
  private final String platformCode;
  private final String accessToken;
  private final Instant expiresAt;
  private final Clock clock;

  MaycurPlatformAuthenticationToken(
      String platformCode, String accessToken, Instant expiresAt, Clock clock) {
    this.platformCode = platformCode;
    this.accessToken = accessToken;
    this.expiresAt = expiresAt;
    this.clock = clock;
  }

  @Override
  public Principal principal() {
    return () -> platformCode;
  }

  @Override
  public Credentials credentials() {
    return () -> accessToken;
  }

  @Override
  public Boolean checkValid() {
    return clock.instant().isBefore(expiresAt);
  }
}
