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

import cn.smallstrides.feign.spring.EnableFeignClients;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Starts the self-contained Spring Boot Feign demonstration.
 *
 * @author smallstrides
 */
@SpringBootApplication
@EnableFeignClients(clients = {UserClient.class, AuthenticatedUserClient.class})
public class FeignDemoApplication {

  /**
   * Start the HTTP endpoints and the Feign client used for the self-call demonstration.
   *
   * @param args Spring Boot arguments, including server.port and demo.target-url overrides
   */
  public static void main(String[] args) {
    SpringApplication.run(FeignDemoApplication.class, args);
  }
}
