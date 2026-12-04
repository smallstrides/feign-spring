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
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

import cn.smallstrides.feign.spring.scan.ScannedClient;
import com.sun.net.httpserver.HttpServer;
import feign.FeignException;
import feign.RequestInterceptor;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.MapPropertySource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Verifies declarative client behavior through real local HTTP requests.
 *
 * @author smallstrides
 */
public class FeignClientsIntegrationTests {

  private HttpServer server;

  private final AtomicReference<String> jsonContentType = new AtomicReference<>();

  private final AtomicReference<String> customizedHeader = new AtomicReference<>();

  private AnnotationConfigApplicationContext context;

  /** Starts the downstream HTTP fixture and prepares the parent Spring context. */
  @Before
  public void startServer() throws IOException {
    this.server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    this.server.createContext(
        "/api",
        exchange -> {
          String response =
              exchange.getRequestURI()
                  + "|"
                  + exchange.getRequestHeaders().getFirst("X-Client")
                  + "|"
                  + exchange.getRequestHeaders().getFirst("X-Request")
                  + "|"
                  + new String(
                      org.springframework.util.StreamUtils.copyToByteArray(
                          exchange.getRequestBody()),
                      StandardCharsets.UTF_8);
          byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
          exchange.getResponseHeaders().add("Content-Type", "text/plain;charset=UTF-8");
          exchange.sendResponseHeaders(200, bytes.length);
          try (java.io.OutputStream body = exchange.getResponseBody()) {
            body.write(bytes);
          }
        });
    this.server.createContext(
        "/api/json",
        exchange -> {
          this.jsonContentType.set(exchange.getRequestHeaders().getFirst("Content-Type"));
          this.customizedHeader.set(exchange.getRequestHeaders().getFirst("X-Customized"));
          byte[] bytes =
              org.springframework.util.StreamUtils.copyToByteArray(exchange.getRequestBody());
          exchange.getResponseHeaders().set("Content-Type", "application/json");
          exchange.sendResponseHeaders(200, bytes.length);
          try (java.io.OutputStream body = exchange.getResponseBody()) {
            body.write(bytes);
          }
        });
    this.server.createContext(
        "/api/missing",
        exchange -> {
          exchange.sendResponseHeaders(404, -1);
          exchange.close();
        });
    this.server.start();
    this.context = new AnnotationConfigApplicationContext();
    this.context
        .getEnvironment()
        .getPropertySources()
        .addFirst(
            new MapPropertySource(
                "test",
                Collections.singletonMap(
                    "target", "http://127.0.0.1:" + this.server.getAddress().getPort())));
  }

  @After
  public void stopServer() {
    this.context.close();
    this.server.stop(0);
  }

  @Test
  public void clientsWithSameServiceNameUseIndependentConfigurations() {
    this.context.register(ClientsConfig.class);
    this.context.refresh();
    FirstClient first = this.context.getBean(FirstClient.class);
    SecondClient second = this.context.getBean(SecondClient.class);
    assertThat(first.get("42", "hello world", "header"))
        .isEqualTo("/api/items/42?q=hello%20world|first|header|");
    assertThat(second.get()).isEqualTo("/api/ping|second|null|");
    assertThat(this.context.getBean("firstFeignClient")).isSameAs(first);
    assertThat(this.context.getBean("secondAlias")).isSameAs(second);
    assertThat(this.context.getBeansOfType(RequestInterceptor.class)).isEmpty();
    NamedContextFactory factory = this.context.getBean(NamedContextFactory.class);
    AnnotationConfigApplicationContext child = factory.getContext("first");
    this.context.close();
    assertThat(child.isActive()).isFalse();
  }

  @Test
  public void pathAndQueryParametersWithSameNameKeepTheirOwnValues() {
    this.context.register(ClientsConfig.class);
    this.context.refresh();
    assertThat(this.context.getBean(FirstClient.class).getWithMatchingNames("path-id", "query-id"))
        .isEqualTo("/api/items/path-id?id=query-id|first|null|");
  }

  @Test
  public void optionalRequestBodyCanBeOmitted() {
    this.context.register(ClientsConfig.class);
    this.context.refresh();
    assertThat(this.context.getBean(FirstClient.class).postOptional(null))
        .isEqualTo("/api/echo|first|null|");
  }

  @Test
  public void bodyUsesSpringMessageConverters() {
    this.context.register(ClientsConfig.class);
    this.context.refresh();
    assertThat(this.context.getBean(FirstClient.class).post("你好"))
        .isEqualTo("/api/echo|first|null|你好");
  }

  @Test
  public void jsonObjectsRoundTripAndBuilderCustomizersAreApplied() {
    this.context.register(ClientsConfig.class);
    this.context.refresh();
    Payload result = this.context.getBean(FirstClient.class).json(new Payload("你好", 3));
    assertThat(result.getName()).isEqualTo("你好");
    assertThat(result.getQuantity()).isEqualTo(3);
    assertThat(this.jsonContentType.get()).startsWith("application/json");
    assertThat(this.customizedHeader.get()).isEqualTo("first-customized");
  }

  @Test
  public void downstreamErrorsRetainFeignStatus() {
    this.context.register(ClientsConfig.class);
    this.context.refresh();
    assertThatExceptionOfType(FeignException.NotFound.class)
        .isThrownBy(() -> this.context.getBean(FirstClient.class).missing());
  }

  @Test
  public void clientsCanBeInvokedWhileParentSingletonsAreCreated() {
    this.context.register(EagerConfig.class);
    this.context.refresh();
    assertThat(this.context.getBean("eagerResult")).isEqualTo("/api/items/1?q=ready|first|eager|");
  }

