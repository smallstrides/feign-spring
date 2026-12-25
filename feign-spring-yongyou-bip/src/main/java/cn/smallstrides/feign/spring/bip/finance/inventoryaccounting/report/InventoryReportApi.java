package cn.smallstrides.feign.spring.bip.finance.inventoryaccounting.report;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.finance.inventoryaccounting.report.model.StockStatusBipRequest;
import cn.smallstrides.feign.spring.bip.finance.inventoryaccounting.report.model.StockStatusBipResponse;
import cn.smallstrides.feign.spring.bip.finance.inventoryaccounting.report.model.SumGatherCommonQueryRequest;
import cn.smallstrides.feign.spring.bip.finance.inventoryaccounting.report.model.SumGatherCommonQueryResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * InventoryReport operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-inventory-report",
    contextId = "bip-base-data",
    qualifiers = "bip-inventory-reportFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface InventoryReportApi {
  /**
   * Calls queryStockStatus.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ia/sumgather/commonquery", consumes = "application/json")
  BipResponse<List<StockStatusBipResponse>> queryStockStatus(
      @RequestBody StockStatusBipRequest request);

  /**
   * Calls iaSumGatherCommonQuery.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ia/sumgather/commonquery", consumes = "application/json")
  BipResponse<List<SumGatherCommonQueryResponse>> iaSumGatherCommonQuery(
      @RequestBody SumGatherCommonQueryRequest request);
}
