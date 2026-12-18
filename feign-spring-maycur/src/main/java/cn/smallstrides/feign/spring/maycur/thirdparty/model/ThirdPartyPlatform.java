package cn.smallstrides.feign.spring.maycur.thirdparty.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * A supported third-party platform.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ThirdPartyPlatform {
  /** Third-party platform code. */
  private String code;

  /**
   * @return Third-party platform code.
   */
  public String getCode() {
    return code;
  }

  /**
   * @param value Third-party platform code.
   */
  public void setCode(String value) {
    code = value;
  }

  /** Third-party platform display name. */
  private String name;

  /**
   * @return Third-party platform display name.
   */
  public String getName() {
    return name;
  }

  /**
   * @param value Third-party platform display name.
   */
  public void setName(String value) {
    name = value;
  }
}
