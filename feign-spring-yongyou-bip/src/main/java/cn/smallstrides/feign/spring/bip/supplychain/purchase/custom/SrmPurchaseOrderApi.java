package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.BipSrmConfiguration;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmPurchaseOrderQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmPurchaseOrderQueryBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmPurchaseOrderRevisesBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmPurchaseOrderRevisesBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmPurchaseOrderStatusUpdateBipRequest;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * SrmPurchaseOrder operations using the srm account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-srm-purchase-order",
    contextId = "bip-srm",
    qualifiers = "bip-srm-purchase-orderFeignClient",
    url = "${bip.groups.srm.base-url:${bip.base-url}}",
    configuration = BipSrmConfiguration.class)
public interface SrmPurchaseOrderApi {
  /**
   * Calls querySrmPurchaseOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/revisesorders/bill/query", consumes = "application/json")
  BipResponse<List<SrmPurchaseOrderQueryBipResponse>> querySrmPurchaseOrder(
      @RequestBody SrmPurchaseOrderQueryBipRequest request);

  /**
   * Calls updateStatusSrmPurchaseOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/revisesorders/bill/update", consumes = "application/json")
  BipResponse<JsonNode> updateStatusSrmPurchaseOrder(
      @RequestBody SrmPurchaseOrderStatusUpdateBipRequest request);

  /**
   * Calls revisesSrmPurchaseOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/revisesorders/bill/revises", consumes = "application/json")
  BipResponse<SrmPurchaseOrderRevisesBipResponse> revisesSrmPurchaseOrder(
      @RequestBody SrmPurchaseOrderRevisesBipRequest request);
}
