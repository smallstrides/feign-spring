package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.BipSrmConfiguration;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmArriveOrderApproveBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmArriveOrderApproveBipResponse;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * ArrivalApproval operations using the srm account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-arrival-approval",
    contextId = "bip-srm",
    qualifiers = "bip-arrival-approvalFeignClient",
    url = "${bip.groups.srm.base-url:${bip.base-url}}",
    configuration = BipSrmConfiguration.class)
public interface ArrivalApprovalApi {
  /**
   * Calls approveArriveOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/arrive/operation/approve", consumes = "application/json")
  BipResponse<SrmArriveOrderApproveBipResponse> approveArriveOrder(
      @RequestBody SrmArriveOrderApproveBipRequest request);
}
