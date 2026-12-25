package cn.smallstrides.feign.spring.bip.finance.receivables.receipt;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.finance.receivables.receipt.model.ArapGatheringBillInsertAndCommitBipRequest;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Receipt operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-receipt",
    contextId = "bip-base-data",
    qualifiers = "bip-receiptFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface ReceiptApi {
  /**
   * Calls arapGatheringBillInsertAndCommit.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/arap/gatheringbill/insertandcommit",
      consumes = "application/json")
  BipResponse<String> arapGatheringBillInsertAndCommit(
      @RequestBody ArapGatheringBillInsertAndCommitBipRequest request);
}
