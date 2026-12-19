package cn.smallstrides.feign.spring.bip.custom.srm;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.*;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.custom.srm.model.SrmArriveOrderApproveBipRequest;
import cn.smallstrides.feign.spring.bip.custom.srm.model.SrmArriveOrderApproveBipResponse;
import cn.smallstrides.feign.spring.bip.custom.srm.model.SrmArriveOrderSaveFromOrderBipRequest;
import cn.smallstrides.feign.spring.bip.custom.srm.model.SrmArriveOrderSaveFromOrderBipResponse;
import cn.smallstrides.feign.spring.bip.custom.srm.model.SrmPurchaseOrderQueryBipRequest;
import cn.smallstrides.feign.spring.bip.custom.srm.model.SrmPurchaseOrderQueryBipResponse;
import cn.smallstrides.feign.spring.bip.custom.srm.model.SrmPurchaseOrderRevisesBipRequest;
import cn.smallstrides.feign.spring.bip.custom.srm.model.SrmPurchaseOrderRevisesBipResponse;
import cn.smallstrides.feign.spring.bip.custom.srm.model.SrmPurchaseOrderStatusUpdateBipRequest;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Container-managed srm operations.
 *
 * @author smallstrides
 */
@org.springframework.context.annotation.Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-srmapi",
    contextId = "bip-srm",
    qualifiers = "bip-srmapiFeignClient",
    url = "${bip.groups.srm.base-url:${bip.base-url}}",
    configuration = BipSrmConfiguration.class)
public interface SrmApi {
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

  /**
   * Calls saveArriveOrderFromPurchaseOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/pu/arrive/operation/saveFromOrder",
      consumes = "application/json")
  BipResponse<SrmArriveOrderSaveFromOrderBipResponse> saveArriveOrderFromPurchaseOrder(
      @RequestBody SrmArriveOrderSaveFromOrderBipRequest request);

  /**
   * Calls approveArriveOrder.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/arrive/operation/approve", consumes = "application/json")
  BipResponse<SrmArriveOrderApproveBipResponse> approveArriveOrder(
      @RequestBody SrmArriveOrderApproveBipRequest request);
}
