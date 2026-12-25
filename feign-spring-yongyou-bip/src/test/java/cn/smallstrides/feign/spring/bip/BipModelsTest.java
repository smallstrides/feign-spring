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
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.StoreQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.WarehouseQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.StoreQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.SupplierQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.SupplierBaseInfoQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.basedata.material.model.MaterialClassQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.platform.basedata.customer.model.EnterpriseCustomerQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.SupplierQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.finance.inventoryaccounting.report.model.StockStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.platform.basedata.customer.model.EnterpriseCustomerQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SaleTableQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.finance.inventoryaccounting.report.model.StockStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.WarehouseQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.platform.basedata.material.model.MaterialClassQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SaleTableQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.MaterialQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.MaterialQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PurchaseOrderQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication.model.TakeOutStorageQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model.CheckOrderQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model.TakeInventoryOutQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.PuSendOrdersBillSaveBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.PutIntoStorageOtherRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PutIntoStoragePlanUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model.TakeInventoryIntoQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model.PutIntoStorageQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeoutStorageOtherQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model.TakeIntoInventoryUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication.model.TakeoutStorageQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model.BusinessCustomerBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.SupplierBankAccount",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication.model.TakeoutStorageUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PutIntoStoragePlanQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication.model.TakeOutStorageUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStorageRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanRefreshLineBipResponseV2",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model.PutIntoStorageOrderQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.sales.order.model.ApproveSaleOrderOperationRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model.TakeInventoryIntoRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model.TakeInventoryOutQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.finance.receivables.receipt.model.ArapGatheringBillInsertAndCommitBipRequest",
          "cn.smallstrides.feign.spring.bip.finance.inventoryaccounting.report.model.SumGatherCommonQueryRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.PutIntoStorageOtherRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanQueryBipResponseV2",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.PutIntoStorageOtherQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model.PutIntoStorageUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PurchaseOrderQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.WastagedorderzqSaveRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.PutIntoStorageOtherUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanQueryBipRequestV2",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.PutIntoStorageOtherUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PutIntoStoragePlanUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStorageRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model.CheckOrderUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.SupplierBankQuery",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model.TakeInventoryOutUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model.CheckOrderRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.IcGeneralInOperationSaveBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanUpdateStatusBipResponseV2",
          "cn.smallstrides.feign.spring.bip.finance.inventoryaccounting.report.model.SumGatherCommonQueryResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeoutStorageOtherRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeoutStorageAddBatchBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model.TakeInventoryIntoUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model.CheckOrderQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeOutStorageRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeoutStorageOtherUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model.TakeInventoryOutRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model.CheckOrderUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model.TakeIntoInventoryRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeOutStorageOtherQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.stock.model.InventoryOrgMaterialQueryRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.model.CodeInfoResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model.CheckOrderRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.UapbdGeneralnabPriceQueryPriceBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PutIntoStoragePlanQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model.BusinessUnitQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model.PutIntoStorageOtherQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model.BusinessUnitQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model.TakeInventoryOutUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.model.BipDemoResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeOutStorageOtherUpdateStatusBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanRefreshLineBipRequestV2",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.TakeoutStorageOtherRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model.IcGeneralOutOperationSaveBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanRefreshLineBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model.TakeInventoryOutRefreshLineBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.sales.order.model.SaveSaleOrderOperationRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model.PutIntoStorageUpdateStatusBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.model.TakeInventoryIntoQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model.BusinessCustomerBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.sales.order.model.SaveSaleOrderOperationParameter",
          "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStoragePlanUpdateStatusBipRequestV2",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.PuReturnedOrdersBillSaveBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.UapbdGeneralnabPriceQueryPriceBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.basedata.customer.model.AddCustomerBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.basedata.customer.model.AssignCustomerBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.model.BillBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.basedata.addressbook.model.CustCreateSupplierBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.AddSupplierBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.basedata.material.model.AssignMaterialBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.AssignSupplierBaseInfoBipRequest",
          "cn.smallstrides.feign.spring.bip.BipRequestEnvelope",
          "cn.smallstrides.feign.spring.bip.platform.model.RefreshStoreBipResultResponse",
          "cn.smallstrides.feign.spring.bip.platform.model.BillItem",
          "cn.smallstrides.feign.spring.bip.platform.basedata.definition.model.AddDefDocBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.basedata.warehouse.model.AddStoreDocBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.organization.costregion.model.AddCostRegionBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.organization.accountingbook.model.AddAccountingBookBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.organization.department.model.AddDeptBipRequest",
          "cn.smallstrides.feign.spring.bip.platform.model.RefreshStoreBipBaseResponse",
          "cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model.AddOrgCorpBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.BillTraceQueryByBohNoBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.BillTraceQueryByBohNoBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.PuZqinvoiceBillCheckBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.PuZqinvoiceBillSaveBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmPurchaseOrderStatusUpdateBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmPurchaseOrderQueryBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmArriveOrderApproveBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmPurchaseOrderRevisesBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmArriveOrderApproveBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmPurchaseOrderRevisesBipRequest",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.SrmPurchaseOrderQueryBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model.SrmArriveOrderSaveFromOrderBipResponse",
          "cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.model.SrmArriveOrderSaveFromOrderBipRequest",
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
      cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.SupplierQueryBipResponse value =
          mapper.readValue(
              input,
              cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.SupplierQueryBipResponse.class);
      assertEquals(
          mapper.readTree(input).path("pk_country"), mapper.valueToTree(value).path("pk_country"));
    }
  }
}
