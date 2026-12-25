package cn.smallstrides.feign.spring.bip.platform.basedata.material;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipRequest;
import cn.smallstrides.feign.spring.bip.BipRequestEnvelope;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.platform.basedata.material.model.AssignMaterialBipRequest;
import cn.smallstrides.feign.spring.bip.platform.basedata.material.model.MaterialClassQueryBipRequest;
import cn.smallstrides.feign.spring.bip.platform.basedata.material.model.MaterialClassQueryBipResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Material operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-material",
    contextId = "bip-base-data",
    qualifiers = "bip-materialFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface MaterialApi {
  /**
   * Calls queryMaterialClass.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/uapbd/materialclass/query", consumes = "application/json")
  BipResponse<List<MaterialClassQueryBipResponse>> queryMaterialClass(
      @RequestBody BipRequest<MaterialClassQueryBipRequest> request);

  /**
   * Calls assignMaterial.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/material/material/assignMaterial",
      consumes = "application/json")
  BipResponse<String> assignMaterial(
      @RequestBody BipRequestEnvelope<AssignMaterialBipRequest> request);
}
