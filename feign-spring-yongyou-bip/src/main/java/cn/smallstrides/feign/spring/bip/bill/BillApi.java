package cn.smallstrides.feign.spring.bip.bill;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.*;
import cn.smallstrides.feign.spring.bip.BipDataRequest;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.bill.model.ApproveSaleOrderOperationRequest;
import cn.smallstrides.feign.spring.bip.bill.model.BusinessCustomerBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.BusinessCustomerBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.BusinessUnitQueryBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.BusinessUnitQueryBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.CheckOrderQueryBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.CheckOrderQueryBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.CheckOrderRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.CheckOrderRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.CheckOrderUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.CheckOrderUpdateStatusBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.PurchaseOrderQueryBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.PurchaseOrderQueryBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOrderQueryBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOtherQueryBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOtherQueryBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOtherRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOtherRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOtherUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOtherUpdateStatusBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanQueryBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanQueryBipRequestV2;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanQueryBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanQueryBipResponseV2;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanRefreshLineBipRequestV2;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanRefreshLineBipResponseV2;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanUpdateStatusBipRequestV2;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanUpdateStatusBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanUpdateStatusBipResponseV2;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageQueryBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageUpdateStatusBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.SaveSaleOrderOperationRequest;
import cn.smallstrides.feign.spring.bip.bill.model.TakeIntoInventoryRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.TakeIntoInventoryUpdateStatusBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryIntoQueryBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryIntoQueryBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryIntoRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryIntoUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryOutQueryBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryOutQueryBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryOutRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryOutRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryOutUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryOutUpdateStatusBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.TakeOutStorageOtherQueryBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.TakeOutStorageOtherUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.TakeOutStorageQueryBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.TakeOutStorageRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.TakeOutStorageUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageAddBatchBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageOtherQueryBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageOtherRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageOtherRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageOtherUpdateStatusBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageQueryBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageUpdateStatusBipResponse;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Container-managed bill operations.
 *
 * @author smallstrides
 */
@org.springframework.context.annotation.Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-billapi",
    contextId = "bip-bill",
    qualifiers = "bip-billapiFeignClient",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipBillConfiguration.class)
public interface BillApi {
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
   * Calls queryPutIntoStorage.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/arrive/querybyscheme", consumes = "application/json")
  BipResponse<List<PutIntoStorageQueryBipResponse>> queryPutIntoStorage(
      @RequestBody PutIntoStorageOrderQueryBipRequest request);

