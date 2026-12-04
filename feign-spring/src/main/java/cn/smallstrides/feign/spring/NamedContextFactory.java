/*
 * Copyright 2002-present the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * Modified for feign-spring: package/module adaptation and Java 8 / Spring 5.3 support.
 */

package cn.smallstrides.feign.spring;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;
import org.springframework.lang.Nullable;
import org.springframework.util.Assert;

/**
 * Manage lazily created, named child contexts with isolated configurations.
 *
 * <p>Common configuration lives in an intermediate context so local beans override defaults by type
 * as well as by name.
 *
 * @author Spring Framework Contributors
 * @author smallstrides
 * @since 1.0
 */
public class NamedContextFactory implements ApplicationContextAware, DisposableBean {

  /** Client configuration specifications keyed by contextId, registered before first use. */
  private final Map<String, Specification> specifications = new LinkedHashMap<>();

  /** Created client contexts keyed by contextId; this factory owns and closes them. */
  private final Map<String, AnnotationConfigApplicationContext> contexts = new LinkedHashMap<>();

  /** Per-client default contexts, kept separately so children close before their defaults. */
  private final Map<String, AnnotationConfigApplicationContext> defaults = new LinkedHashMap<>();

  /**
   * Shared configuration classes registered in each client's default context in insertion order.
   */
  private final Set<Class<?>> defaultConfiguration = new LinkedHashSet<>();

  /** Application context supplying inherited beans when enabled; this factory never closes it. */
  private @Nullable ApplicationContext parent;

  /** Terminal lifecycle flag preventing context creation or registration after destruction. */
  private boolean closed;

  /** Create a factory with no registered specifications or owned contexts. */
  public NamedContextFactory() {}

  /**
   * Set the application context used for bean inheritance and application properties.
   *
   * @param applicationContext externally owned application context; set before first client use
   */
  @Override
  public void setApplicationContext(ApplicationContext applicationContext) {
    this.parent = applicationContext;
  }

  /**
   * Register common configuration before any client context is created.
   *
   * @param configuration configuration classes added in registration order
   * @throws IllegalStateException if a context has been created or this factory is destroyed
   * @since 1.0
   */
  public synchronized void addDefaultConfiguration(Class<?>... configuration) {
    Assert.state(
        this.contexts.isEmpty() && !this.closed, "Contexts already created or factory closed");
    this.defaultConfiguration.addAll(Arrays.asList(configuration));
  }

  /**
   * Register a client specification, rejecting conflicting registrations. Identical repeated
   * registrations are allowed; the configuration array is copied.
   *
   * @param name nonblank context identifier
   * @param configuration ordered client configuration classes
   * @param inheritParent whether application beans are visible through the default context
   * @throws IllegalArgumentException if name is blank
   * @throws IllegalStateException if destroyed or the identifier has a different specification
   * @since 1.0
   */
  public synchronized void register(String name, Class<?>[] configuration, boolean inheritParent) {
    Assert.hasText(name, "Context name must not be empty");
    Assert.state(!this.closed, "Factory is closed");
    Specification specification = new Specification(Arrays.asList(configuration), inheritParent);
    Specification previous = this.specifications.putIfAbsent(name, specification);
    Assert.state(
        previous == null || previous.equals(specification),
        "Conflicting configuration for contextId '" + name + "'");
  }

  /**
   * Return the named context, creating it on first access.
   *
   * <p>The factory owns the returned context and its default context. Callers must not close them.
   * Disabling application bean inheritance still preserves application properties.
   *
   * @param name registered context identifier
   * @return cached, refreshed client context
   * @throws IllegalStateException if destroyed or the identifier is unregistered
   * @since 1.0
   */
  public synchronized AnnotationConfigApplicationContext getContext(String name) {
    Assert.state(!this.closed, "Factory is closed");
    Assert.state(this.specifications.containsKey(name), "Unknown contextId '" + name + "'");
    AnnotationConfigApplicationContext existing = this.contexts.get(name);
    if (existing != null) {
      return existing;
    }
    Specification specification = this.specifications.get(name);
    Assert.state(specification != null, "Client specification must exist");
    // Keep defaults in a parent layer so local beans override them by type as well as name.
    AnnotationConfigApplicationContext common =
        createContext(name + ".defaults", (specification.inheritParent() ? this.parent : null));
    // Excluding parent beans must not discard application properties used by client configuration.
    if (this.parent != null && this.parent.getEnvironment() instanceof ConfigurableEnvironment) {
      common.getEnvironment().merge((ConfigurableEnvironment) this.parent.getEnvironment());
    }
    AnnotationConfigApplicationContext context = createContext(name, common);
    try {
      if (!this.defaultConfiguration.isEmpty()) {
        common.register(this.defaultConfiguration.toArray(new Class<?>[0]));
      }
      // Make default beans available before the client context instantiates its own beans.
      common.refresh();
      if (!specification.configuration().isEmpty()) {
        context.register(specification.configuration().toArray(new Class<?>[0]));
      }
      context.refresh();
      // Cache the pair only after both contexts refresh successfully.
      this.defaults.put(name, common);
      this.contexts.put(name, context);
      return context;
    } catch (RuntimeException | Error ex) {
      // Close the unpublished contexts so a later lookup can retry from a clean state.
      context.close();
      common.close();
      throw ex;
    }
  }

  private AnnotationConfigApplicationContext createContext(
      String name, @Nullable ApplicationContext parent) {
    AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
    context.setDisplayName("FeignClient-" + name);
    if (parent != null) {
      context.setParent(parent);
    }
    context
        .getEnvironment()
        .getPropertySources()
        .addFirst(
            new MapPropertySource(
                "feignClient",
                Collections.<String, Object>singletonMap("spring.openfeign.contextId", name)));
    return context;
  }

  /**
   * Return the identifiers of contexts already created.
   *
   * @return immutable snapshot in creation order; empty after destruction
   * @since 1.0
   */
  public synchronized Set<String> getContextNames() {
    return Collections.unmodifiableSet(new LinkedHashSet<>(this.contexts.keySet()));
  }

  /**
   * Close owned client contexts before their default contexts and prevent further creation. The
   * externally supplied application context is not closed.
   */
  @Override
  public synchronized void destroy() {
    // Closing child contexts first keeps their default beans available during destruction.
    this.closed = true;
    try {
      this.contexts.values().forEach(AnnotationConfigApplicationContext::close);
    } finally {
      this.defaults.values().forEach(AnnotationConfigApplicationContext::close);
      this.contexts.clear();
      this.defaults.clear();
    }
  }

  /**
   * @author smallstrides
   */
  private static final class Specification {
    /** Immutable snapshot of configuration classes belonging to this client. */
    private final List<Class<?>> configuration;

    /**
     * Whether the default context may inherit application beans; environment merging is separate.
     */
    private final boolean inheritParent;

    Specification(List<Class<?>> configuration, boolean inheritParent) {
      this.configuration = Collections.unmodifiableList(new java.util.ArrayList<>(configuration));
      this.inheritParent = inheritParent;
    }

    List<Class<?>> configuration() {
      return this.configuration;
    }

    boolean inheritParent() {
      return this.inheritParent;
    }

    @Override
    public boolean equals(Object other) {
      if (!(other instanceof Specification)) {
        return false;
      }
      Specification that = (Specification) other;
      return this.inheritParent == that.inheritParent
          && this.configuration.equals(that.configuration);
    }

    @Override
    public int hashCode() {
      return 31 * this.configuration.hashCode() + Boolean.hashCode(this.inheritParent);
    }
  }
}
