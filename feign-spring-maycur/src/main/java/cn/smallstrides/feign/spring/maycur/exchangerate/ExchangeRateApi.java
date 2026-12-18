package cn.smallstrides.feign.spring.maycur.exchangerate;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.exchangerate.model.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Enterprise exchange-rate import and lookup using the shared account and transport policy.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-exchangerateapi",
    contextId = "maycur-business",
    qualifiers = "maycur-exchangerateapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface ExchangeRateApi {
  /**
   * Imports custom rates and returns per-item failures even when the overall envelope is ACK.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/currency/exchange-rate/save", consumes = "application/json")
  MaycurResponse<List<RateSaveFailure>> save(@RequestBody RateSaveRequest request);

  /**
   * Finds effective system/custom rates without inferring a timezone or rounding locally.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/currency/sys-exchange-rate", consumes = "application/json")
  MaycurResponse<List<ExchangeRate>> query(@RequestBody RateQueryRequest request);
}
