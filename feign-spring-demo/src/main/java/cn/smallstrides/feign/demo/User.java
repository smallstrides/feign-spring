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

/**
 * Shared JSON DTO for the sample backend and its client.
 *
 * @author smallstrides
 */
public class User {
  /** Backend-assigned identifier; callers may omit it when creating a user. */
  private Long id;

  /** Display name; the sample backend rejects null or blank names. */
  private String name;

  /** Create an empty DTO for JSON deserialization. */
  public User() {}

  /**
   * Create a sample user snapshot.
   *
   * @param id backend-assigned identifier, or null for a creation request
   * @param name display name; the backend validates it when creating a user
   */
  public User(Long id, String name) {
    this.id = id;
    this.name = name;
  }

  /**
   * Return the backend identifier.
   *
   * @return identifier, or null before assignment
   */
  public Long getId() {
    return this.id;
  }

  /**
   * Set the DTO identifier; the sample backend ignores supplied IDs on creation.
   *
   * @param id identifier to deserialize or assign
   */
  public void setId(Long id) {
    this.id = id;
  }

  /**
   * Return the display name.
   *
   * @return display name, possibly null before backend validation
   */
  public String getName() {
    return this.name;
  }

  /**
   * Set the display name without performing backend validation.
   *
   * @param name submitted display name
   */
  public void setName(String name) {
    this.name = name;
  }
}
