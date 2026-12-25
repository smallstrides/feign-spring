package cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBillConfiguration;
import cn.smallstrides.feign.spring.bip.BipDataRequest;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication.model.TakeOutStorageQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication.model.TakeOutStorageUpdateStatusBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication.model.TakeoutStorageQueryBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication.model.TakeoutStorageUpdateStatusBipResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * IssueApplication operations using the bill account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-issue-application",
    contextId = "bip-bill",
    qualifiers = "bip-issue-applicationFeignClient",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipBillConfiguration.class)
public interface IssueApplicationApi {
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
}
