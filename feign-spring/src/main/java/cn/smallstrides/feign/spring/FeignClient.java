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

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.core.annotation.AliasFor;

/**
 * Declare an interface as an OpenFeign client.
 *
 * <p>Clients sharing a context identifier share configuration and must register identical
 * configuration classes and inheritance settings. The service name is a target label, not a
 * service-discovery instruction.
 *
 * @author Spring Framework Contributors
 * @author smallstrides
 * @since 1.0
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface FeignClient {

  /**
   * Alias for {@link #name()}.
   *
   * @return the service name alias; empty by default and required after resolution
   * @since 1.0
   */
  @AliasFor("name")
  String value() default "";

  /**
   * Service name, used as the context identifier when none is specified.
   *
   * @return the service name; empty by default and required after resolution
   * @since 1.0
   */
  @AliasFor("value")
  String name() default "";

  /**
   * Identifier of the isolated client context.
   *
   * @return the context identifier; empty defaults to the resolved service name
   * @since 1.0
   */
  String contextId() default "";

  /**
   * Absolute HTTP or HTTPS target URL, with support for placeholders.
   *
   * @return the required target URL
   * @since 1.0
   */
  String url();

  /**
   * Path prefix for all requests.
   *
   * @return the path prefix; empty by default
   * @since 1.0
   */
  String path() default "";

  /**
   * Configuration classes registered only in this client's context.
   *
   * @return client configuration classes; empty by default
   * @since 1.0
   */
  Class<?>[] configuration() default {};

  /**
   * Additional qualifiers for injection.
   *
   * @return bean aliases; empty defaults to contextId + "FeignClient"
   * @since 1.0
   */
  String[] qualifiers() default {};

  /**
   * Whether the client bean is primary.
   *
   * @return whether this proxy is preferred for injection; true by default
   * @since 1.0
   */
  boolean primary() default true;

  /**
   * Whether client configuration may inherit beans from the parent context. Application properties
   * remain available even when bean inheritance is disabled.
   *
   * @return whether application beans are inherited; true by default
   * @since 1.0
   */
  boolean inheritParentConfiguration() default true;
}
