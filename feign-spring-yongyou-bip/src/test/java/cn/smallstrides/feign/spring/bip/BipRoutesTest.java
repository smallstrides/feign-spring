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
            "cn.smallstrides.feign.spring.bip.basedata.BaseDataApi",
            "querySupplier",
            "/nccloud/api/uapbd/supplierquery/supplierbaseinfo/supplierbaseinfoquery",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.basedata.BaseDataApi",
            "querySaleTable",
            "/nccloud/api/uapbd/saleprice/price/queryprice",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.basedata.BaseDataApi",
            "queryWarehouse",
            "/nccloud/api/uapbd/stordocmanage/stordoc/query",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.basedata.BaseDataApi",
            "queryEnterpriseCustomer",
            "/nccloud/api/uapbd/customermanage/querycustomerinfo/queryCustomerBaseInfo",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.basedata.BaseDataApi",
            "queryStore",
            "/nccloud/api/uapbd/defdocquery/defdoc/querystore",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.basedata.BaseDataApi",
            "queryMaterialClass",
            "/nccloud/api/uapbd/materialclass/query",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.basedata.BaseDataApi",
            "queryMaterialInfo",
            "/nccloud/api/uapbd/material/material/querymaterialinfo",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.basedata.BaseDataApi",
            "queryStockStatus",
            "/nccloud/api/ia/sumgather/commonquery",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.custom.boh.BohApi",
            "queryBillTraceByBohNo",
            "/nccloud/api/uapbd/stock/flow/queryflow",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "queryBusinessUnit",
            "/nccloud/api/riaorg/orgmanage/org/queryOrgByParam",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "queryCustomer",
            "/nccloud/api/riaorg/orgmanage/org/queryOrgByParam",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "queryPurchase",
            "/nccloud/api/pu/order/querybyscheme",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "queryPutIntoStorage",
            "/nccloud/api/pu/arrive/querybyscheme",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "updateStatusPutIntoStorage",
            "/nccloud/api/pu/arrive/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "refreshLinePutIntoStorage",
            "/nccloud/api/ic/purchasein/bill/savefromarrive",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "queryPutIntoStoragePlan",
            "/nccloud/api/pu/order/querybyscheme",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "updateStatusPutIntoStoragePlan",
            "/nccloud/api/pu/order/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "refreshLinePutIntoStoragePlan",
            "/nccloud/api/ic/purchasein/bill/savefromorder",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "queryPutIntoStoragePlanV2",
            "/nccloud/api/ic/purchasein/schemequery",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "updateStatusPutIntoStoragePlanV2",
            "/nccloud/api/ic/purchasein/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "refreshLinePutIntoStoragePlanV2",
            "/nccloud/api/ic/purchasein/bill/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "queryTakeoutStorage",
            "/nccloud/api/ic/sapplybill/schemequery",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "updateStatusTakeoutStorageOrder",
            "/nccloud/api/ic/sapplybill/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "refreshLineTakeoutStorage",
            "/nccloud/api/ic/generalout/bill/savefromsapply",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "queryTakeInventoryOut",
            "/nccloud/api/ic/transout/bill/schemequery",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "updateStatusTakeInventoryOut",
            "/nccloud/api/ic/transout/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "refreshLineTakeOutInventory",
            "/nccloud/api/ic/transout/bill/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "queryTakeInventoryInto",
            "/nccloud/api/ic/transin/schemequery",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "updateStatusTakeInventoryInto",
            "/nccloud/api/ic/transin/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "refreshLineTakeIntoInventory",
            "/nccloud/api/ic/transin/bill/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "queryCheckOrder",
            "/nccloud/api/ic/invcount/query",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "updateStatusCheckOrder",
            "/nccloud/api/ic/invcount/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "refreshLineCheckOrder",
            "/nccloud/api/ic/invcount/bill/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "queryTakeoutOtherStorageOrder",
            "/nccloud/api/ic/generalout/schemequery",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "updateStatusTakeoutOtherStorage",
            "/nccloud/api/ic/generalout/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "refreshLineTakeoutOtherStorage",
            "/nccloud/api/ic/generalout/bill/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "queryPutIntoStorageOther",
            "/nccloud/api/ic/generalin/schemequery",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "updateStatusPutIntoStorageOther",
            "/nccloud/api/ic/generalin/bill/status/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "refreshLinePutIntoStorageOther",
            "/nccloud/api/ic/generalin/bill/update",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "saveSaleOrderOperation",
            "/nccloud/api/so/saleorder/operation/save",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillApi",
            "approveSaleOrderOperation",
            "/nccloud/api/so/saleorder/approve",
            "bill"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillBaseDataApi",
            "puSendOrdersBillSave",
            "/nccloud/api/pu/sendorders/bill/save",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillBaseDataApi",
            "puReturnedOrdersBillSave",
            "/nccloud/api/pu/returnedorders/bill/save",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillBaseDataApi",
            "icGeneralInOperationSave",
            "/nccloud/api/ic/generalin/operation/save",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillBaseDataApi",
            "icGeneralOutOperationSave",
            "/nccloud/api/ic/generalout/operation/save",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillBaseDataApi",
            "arapGatheringBillInsertAndCommit",
            "/nccloud/api/arap/gatheringbill/insertandcommit",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillBaseDataApi",
            "uapbdGeneralnabPriceQueryPrice",
            "/nccloud/api/uapbd/generalnab/price/queryprice",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillBaseDataApi",
            "iaSumGatherCommonQuery",
            "/nccloud/api/ia/sumgather/commonquery",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillBaseDataApi",
            "wastagedorderzqSave",
            "/nccloud/api/pu/wastagedorderzq/bill/save",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.bill.BillBaseDataApi",
            "onhandQuery",
            "/nccloud/api/ic/onhand/onhandQuery",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.custom.invoice.InvoiceApi",
            "puZqinvoiceBillCheck",
            "/nccloud/api/pu/zqinvoice/bill/check",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.custom.invoice.InvoiceApi",
            "puZqinvoiceBillSave",
            "/nccloud/api/pu/zqinvoice/bill/save",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.payment.PaymentApi",
            "querySupplierBank",
            "/nccloud/api/uapbd/supplierbankinfor/query",
            "payment"
          },
          {
            "cn.smallstrides.feign.spring.bip.custom.srm.SrmApi",
            "querySrmPurchaseOrder",
            "/nccloud/api/pu/revisesorders/bill/query",
            "srm"
          },
          {
            "cn.smallstrides.feign.spring.bip.custom.srm.SrmApi",
            "updateStatusSrmPurchaseOrder",
            "/nccloud/api/pu/revisesorders/bill/update",
            "srm"
          },
          {
            "cn.smallstrides.feign.spring.bip.custom.srm.SrmApi",
            "revisesSrmPurchaseOrder",
            "/nccloud/api/pu/revisesorders/bill/revises",
            "srm"
          },
          {
            "cn.smallstrides.feign.spring.bip.custom.srm.SrmApi",
            "saveArriveOrderFromPurchaseOrder",
            "/nccloud/api/pu/arrive/operation/saveFromOrder",
            "srm"
          },
          {
            "cn.smallstrides.feign.spring.bip.custom.srm.SrmApi",
            "approveArriveOrder",
            "/nccloud/api/pu/arrive/operation/approve",
            "srm"
          },
          {
            "cn.smallstrides.feign.spring.bip.masterdata.MasterDataApi",
            "addOrgCorp",
            "/nccloud/api/riaorg/orgmanage/org/addOrgCorp",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.masterdata.MasterDataApi",
            "addAccountingBook",
            "/nccloud/api/riaorg/org/accountingbook/addAccountingBook",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.masterdata.MasterDataApi",
            "addStoreDoc",
            "/nccloud/api/uapbd/stordocmanage/stordoc/add",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.masterdata.MasterDataApi",
            "addCostRegion",
            "/nccloud/api/riaorg/costRegionManage/costRegion/addCostRegion",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.masterdata.MasterDataApi",
            "addCustomer",
            "/nccloud/api/uapbd/customermanage/customer/add",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.masterdata.MasterDataApi",
            "addSupplier",
            "/nccloud/api/uapbd/suppliermanage/supplier/add",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.masterdata.MasterDataApi",
            "custCreateSupplier",
            "/nccloud/api/uapbd/custsupmanage/custcreatesup/custcreatesup",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.masterdata.MasterDataApi",
            "assignCustomer",
            "/nccloud/api/uapbd/customermanageext/customer/assign",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.masterdata.MasterDataApi",
            "assignSupplierBaseInfo",
            "/nccloud/api/uapbd/suppliermanage/supplierbaseinfo/assign",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.masterdata.MasterDataApi",
            "assignMaterial",
            "/nccloud/api/uapbd/material/material/assignMaterial",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.masterdata.MasterDataApi",
            "addDept",
            "/nccloud/api/riaorg/org/dept/addDept",
            "base-data"
          },
          {
            "cn.smallstrides.feign.spring.bip.masterdata.MasterDataApi",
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
              c.getBean(cn.smallstrides.feign.spring.bip.bill.BillBaseDataApi.class)
                  .queryAllCostPrices(
                      new cn.smallstrides.feign.spring.bip.bill.model
                          .UapbdGeneralnabPriceQueryPriceBipRequest());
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
          c.getBeanNamesForType(cn.smallstrides.feign.spring.bip.basedata.BaseDataApi.class)
              .length);
      assertEquals(
          0,
          c.getBeanNamesForType(cn.smallstrides.feign.spring.bip.login.BipLoginOperations.class)
              .length);
    }
  }
}