  @Test
  public void conflictingContextIdFailsAtStartup() {
    this.context.register(ConflictConfig.class);
    assertThatIllegalStateException()
        .isThrownBy(this.context::refresh)
        .withMessageContaining("Conflicting configuration");
  }

  @Test
  public void packageScanningRegistersClientsAndFallsBackToName() {
    this.context.register(ScanningConfig.class);
    this.context.refresh();
    assertThat(this.context.getBean(ScannedClient.class).get()).isEqualTo("/api/ping|null|null|");
    assertThat(this.context.getBean("scannedFeignClient")).isInstanceOf(ScannedClient.class);
    assertThat(this.context.getBean(NamedContextFactory.class).getContextNames())
        .contains("scanned");
  }

  @Test
  public void parentInterceptorsCanBeExcludedPerClient() {
    this.context.registerBean(
        "parentInterceptor",
        RequestInterceptor.class,
        () -> template -> template.header("X-Client", "parent"));
    this.context.register(InheritanceConfig.class);
    this.context.refresh();
    assertThat(this.context.getBean(InheritedClient.class).get())
        .isEqualTo("/api/ping|parent|null|");
    assertThat(this.context.getBean(IsolatedClient.class).get()).isEqualTo("/api/ping|null|null|");
  }

  /**
   * @author smallstrides
   */
  @Configuration(proxyBeanMethods = false)
  @EnableFeignClients(clients = FirstClient.class)
  static class EagerConfig {
    @Bean
    String eagerResult(FirstClient client) {
      return client.get("1", "ready", "eager");
    }
  }

  /**
   * @author smallstrides
   */
  @Configuration(proxyBeanMethods = false)
  @EnableFeignClients(clients = {FirstClient.class, SecondClient.class})
  static class ClientsConfig {}

  /**
   * @author smallstrides
   */
  @Configuration(proxyBeanMethods = false)
  @EnableFeignClients(clients = {FirstClient.class, ConflictingClient.class})
  static class ConflictConfig {}

  /**
   * @author smallstrides
   */
  @Configuration(proxyBeanMethods = false)
  @EnableFeignClients(basePackageClasses = ScannedClient.class)
  static class ScanningConfig {}

  /**
   * @author smallstrides
   */
  @Configuration(proxyBeanMethods = false)
  @EnableFeignClients(clients = {InheritedClient.class, IsolatedClient.class})
  static class InheritanceConfig {}

  /**
   * @author smallstrides
   */
  @FeignClient(name = "inherited", url = "${target}", path = "/api")
  interface InheritedClient {
    @GetMapping("/ping")
    String get();
  }

  /**
   * @author smallstrides
   */
  @FeignClient(
      name = "isolated",
      url = "${target}",
      path = "/api",
      inheritParentConfiguration = false)
  interface IsolatedClient {
    @GetMapping("/ping")
    String get();
  }

  /**
   * @author smallstrides
   */
  @FeignClient(
      name = "service",
      contextId = "first",
      url = "${target}",
      path = "/api",
      configuration = FirstConfig.class)
  interface FirstClient {
    @GetMapping("/items/{id}")
    String get(
        @PathVariable("id") String id,
        @RequestParam("q") String query,
        @RequestHeader("X-Request") String header);

    @GetMapping("/items/{id}")
    String getWithMatchingNames(
        @PathVariable("id") String pathId, @RequestParam("id") String queryId);

    @PostMapping(path = "/echo", consumes = "text/plain;charset=UTF-8")
    String post(@RequestBody String body);

    @PostMapping(path = "/echo", consumes = "text/plain;charset=UTF-8")
    String postOptional(@RequestBody(required = false) String body);

    @PostMapping(path = "/json", consumes = "application/json", produces = "application/json")
    Payload json(@RequestBody Payload payload);

    @GetMapping("/missing")
    String missing();
  }

  /**
   * @author smallstrides
   */
  @FeignClient(
      name = "service",
      contextId = "second",
      url = "${target}",
      path = "/api",
      configuration = SecondConfig.class,
      qualifiers = "secondAlias",
      primary = false)
  interface SecondClient {
    @GetMapping("/ping")
    String get();
  }

  /**
   * @author smallstrides
   */
  @FeignClient(name = "service", contextId = "first", url = "${target}")
  interface ConflictingClient {
    @GetMapping("/ping")
    String get();
  }

  /**
   * @author smallstrides
   */
  @Configuration(proxyBeanMethods = false)
  static class FirstConfig {
    @Bean
    FeignBuilderCustomizer builderCustomizer() {
      return builder ->
          builder.requestInterceptor(
              template -> template.header("X-Customized", "first-customized"));
    }

    @Bean
    RequestInterceptor firstInterceptor() {
      return template -> template.header("X-Client", "first");
    }
  }

  /**
   * @author smallstrides
   */
  @Configuration(proxyBeanMethods = false)
  static class SecondConfig {
    @Bean
    RequestInterceptor secondInterceptor() {
      return template -> template.header("X-Client", "second");
    }
  }

  /**
   * JSON payload for verifying JavaBean request and response conversion.
   *
   * @author smallstrides
   */
  public static class Payload {
    private String name;
    private int quantity;

    public Payload() {}

    public Payload(String name, int quantity) {
      this.name = name;
      this.quantity = quantity;
    }

    public String getName() {
      return this.name;
    }

    public void setName(String name) {
      this.name = name;
    }

    public int getQuantity() {
      return this.quantity;
    }

    public void setQuantity(int quantity) {
      this.quantity = quantity;
    }
  }
}
