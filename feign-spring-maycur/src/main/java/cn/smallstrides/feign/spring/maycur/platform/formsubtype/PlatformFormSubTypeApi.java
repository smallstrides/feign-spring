package cn.smallstrides.feign.spring.maycur.platform.formsubtype;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurPlatformConfiguration;
import cn.smallstrides.feign.spring.maycur.platform.formsubtype.model.*;
import org.springframework.web.bind.annotation.*;

/**
 * Queries employee-visible enabled form subtypes through platform authorization.
 *
 * @see <a href="https://openapi-ng.maycur.com/platform/formSubType/formSubTypeQuery.html">Official
 *     contract</a>
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-platform-form-subtypes",
    contextId = "maycur-platform-business",
    qualifiers = "maycur-platform-form-subtypesFeignClient",
    url = "${maycur.platform.base-url}",
    configuration = MaycurPlatformConfiguration.class)
public interface PlatformFormSubTypeApi {
  /**
   * Queries a page of subtypes; the target enterprise is supplied in the request.
   *
   * @param request enterprise code, employee number and optional filters
   * @return typed business response
   */
  @PostMapping(value = "/api/platform/formSubType/query", consumes = "application/json")
  PlatformFormSubTypeResponse query(@RequestBody PlatformFormSubTypeRequest request);
}
