package cn.smallstrides.feign.spring.maycur.platform.login;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurPlatformLoginConfiguration;
import cn.smallstrides.feign.spring.maycur.platform.login.model.*;
import org.springframework.web.bind.annotation.*;

/**
 * Declarative platform authorization, isolated from all business authentication interceptors.
 *
 * @see <a href="https://openapi-ng.maycur.com/platform/sso.html">Platform authentication</a>
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-platform-login",
    url = "${maycur.platform.base-url}",
    configuration = MaycurPlatformLoginConfiguration.class)
public interface MaycurPlatformLoginApi {
  /**
   * Authorizes a platform account.
   *
   * @param request platform code, signature and Unix milliseconds
   * @return complete numeric-code authorization response
   */
  @PostMapping(value = "/api/platform/auth/authorize", consumes = "application/json")
  PlatformAuthorizeResponse authorize(@RequestBody PlatformAuthorizeRequest request);
}
