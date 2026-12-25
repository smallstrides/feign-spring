package cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.BipSrmConfiguration;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model.SrmArriveOrderSaveFromOrderBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model.SrmArriveOrderSaveFromOrderBipResponse;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * SrmArrival operations using the srm account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-srm-arrival",
    contextId = "bip-srm",
    qualifiers = "bip-srm-arrivalFeignClient",
    url = "${bip.groups.srm.base-url:${bip.base-url}}",
    configuration = BipSrmConfiguration.class)
public interface SrmArrivalApi {
  /**
   * Calls saveArriveOrderFromPurchaseOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/pu/arrive/operation/saveFromOrder",
      consumes = "application/json")
  BipResponse<SrmArriveOrderSaveFromOrderBipResponse> saveArriveOrderFromPurchaseOrder(
      @RequestBody SrmArriveOrderSaveFromOrderBipRequest request);
}
