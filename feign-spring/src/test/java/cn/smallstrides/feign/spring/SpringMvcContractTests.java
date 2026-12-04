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

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

import feign.MethodMetadata;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.StandardEnvironment;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Verifies Spring MVC mapping semantics through parsed Feign metadata.
 *
 * @author smallstrides
 */
public class SpringMvcContractTests {

  @Test
  public void mergedMappingsResolvePlaceholdersAndStaticValues() {
    StandardEnvironment environment = new StandardEnvironment();
    environment
        .getPropertySources()
        .addFirst(new MapPropertySource("test", Collections.singletonMap("root", "/api")));
    List<MethodMetadata> methods =
        new SpringMvcContract(environment).parseAndValidateMetadata(MappedClient.class);
    MethodMetadata method = methods.get(0);
    assertThat(method.template().method()).isEqualTo("GET");
    assertThat(method.template().path()).isEqualTo("/api/items/{id}");
    assertThat(method.template().queries().get("mode")).containsExactly("full");
    assertThat(method.template().queries()).containsKey("query");
    assertThat(method.template().headers()).containsKeys("X-Fixed", "X-Token", "Cookie", "Accept");
    assertThat(method.indexToName()).containsEntry(0, Arrays.asList("id"));
  }

  @Test
  public void methodProducesOverridesClassProduces() {
    MethodMetadata method =
        new SpringMvcContract().parseAndValidateMetadata(ProducesOverrideClient.class).get(0);
    assertThat(method.template().headers().get("Accept")).containsExactly("text/plain");
  }

  @Test
  public void producesResolvesEnvironmentPlaceholders() {
    StandardEnvironment environment = new StandardEnvironment();
    environment
        .getPropertySources()
        .addFirst(
            new MapPropertySource("test", Collections.singletonMap("response.type", "text/plain")));
    MethodMetadata method =
        new SpringMvcContract(environment)
            .parseAndValidateMetadata(ProducesPlaceholderClient.class)
            .get(0);
    assertThat(method.template().headers().get("Accept")).containsExactly("text/plain");
  }

  @Test
  public void mapsBecomeQueryAndHeaderMaps() {
    MethodMetadata method =
        new SpringMvcContract().parseAndValidateMetadata(MapClient.class).get(0);
    assertThat(method.queryMapIndex()).isZero();
    assertThat(method.headerMapIndex()).isEqualTo(1);
    assertThat(method.bodyIndex()).isNull();
  }

  @Test
  public void ambiguousPathsAreRejected() {
    assertThatIllegalArgumentException()
        .isThrownBy(() -> new SpringMvcContract().parseAndValidateMetadata(AmbiguousClient.class))
        .withMessageContaining("Only one request path");
  }

  @Test
  public void missingPathVariableIsRejected() {
    assertThatIllegalArgumentException()
        .isThrownBy(
            () -> new SpringMvcContract().parseAndValidateMetadata(MissingVariableClient.class))
        .withMessageContaining("Path variable must occur");
  }

  @Test
  public void modelAttributesAreQueryObjectsRatherThanRequestBodies() {
    MethodMetadata method =
        new SpringMvcContract().parseAndValidateMetadata(QueryObjectClient.class).get(0);
    assertThat(method.queryMapIndex()).isZero();
    assertThat(method.bodyIndex()).isNull();
  }

  @Test
  public void twoQueryObjectsAreRejectedInsteadOfSilentlyDroppingOne() {
    assertThatIllegalStateException()
        .isThrownBy(() -> new SpringMvcContract().parseAndValidateMetadata(TwoQueryObjects.class))
        .withMessageContaining("Only one query map");
  }

  @Test
  public void queryObjectAndQueryMapCannotCompeteForOneBinding() {
    assertThatIllegalStateException()
        .isThrownBy(() -> new SpringMvcContract().parseAndValidateMetadata(MixedQueryObjects.class))
        .withMessageContaining("Only one query map");
  }

  /**
   * @author smallstrides
   */
  interface QueryObjectClient {
    @GetMapping("/search")
    String find(@ModelAttribute QueryFilters filters);
  }

  /**
   * @author smallstrides
   */
  interface TwoQueryObjects {
    @GetMapping("/search")
    String find(@ModelAttribute QueryFilters first, @ModelAttribute QueryFilters second);
  }

  /**
   * @author smallstrides
   */
  interface MixedQueryObjects {
    @GetMapping("/search")
    String find(@ModelAttribute QueryFilters filters, @RequestParam Map<String, String> query);
  }

  /**
   * @author smallstrides
   */
  static class QueryFilters {
    private String name;
  }

  /**
   * @author smallstrides
   */
  @RequestMapping("${root}")
  interface MappedClient {
    @GetMapping(
        path = "/items/{id}",
        params = "mode=full",
        headers = "X-Fixed=yes",
        produces = "text/plain")
    String get(
        @PathVariable("id") String id,
        @RequestParam("query") String query,
        @RequestHeader("X-Token") String token,
        @CookieValue("session") String session);
  }

  /**
   * @author smallstrides
   */
  @RequestMapping(produces = "application/json")
  interface ProducesOverrideClient {
    @GetMapping(path = "/text", produces = "text/plain")
    String get();
  }

  /**
   * @author smallstrides
   */
  interface ProducesPlaceholderClient {
    @GetMapping(path = "/text", produces = "${response.type}")
    String get();
  }

  /**
   * @author smallstrides
   */
  interface MapClient {
    @GetMapping("/map")
    String get(@RequestParam Map<String, String> query, @RequestHeader Map<String, String> headers);
  }

  /**
   * @author smallstrides
   */
  interface AmbiguousClient {
    @GetMapping({"/one", "/two"})
    String get();
  }

  /**
   * @author smallstrides
   */
  interface MissingVariableClient {
    @GetMapping("/one")
    String get(@PathVariable("id") String id);
  }
}
