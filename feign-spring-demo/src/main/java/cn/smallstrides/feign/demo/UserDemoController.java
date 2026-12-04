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

import feign.FeignException;
import java.util.Collections;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Sample API that calls the downstream service through Feign.
 *
 * @author smallstrides
 */
@RestController
@RequestMapping("/demo/users")
public class UserDemoController {
  /** Feign proxy calling the downstream HTTP API rather than its controller instance. */
  private final UserClient userClient;

  /** Feign proxy for downstream calls that require authentication. */
  private final AuthenticatedUserClient authenticatedUserClient;

  /**
   * Create the public endpoints using Feign proxies for downstream calls.
   *
   * @param userClient client for the regular endpoints
   * @param authenticatedUserClient client that adds the Bearer token
   */
  public UserDemoController(
      UserClient userClient, AuthenticatedUserClient authenticatedUserClient) {
    this.userClient = userClient;
    this.authenticatedUserClient = authenticatedUserClient;
  }

  /**
   * Read a user through the authenticated Feign client.
   *
   * @param id backend identifier
   * @return downstream user
   */
  @GetMapping("/{id}/protected")
  public User getProtectedUser(@PathVariable("id") Long id) {
    return this.authenticatedUserClient.getProtectedUser(id);
  }

  /**
   * Read a user through the downstream HTTP API.
   *
   * @param id backend identifier
   * @return downstream user
   */
  @GetMapping("/{id}")
  public User getUser(@PathVariable("id") Long id) {
    return this.userClient.getUser(id);
  }

  /**
   * Forward a creation request to the downstream HTTP API.
   *
   * @param user submitted user name
   * @return downstream user with its assigned identifier
   */
  @PostMapping(consumes = "application/json", produces = "application/json")
  public User createUser(@RequestBody User user) {
    return this.userClient.createUser(user);
  }

  /**
   * Preserve downstream 4xx/5xx statuses and map failures without such a status to HTTP 502.
   *
   * @param exception failure reported by Feign
   * @return response containing only the downstream status, without its potentially sensitive body
   */
  @ExceptionHandler(FeignException.class)
  public ResponseEntity<Map<String, Integer>> downstreamError(FeignException exception) {
    // Keep downstream HTTP status; transport failures have no HTTP status.
    int status = exception.status() >= 400 && exception.status() <= 599 ? exception.status() : 502;
    return ResponseEntity.status(status)
        .body(Collections.singletonMap("downstreamStatus", exception.status()));
  }
}
