package cn.smallstrides.feign.spring.bip.platform.organization.businessunit;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipRequestEnvelope;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.platform.model.RefreshStoreBipBaseResponse;
import cn.smallstrides.feign.spring.bip.platform.model.RefreshStoreBipResultResponse;
import cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model.AddOrgCorpBipRequest;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * BusinessUnitCreation operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-business-unit-creation",
    contextId = "bip-base-data",
    qualifiers = "bip-business-unit-creationFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface BusinessUnitCreationApi {
  /**
   * Calls addOrgCorp.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/riaorg/orgmanage/org/addOrgCorp",
      consumes = "application/json")
  BipResponse<RefreshStoreBipBaseResponse<RefreshStoreBipResultResponse>> addOrgCorp(
      @RequestBody BipRequestEnvelope<AddOrgCorpBipRequest> request);
}
