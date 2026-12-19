package cn.smallstrides.feign.spring.bip;

import static org.junit.Assert.*;

import com.fasterxml.jackson.databind.*;
import org.junit.Test;

/**
 * Checks model deserialization including nested static objects and legacy ambiguous fields.
 *
 * @author smallstrides
 */
public class BipModelsTest {
  /**
   * Every migrated model and nested class must be usable by Jackson.
   *
   * @throws Exception if a model has conflicting aliases or inaccessible constructors
   */
  @Test
  public void everyModelCanBeDecodedAndEncoded() throws Exception {
    ObjectMapper mapper = new ObjectMapper();
    for (String name :
        new String[] {
          "cn.smallstrides.feign.spring.bip.basedata.model.StoreQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.basedata.model.WarehouseQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.basedata.model.StoreQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.basedata.model.SupplierQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.basedata.model.SupplierBaseInfoQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.basedata.model.MaterialClassQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.basedata.model.EnterpriseCustomerQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.basedata.model.SupplierQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.basedata.model.StockStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.basedata.model.EnterpriseCustomerQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.basedata.model.SaleTableQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.basedata.model.StockStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.basedata.model.WarehouseQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.basedata.model.MaterialClassQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.basedata.model.SaleTableQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.basedata.model.MaterialQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.basedata.model.MaterialQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PurchaseOrderQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeOutStorageQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.CheckOrderQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryOutQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PuSendOrdersBillSaveBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOtherRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryIntoQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageOtherQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeIntoInventoryUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.BusinessCustomerBipRequest",
          "cn.smallstrides.feign.spring.bip.payment.model.SupplierBankAccount",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeOutStorageUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanRefreshLineBipResponseV2",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOrderQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.ApproveSaleOrderOperationRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryIntoRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryOutQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.ArapGatheringBillInsertAndCommitBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.SumGatherCommonQueryRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOtherRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanQueryBipResponseV2",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOtherQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PurchaseOrderQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.WastagedorderzqSaveRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOtherUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanQueryBipRequestV2",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOtherUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.CheckOrderUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.payment.model.SupplierBankQuery",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryOutUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.CheckOrderRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.IcGeneralInOperationSaveBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanUpdateStatusBipResponseV2",
          "cn.smallstrides.feign.spring.bip.bill.model.SumGatherCommonQueryResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageOtherRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageAddBatchBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryIntoUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.CheckOrderQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeOutStorageRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageOtherUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryOutRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.CheckOrderUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeIntoInventoryRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeOutStorageOtherQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.InventoryOrgMaterialQueryRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.CodeInfoResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.CheckOrderRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.UapbdGeneralnabPriceQueryPriceBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.BusinessUnitQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageOtherQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.BusinessUnitQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryOutUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.BipDemoResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeOutStorageOtherUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanRefreshLineBipRequestV2",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeoutStorageOtherRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.IcGeneralOutOperationSaveBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryOutRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.SaveSaleOrderOperationRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStorageUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.TakeInventoryIntoQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.BusinessCustomerBipResponse",
          "cn.smallstrides.feign.spring.bip.bill.model.SaveSaleOrderOperationParameter",
          "cn.smallstrides.feign.spring.bip.bill.model.PutIntoStoragePlanUpdateStatusBipRequestV2",
          "cn.smallstrides.feign.spring.bip.bill.model.PuReturnedOrdersBillSaveBipRequest",
          "cn.smallstrides.feign.spring.bip.bill.model.UapbdGeneralnabPriceQueryPriceBipRequest",
          "cn.smallstrides.feign.spring.bip.masterdata.model.AddCustomerBipRequest",
          "cn.smallstrides.feign.spring.bip.masterdata.model.AssignCustomerBipRequest",
          "cn.smallstrides.feign.spring.bip.masterdata.model.BillBipRequest",
          "cn.smallstrides.feign.spring.bip.masterdata.model.CustCreateSupplierBipRequest",
          "cn.smallstrides.feign.spring.bip.masterdata.model.AddSupplierBipRequest",
          "cn.smallstrides.feign.spring.bip.masterdata.model.AssignMaterialBipRequest",
          "cn.smallstrides.feign.spring.bip.masterdata.model.AssignSupplierBaseInfoBipRequest",
          "cn.smallstrides.feign.spring.bip.BipRequestEnvelope",
          "cn.smallstrides.feign.spring.bip.masterdata.model.RefreshStoreBipResultResponse",
          "cn.smallstrides.feign.spring.bip.masterdata.model.BillItem",
          "cn.smallstrides.feign.spring.bip.masterdata.model.AddDefDocBipRequest",
          "cn.smallstrides.feign.spring.bip.masterdata.model.AddStoreDocBipRequest",
          "cn.smallstrides.feign.spring.bip.masterdata.model.AddCostRegionBipRequest",
          "cn.smallstrides.feign.spring.bip.masterdata.model.AddAccountingBookBipRequest",
          "cn.smallstrides.feign.spring.bip.masterdata.model.AddDeptBipRequest",
          "cn.smallstrides.feign.spring.bip.masterdata.model.RefreshStoreBipBaseResponse",
          "cn.smallstrides.feign.spring.bip.masterdata.model.AddOrgCorpBipRequest",
          "cn.smallstrides.feign.spring.bip.custom.boh.model.BillTraceQueryByBohNoBipRequest",
          "cn.smallstrides.feign.spring.bip.custom.boh.model.BillTraceQueryByBohNoBipResponse",
          "cn.smallstrides.feign.spring.bip.custom.invoice.model.PuZqinvoiceBillCheckBipRequest",
          "cn.smallstrides.feign.spring.bip.custom.invoice.model.PuZqinvoiceBillSaveBipRequest",
          "cn.smallstrides.feign.spring.bip.custom.srm.model.SrmPurchaseOrderStatusUpdateBipRequest",
          "cn.smallstrides.feign.spring.bip.custom.srm.model.SrmPurchaseOrderQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.custom.srm.model.SrmArriveOrderApproveBipRequest",
          "cn.smallstrides.feign.spring.bip.custom.srm.model.SrmPurchaseOrderRevisesBipResponse",
          "cn.smallstrides.feign.spring.bip.custom.srm.model.SrmArriveOrderApproveBipResponse",
          "cn.smallstrides.feign.spring.bip.custom.srm.model.SrmPurchaseOrderRevisesBipRequest",
          "cn.smallstrides.feign.spring.bip.custom.srm.model.SrmPurchaseOrderQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.custom.srm.model.SrmArriveOrderSaveFromOrderBipResponse",
          "cn.smallstrides.feign.spring.bip.custom.srm.model.SrmArriveOrderSaveFromOrderBipRequest",
          "cn.smallstrides.feign.spring.bip.login.model.BipLoginRequest",
          "cn.smallstrides.feign.spring.bip.login.model.BipLoginResult"
        }) check(Class.forName(name), mapper);
  }

  private void check(Class<?> type, ObjectMapper mapper) throws Exception {
    Object value = mapper.readValue("{}", type);
    mapper.writeValueAsString(value);
    for (Class<?> nested : type.getDeclaredClasses()) if (!nested.isEnum()) check(nested, mapper);
  }

  /**
   * The source used the same country key for both scalar and object values.
   *
   * @throws Exception if either shape loses information
   */
  @Test
  public void countryFieldsPreserveBothObservedShapes() throws Exception {
    ObjectMapper mapper = new ObjectMapper();
    for (String input :
        new String[] {"{\"pk_country\":\"CN\"}", "{\"pk_country\":{\"code\":\"CN\"}}"}) {
      cn.smallstrides.feign.spring.bip.basedata.model.SupplierQueryBipResponse value =
          mapper.readValue(
              input,
              cn.smallstrides.feign.spring.bip.basedata.model.SupplierQueryBipResponse.class);
      assertEquals(
          mapper.readTree(input).path("pk_country"), mapper.valueToTree(value).path("pk_country"));
    }
  }
}
