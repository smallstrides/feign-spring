package cn.smallstrides.feign.spring.bip.platform.organization.businessunit;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBillConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model.BusinessCustomerBipRequest;
import cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model.BusinessCustomerBipResponse;
import cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model.BusinessUnitQueryBipRequest;
import cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model.BusinessUnitQueryBipResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * BusinessUnit operations using the bill account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-business-unit",
    contextId = "bip-bill",
    qualifiers = "bip-business-unitFeignClient",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipBillConfiguration.class)
public interface BusinessUnitApi {
  /**
   * Calls queryBusinessUnit.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/riaorg/orgmanage/org/queryOrgByParam",
      consumes = "application/json")
  BipResponse<List<BusinessUnitQueryBipResponse>> queryBusinessUnit(
      @RequestBody BusinessUnitQueryBipRequest request);

  /**
   * Calls queryCustomer.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/riaorg/orgmanage/org/queryOrgByParam",
      consumes = "application/json")
  BipResponse<List<BusinessCustomerBipResponse>> queryCustomer(
      @RequestBody BusinessCustomerBipRequest request);
}
