package cn.smallstrides.feign.spring.maycur.thirdparty;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurException;
import cn.smallstrides.feign.spring.maycur.thirdparty.model.ThirdPartyPlatformResponse;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Lists supported third-party services using enterprise credentials, not platform authorization.
 *
 * @see <a href="https://openapi-ng.maycur.com/other/listAllThirdParty.html">Official API
 *     contract</a>
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-third-party-platform",
    contextId = "maycur-business",
    qualifiers = "maycur-third-party-platformFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface ThirdPartyPlatformApi {
  /**
   * Lists supported third-party platforms without a request body or query parameters.
   *
   * @return response envelope with platform codes and names
   * @throws MaycurException for business, authentication or transport failure
   */
  @GetMapping(value = "/api/openapi/platform/list", produces = "application/json")
  ThirdPartyPlatformResponse listPlatforms();
}
