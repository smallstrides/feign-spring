package cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBillConfiguration;
import cn.smallstrides.feign.spring.bip.BipDataRequest;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeOutStorageOtherQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeOutStorageOtherUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeOutStorageRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeoutStorageAddBatchBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeoutStorageOtherQueryBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeoutStorageOtherRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeoutStorageOtherRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeoutStorageOtherUpdateStatusBipResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * GeneralOut operations using the bill account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-general-out",
    contextId = "bip-bill",
    qualifiers = "bip-general-outFeignClient",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipBillConfiguration.class)
public interface GeneralOutApi {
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
}
