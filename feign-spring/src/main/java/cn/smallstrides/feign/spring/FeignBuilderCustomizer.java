/*
 * Copyright 2013-2022 the original author or authors.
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

import feign.Feign;

/**
 * Allows application to customize the Feign builder.
 *
 * @author Matt King
 * @author smallstrides
 */
@FunctionalInterface
public interface FeignBuilderCustomizer {

  /**
   * Customize a client builder after its configured components have been applied.
   *
   * <p>Customizers run in Spring order before the proxy is created. A custom builder bean should
   * have prototype scope so mutable builder state is not shared across clients.
   *
   * @param builder builder used to create this client proxy
   */
  void customize(Feign.Builder builder);
}
