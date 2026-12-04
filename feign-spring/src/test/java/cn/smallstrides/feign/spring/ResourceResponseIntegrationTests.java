/*
 * Copyright 2026 the feign-spring contributors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package cn.smallstrides.feign.spring;

import static org.assertj.core.api.Assertions.assertThat;

import com.sun.net.httpserver.HttpServer;
import feign.Feign;
import feign.Retryer;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import org.junit.Test;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.StandardEnvironment;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Verifies decoded resources remain readable after Feign closes the HTTP response.
 *
 * @author smallstrides
 */
public class ResourceResponseIntegrationTests {

  @Test
  public void resourceRemainsReadableAfterClientReturns() throws Exception {
    verifyResource(false);
  }

  @Test
  public void inputStreamResourceRemainsReadableAfterClientReturns() throws Exception {
    verifyResource(true);
  }

  @Test
  public void producesPlaceholderIsSentAsResolvedAcceptHeader() throws Exception {
    HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    server.createContext(
        "/accept",
        exchange -> {
          byte[] body =
              exchange.getRequestHeaders().getFirst("Accept").getBytes(StandardCharsets.UTF_8);
          exchange.getResponseHeaders().set("Content-Type", "text/plain;charset=UTF-8");
          exchange.sendResponseHeaders(200, body.length);
          try (java.io.OutputStream output = exchange.getResponseBody()) {
            output.write(body);
          }
        });
    server.start();
    try {
      StandardEnvironment environment = new StandardEnvironment();
      environment
          .getPropertySources()
          .addFirst(
              new MapPropertySource(
                  "test", Collections.singletonMap("response.type", "text/plain")));
      ResourceClient client =
          Feign.builder()
              .contract(new SpringMvcContract(environment))
              .decoder(new HttpMessageConverterCodec())
              .retryer(Retryer.NEVER_RETRY)
              .target(ResourceClient.class, "http://127.0.0.1:" + server.getAddress().getPort());
      assertThat(client.accept()).isEqualTo("text/plain");
    } finally {
      server.stop(0);
    }
  }

  private void verifyResource(boolean streamingType) throws Exception {
    byte[] payload = new byte[32768];
    java.util.Arrays.fill(payload, (byte) 'x');
    HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    server.createContext(
        "/resource",
        exchange -> {
          exchange.getResponseHeaders().set("Content-Type", "application/octet-stream");
          exchange.sendResponseHeaders(200, payload.length);
          try (java.io.OutputStream output = exchange.getResponseBody()) {
            output.write(payload);
          }
        });
    server.start();
    try {
      ResourceClient client =
          Feign.builder()
              .contract(new SpringMvcContract(resourceEnvironment()))
              .retryer(Retryer.NEVER_RETRY)
              .decoder(new HttpMessageConverterCodec())
              .target(ResourceClient.class, "http://127.0.0.1:" + server.getAddress().getPort());
      Resource resource = streamingType ? client.stream() : client.resource();
      try (InputStream input = resource.getInputStream()) {
        assertThat(StreamUtils.copyToByteArray(input)).isEqualTo(payload);
      }
    } finally {
      server.stop(0);
    }
  }

  private StandardEnvironment resourceEnvironment() {
    StandardEnvironment environment = new StandardEnvironment();
    environment
        .getPropertySources()
        .addFirst(
            new MapPropertySource("test", Collections.singletonMap("response.type", "text/plain")));
    return environment;
  }

  /**
   * @author smallstrides
   */
  interface ResourceClient {
    @GetMapping(path = "/accept", produces = "${response.type}")
    String accept();

    @GetMapping("/resource")
    Resource resource();

    @GetMapping("/resource")
    InputStreamResource stream();
  }
}
