package cn.smallstrides.feign.spring.bip.masterdata;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.*;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.masterdata.model.AddAccountingBookBipRequest;
import cn.smallstrides.feign.spring.bip.masterdata.model.AddCostRegionBipRequest;
import cn.smallstrides.feign.spring.bip.masterdata.model.AddCustomerBipRequest;
import cn.smallstrides.feign.spring.bip.masterdata.model.AddDefDocBipRequest;
import cn.smallstrides.feign.spring.bip.masterdata.model.AddDeptBipRequest;
import cn.smallstrides.feign.spring.bip.masterdata.model.AddOrgCorpBipRequest;
import cn.smallstrides.feign.spring.bip.masterdata.model.AddStoreDocBipRequest;
import cn.smallstrides.feign.spring.bip.masterdata.model.AddSupplierBipRequest;
import cn.smallstrides.feign.spring.bip.masterdata.model.AssignCustomerBipRequest;
import cn.smallstrides.feign.spring.bip.masterdata.model.AssignMaterialBipRequest;
import cn.smallstrides.feign.spring.bip.masterdata.model.AssignSupplierBaseInfoBipRequest;
import cn.smallstrides.feign.spring.bip.masterdata.model.CustCreateSupplierBipRequest;
import cn.smallstrides.feign.spring.bip.masterdata.model.RefreshStoreBipBaseResponse;
import cn.smallstrides.feign.spring.bip.masterdata.model.RefreshStoreBipResultResponse;
import org.springframework.web.bind.annotation.*;

/**
 * Container-managed base-data operations.
 *
 * @author smallstrides
 */
@org.springframework.context.annotation.Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-masterdataapi",
    contextId = "bip-base-data",
    qualifiers = "bip-masterdataapiFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface MasterDataApi {
  /**
   * Calls addOrgCorp.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/riaorg/orgmanage/org/addOrgCorp",
      consumes = "application/json")
  BipResponse<RefreshStoreBipBaseResponse<RefreshStoreBipResultResponse>> addOrgCorp(
      @RequestBody BipRequestEnvelope<AddOrgCorpBipRequest> request);

  /**
   * Calls addAccountingBook.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/riaorg/org/accountingbook/addAccountingBook",
      consumes = "application/json")
  BipResponse<RefreshStoreBipBaseResponse<RefreshStoreBipResultResponse>> addAccountingBook(
      @RequestBody BipRequestEnvelope<AddAccountingBookBipRequest> request);

  /**
   * Calls addStoreDoc.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/stordocmanage/stordoc/add",
      consumes = "application/json")
  BipResponse<RefreshStoreBipBaseResponse<RefreshStoreBipResultResponse>> addStoreDoc(
      @RequestBody BipRequestEnvelope<AddStoreDocBipRequest> request);

  /**
   * Calls addCostRegion.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/riaorg/costRegionManage/costRegion/addCostRegion",
      consumes = "application/json")
  BipResponse<RefreshStoreBipBaseResponse<RefreshStoreBipResultResponse>> addCostRegion(
      @RequestBody BipRequestEnvelope<AddCostRegionBipRequest> request);

  /**
   * Calls addCustomer.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/customermanage/customer/add",
      consumes = "application/json")
  BipResponse<RefreshStoreBipBaseResponse<RefreshStoreBipResultResponse>> addCustomer(
      @RequestBody BipRequestEnvelope<AddCustomerBipRequest> request);

  /**
   * Calls addSupplier.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/suppliermanage/supplier/add",
      consumes = "application/json")
  BipResponse<RefreshStoreBipBaseResponse<RefreshStoreBipResultResponse>> addSupplier(
      @RequestBody BipRequestEnvelope<AddSupplierBipRequest> request);

  /**
   * Calls custCreateSupplier.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/custsupmanage/custcreatesup/custcreatesup",
      consumes = "application/json")
  BipResponse<String> custCreateSupplier(@RequestBody CustCreateSupplierBipRequest request);

  /**
   * Calls assignCustomer.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/customermanageext/customer/assign",
      consumes = "application/json")
  BipResponse<String> assignCustomer(
      @RequestBody BipRequestEnvelope<AssignCustomerBipRequest> request);

  /**
   * Calls assignSupplierBaseInfo.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/suppliermanage/supplierbaseinfo/assign",
      consumes = "application/json")
  BipResponse<String> assignSupplierBaseInfo(
      @RequestBody BipRequestEnvelope<AssignSupplierBaseInfoBipRequest> request);

  /**
   * Calls assignMaterial.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(
      value = "/nccloud/api/uapbd/material/material/assignMaterial",
      consumes = "application/json")
  BipResponse<String> assignMaterial(
      @RequestBody BipRequestEnvelope<AssignMaterialBipRequest> request);

  /**
   * Calls addDept.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/riaorg/org/dept/addDept", consumes = "application/json")
  BipResponse<RefreshStoreBipBaseResponse<RefreshStoreBipResultResponse>> addDept(
      @RequestBody BipRequestEnvelope<AddDeptBipRequest> request);

  /**
   * Calls addDefDoc.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/riamm/defdocmanage/defdoc/add", consumes = "application/json")
  BipResponse<RefreshStoreBipBaseResponse<RefreshStoreBipResultResponse>> addDefDoc(
      @RequestBody BipRequestEnvelope<AddDefDocBipRequest> request);
}
