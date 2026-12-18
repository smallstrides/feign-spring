package cn.smallstrides.feign.spring.maycur.tax;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.tax.model.*;
import org.springframework.web.bind.annotation.*;

/**
 * Enterprise tax configuration APIs accepting ACK even when success is omitted.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-taxmanagementapi",
    contextId = "maycur-business",
    qualifiers = "maycur-taxmanagementapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface TaxManagementApi {
  /**
   * Synchronizes the explicit tax hierarchy atomically; omitted update fields retain server values.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/tax/management/batch-sync", consumes = "application/json")
  MaycurResponse<TaxSyncResult> synchronize(@RequestBody TaxSyncRequest request);

  /**
   * Queries tax-rate rows with their authority and type metadata, including disabled or expired
   * rates.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/tax/management/query", consumes = "application/json")
  MaycurResponse<TaxPage> query(@RequestBody TaxQueryRequest request);
}
