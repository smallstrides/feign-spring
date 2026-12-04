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

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 * Sample downstream HTTP service, backed by an in-memory store.
 *
 * @author smallstrides
 */
@RestController
@RequestMapping("/api/users")
public class UserApiController {
  /** Process-local user store shared by concurrent requests and reset on application restart. */
  private final Map<Long, User> users = new ConcurrentHashMap<>();

  /** Thread-safe ID sequence starting after the seeded user with ID 1. */
  private final AtomicLong sequence = new AtomicLong(1);

  /** Expected Authorization header for the protected demo endpoint. */
  private final String expectedAuthorization;

  /**
   * Configure the protected endpoint and seed the user store.
   *
   * @param token sample token expected by the downstream API
   */
  public UserApiController(@Value("${demo.auth.token}") String token) {
    this.expectedAuthorization = "Bearer " + token;
    this.users.put(1L, new User(1L, "张三"));
  }

  /**
   * Check the sample Bearer token before returning a user.
   *
   * @param id backend identifier
   * @param authorization incoming Authorization header, if present
   * @return stored user on success, or HTTP 401 for missing or invalid credentials
   * @throws ResponseStatusException with HTTP 404 if the ID is unknown after authentication
   */
  @GetMapping("/{id}/protected")
  public ResponseEntity<User> getProtectedUser(
      @PathVariable("id") Long id,
      @RequestHeader(name = HttpHeaders.AUTHORIZATION, required = false) String authorization) {
    if (!this.expectedAuthorization.equals(authorization)) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
          .header(HttpHeaders.WWW_AUTHENTICATE, "Bearer")
          .build();
    }
    return ResponseEntity.ok(this.getUser(id));
  }

  /**
   * Return a stored user.
   *
   * @param id backend identifier
   * @return stored user
   * @throws ResponseStatusException with HTTP 404 if the ID is unknown
   */
  @GetMapping("/{id}")
  public User getUser(@PathVariable("id") Long id) {
    User user = this.users.get(id);
    if (user == null) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
    }
    return user;
  }

  /**
   * Validate the name and store a new user, ignoring any submitted identifier.
   *
   * @param request creation request
   * @return stored user with a generated identifier
   * @throws ResponseStatusException with HTTP 400 if the name is null or blank
   */
  @PostMapping(consumes = "application/json", produces = "application/json")
  public User createUser(@RequestBody User request) {
    if (!StringUtils.hasText(request.getName())) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name must not be blank");
    }
    User user = new User(this.sequence.incrementAndGet(), request.getName());
    this.users.put(user.getId(), user);
    return user;
  }
}
