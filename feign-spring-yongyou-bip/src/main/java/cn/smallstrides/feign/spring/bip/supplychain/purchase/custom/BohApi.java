package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipRequest;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.BillTraceQueryByBohNoBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.BillTraceQueryByBohNoBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.PuReturnedOrdersBillSaveBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.PuSendOrdersBillSaveBipRequest;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Boh operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-boh",
    contextId = "bip-base-data",
    qualifiers = "bip-bohFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface BohApi {
  /**
   * Calls queryBillTraceByBohNo.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/uapbd/stock/flow/queryflow", consumes = "application/json")
  BipResponse<List<BillTraceQueryByBohNoBipResponse>> queryBillTraceByBohNo(
      @RequestBody BipRequest<BillTraceQueryByBohNoBipRequest> request);

  /**
   * Calls puSendOrdersBillSave.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/sendorders/bill/save", consumes = "application/json")
  BipResponse<String> puSendOrdersBillSave(@RequestBody PuSendOrdersBillSaveBipRequest request);

  /**
   * Calls puReturnedOrdersBillSave.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/returnedorders/bill/save", consumes = "application/json")
  BipResponse<String> puReturnedOrdersBillSave(
      @RequestBody PuReturnedOrdersBillSaveBipRequest request);
}
