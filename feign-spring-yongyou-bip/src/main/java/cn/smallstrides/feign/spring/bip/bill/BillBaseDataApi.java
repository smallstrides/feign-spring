package cn.smallstrides.feign.spring.bip.bill;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.*;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.bill.model.*;
import cn.smallstrides.feign.spring.bip.bill.model.ArapGatheringBillInsertAndCommitBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.IcGeneralInOperationSaveBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.IcGeneralOutOperationSaveBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.InventoryOrgMaterialQueryRequest;
import cn.smallstrides.feign.spring.bip.bill.model.PuReturnedOrdersBillSaveBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.PuSendOrdersBillSaveBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.SumGatherCommonQueryRequest;
import cn.smallstrides.feign.spring.bip.bill.model.SumGatherCommonQueryResponse;
import cn.smallstrides.feign.spring.bip.bill.model.UapbdGeneralnabPriceQueryPriceBipRequest;
import cn.smallstrides.feign.spring.bip.bill.model.UapbdGeneralnabPriceQueryPriceBipResponse;
import cn.smallstrides.feign.spring.bip.bill.model.WastagedorderzqSaveRequest;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Container-managed base-data operations.
 *
 * @author smallstrides
 */
@org.springframework.context.annotation.Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-billbasedataapi",
    contextId = "bip-base-data",
    qualifiers = "bip-billbasedataapiFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface BillBaseDataApi {
  /**
   * Calls puSendOrdersBillSave.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/sendorders/bill/save", consumes = "application/json")
  BipResponse<String> puSendOrdersBillSave(@RequestBody PuSendOrdersBillSaveBipRequest request);

  /**
   * Calls puReturnedOrdersBillSave.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/returnedorders/bill/save", consumes = "application/json")
  BipResponse<String> puReturnedOrdersBillSave(
      @RequestBody PuReturnedOrdersBillSaveBipRequest request);

  /**
   * Calls icGeneralInOperationSave.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/generalin/operation/save", consumes = "application/json")
  BipResponse<String> icGeneralInOperationSave(
      @RequestBody IcGeneralInOperationSaveBipRequest request);

  /**
   * Calls icGeneralOutOperationSave.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/generalout/operation/save", consumes = "application/json")
  BipResponse<String> icGeneralOutOperationSave(
      @RequestBody IcGeneralOutOperationSaveBipRequest request);

  /**
   * Calls arapGatheringBillInsertAndCommit.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/arap/gatheringbill/insertandcommit",
      consumes = "application/json")
  BipResponse<String> arapGatheringBillInsertAndCommit(
      @RequestBody ArapGatheringBillInsertAndCommitBipRequest request);

  /**
   * Calls uapbdGeneralnabPriceQueryPrice.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/generalnab/price/queryprice",
      consumes = "application/json")
  BipResponse<List<UapbdGeneralnabPriceQueryPriceBipResponse>> uapbdGeneralnabPriceQueryPrice(
      @RequestBody BipRequest<UapbdGeneralnabPriceQueryPriceBipRequest> request);

  /**
   * Calls iaSumGatherCommonQuery.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ia/sumgather/commonquery", consumes = "application/json")
  BipResponse<List<SumGatherCommonQueryResponse>> iaSumGatherCommonQuery(
      @RequestBody SumGatherCommonQueryRequest request);

  /**
   * Calls wastagedorderzqSave.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/pu/wastagedorderzq/bill/save", consumes = "application/json")
  BipResponse<String> wastagedorderzqSave(@RequestBody WastagedorderzqSaveRequest request);

  /**
   * Calls onhandQuery.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ic/onhand/onhandQuery", consumes = "application/json")
  BipResponse<String> onhandQuery(@RequestBody InventoryOrgMaterialQueryRequest request);

  /**
   * Queries all cost prices using the original integration's page bounds.
   *
   * @param filters price filters
   * @return complete price response
   */
  default BipResponse<List<UapbdGeneralnabPriceQueryPriceBipResponse>> queryAllCostPrices(
      UapbdGeneralnabPriceQueryPriceBipRequest filters) {
    BipPageRequest page = new BipPageRequest();
    page.setPageSize(Integer.MAX_VALUE);
    BipUfinterface<UapbdGeneralnabPriceQueryPriceBipRequest> body = new BipUfinterface<>();
    body.setData(filters);
    body.setPageInfo(page);
    BipRequest<UapbdGeneralnabPriceQueryPriceBipRequest> request = new BipRequest<>();
    request.setUfinterface(body);
    return uapbdGeneralnabPriceQueryPrice(request);
  }
}
