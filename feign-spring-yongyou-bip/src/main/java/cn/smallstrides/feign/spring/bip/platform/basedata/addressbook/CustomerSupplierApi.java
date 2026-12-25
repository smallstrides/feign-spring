package cn.smallstrides.feign.spring.bip.platform.basedata.addressbook;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.platform.basedata.addressbook.model.CustCreateSupplierBipRequest;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * CustomerSupplier operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-customer-supplier",
    contextId = "bip-base-data",
    qualifiers = "bip-customer-supplierFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface CustomerSupplierApi {
  /**
   * Calls custCreateSupplier.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/custsupmanage/custcreatesup/custcreatesup",
      consumes = "application/json")
  BipResponse<String> custCreateSupplier(@RequestBody CustCreateSupplierBipRequest request);
}