  /**
   * Calls updateStatusPutIntoStorage.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/arrive/bill/status/update", consumes = "application/json")
  BipResponse<List<PutIntoStorageUpdateStatusBipResponse>> updateStatusPutIntoStorage(
      @RequestBody BipDataRequest<PutIntoStorageUpdateStatusBipRequest> request);

  /**
   * Calls refreshLinePutIntoStorage.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/ic/purchasein/bill/savefromarrive",
      consumes = "application/json")
  BipResponse<List<PutIntoStorageRefreshLineBipResponse>> refreshLinePutIntoStorage(
      @RequestBody BipDataRequest<PutIntoStorageRefreshLineBipRequest> request);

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
   * Calls refreshLinePutIntoStoragePlan.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/ic/purchasein/bill/savefromorder",
      consumes = "application/json")
  BipResponse<List<PutIntoStoragePlanRefreshLineBipResponse>> refreshLinePutIntoStoragePlan(
      @RequestBody BipDataRequest<PutIntoStoragePlanRefreshLineBipRequest> request);

  /**
   * Calls queryPutIntoStoragePlanV2.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/purchasein/schemequery", consumes = "application/json")
  BipResponse<List<PutIntoStoragePlanQueryBipResponseV2>> queryPutIntoStoragePlanV2(
      @RequestBody PutIntoStoragePlanQueryBipRequestV2 request);

  /**
   * Calls updateStatusPutIntoStoragePlanV2.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/ic/purchasein/bill/status/update",
      consumes = "application/json")
  BipResponse<List<PutIntoStoragePlanUpdateStatusBipResponseV2>> updateStatusPutIntoStoragePlanV2(
      @RequestBody BipDataRequest<PutIntoStoragePlanUpdateStatusBipRequestV2> request);

  /**
   * Calls refreshLinePutIntoStoragePlanV2.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/purchasein/bill/update", consumes = "application/json")
  BipResponse<List<PutIntoStoragePlanRefreshLineBipResponseV2>> refreshLinePutIntoStoragePlanV2(
      @RequestBody BipDataRequest<PutIntoStoragePlanRefreshLineBipRequestV2> request);

  /**
   * Calls queryTakeoutStorage.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/sapplybill/schemequery", consumes = "application/json")
  BipResponse<List<TakeoutStorageQueryBipResponse>> queryTakeoutStorage(
      @RequestBody TakeOutStorageQueryBipRequest request);

  /**
   * Calls updateStatusTakeoutStorageOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/ic/sapplybill/bill/status/update",
      consumes = "application/json")
  BipResponse<List<TakeoutStorageUpdateStatusBipResponse>> updateStatusTakeoutStorageOrder(
      @RequestBody BipDataRequest<TakeOutStorageUpdateStatusBipRequest> request);

  /**
   * Calls refreshLineTakeoutStorage.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/ic/generalout/bill/savefromsapply",
      consumes = "application/json")
  BipResponse<List<TakeoutStorageAddBatchBipResponse>> refreshLineTakeoutStorage(
      @RequestBody BipDataRequest<TakeOutStorageRefreshLineBipRequest> request);

  /**
   * Calls queryTakeInventoryOut.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/transout/bill/schemequery", consumes = "application/json")
  BipResponse<List<TakeInventoryOutQueryBipResponse>> queryTakeInventoryOut(
      @RequestBody TakeInventoryOutQueryBipRequest request);

  /**
   * Calls updateStatusTakeInventoryOut.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/transout/bill/status/update", consumes = "application/json")
  BipResponse<List<TakeInventoryOutUpdateStatusBipResponse>> updateStatusTakeInventoryOut(
      @RequestBody BipDataRequest<TakeInventoryOutUpdateStatusBipRequest> request);

  /**
   * Calls refreshLineTakeOutInventory.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/transout/bill/update", consumes = "application/json")
  BipResponse<List<TakeInventoryOutRefreshLineBipResponse>> refreshLineTakeOutInventory(
      @RequestBody BipDataRequest<TakeInventoryOutRefreshLineBipRequest> request);

  /**
   * Calls queryTakeInventoryInto.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/transin/schemequery", consumes = "application/json")
  BipResponse<List<TakeInventoryIntoQueryBipResponse>> queryTakeInventoryInto(
      @RequestBody TakeInventoryIntoQueryBipRequest request);

  /**
   * Calls updateStatusTakeInventoryInto.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/transin/bill/status/update", consumes = "application/json")
  BipResponse<List<TakeIntoInventoryUpdateStatusBipResponse>> updateStatusTakeInventoryInto(
      @RequestBody BipDataRequest<TakeInventoryIntoUpdateStatusBipRequest> request);

  /**
   * Calls refreshLineTakeIntoInventory.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/transin/bill/update", consumes = "application/json")
  BipResponse<List<TakeIntoInventoryRefreshLineBipResponse>> refreshLineTakeIntoInventory(
      @RequestBody BipDataRequest<TakeInventoryIntoRefreshLineBipRequest> request);

  /**
   * Calls queryCheckOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/invcount/query", consumes = "application/json")
  BipResponse<List<CheckOrderQueryBipResponse>> queryCheckOrder(
      @RequestBody CheckOrderQueryBipRequest request);

  /**
   * Calls updateStatusCheckOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/invcount/bill/status/update", consumes = "application/json")
  BipResponse<List<CheckOrderUpdateStatusBipResponse>> updateStatusCheckOrder(
      @RequestBody BipDataRequest<CheckOrderUpdateStatusBipRequest> request);

  /**
   * Calls refreshLineCheckOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/invcount/bill/update", consumes = "application/json")
  BipResponse<List<CheckOrderRefreshLineBipResponse>> refreshLineCheckOrder(
      @RequestBody BipDataRequest<CheckOrderRefreshLineBipRequest> request);

  /**
   * Calls queryTakeoutOtherStorageOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/generalout/schemequery", consumes = "application/json")
  BipResponse<List<TakeoutStorageOtherQueryBipResponse>> queryTakeoutOtherStorageOrder(
      @RequestBody TakeOutStorageOtherQueryBipRequest request);

  /**
   * Calls updateStatusTakeoutOtherStorage.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/ic/generalout/bill/status/update",
      consumes = "application/json")
  BipResponse<List<TakeoutStorageOtherUpdateStatusBipResponse>> updateStatusTakeoutOtherStorage(
      @RequestBody BipDataRequest<TakeOutStorageOtherUpdateStatusBipRequest> request);

  /**
   * Calls refreshLineTakeoutOtherStorage.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/generalout/bill/update", consumes = "application/json")
  BipResponse<List<TakeoutStorageOtherRefreshLineBipResponse>> refreshLineTakeoutOtherStorage(
      @RequestBody BipDataRequest<TakeoutStorageOtherRefreshLineBipRequest> request);

  /**
   * Calls queryPutIntoStorageOther.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/generalin/schemequery", consumes = "application/json")
  BipResponse<List<PutIntoStorageOtherQueryBipResponse>> queryPutIntoStorageOther(
      @RequestBody PutIntoStorageOtherQueryBipRequest request);

  /**
   * Calls updateStatusPutIntoStorageOther.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/ic/generalin/bill/status/update",
      consumes = "application/json")
  BipResponse<List<PutIntoStorageOtherUpdateStatusBipResponse>> updateStatusPutIntoStorageOther(
      @RequestBody BipDataRequest<PutIntoStorageOtherUpdateStatusBipRequest> request);

  /**
   * Calls refreshLinePutIntoStorageOther.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/generalin/bill/update", consumes = "application/json")
  BipResponse<List<PutIntoStorageOtherRefreshLineBipResponse>> refreshLinePutIntoStorageOther(
      @RequestBody BipDataRequest<PutIntoStorageOtherRefreshLineBipRequest> request);

  /**
   * Calls saveSaleOrderOperation.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/so/saleorder/operation/save", consumes = "application/json")
  BipResponse<String> saveSaleOrderOperation(@RequestBody SaveSaleOrderOperationRequest request);

  /**
   * Calls approveSaleOrderOperation.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/so/saleorder/approve", consumes = "application/json")
  BipResponse<String> approveSaleOrderOperation(
      @RequestBody ApproveSaleOrderOperationRequest request);
}
