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
import org.springframework.context.annotation.Import;

/**
 * Register declarative OpenFeign clients without Spring Boot or Spring Cloud.
 *
 * @author Spring Framework Contributors
 * @author smallstrides
 * @since 1.0
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(FeignClientsRegistrar.class)
public @interface EnableFeignClients {

  /**
   * Packages to scan, defaulting to the importing configuration's package.
   *
   * @return scan packages; empty uses marker classes or the importing package
   * @since 1.0
   */
  String[] basePackages() default {};

  /**
   * Type-safe alternatives to {@link #basePackages()}.
   *
   * @return marker classes whose packages are scanned; empty by default
   * @since 1.0
   */
  Class<?>[] basePackageClasses() default {};

  /**
   * Explicit clients; when specified, package scanning is disabled.
   *
   * @return client interfaces; empty enables scanning
   * @since 1.0
   */
  Class<?>[] clients() default {};

  /**
   * Common configuration, overridden by client-specific configuration.
   *
   * @return shared configuration classes; empty by default
   * @since 1.0
   */
  Class<?>[] defaultConfiguration() default {};
}
