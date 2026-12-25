package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipBaseDataConfiguration;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipPageRequest;
import cn.smallstrides.feign.spring.bip.BipRequest;
import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.BipUfinterface;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.MaterialQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.MaterialQueryBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SaleTableQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SaleTableQueryBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.StoreQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.StoreQueryBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.UapbdGeneralnabPriceQueryPriceBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.UapbdGeneralnabPriceQueryPriceBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.WarehouseQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.WarehouseQueryBipResponse;
import java.util.List;
import org.springframework.context.annotation.Conditional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * PurchaseReference operations using the base-data account.
 *
 * @author smallstrides
 */
@Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-purchase-reference",
    contextId = "bip-base-data",
    qualifiers = "bip-purchase-referenceFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface PurchaseReferenceApi {
  /**
   * Calls querySaleTable.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/saleprice/price/queryprice",
      consumes = "application/json")
  BipResponse<List<SaleTableQueryBipResponse>> querySaleTable(
      @RequestBody BipRequest<SaleTableQueryBipRequest> request);

  /**
   * Calls queryWarehouse.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/stordocmanage/stordoc/query",
      consumes = "application/json")
  BipResponse<List<WarehouseQueryBipResponse>> queryWarehouse(
      @RequestBody BipRequest<WarehouseQueryBipRequest> request);

  /**
   * Calls queryStore.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/defdocquery/defdoc/querystore",
      consumes = "application/json")
  BipResponse<List<StoreQueryBipResponse>> queryStore(
      @RequestBody BipRequest<StoreQueryBipRequest> request);

  /**
   * Calls queryMaterialInfo.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/material/material/querymaterialinfo",
      consumes = "application/json")
  BipResponse<List<MaterialQueryBipResponse>> queryMaterialInfo(
      @RequestBody BipRequest<MaterialQueryBipRequest> request);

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
