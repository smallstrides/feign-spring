package cn.smallstrides.feign.spring.bip.platform.basedata.supplier;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipRequest;
import cn.smallstrides.feign.spring.bip.BipRequestEnvelope;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.AddSupplierBipRequest;
import cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.AssignSupplierBaseInfoBipRequest;
import cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.SupplierQueryBipRequest;
import cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.SupplierQueryBipResponse;
import cn.smallstrides.feign.spring.bip.platform.model.RefreshStoreBipBaseResponse;
import cn.smallstrides.feign.spring.bip.platform.model.RefreshStoreBipResultResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Supplier operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-supplier",
    contextId = "bip-base-data",
    qualifiers = "bip-supplierFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface SupplierApi {
  /**
   * Calls querySupplier.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/supplierquery/supplierbaseinfo/supplierbaseinfoquery",
      consumes = "application/json")
  BipResponse<List<SupplierQueryBipResponse>> querySupplier(
      @RequestBody BipRequest<SupplierQueryBipRequest> request);

  /**
   * Calls addSupplier.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/suppliermanage/supplier/add",
      consumes = "application/json")
  BipResponse<RefreshStoreBipBaseResponse<RefreshStoreBipResultResponse>> addSupplier(
      @RequestBody BipRequestEnvelope<AddSupplierBipRequest> request);

  /**
   * Calls assignSupplierBaseInfo.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/suppliermanage/supplierbaseinfo/assign",
      consumes = "application/json")
  BipResponse<String> assignSupplierBaseInfo(
      @RequestBody BipRequestEnvelope<AssignSupplierBaseInfoBipRequest> request);
}
