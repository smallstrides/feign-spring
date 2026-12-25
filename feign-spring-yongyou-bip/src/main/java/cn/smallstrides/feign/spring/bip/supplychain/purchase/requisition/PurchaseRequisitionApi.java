package cn.smallstrides.feign.spring.bip.supplychain.purchase.requisition;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBillConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.requisition.model.PurchaseRequisitionRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.requisition.model.PurchaseRequisitionSaveResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * PurchaseRequisition operations using the bill account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-purchase-requisition",
    contextId = "bip-bill",
    qualifiers = "bip-purchase-requisitionFeignClient",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipBillConfiguration.class)
public interface PurchaseRequisitionApi {
  /**
   * Saves self-created purchase requisitions in one JSON array.
   *
   * @param requests documents with organization, material and quantity
   * @return complete save response with per-document results
   */
  @PostMapping(value = "/nccloud/api/pu/buyingreq/operation/save", consumes = "application/json")
  PurchaseRequisitionSaveResponse savePurchaseRequisition(
      @RequestBody List<PurchaseRequisitionRequest> requests);
}
