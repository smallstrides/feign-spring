package cn.smallstrides.feign.spring.bip.supplychain.inventory.count;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBillConfiguration;
import cn.smallstrides.feign.spring.bip.BipDataRequest;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model.CheckOrderQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model.CheckOrderQueryBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model.CheckOrderRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model.CheckOrderRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model.CheckOrderUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model.CheckOrderUpdateStatusBipResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * InventoryCount operations using the bill account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-inventory-count",
    contextId = "bip-bill",
    qualifiers = "bip-inventory-countFeignClient",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipBillConfiguration.class)
public interface InventoryCountApi {
  /**
   * Calls queryCheckOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/invcount/query", consumes = "application/json")
  BipResponse<List<CheckOrderQueryBipResponse>> queryCheckOrder(
      @RequestBody CheckOrderQueryBipRequest request);

  /**
   * Calls updateStatusCheckOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/invcount/bill/status/update", consumes = "application/json")
  BipResponse<List<CheckOrderUpdateStatusBipResponse>> updateStatusCheckOrder(
      @RequestBody BipDataRequest<CheckOrderUpdateStatusBipRequest> request);

  /**
   * Calls refreshLineCheckOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/invcount/bill/update", consumes = "application/json")
  BipResponse<List<CheckOrderRefreshLineBipResponse>> refreshLineCheckOrder(
      @RequestBody BipDataRequest<CheckOrderRefreshLineBipRequest> request);
}
