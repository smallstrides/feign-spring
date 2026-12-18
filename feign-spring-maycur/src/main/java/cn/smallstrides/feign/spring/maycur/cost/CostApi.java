package cn.smallstrides.feign.spring.maycur.cost;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.cost.model.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Enterprise cost configuration queries sharing existing enterprise authentication.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-costapi",
    contextId = "maycur-business",
    qualifiers = "maycur-costapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface CostApi {
  /**
   * Queries dimension groups changed since the supplied timestamp.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/cost/dim-groups/query", consumes = "application/json")
  MaycurResponse<DimensionPage> dimensions(@RequestBody DimensionQueryRequest request);

  /**
   * Queries one dimension group including nested options and places.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/cost/dim-groups/detail", consumes = "application/json")
  MaycurResponse<DimensionDetail> dimension(@RequestBody DimensionDetailRequest request);

  /**
   * Retrieves the selected holiday calendar without interpreting its date strings.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/cost/holiday", consumes = "application/json")
  MaycurResponse<HolidayCalendar> holiday(@RequestBody HolidayQueryRequest request);

  /**
   * Queries expense standards with an explicit details wrapper and employee-specific results.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/cost/rule", consumes = "application/json")
  MaycurResponse<List<CostRuleResult>> rules(@RequestBody CostRuleRequest request);
}
