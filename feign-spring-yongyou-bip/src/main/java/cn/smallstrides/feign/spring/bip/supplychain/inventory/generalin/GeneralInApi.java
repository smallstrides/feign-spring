package cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBillConfiguration;
import cn.smallstrides.feign.spring.bip.BipDataRequest;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.PutIntoStorageOtherQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.PutIntoStorageOtherQueryBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.PutIntoStorageOtherRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.PutIntoStorageOtherRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.PutIntoStorageOtherUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.PutIntoStorageOtherUpdateStatusBipResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * GeneralIn operations using the bill account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-general-in",
    contextId = "bip-bill",
    qualifiers = "bip-general-inFeignClient",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipBillConfiguration.class)
public interface GeneralInApi {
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
}
