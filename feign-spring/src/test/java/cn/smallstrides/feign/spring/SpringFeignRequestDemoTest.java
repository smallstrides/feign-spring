/*
 * Copyright © 2026 The feign-spring Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package cn.smallstrides.feign.spring;

import static org.assertj.core.api.Assertions.assertThat;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import feign.Feign;
import feign.Logger;
import feign.Retryer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Verifies a manually built Feign client against a real local HTTP server.
 *
 * @author smallstrides
 */
public class SpringFeignRequestDemoTest {

  /**
   * HTTP interface for exercising the contract against a local server.
   *
   * @author smallstrides
   */
  interface DemoApi {
    @GetMapping("/get")
    String get();

    @DeleteMapping("/delete/{id}")
    String delete(@PathVariable("id") long id);

    @GetMapping("/query")
    String query(@RequestParam("q") String q);

    @PostMapping("/post")
    String post(@RequestBody String body);

    @RequestMapping(value = "/put/{name}", method = RequestMethod.PUT)
    String put(@PathVariable("name") String name);
  }

  /**
   * Client type and local target URL.
   *
   * @author smallstrides
   */
  private static class Target {
    static Class<DemoApi> type = DemoApi.class;
    static String url = "http://localhost:8080";
  }

  private HttpServer server;
  private DemoApi client;

  /** Starts a local HTTP server and builds the client using the Spring MVC contract. */
  @Before
  public void setUp() throws IOException {
    // 1. Start a local backend on an ephemeral port.
    server = HttpServer.create(new InetSocketAddress(0), 0);
    // Return readable text showing the actual HTTP method, path, and parameters.
    server.createContext(
        "/",
        exchange -> {
          String out = describe(exchange);
          respond(exchange, out);
        });
    server.start();

    Target.url = "http://localhost:" + server.getAddress().getPort();

    // 2. Build a Feign client with SpringMvcContract.
    client =
        Feign.builder()
            .contract(new SpringMvcContract())
            .retryer(Retryer.NEVER_RETRY) // Do not retry demo requests; propagate failures.
            .logger(new Logger.JavaLogger())
            .logLevel(Logger.Level.BASIC)
            .target(Target.type, Target.url);
  }

  /** Stops the local HTTP server. */
  @After
  public void tearDown() {
    if (server != null) {
      server.stop(0);
    }
  }

  @Test
  public void demo_get() {
    assertThat(client.get()).isEqualTo("METHOD=GET PATH=/get QUERY= BODY=");
  }

  @Test
  public void demo_pathVariable() {
    assertThat(client.delete(123L)).isEqualTo("METHOD=DELETE PATH=/delete/123 QUERY= BODY=");
  }

  @Test
  public void demo_requestParam() {
    assertThat(client.query("hello")).isEqualTo("METHOD=GET PATH=/query QUERY=q=[hello] BODY=");
  }

  @Test
  public void demo_postBody() {
    assertThat(client.post("{\"name\":\"luo\"}"))
        .isEqualTo("METHOD=POST PATH=/post QUERY= BODY={\"name\":\"luo\"}");
  }

  @Test
  public void demo_putWithPathVariable() {
    assertThat(client.put("tom")).isEqualTo("METHOD=PUT PATH=/put/tom QUERY= BODY=");
  }

  /** Describes the received request for assertions on its method, path, query and body. */
  private static String describe(HttpExchange exchange) throws IOException {
    String query = exchange.getRequestURI().getRawQuery();
    StringBuilder body = new StringBuilder();
    if (exchange.getRequestMethod().equals("POST")) {
      byte[] buf = new byte[512];
      int n;
      while ((n = exchange.getRequestBody().read(buf)) != -1) {
        body.append(new String(buf, 0, n, StandardCharsets.UTF_8));
      }
    }
    return "METHOD="
        + exchange.getRequestMethod()
        + " PATH="
        + exchange.getRequestURI().getPath()
        + " QUERY="
        + (query == null ? "" : "q=[" + query.split("=", 2)[1] + "]")
        + " BODY="
        + body;
  }

  private static void respond(HttpExchange exchange, String out) throws IOException {
    byte[] bytes = out.getBytes(StandardCharsets.UTF_8);
    exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
    exchange.sendResponseHeaders(200, bytes.length);
    try (OutputStream os = exchange.getResponseBody()) {
      os.write(bytes);
    }
  }
}
