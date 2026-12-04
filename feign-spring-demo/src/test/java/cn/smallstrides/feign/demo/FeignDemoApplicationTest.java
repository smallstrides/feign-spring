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

package cn.smallstrides.feign.demo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import feign.FeignException;
import java.io.IOException;
import java.net.ServerSocket;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

/**
 * Real Boot server: HTTP -> demo controller -> Feign -> downstream HTTP controller.
 *
 * @author smallstrides
 */
public class FeignDemoApplicationTest {
  private static ConfigurableApplicationContext context;
  private static String baseUrl;
  private final RestTemplate http = new RestTemplate();

  /** Starts the demo application with an ephemeral port selected for the test. */
  @BeforeClass
  public static void start() throws IOException {
    int port;
    try (ServerSocket socket = new ServerSocket(0)) {
      port = socket.getLocalPort();
    }
    baseUrl = "http://127.0.0.1:" + port;
    context =
        new SpringApplicationBuilder(FeignDemoApplication.class)
            .run(
                "--server.port=" + port,
                "--demo.target-url=" + baseUrl,
                "--demo.auth.token=integration-test-token",
                "--spring.main.banner-mode=off");
  }

  /** Closes the demo application and its client contexts. */
  @AfterClass
  public static void stop() {
    if (context != null) {
      context.close();
    }
  }

  @Test
  public void getCallsBackendThroughFeign() {
    User user = this.http.getForObject(baseUrl + "/demo/users/1", User.class);
    assertThat(user.getId()).isEqualTo(1L);
    assertThat(user.getName()).isEqualTo("张三");
  }

  @Test
  public void protectedEndpointRejectsMissingAndWrongTokens() {
    String url = baseUrl + "/api/users/1/protected";
    assertThatExceptionOfType(HttpClientErrorException.Unauthorized.class)
        .isThrownBy(() -> this.http.getForObject(url, User.class));

    HttpHeaders headers = new HttpHeaders();
    headers.setBearerAuth("wrong-token");
    assertThatExceptionOfType(HttpClientErrorException.Unauthorized.class)
        .isThrownBy(
            () -> this.http.exchange(url, HttpMethod.GET, new HttpEntity<>(headers), User.class));
  }

  @Test
  public void configuredClientAddsBearerToken() {
    User user = this.http.getForObject(baseUrl + "/demo/users/1/protected", User.class);
    assertThat(user.getId()).isEqualTo(1L);
    assertThat(user.getName()).isEqualTo("张三");
  }

  @Test
  public void regularClientDoesNotSendAuthorization() {
    UserClient client = context.getBean(UserClient.class);
    assertThatExceptionOfType(FeignException.NotFound.class)
        .isThrownBy(() -> client.getUser(999999L))
        .satisfies(
            error ->
                assertThat(error.request().headers().keySet())
                    .noneMatch(HttpHeaders.AUTHORIZATION::equalsIgnoreCase));
  }

  @Test
  public void postCreatesUserInBackendThroughFeign() {
    ResponseEntity<User> response =
        this.http.postForEntity(baseUrl + "/demo/users", new User(null, "李四"), User.class);
    assertThat(response.getStatusCodeValue()).isEqualTo(200);
    User created = response.getBody();
    assertThat(created.getId()).isGreaterThan(1L);
    assertThat(created.getName()).isEqualTo("李四");
    User downstream = this.http.getForObject(baseUrl + "/api/users/" + created.getId(), User.class);
    assertThat(downstream.getName()).isEqualTo("李四");
    assertThat(
            this.http
                .getForObject(baseUrl + "/demo/users/" + created.getId(), User.class)
                .getName())
        .isEqualTo("李四");
  }

  @Test
  public void downstreamNotFoundRetainsStatus() {
    assertThatExceptionOfType(HttpClientErrorException.NotFound.class)
        .isThrownBy(() -> this.http.getForObject(baseUrl + "/demo/users/999999", String.class))
        .satisfies(
            error ->
                assertThat(error.getResponseBodyAsString()).contains("\"downstreamStatus\":404"));
  }

  @Test
  public void downstreamValidationRetainsStatus() {
    assertThatExceptionOfType(HttpClientErrorException.BadRequest.class)
        .isThrownBy(
            () ->
                this.http.postForObject(baseUrl + "/demo/users", new User(null, " "), String.class))
        .satisfies(
            error ->
                assertThat(error.getResponseBodyAsString()).contains("\"downstreamStatus\":400"));
  }
}
