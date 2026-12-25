package cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBillConfiguration;
import cn.smallstrides.feign.spring.bip.BipDataRequest;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model.TakeIntoInventoryRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model.TakeIntoInventoryUpdateStatusBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model.TakeInventoryIntoQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model.TakeInventoryIntoQueryBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model.TakeInventoryIntoRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model.TakeInventoryIntoUpdateStatusBipRequest;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * TransferIn operations using the bill account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-transfer-in",
    contextId = "bip-bill",
    qualifiers = "bip-transfer-inFeignClient",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipBillConfiguration.class)
public interface TransferInApi {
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
}
