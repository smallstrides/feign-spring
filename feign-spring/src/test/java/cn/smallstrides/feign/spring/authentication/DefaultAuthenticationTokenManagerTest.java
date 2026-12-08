package cn.smallstrides.feign.spring.authentication;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import org.junit.Test;

/**
 * Verifies token caching, configuration resolution, concurrency and failure recovery.
 *
 * @author smallstrides
 */
public class DefaultAuthenticationTokenManagerTest {
  /** Verifies that simultaneous cache misses publish one shared token. */
  @Test
  public void concurrentMissesCreateOnlyOneToken() throws Exception {
    AtomicInteger creates = new AtomicInteger();
    Token expected = new Token(true);
    AuthenticationTokenStrategy strategy =
        strategy(
            () -> {
              creates.incrementAndGet();
              return expected;
            });
    DefaultAuthenticationTokenManager manager = manager(strategy);
    race(manager, expected);
    assertEquals(1, creates.get());
  }

  /** Verifies that simultaneous expired-token lookups perform one refresh. */
  @Test
  public void concurrentExpiredHitsRefreshOnlyOnce() throws Exception {
    AtomicInteger refreshes = new AtomicInteger();
    Token expired = new Token(false);
    Token expected = new Token(true);
    AuthenticationTokenStrategy strategy =
        new AuthenticationTokenStrategy() {
          public AuthenticationToken authenticationCredential(AuthenticationProperties properties) {
            throw new AssertionError("Expected refresh");
          }

          public AuthenticationToken refreshIdentityCredential(
              AuthenticationToken current, AuthenticationProperties properties) {
            assertSame(expired, current);
            refreshes.incrementAndGet();
            return expected;
          }
        };
    DefaultAuthenticationTokenManager manager =
        new DefaultAuthenticationTokenManager(
            Collections.singletonMap("test", strategy), Collections.singletonMap("one", expired));
    race(manager, expected);
    assertEquals(1, refreshes.get());
  }

  /** Verifies that acquisition exceptions leave the cache available for retry. */
  @Test
  public void acquisitionFailureCanBeRetried() {
    AtomicInteger calls = new AtomicInteger();
    Token expected = new Token(true);
    DefaultAuthenticationTokenManager manager =
        manager(
            strategy(
                () -> {
                  if (calls.incrementAndGet() == 1) throw new IllegalStateException("unavailable");
                  return expected;
                }));
    assertThrows(
        IllegalStateException.class, () -> manager.authenticationCredential(properties("one")));
    assertSame(expected, manager.authenticationCredential(properties("one")));
    assertEquals(2, calls.get());
  }

  /** Verifies that null tokens and null validity results are rejected before caching. */
  @Test
  public void invalidResultsAreNotCached() {
    AtomicInteger calls = new AtomicInteger();
    Token expected = new Token(true);
    DefaultAuthenticationTokenManager manager =
        manager(
            strategy(
                () -> {
                  int call = calls.incrementAndGet();
                  return call == 1 ? null : call == 2 ? new Token(null) : expected;
                }));
    assertThrows(
        IllegalStateException.class, () -> manager.authenticationCredential(properties("one")));
    assertThrows(
        IllegalStateException.class, () -> manager.authenticationCredential(properties("one")));
    assertSame(expected, manager.authenticationCredential(properties("one")));
  }

