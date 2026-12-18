package cn.smallstrides.feign.spring.maycur.sign;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurException;
import cn.smallstrides.feign.spring.maycur.sign.model.SmartSignQueryRequest;
import cn.smallstrides.feign.spring.maycur.sign.model.SmartSignQueryResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Queries completed signing records using the container-managed authentication configuration.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-smart-sign",
    contextId = "maycur-business",
    qualifiers = "maycur-smart-signFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface SmartSignQueryApi {
  /**
   * Queries a page of completed records; the server expands the date range to whole local days.
   *
   * @param request paired millisecond bounds, offset and page length (at most 100)
   * @return business envelope containing records and the next-page flag
   * @throws MaycurException if authentication, transport or business validation fails
   */
  @PostMapping(value = "/api/openapi/sign/query/completed", consumes = "application/json")
  SmartSignQueryResponse queryCompleted(@RequestBody SmartSignQueryRequest request);
}
