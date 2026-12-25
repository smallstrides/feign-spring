package cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBillConfiguration;
import cn.smallstrides.feign.spring.bip.BipDataRequest;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanQueryBipRequestV2;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanQueryBipResponseV2;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanRefreshLineBipRequestV2;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanRefreshLineBipResponseV2;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanUpdateStatusBipRequestV2;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanUpdateStatusBipResponseV2;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStorageRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStorageRefreshLineBipResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * PurchaseIn operations using the bill account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-purchase-in",
    contextId = "bip-bill",
    qualifiers = "bip-purchase-inFeignClient",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipBillConfiguration.class)
public interface PurchaseInApi {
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
}