  /** Uses a barrier inside acquisition to detect accidental locking across configurations. */
  @Test
  public void differentConfigurationsDoNotBlockEachOther() throws Exception {
    CountDownLatch entered = new CountDownLatch(2);
    DefaultAuthenticationTokenManager manager =
        manager(
            strategy(
                () -> {
                  entered.countDown();
                  try {
                    if (!entered.await(5, TimeUnit.SECONDS))
                      throw new AssertionError("Shared global lock");
                  } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new AssertionError(e);
                  }
                  return new Token(true);
                }));
    ExecutorService executor = Executors.newFixedThreadPool(2);
    try {
      Future<AuthenticationToken> first =
          executor.submit(() -> manager.authenticationCredential(properties("one")));
      Future<AuthenticationToken> second =
          executor.submit(() -> manager.authenticationCredential(properties("two")));
      assertTrue(first.get(10, TimeUnit.SECONDS).checkValid());
      assertTrue(second.get(10, TimeUnit.SECONDS).checkValid());
    } finally {
      executor.shutdownNow();
    }
  }

  /**
   * Verifies that Configuration lookup runs on each call while both entry points share the token
   * cache.
   */
  @Test
  public void resolverLookupSharesCacheWithDirectProperties() {
    AtomicInteger creates = new AtomicInteger();
    AtomicInteger lookups = new AtomicInteger();
    Token expected = new Token(true);
    DefaultAuthenticationTokenManager manager =
        manager(
            strategy(
                () -> {
                  creates.incrementAndGet();
                  return expected;
                }));
    Function<String, AuthenticationProperties> resolver =
        number -> {
          assertEquals("one", number);
          lookups.incrementAndGet();
          return properties(number);
        };
    assertSame(expected, manager.authenticationCredential("one", resolver::apply));
    assertSame(expected, manager.authenticationCredential(properties("one")));
    assertSame(expected, manager.authenticationCredential("one", resolver::apply));
    assertEquals(1, creates.get());
    assertEquals(2, lookups.get());
  }

  /** Rejects missing or mismatched resolver results before invoking the token strategy. */
  @Test
  public void missingOrMismatchedConfigurationDoesNotAcquireToken() {
    AtomicInteger creates = new AtomicInteger();
    DefaultAuthenticationTokenManager manager =
        manager(
            strategy(
                () -> {
                  creates.incrementAndGet();
                  return new Token(true);
                }));
    assertThrows(
        IllegalStateException.class, () -> manager.authenticationCredential("one", number -> null));
    assertThrows(
        IllegalArgumentException.class,
        () -> manager.authenticationCredential("one", number -> properties("two")));
    assertEquals(0, creates.get());
  }

  /** Preserves resolver exceptions and allows a later lookup to succeed. */
  @Test
  public void resolverFailuresPropagateAndCanBeRetried() {
    Token expected = new Token(true);
    DefaultAuthenticationTokenManager manager = manager(strategy(() -> expected));
    IllegalStateException failure = new IllegalStateException("DAO unavailable");
    assertSame(
        failure,
        assertThrows(
            IllegalStateException.class,
            () ->
                manager.authenticationCredential(
                    "one",
                    number -> {
                      throw failure;
                    })));
    assertSame(expected, manager.authenticationCredential("one", this::properties));
  }

  /** Rejects invalid lookup arguments without invoking the resolver. */
  @Test
  public void invalidLookupArgumentsAreRejectedBeforeResolving() {
    DefaultAuthenticationTokenManager manager = manager(strategy(() -> new Token(true)));
    assertThrows(NullPointerException.class, () -> manager.authenticationCredential("one", null));
    assertThrows(
        IllegalArgumentException.class,
        () ->
            manager.authenticationCredential(
                " ",
                number -> {
                  throw new AssertionError();
                }));
  }

  /** Reuses a valid initial token without invoking acquisition or refresh. */
  @Test
  public void validInitialTokenBypassesAcquisition() {
    Token expected = new Token(true);
    DefaultAuthenticationTokenManager manager =
        new DefaultAuthenticationTokenManager(
            Collections.singletonMap(
                "test",
                strategy(
                    () -> {
                      throw new AssertionError("Unexpected acquisition");
                    })),
            Collections.singletonMap("one", expected));
    assertSame(expected, manager.authenticationCredential(properties("one")));
    assertSame(expected, manager.authenticationCredential(properties("one")));
  }

  /** Verifies that changes to caller-owned maps cannot change the manager snapshot. */
  @Test
  public void constructorCopiesStrategyAndInitialTokenMaps() {
    Token expected = new Token(true);
    Map<String, AuthenticationTokenStrategy> strategies = new HashMap<>();
    strategies.put(
        "test",
        strategy(
            () -> {
              throw new AssertionError("Unexpected acquisition");
            }));
    Map<String, AuthenticationToken> tokens = new HashMap<>();
    tokens.put("one", expected);
    DefaultAuthenticationTokenManager manager =
        new DefaultAuthenticationTokenManager(strategies, tokens);
    strategies.clear();
    tokens.put("one", new Token(false));
    assertSame(expected, manager.authenticationCredential(properties("one")));
  }

  /** Verifies that different configuration numbers do not share cached token references. */
  @Test
  public void distinctConfigurationNumbersHaveSeparateCachedTokens() {
    AtomicInteger calls = new AtomicInteger();
    DefaultAuthenticationTokenManager manager =
        manager(
            strategy(
                () -> {
                  calls.incrementAndGet();
                  return new Token(true);
                }));
    AuthenticationToken first = manager.authenticationCredential(properties("one"));
    AuthenticationToken second = manager.authenticationCredential(properties("two"));
    assertNotSame(first, second);
    assertSame(first, manager.authenticationCredential(properties("one")));
    assertSame(second, manager.authenticationCredential(properties("two")));
    assertEquals(2, calls.get());
  }

  /** Verifies that the configuration name selects the corresponding strategy. */
  @Test
  public void strategyIsSelectedByConfigurationName() {
    Token first = new Token(true);
    Token second = new Token(true);
    Map<String, AuthenticationTokenStrategy> strategies = new HashMap<>();
    strategies.put("first", strategy(() -> first));
    strategies.put("second", strategy(() -> second));
    DefaultAuthenticationTokenManager manager = new DefaultAuthenticationTokenManager(strategies);
    assertSame(first, manager.authenticationCredential(properties("first", "one")));
    assertSame(second, manager.authenticationCredential(properties("second", "two")));
  }

  /** Preserves the expired token on refresh failure and publishes the successful retry. */
  @Test
  public void refreshFailureKeepsExpiredTokenForRetry() {
    Token expired = new Token(false);
    Token expected = new Token(true);
    AtomicInteger refreshes = new AtomicInteger();
    IllegalStateException failure = new IllegalStateException("Refresh unavailable");
    AuthenticationTokenStrategy strategy =
        new AuthenticationTokenStrategy() {
          public AuthenticationToken authenticationCredential(AuthenticationProperties properties) {
            throw new AssertionError("Expired token must be refreshed");
          }

          public AuthenticationToken refreshIdentityCredential(
              AuthenticationToken current, AuthenticationProperties properties) {
            assertSame(expired, current);
            if (refreshes.incrementAndGet() == 1) throw failure;
            return expected;
          }
        };
    DefaultAuthenticationTokenManager manager =
        new DefaultAuthenticationTokenManager(
            Collections.singletonMap("test", strategy), Collections.singletonMap("one", expired));
    assertSame(
        failure,
        assertThrows(
            IllegalStateException.class,
            () -> manager.authenticationCredential(properties("one"))));
    assertSame(expected, manager.authenticationCredential(properties("one")));
    assertSame(expected, manager.authenticationCredential(properties("one")));
    assertEquals(2, refreshes.get());
  }

  /** Rejects invalid refresh results and retries with the original expired token. */
  @Test
  public void invalidRefreshResultsDoNotReplaceExpiredToken() {
    Token expired = new Token(false);
    Token expected = new Token(true);
    AtomicInteger refreshes = new AtomicInteger();
    AuthenticationTokenStrategy strategy =
        new AuthenticationTokenStrategy() {
          public AuthenticationToken authenticationCredential(AuthenticationProperties properties) {
            throw new AssertionError("Expected refresh");
          }

          public AuthenticationToken refreshIdentityCredential(
              AuthenticationToken current, AuthenticationProperties properties) {
            assertSame(expired, current);
            int call = refreshes.incrementAndGet();
            return call == 1 ? null : call == 2 ? new Token(false) : expected;
          }
        };
    DefaultAuthenticationTokenManager manager =
        new DefaultAuthenticationTokenManager(
            Collections.singletonMap("test", strategy), Collections.singletonMap("one", expired));
    assertThrows(
        IllegalStateException.class, () -> manager.authenticationCredential(properties("one")));
    assertThrows(
        IllegalStateException.class, () -> manager.authenticationCredential(properties("one")));
    assertSame(expected, manager.authenticationCredential(properties("one")));
    assertEquals(3, refreshes.get());
  }

  /** Treats a null validity result in the initial cache as requiring refresh. */
  @Test
  public void nullValidityInInitialTokenTriggersRefresh() {
    Token expected = new Token(true);
    AtomicInteger refreshes = new AtomicInteger();
    DefaultAuthenticationTokenManager manager =
        new DefaultAuthenticationTokenManager(
            Collections.singletonMap(
                "test",
                strategy(
                    () -> {
                      refreshes.incrementAndGet();
                      return expected;
                    })),
            Collections.singletonMap("one", new Token(null)));
    assertSame(expected, manager.authenticationCredential(properties("one")));
    assertEquals(1, refreshes.get());
  }

  /** Rejects null configuration and missing configuration names or numbers. */
  @Test
  public void rejectsNullOrInvalidDirectConfiguration() {
    DefaultAuthenticationTokenManager manager =
        manager(
            strategy(
                () -> {
                  throw new AssertionError("Unexpected acquisition");
                }));
    assertThrows(NullPointerException.class, () -> manager.authenticationCredential(null));
    for (String key : new String[] {null, "", " "}) {
      assertThrows(
          IllegalArgumentException.class, () -> manager.authenticationCredential(properties(key)));
      assertThrows(
          IllegalArgumentException.class,
          () -> manager.authenticationCredential(properties(key, "one")));
    }
  }

  /** Rejects configuration whose strategy name has not been registered. */
  @Test
  public void rejectsUnregisteredStrategy() {
    DefaultAuthenticationTokenManager manager =
        new DefaultAuthenticationTokenManager(Collections.emptyMap());
    assertThrows(
        IllegalArgumentException.class, () -> manager.authenticationCredential(properties("one")));
  }

  /** Rejects missing maps, missing strategies and invalid initial cache keys. */
  @Test
  public void rejectsInvalidConstructorArguments() {
    assertThrows(NullPointerException.class, () -> new DefaultAuthenticationTokenManager(null));
    assertThrows(
        NullPointerException.class,
        () -> new DefaultAuthenticationTokenManager(Collections.emptyMap(), null));
    assertThrows(
        NullPointerException.class,
        () -> new DefaultAuthenticationTokenManager(Collections.singletonMap("test", null)));
    for (String key : new String[] {null, "", " "}) {
      assertThrows(
          IllegalArgumentException.class,
          () ->
              new DefaultAuthenticationTokenManager(
                  Collections.singletonMap(key, strategy(() -> new Token(true)))));
      assertThrows(
          IllegalArgumentException.class,
          () ->
              new DefaultAuthenticationTokenManager(
                  Collections.emptyMap(), Collections.singletonMap(key, new Token(true))));
    }
  }

  /** Starts callers together and checks that all observe the same published token. */
  private void race(DefaultAuthenticationTokenManager manager, Token expected) throws Exception {
    ExecutorService executor = Executors.newFixedThreadPool(12);
    CountDownLatch ready = new CountDownLatch(12);
    CountDownLatch start = new CountDownLatch(1);
    List<Future<AuthenticationToken>> results = new ArrayList<>();
    try {
      for (int i = 0; i < 12; i++) {
        results.add(
            executor.submit(
                () -> {
                  ready.countDown();
                  if (!start.await(5, TimeUnit.SECONDS)) throw new AssertionError("Start timeout");
                  return manager.authenticationCredential(properties("one"));
                }));
      }
      assertTrue(ready.await(5, TimeUnit.SECONDS));
      start.countDown();
      for (Future<AuthenticationToken> result : results)
        assertSame(expected, result.get(10, TimeUnit.SECONDS));
    } finally {
      start.countDown();
      executor.shutdownNow();
    }
  }

  /** Creates a manager using the default test strategy name. */
  private DefaultAuthenticationTokenManager manager(AuthenticationTokenStrategy strategy) {
    return new DefaultAuthenticationTokenManager(Collections.singletonMap("test", strategy));
  }

  /** Adapts a supplier for tests that do not distinguish acquisition from refresh. */
  private AuthenticationTokenStrategy strategy(
      java.util.function.Supplier<AuthenticationToken> supplier) {
    return new AuthenticationTokenStrategy() {
      public AuthenticationToken authenticationCredential(AuthenticationProperties properties) {
        return supplier.get();
      }

      public AuthenticationToken refreshIdentityCredential(
          AuthenticationToken current, AuthenticationProperties properties) {
        return supplier.get();
      }
    };
  }

  /** Creates configuration using the default test strategy name. */
  private AuthenticationProperties properties(String number) {
    return properties("test", number);
  }

  /** Creates configuration with an explicit strategy name and cache key. */
  private AuthenticationProperties properties(String name, String number) {
    return new AuthenticationProperties() {
      public String propertiesName() {
        return name;
      }

      public String propertiesNo() {
        return number;
      }
    };
  }

  /**
   * Immutable test token.
   *
   * @author smallstrides
   */
  private static final class Token implements AuthenticationToken {
    private final Boolean valid;

    private Token(Boolean valid) {
      this.valid = valid;
    }

    public Principal principal() {
      return () -> "test";
    }

    public Credentials credentials() {
      return () -> "test";
    }

    public Boolean checkValid() {
      return valid;
    }
  }
}
