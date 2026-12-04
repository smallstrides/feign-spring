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

import cn.smallstrides.feign.spring.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Feign generates the implementation; each call sends a real HTTP request.
 *
 * @author smallstrides
 */
@FeignClient(name = "users", url = "${demo.target-url}", path = "/api/users")
public interface UserClient {

  /**
   * Read a user from the configured downstream API.
   *
   * @param id backend identifier
   * @return downstream user
   * @throws feign.FeignException if the request fails or the backend returns an error
   */
  @GetMapping("/{id}")
  User getUser(@PathVariable("id") Long id);

  /**
   * Create a user in the downstream in-memory store.
   *
   * @param user creation request; only its name is used by the backend
   * @return user with the backend-assigned identifier
   * @throws feign.FeignException if the request fails or validation is rejected
   */
  @PostMapping(consumes = "application/json", produces = "application/json")
  User createUser(@RequestBody User user);
}
