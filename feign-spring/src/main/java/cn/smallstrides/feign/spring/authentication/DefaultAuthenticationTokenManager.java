package cn.smallstrides.feign.spring.authentication;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;

/**
 * Caches tokens by configuration number using double-checked locking.
 *
 * <p>Strategies are selected by configuration name. A configuration number must identify one stable
 * configuration. Strategies must support concurrent calls for different configuration numbers and
 * return safely readable tokens. Refresh should return a new token instead of mutating a published
 * token. Slots live for the lifetime of this manager.
 *
 * @author smallstrides
 */
public class DefaultAuthenticationTokenManager {

  private final Map<String, AuthenticationTokenStrategy> strategies;
  private final ConcurrentMap<String, TokenSlot> slots = new ConcurrentHashMap<>();

  /**
   * Creates a manager with an empty token cache.
   *
   * @param strategies strategies keyed by configuration name; copied during construction
   */
  public DefaultAuthenticationTokenManager(Map<String, AuthenticationTokenStrategy> strategies) {
    this(strategies, Collections.emptyMap());
  }

  /**
   * Creates a manager from snapshots of strategies and initial tokens.
   *
   * @param strategies strategies keyed by configuration name
   * @param initialTokens initial tokens keyed by configuration number; later changes are not shared
   */
  public DefaultAuthenticationTokenManager(
      Map<String, AuthenticationTokenStrategy> strategies,
      Map<String, AuthenticationToken> initialTokens) {
    this.strategies = copyStrategies(strategies);
    Objects.requireNonNull(initialTokens, "initialTokens");
    initialTokens.forEach(
        (number, token) -> slots.put(requireKey(number, "propertiesNo"), new TokenSlot(token)));
  }

  /**
   * Returns a cached valid token, creating or refreshing it when necessary.
   *
   * <p>Failures propagate without replacing the cached token. A subsequent call can retry. Validity
   * is checked at lookup time and cannot guarantee the token remains valid during a later request.
   *
   * @param properties authentication configuration
   * @return a valid token
   * @throws IllegalArgumentException if a configuration key is empty or its strategy is missing
   * @throws IllegalStateException if the strategy returns a null or invalid token
   */
  public AuthenticationToken authenticationCredential(AuthenticationProperties properties) {
    Objects.requireNonNull(properties, "properties");
    String number = requireKey(properties.propertiesNo(), "propertiesNo");
    AuthenticationTokenStrategy strategy = strategy(properties);
    TokenSlot slot = slots.computeIfAbsent(number, ignored -> new TokenSlot(null));
    // First check: volatile reads make successful cache hits independent of locking.
    AuthenticationToken token = slot.token;
    if (isValid(token)) {
      return token;
    }
    return loadUnderLock(slot, strategy, properties);
  }

  /**
   * Resolves configuration by number and returns its cached or newly acquired token.
   *
   * <p>The resolver runs on every invocation, before accessing the token cache. For DAO lookup,
   * pass {@code dao::authenticationProperties}. Resolver failures propagate to the caller.
   *
   * @param propertiesNo the configuration number
   * @param propertiesResolver resolves configuration from its number
   * @return a valid token
   * @throws IllegalArgumentException if the number is empty or differs from the resolved number
   * @throws IllegalStateException if the configuration cannot be found
   * @throws NullPointerException if the resolver is null
   */
  public AuthenticationToken authenticationCredential(
      String propertiesNo,
      Function<String, ? extends AuthenticationProperties> propertiesResolver) {
    String number = requireKey(propertiesNo, "propertiesNo");
    Objects.requireNonNull(propertiesResolver, "propertiesResolver");
    AuthenticationProperties properties = resolveProperties(number, propertiesResolver);
    return authenticationCredential(properties);
  }

  /** Resolves configuration and verifies that it belongs to the requested cache key. */
  private AuthenticationProperties resolveProperties(
      String number, Function<String, ? extends AuthenticationProperties> resolver) {
    AuthenticationProperties properties = resolver.apply(number);
    if (properties == null) {
      throw new IllegalStateException("Authentication configuration not found for " + number);
    }
    if (!number.equals(properties.propertiesNo())) {
      throw new IllegalArgumentException("Resolved configuration number differs from " + number);
    }
    return properties;
  }

  /** Performs the second check and publishes a successfully acquired token. */
  private AuthenticationToken loadUnderLock(
      TokenSlot slot, AuthenticationTokenStrategy strategy, AuthenticationProperties properties) {
    synchronized (slot) {
      // Another thread may have acquired a token while this thread waited for the slot.
      AuthenticationToken current = slot.token;
      if (isValid(current)) {
        return current;
      }
      AuthenticationToken acquired = acquire(strategy, current, properties);
      if (!isValid(acquired)) {
        throw new IllegalStateException("Authentication strategy returned a null or invalid token");
      }
      // Publish only after successful acquisition and validation.
      slot.token = acquired;
      return acquired;
    }
  }

  /** Selects creation for an empty cache and refresh for an expired token. */
  private AuthenticationToken acquire(
      AuthenticationTokenStrategy strategy,
      AuthenticationToken current,
      AuthenticationProperties properties) {
    return current == null
        ? strategy.authenticationCredential(properties)
        : strategy.refreshIdentityCredential(current, properties);
  }

  /** Resolves the strategy associated with the configuration name. */
  private AuthenticationTokenStrategy strategy(AuthenticationProperties properties) {
    String name = requireKey(properties.propertiesName(), "propertiesName");
    AuthenticationTokenStrategy strategy = strategies.get(name);
    if (strategy == null) {
      throw new IllegalArgumentException("No authentication strategy registered for " + name);
    }
    return strategy;
  }

  /** Treats a missing token or a null validity result as invalid. */
  private static boolean isValid(AuthenticationToken token) {
    return token != null && Boolean.TRUE.equals(token.checkValid());
  }

  /** Rejects empty keys without changing their identity. */
  private static String requireKey(String key, String label) {
    if (key == null || key.trim().isEmpty()) {
      throw new IllegalArgumentException(label + " must not be empty");
    }
    return key;
  }

  /** Takes a defensive snapshot so callers cannot modify strategy selection concurrently. */
  private static Map<String, AuthenticationTokenStrategy> copyStrategies(
      Map<String, AuthenticationTokenStrategy> source) {
    Objects.requireNonNull(source, "strategies");
    Map<String, AuthenticationTokenStrategy> copy = new HashMap<>();
    source.forEach(
        (name, strategy) ->
            copy.put(
                requireKey(name, "propertiesName"), Objects.requireNonNull(strategy, "strategy")));
    return Collections.unmodifiableMap(copy);
  }

  /**
   * Owns one configuration's lock and safely published token reference.
   *
   * @author smallstrides
   */
  private static final class TokenSlot {
    private volatile AuthenticationToken token;

    private TokenSlot(AuthenticationToken token) {
      this.token = token;
    }
  }
}
