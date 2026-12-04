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
import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Sample client that authenticates its outbound calls with a Bearer token.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "authenticated-users",
    url = "${demo.target-url}",
    path = "/api/users",
    configuration = AuthenticatedUserClient.BearerConfiguration.class)
public interface AuthenticatedUserClient {

  /**
   * Read a user from the protected downstream endpoint.
   *
   * @param id backend identifier
   * @return downstream user
   * @throws feign.FeignException if the request fails or the backend returns an error
   */
  @GetMapping("/{id}/protected")
  User getProtectedUser(@PathVariable("id") Long id);

  /**
   * Registers the interceptor only in this client's context, outside component scanning.
   *
   * @author smallstrides
   */
  class BearerConfiguration {

    /**
     * Attach the configured demo token to every request from this client.
     *
     * @param token sample token from application properties
     * @return interceptor that sets the Authorization header
     */
    @Bean
    public RequestInterceptor bearerAuthInterceptor(@Value("${demo.auth.token}") String token) {
      return request -> request.header(HttpHeaders.AUTHORIZATION, "Bearer " + token);
    }
  }
}
