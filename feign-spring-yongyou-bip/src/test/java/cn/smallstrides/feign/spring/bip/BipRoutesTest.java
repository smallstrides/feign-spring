package cn.smallstrides.feign.spring.bip;

import static org.junit.Assert.*;

import cn.smallstrides.feign.spring.EnableFeignClients;
import cn.smallstrides.feign.spring.bip.login.model.*;
import feign.*;
import java.lang.reflect.*;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.*;
import java.util.concurrent.atomic.*;
import org.junit.Test;
import org.springframework.context.annotation.*;
import org.springframework.core.env.MapPropertySource;

/**
 * Checks every migrated operation against the independently inventoried source routes and groups.
 *
 * @author smallstrides
 */
public class BipRoutesTest {
  /** Scans every API just as an application does. */
  @Configuration
  @EnableFeignClients(basePackages = "cn.smallstrides.feign.spring.bip")
  public static class Scan {}

  /**
   * All 70 business methods must be reachable through container proxies in the expected group.
   *
   * @throws Exception if a contract cannot be registered, encoded, signed or decoded
   */
  @Test
  public void allSourceOperationsUseExpectedRoutesAndAccountGroups() throws Exception {
    String[][] operations =
        new String[][] {
          {
            "cn.smallstrides.feign.spring.bip.platform.basedata.supplier.SupplierApi",
            "querySupplier",
            "/nccloud/api/uapbd/supplierquery/supplierbaseinfo/supplierbaseinfoquery",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.PurchaseReferenceApi",
            "querySaleTable",
            "/nccloud/api/uapbd/saleprice/price/queryprice",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.PurchaseReferenceApi",
            "queryWarehouse",
            "/nccloud/api/uapbd/stordocmanage/stordoc/query",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.basedata.customer.CustomerApi",
            "queryEnterpriseCustomer",
            "/nccloud/api/uapbd/customermanage/querycustomerinfo/queryCustomerBaseInfo",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.PurchaseReferenceApi",
            "queryStore",
            "/nccloud/api/uapbd/defdocquery/defdoc/querystore",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.basedata.material.MaterialApi",
            "queryMaterialClass",
            "/nccloud/api/uapbd/materialclass/query",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.PurchaseReferenceApi",
            "queryMaterialInfo",
            "/nccloud/api/uapbd/material/material/querymaterialinfo",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.finance.inventoryaccounting.report.InventoryReportApi",
            "queryStockStatus",
            "/nccloud/api/ia/sumgather/commonquery",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.BohApi",
            "queryBillTraceByBohNo",
            "/nccloud/api/uapbd/stock/flow/queryflow",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.organization.businessunit.BusinessUnitApi",
            "queryBusinessUnit",
            "/nccloud/api/riaorg/orgmanage/org/queryOrgByParam",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.organization.businessunit.BusinessUnitApi",
            "queryCustomer",
            "/nccloud/api/riaorg/orgmanage/org/queryOrgByParam",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.order.PurchaseOrderApi",
            "queryPurchase",
            "/nccloud/api/pu/order/querybyscheme",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.ArrivalApi",
            "queryPutIntoStorage",
            "/nccloud/api/pu/arrive/querybyscheme",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.ArrivalApi",
            "updateStatusPutIntoStorage",
            "/nccloud/api/pu/arrive/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.PurchaseInApi",
            "refreshLinePutIntoStorage",
            "/nccloud/api/ic/purchasein/bill/savefromarrive",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.order.PurchaseOrderApi",
            "queryPutIntoStoragePlan",
            "/nccloud/api/pu/order/querybyscheme",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.order.PurchaseOrderApi",
            "updateStatusPutIntoStoragePlan",
            "/nccloud/api/pu/order/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.PurchaseInApi",
            "refreshLinePutIntoStoragePlan",
            "/nccloud/api/ic/purchasein/bill/savefromorder",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.PurchaseInApi",
            "queryPutIntoStoragePlanV2",
            "/nccloud/api/ic/purchasein/schemequery",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.PurchaseInApi",
            "updateStatusPutIntoStoragePlanV2",
            "/nccloud/api/ic/purchasein/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.PurchaseInApi",
            "refreshLinePutIntoStoragePlanV2",
            "/nccloud/api/ic/purchasein/bill/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication.IssueApplicationApi",
            "queryTakeoutStorage",
            "/nccloud/api/ic/sapplybill/schemequery",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication.IssueApplicationApi",
            "updateStatusTakeoutStorageOrder",
            "/nccloud/api/ic/sapplybill/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.GeneralOutApi",
            "refreshLineTakeoutStorage",
            "/nccloud/api/ic/generalout/bill/savefromsapply",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.TransferOutApi",
            "queryTakeInventoryOut",
            "/nccloud/api/ic/transout/bill/schemequery",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.TransferOutApi",
            "updateStatusTakeInventoryOut",
            "/nccloud/api/ic/transout/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.TransferOutApi",
            "refreshLineTakeOutInventory",
            "/nccloud/api/ic/transout/bill/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.TransferInApi",
            "queryTakeInventoryInto",
            "/nccloud/api/ic/transin/schemequery",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.TransferInApi",
            "updateStatusTakeInventoryInto",
            "/nccloud/api/ic/transin/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.transferin.TransferInApi",
            "refreshLineTakeIntoInventory",
            "/nccloud/api/ic/transin/bill/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.count.InventoryCountApi",
            "queryCheckOrder",
            "/nccloud/api/ic/invcount/query",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.count.InventoryCountApi",
            "updateStatusCheckOrder",
            "/nccloud/api/ic/invcount/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.count.InventoryCountApi",
            "refreshLineCheckOrder",
            "/nccloud/api/ic/invcount/bill/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.GeneralOutApi",
            "queryTakeoutOtherStorageOrder",
            "/nccloud/api/ic/generalout/schemequery",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.GeneralOutApi",
            "updateStatusTakeoutOtherStorage",
            "/nccloud/api/ic/generalout/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.GeneralOutApi",
            "refreshLineTakeoutOtherStorage",
            "/nccloud/api/ic/generalout/bill/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.GeneralInApi",
            "queryPutIntoStorageOther",
            "/nccloud/api/ic/generalin/schemequery",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.GeneralInApi",
            "updateStatusPutIntoStorageOther",
            "/nccloud/api/ic/generalin/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.GeneralInApi",
            "refreshLinePutIntoStorageOther",
            "/nccloud/api/ic/generalin/bill/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.sales.order.SalesOrderApi",
            "saveSaleOrderOperation",
            "/nccloud/api/so/saleorder/operation/save",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.sales.order.SalesOrderApi",
            "approveSaleOrderOperation",
            "/nccloud/api/so/saleorder/approve",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.BohApi",
            "puSendOrdersBillSave",
            "/nccloud/api/pu/sendorders/bill/save",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.BohApi",
            "puReturnedOrdersBillSave",
            "/nccloud/api/pu/returnedorders/bill/save",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.GeneralInCreationApi",
            "icGeneralInOperationSave",
            "/nccloud/api/ic/generalin/operation/save",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.GeneralOutCreationApi",
            "icGeneralOutOperationSave",
            "/nccloud/api/ic/generalout/operation/save",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.finance.receivables.receipt.ReceiptApi",
            "arapGatheringBillInsertAndCommit",
            "/nccloud/api/arap/gatheringbill/insertandcommit",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.PurchaseReferenceApi",
            "uapbdGeneralnabPriceQueryPrice",
            "/nccloud/api/uapbd/generalnab/price/queryprice",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.finance.inventoryaccounting.report.InventoryReportApi",
            "iaSumGatherCommonQuery",
            "/nccloud/api/ia/sumgather/commonquery",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.WastageApi",
            "wastagedorderzqSave",
            "/nccloud/api/pu/wastagedorderzq/bill/save",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.inventory.stock.StockApi",
            "onhandQuery",
            "/nccloud/api/ic/onhand/onhandQuery",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.PurchaseInvoiceApi",
            "puZqinvoiceBillCheck",
            "/nccloud/api/pu/zqinvoice/bill/check",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.PurchaseInvoiceApi",
            "puZqinvoiceBillSave",
            "/nccloud/api/pu/zqinvoice/bill/save",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.basedata.supplier.SupplierBankApi",
            "querySupplierBank",
            "/nccloud/api/uapbd/supplierbankinfor/query",
            "payment"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.SrmPurchaseOrderApi",
            "querySrmPurchaseOrder",
            "/nccloud/api/pu/revisesorders/bill/query",
            "srm"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.SrmPurchaseOrderApi",
            "updateStatusSrmPurchaseOrder",
            "/nccloud/api/pu/revisesorders/bill/update",
            "srm"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.SrmPurchaseOrderApi",
            "revisesSrmPurchaseOrder",
            "/nccloud/api/pu/revisesorders/bill/revises",
            "srm"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.arrival.SrmArrivalApi",
            "saveArriveOrderFromPurchaseOrder",
            "/nccloud/api/pu/arrive/operation/saveFromOrder",
            "srm"
          },
          {
            "cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.ArrivalApprovalApi",
            "approveArriveOrder",
            "/nccloud/api/pu/arrive/operation/approve",
            "srm"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.organization.businessunit.BusinessUnitCreationApi",
            "addOrgCorp",
            "/nccloud/api/riaorg/orgmanage/org/addOrgCorp",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.organization.accountingbook.AccountingBookApi",
            "addAccountingBook",
            "/nccloud/api/riaorg/org/accountingbook/addAccountingBook",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.basedata.warehouse.WarehouseApi",
            "addStoreDoc",
            "/nccloud/api/uapbd/stordocmanage/stordoc/add",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.organization.costregion.CostRegionApi",
            "addCostRegion",
            "/nccloud/api/riaorg/costRegionManage/costRegion/addCostRegion",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.basedata.customer.CustomerApi",
            "addCustomer",
            "/nccloud/api/uapbd/customermanage/customer/add",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.basedata.supplier.SupplierApi",
            "addSupplier",
            "/nccloud/api/uapbd/suppliermanage/supplier/add",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.basedata.addressbook.CustomerSupplierApi",
            "custCreateSupplier",
            "/nccloud/api/uapbd/custsupmanage/custcreatesup/custcreatesup",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.basedata.customer.CustomerApi",
            "assignCustomer",
            "/nccloud/api/uapbd/customermanageext/customer/assign",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.basedata.supplier.SupplierApi",
            "assignSupplierBaseInfo",
            "/nccloud/api/uapbd/suppliermanage/supplierbaseinfo/assign",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.basedata.material.MaterialApi",
            "assignMaterial",
            "/nccloud/api/uapbd/material/material/assignMaterial",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.organization.department.DepartmentApi",
            "addDept",
            "/nccloud/api/riaorg/org/dept/addDept",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.platform.basedata.definition.DefinitionApi",
            "addDefDoc",
            "/nccloud/api/riamm/defdocmanage/defdoc/add",
            "base-data"
          }
        };
    AtomicReference<String> path = new AtomicReference<>();
    AtomicReference<String> host = new AtomicReference<>();
    AtomicInteger logins = new AtomicInteger();
    AtomicInteger calls = new AtomicInteger();
    KeyPairGenerator g = KeyPairGenerator.getInstance("RSA");
    g.initialize(2048);
    String key = Base64.getEncoder().encodeToString(g.generateKeyPair().getPublic().getEncoded());
    try (AnnotationConfigApplicationContext c = new AnnotationConfigApplicationContext()) {
      Map<String, Object> env = new HashMap<>();
      env.put("bip.enable", "true");
      env.put("bip.base-url", "http://unused.local");
      for (String group : new String[] {"base-data", "bill", "srm", "payment"}) {
        env.put("bip.groups." + group + ".base-url", "http://" + group + ".local");
        env.put("bip.groups." + group + ".config-no", group);
      }
      c.getEnvironment().getPropertySources().addFirst(new MapPropertySource("test", env));
      c.registerBean(
          BipPropertiesDao.class,
          () ->
              no ->
                  new BipProperties() {
                    public String configNo() {
                      return no;
                    }

                    public String clientId() {
                      return no;
                    }

                    public String clientSecret() {
                      return "synthetic";
                    }

                    public String publicKey() {
                      return key;
                    }

                    public String userCode() {
                      return "user";
                    }

                    public String bizCenter() {
                      return "center";
                    }
                  });
      c.registerBean(
          Client.class,
          () ->
              (request, options) -> {
                URI uri = URI.create(request.url());
                String response;
                if (uri.getPath().endsWith("accesstoken")) {
                  assertEquals(host.get() + ".local", uri.getHost());
                  logins.incrementAndGet();
                  response =
                      "{\"success\":true,\"code\":\"1000000000\",\"data\":{\"access_token\":\"token-"
                          + host.get()
                          + "\",\"expires_in\":3600}}";
                } else {
                  assertEquals(path.get(), uri.getPath());
                  assertEquals("POST", request.httpMethod().name());
                  assertEquals(
                      Collections.singletonList(host.get()),
                      new ArrayList<>(request.headers().get("client_id")));
                  assertEquals(1, request.headers().get("Content-Type").size());
                  assertEquals(
                      "token-" + host.get(),
                      request.headers().get("access_token").iterator().next());
                  if (uri.getPath().endsWith("/generalnab/price/queryprice")) {
                    com.fasterxml.jackson.databind.JsonNode page =
                        new com.fasterxml.jackson.databind.ObjectMapper()
                            .readTree(request.body())
                            .at("/ufinterface/pageInfo");
                    assertEquals(0, page.path("pageIndex").asInt(-1));
                    assertEquals(Integer.MAX_VALUE, page.path("pageSize").asInt());
                  }
                  assertEquals(host.get() + ".local", uri.getHost());
                  calls.incrementAndGet();
                  response = "{\"success\":true,\"code\":\"1000000000\",\"data\":null}";
                }
                return Response.builder()
                    .request(request)
                    .status(200)
                    .reason("OK")
                    .headers(Collections.emptyMap())
                    .body(response, StandardCharsets.UTF_8)
                    .build();
              });
      c.register(Scan.class);
      c.refresh();
      for (String[] operation : operations) {
        Class<?> api = Class.forName(operation[0]);
        Method method =
            Arrays.stream(api.getMethods())
                .filter(m -> m.getName().equals(operation[1]))
                .findFirst()
                .get();
        Object request = method.getParameterTypes()[0].newInstance();
        path.set(operation[2]);
        host.set(operation[3]);
        Object result;
        if (operation[1].equals("uapbdGeneralnabPriceQueryPrice")) {
          result =
              c.getBean(cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.PurchaseReferenceApi.class)
                  .queryAllCostPrices(
                      new cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model.UapbdGeneralnabPriceQueryPriceBipRequest());
        } else result = method.invoke(c.getBean(api), request);
        assertTrue(result instanceof BipResponse);
        assertTrue(((BipResponse<?>) result).successful());
      }
      assertEquals(70, calls.get());
      assertEquals(4, logins.get());
    }
  }

  /** Disabled scans must not resolve URLs or expose unsigned clients. */
  @Test
  public void disabledProviderRegistersNoClients() {
    try (AnnotationConfigApplicationContext c =
        new AnnotationConfigApplicationContext(Scan.class)) {
      assertEquals(
          0,
          c.getBeanNamesForType(cn.smallstrides.feign.spring.bip.platform.basedata.supplier.SupplierApi.class)
              .length);
      assertEquals(
          0,
          c.getBeanNamesForType(cn.smallstrides.feign.spring.bip.login.BipLoginOperations.class)
              .length);
    }
  }
}
