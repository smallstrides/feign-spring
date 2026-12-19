package cn.smallstrides.feign.spring.bip.custom.invoice;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.*;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.custom.invoice.model.PuZqinvoiceBillCheckBipRequest;
import cn.smallstrides.feign.spring.bip.custom.invoice.model.PuZqinvoiceBillSaveBipRequest;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.web.bind.annotation.*;

/**
 * Container-managed base-data operations.
 *
 * @author smallstrides
 */
@org.springframework.context.annotation.Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-invoiceapi",
    contextId = "bip-base-data",
    qualifiers = "bip-invoiceapiFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface InvoiceApi {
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
