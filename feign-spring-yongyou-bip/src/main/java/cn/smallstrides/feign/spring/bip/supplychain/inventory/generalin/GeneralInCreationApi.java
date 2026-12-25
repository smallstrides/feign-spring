package cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.IcGeneralInOperationSaveBipRequest;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * GeneralInCreation operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-general-in-creation",
    contextId = "bip-base-data",
    qualifiers = "bip-general-in-creationFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface GeneralInCreationApi {
  /**
   * Calls icGeneralInOperationSave.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/generalin/operation/save", consumes = "application/json")
  BipResponse<String> icGeneralInOperationSave(
      @RequestBody IcGeneralInOperationSaveBipRequest request);
}
