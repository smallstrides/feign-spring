package cn.smallstrides.feign.spring.bip.platform.organization.department;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipRequestEnvelope;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.platform.model.RefreshStoreBipBaseResponse;
import cn.smallstrides.feign.spring.bip.platform.model.RefreshStoreBipResultResponse;
import cn.smallstrides.feign.spring.bip.platform.organization.department.model.AddDeptBipRequest;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Department operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-department",
    contextId = "bip-base-data",
    qualifiers = "bip-departmentFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface DepartmentApi {
  /**
   * Calls addDept.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/riaorg/org/dept/addDept", consumes = "application/json")
  BipResponse<RefreshStoreBipBaseResponse<RefreshStoreBipResultResponse>> addDept(
      @RequestBody BipRequestEnvelope<AddDeptBipRequest> request);
}
