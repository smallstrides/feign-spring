package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.PuZqinvoiceBillCheckBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.PuZqinvoiceBillSaveBipRequest;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * PurchaseInvoice operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-purchase-invoice",
    contextId = "bip-base-data",
    qualifiers = "bip-purchase-invoiceFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface PurchaseInvoiceApi {
  /**
   * Calls puZqinvoiceBillCheck.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/zqinvoice/bill/check", consumes = "application/json")
  BipResponse<JsonNode> puZqinvoiceBillCheck(@RequestBody PuZqinvoiceBillCheckBipRequest request);

  /**
   * Calls puZqinvoiceBillSave.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/zqinvoice/bill/save", consumes = "application/json")
  BipResponse<JsonNode> puZqinvoiceBillSave(@RequestBody PuZqinvoiceBillSaveBipRequest request);
}
