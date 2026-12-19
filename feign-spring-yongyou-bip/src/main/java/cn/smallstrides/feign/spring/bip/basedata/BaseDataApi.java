package cn.smallstrides.feign.spring.bip.basedata;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.*;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.basedata.model.EnterpriseCustomerQueryBipRequest;
import cn.smallstrides.feign.spring.bip.basedata.model.EnterpriseCustomerQueryBipResponse;
import cn.smallstrides.feign.spring.bip.basedata.model.MaterialClassQueryBipRequest;
import cn.smallstrides.feign.spring.bip.basedata.model.MaterialClassQueryBipResponse;
import cn.smallstrides.feign.spring.bip.basedata.model.MaterialQueryBipRequest;
import cn.smallstrides.feign.spring.bip.basedata.model.MaterialQueryBipResponse;
import cn.smallstrides.feign.spring.bip.basedata.model.SaleTableQueryBipRequest;
import cn.smallstrides.feign.spring.bip.basedata.model.SaleTableQueryBipResponse;
import cn.smallstrides.feign.spring.bip.basedata.model.StockStatusBipRequest;
import cn.smallstrides.feign.spring.bip.basedata.model.StockStatusBipResponse;
import cn.smallstrides.feign.spring.bip.basedata.model.StoreQueryBipRequest;
import cn.smallstrides.feign.spring.bip.basedata.model.StoreQueryBipResponse;
import cn.smallstrides.feign.spring.bip.basedata.model.SupplierQueryBipRequest;
import cn.smallstrides.feign.spring.bip.basedata.model.SupplierQueryBipResponse;
import cn.smallstrides.feign.spring.bip.basedata.model.WarehouseQueryBipRequest;
import cn.smallstrides.feign.spring.bip.basedata.model.WarehouseQueryBipResponse;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Container-managed base-data operations.
 *
 * @author smallstrides
 */
@org.springframework.context.annotation.Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-basedataapi",
    contextId = "bip-base-data",
    qualifiers = "bip-basedataapiFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface BaseDataApi {
  /**
   * Calls querySupplier.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/supplierquery/supplierbaseinfo/supplierbaseinfoquery",
      consumes = "application/json")
  BipResponse<List<SupplierQueryBipResponse>> querySupplier(
      @RequestBody BipRequest<SupplierQueryBipRequest> request);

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
   * Calls queryEnterpriseCustomer.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/customermanage/querycustomerinfo/queryCustomerBaseInfo",
      consumes = "application/json")
  BipResponse<List<EnterpriseCustomerQueryBipResponse>> queryEnterpriseCustomer(
      @RequestBody BipRequest<EnterpriseCustomerQueryBipRequest> request);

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
   * Calls queryMaterialClass.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/uapbd/materialclass/query", consumes = "application/json")
  BipResponse<List<MaterialClassQueryBipResponse>> queryMaterialClass(
      @RequestBody BipRequest<MaterialClassQueryBipRequest> request);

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
   * Calls queryStockStatus.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/ia/sumgather/commonquery", consumes = "application/json")
  BipResponse<List<StockStatusBipResponse>> queryStockStatus(
      @RequestBody StockStatusBipRequest request);
}
