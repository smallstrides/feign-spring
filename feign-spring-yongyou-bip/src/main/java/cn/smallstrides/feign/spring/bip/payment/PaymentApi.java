package cn.smallstrides.feign.spring.bip.payment;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.*;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.payment.model.SupplierBankAccount;
import cn.smallstrides.feign.spring.bip.payment.model.SupplierBankQuery;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Container-managed payment operations.
 *
 * @author smallstrides
 */
@org.springframework.context.annotation.Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-paymentapi",
    contextId = "bip-payment",
    qualifiers = "bip-paymentapiFeignClient",
    url = "${bip.groups.payment.base-url:${bip.base-url}}",
    configuration = BipPaymentConfiguration.class)
public interface PaymentApi {
  /**
   * Calls querySupplierBank.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/uapbd/supplierbankinfor/query", consumes = "application/json")
  BipResponse<List<SupplierBankAccount>> querySupplierBank(@RequestBody SupplierBankQuery request);
}
