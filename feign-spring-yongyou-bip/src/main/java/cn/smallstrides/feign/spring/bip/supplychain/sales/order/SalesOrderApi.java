package cn.smallstrides.feign.spring.bip.supplychain.sales.order;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBillConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.sales.order.model.ApproveSaleOrderOperationRequest;
import cn.smallstrides.feign.spring.bip.supplychain.sales.order.model.SaveSaleOrderOperationRequest;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * SalesOrder operations using the bill account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-sales-order",
    contextId = "bip-bill",
    qualifiers = "bip-sales-orderFeignClient",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipBillConfiguration.class)
public interface SalesOrderApi {
  /**
   * Calls saveSaleOrderOperation.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/so/saleorder/operation/save", consumes = "application/json")
  BipResponse<String> saveSaleOrderOperation(@RequestBody SaveSaleOrderOperationRequest request);

  /**
   * Calls approveSaleOrderOperation.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/so/saleorder/approve", consumes = "application/json")
  BipResponse<String> approveSaleOrderOperation(
      @RequestBody ApproveSaleOrderOperationRequest request);
}
