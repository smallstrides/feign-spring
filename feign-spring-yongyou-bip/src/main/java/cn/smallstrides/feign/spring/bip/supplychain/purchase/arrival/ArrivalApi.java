package cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBillConfiguration;
import cn.smallstrides.feign.spring.bip.BipDataRequest;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model.PutIntoStorageOrderQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model.PutIntoStorageQueryBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model.PutIntoStorageUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model.PutIntoStorageUpdateStatusBipResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Arrival operations using the bill account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-arrival",
    contextId = "bip-bill",
    qualifiers = "bip-arrivalFeignClient",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipBillConfiguration.class)
public interface ArrivalApi {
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
}
