package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.WastagedorderzqSaveRequest;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Wastage operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-wastage",
    contextId = "bip-base-data",
    qualifiers = "bip-wastageFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface WastageApi {
  /**
   * Calls wastagedorderzqSave.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/wastagedorderzq/bill/save", consumes = "application/json")
  BipResponse<String> wastagedorderzqSave(@RequestBody WastagedorderzqSaveRequest request);
}
