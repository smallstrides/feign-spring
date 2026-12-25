package cn.smallstrides.feign.spring.bip.platform.organization.accountingbook;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipRequestEnvelope;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.platform.model.RefreshStoreBipBaseResponse;
import cn.smallstrides.feign.spring.bip.platform.model.RefreshStoreBipResultResponse;
import cn.smallstrides.feign.spring.bip.platform.organization.accountingbook.model.AddAccountingBookBipRequest;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * AccountingBook operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-accounting-book",
    contextId = "bip-base-data",
    qualifiers = "bip-accounting-bookFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface AccountingBookApi {
  /**
   * Calls addAccountingBook.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/riaorg/org/accountingbook/addAccountingBook",
      consumes = "application/json")
  BipResponse<RefreshStoreBipBaseResponse<RefreshStoreBipResultResponse>> addAccountingBook(
      @RequestBody BipRequestEnvelope<AddAccountingBookBipRequest> request);
}
