package cn.smallstrides.feign.spring.bip.platform.basedata.supplier;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipPaymentConfiguration;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.SupplierBankAccount;
import cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.SupplierBankQuery;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * SupplierBank operations using the payment account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-supplier-bank",
    contextId = "bip-payment",
    qualifiers = "bip-supplier-bankFeignClient",
    url = "${bip.groups.payment.base-url:${bip.base-url}}",
    configuration = BipPaymentConfiguration.class)
public interface SupplierBankApi {
  /**
   * Calls querySupplierBank.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/uapbd/supplierbankinfor/query", consumes = "application/json")
  BipResponse<List<SupplierBankAccount>> querySupplierBank(@RequestBody SupplierBankQuery request);
}
