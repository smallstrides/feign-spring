package cn.smallstrides.feign.spring.bip.platform.basedata.customer;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipRequest;
import cn.smallstrides.feign.spring.bip.BipRequestEnvelope;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.platform.basedata.customer.model.AddCustomerBipRequest;
import cn.smallstrides.feign.spring.bip.platform.basedata.customer.model.AssignCustomerBipRequest;
import cn.smallstrides.feign.spring.bip.platform.basedata.customer.model.EnterpriseCustomerQueryBipRequest;
import cn.smallstrides.feign.spring.bip.platform.basedata.customer.model.EnterpriseCustomerQueryBipResponse;
import cn.smallstrides.feign.spring.bip.platform.model.RefreshStoreBipBaseResponse;
import cn.smallstrides.feign.spring.bip.platform.model.RefreshStoreBipResultResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Customer operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-customer",
    contextId = "bip-base-data",
    qualifiers = "bip-customerFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface CustomerApi {
  /**
   * Calls queryEnterpriseCustomer.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/customermanage/querycustomerinfo/queryCustomerBaseInfo",
      consumes = "application/json")
  BipResponse<List<EnterpriseCustomerQueryBipResponse>> queryEnterpriseCustomer(
      @RequestBody BipRequest<EnterpriseCustomerQueryBipRequest> request);

  /**
   * Calls addCustomer.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/customermanage/customer/add",
      consumes = "application/json")
  BipResponse<RefreshStoreBipBaseResponse<RefreshStoreBipResultResponse>> addCustomer(
      @RequestBody BipRequestEnvelope<AddCustomerBipRequest> request);

  /**
   * Calls assignCustomer.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/customermanageext/customer/assign",
      consumes = "application/json")
  BipResponse<String> assignCustomer(
      @RequestBody BipRequestEnvelope<AssignCustomerBipRequest> request);
}
