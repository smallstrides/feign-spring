package cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.IcGeneralOutOperationSaveBipRequest;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * GeneralOutCreation operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-general-out-creation",
    contextId = "bip-base-data",
    qualifiers = "bip-general-out-creationFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface GeneralOutCreationApi {
  /**
   * Calls icGeneralOutOperationSave.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/generalout/operation/save", consumes = "application/json")
  BipResponse<String> icGeneralOutOperationSave(
      @RequestBody IcGeneralOutOperationSaveBipRequest request);
}
