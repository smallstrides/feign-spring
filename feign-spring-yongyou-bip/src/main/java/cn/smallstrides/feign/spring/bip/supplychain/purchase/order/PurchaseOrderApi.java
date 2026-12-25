package cn.smallstrides.feign.spring.bip.supplychain.purchase.order;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBillConfiguration;
import cn.smallstrides.feign.spring.bip.BipDataRequest;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PurchaseOrderQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PurchaseOrderQueryBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PurchaseOrderSaveRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PurchaseOrderSaveResult;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PutIntoStoragePlanQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PutIntoStoragePlanQueryBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PutIntoStoragePlanUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PutIntoStoragePlanUpdateStatusBipResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * PurchaseOrder operations using the bill account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-purchase-order",
    contextId = "bip-bill",
    qualifiers = "bip-purchase-orderFeignClient",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipBillConfiguration.class)
public interface PurchaseOrderApi {
  /**
   * Calls queryPurchase.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/order/querybyscheme", consumes = "application/json")
  BipResponse<List<PurchaseOrderQueryBipResponse>> queryPurchase(
      @RequestBody PurchaseOrderQueryBipRequest request);

  /**
   * Calls queryPutIntoStoragePlan.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/order/querybyscheme", consumes = "application/json")
  BipResponse<List<PutIntoStoragePlanQueryBipResponse>> queryPutIntoStoragePlan(
      @RequestBody PutIntoStoragePlanQueryBipRequest request);

  /**
   * Calls updateStatusPutIntoStoragePlan.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/order/bill/status/update", consumes = "application/json")
  BipResponse<List<PutIntoStoragePlanUpdateStatusBipResponse>> updateStatusPutIntoStoragePlan(
      @RequestBody BipDataRequest<PutIntoStoragePlanUpdateStatusBipRequest> request);

  /**
   * Creates purchase orders using YonBIP operation 40040201.
   *
   * @param request data array containing each order header and its lines
   * @return complete response containing the saved order
   */
  @PostMapping(value = "/nccloud/api/pu/order/operation/save", consumes = "application/json")
  BipResponse<PurchaseOrderSaveResult> savePurchaseOrder(
      @RequestBody BipDataRequest<PurchaseOrderSaveRequest> request);
}
