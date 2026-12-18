package cn.smallstrides.feign.spring.maycur.organization.position;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.organization.position.model.*;
import org.springframework.web.bind.annotation.*;

/**
 * Enterprise position synchronization, query and deletion.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-positionapi",
    contextId = "maycur-business",
    qualifiers = "maycur-positionapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface PositionApi {
  /**
   * Synchronizes at most 30 records in the documented object wrapper.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PutMapping(value = "/api/openapi/position", consumes = "application/json")
  MaycurResponse<Void> save(@RequestBody SavePositionRequest request);

  /**
   * Queries records without automatic pagination.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/position/query", consumes = "application/json")
  MaycurResponse<PositionPage> query(@RequestBody PositionQueryRequest request);

  /**
   * Deletes a business code through the URL path; no JSON body.
   *
   * @param businessCode documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @DeleteMapping(value = "/api/openapi/position/{businessCode}")
  MaycurResponse<Void> delete(@PathVariable("businessCode") String businessCode);
}
