package cn.smallstrides.feign.spring.maycur.credit;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.credit.model.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Enterprise employee credit APIs using the existing authentication and no automatic retries.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-creditapi",
    contextId = "maycur-business",
    qualifiers = "maycur-creditapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface CreditApi {
  /**
   * Adjusts employee scores atomically; ACK can omit the outer success field and failures preserve
   * original DTOs.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/credit/adjust", consumes = "application/json")
  MaycurResponse<List<CreditAdjustmentError>> adjust(@RequestBody CreditAdjustmentRequest request);

  /**
   * Retrieves current score and optional detailed adjustments for the supplied time bounds.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/credit/employee/detail", consumes = "application/json")
  MaycurResponse<CreditDetail> detail(@RequestBody CreditDetailRequest request);
}
