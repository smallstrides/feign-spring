package cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBillConfiguration;
import cn.smallstrides.feign.spring.bip.BipDataRequest;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model.TakeInventoryOutQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model.TakeInventoryOutQueryBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model.TakeInventoryOutRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model.TakeInventoryOutRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model.TakeInventoryOutUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model.TakeInventoryOutUpdateStatusBipResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * TransferOut operations using the bill account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-transfer-out",
    contextId = "bip-bill",
    qualifiers = "bip-transfer-outFeignClient",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipBillConfiguration.class)
public interface TransferOutApi {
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
}
