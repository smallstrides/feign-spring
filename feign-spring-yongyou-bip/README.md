# 用友 BIP

本模块迁移原项目五个 BIP Service 的全部 **70 个业务方法、67 条不同路径**，另新增请购单和采购订单保存接口，共 72 个业务方法、69 条不同路径，提供四组独立的登录代理。范围是原项目已实现的接口，不代表用友平台的全部开放接口。

直接从 Spring 容器注入 API；认证复用框架的 `DefaultAuthenticationTokenManager`。库不创建业务门面，不访问数据库，不发送通知，也不改变调用方传入的日期或逐项处理结果。

## 接口分组

包路径按工作台的业务域、模块、单据或功能组织。每个 API 的专用请求与响应放在同级 `model` 包。跨单据共用的模型放在所属业务域的 `model` 包。登录、认证和公共协议保留在原位置。

| 工作台目录 | 包与接口（省略 cn.smallstrides.feign.spring.bip） | 方法数 | 认证组 |
| --- | --- | ---: | --- |
| 财务会计 / 存货核算 / 报表查询 | `finance.inventoryaccounting.report.InventoryReportApi` | 2 | `base-data` |
| 财务会计 / 应收管理 / 收款单 | `finance.receivables.receipt.ReceiptApi` | 1 | `base-data` |
| 动态建模平台 / 基础数据 / 新增客户地址簿 | `platform.basedata.addressbook.CustomerSupplierApi` | 1 | `base-data` |
| 动态建模平台 / 基础数据 / 客户 | `platform.basedata.customer.CustomerApi` | 3 | `base-data` |
| 动态建模平台 / 基础数据 / 自定义项档案 | `platform.basedata.definition.DefinitionApi` | 1 | `base-data` |
| 动态建模平台 / 基础数据 / 物料 | `platform.basedata.material.MaterialApi` | 2 | `base-data` |
| 动态建模平台 / 基础数据 / 供应商 | `platform.basedata.supplier.SupplierApi` | 3 | `base-data` |
| 动态建模平台 / 基础数据 / 供应商 | `platform.basedata.supplier.SupplierBankApi` | 1 | `payment` |
| 动态建模平台 / 基础数据 / 仓库 | `platform.basedata.warehouse.WarehouseApi` | 1 | `base-data` |
| 动态建模平台 / 组织管理 / 财务核算账簿 | `platform.organization.accountingbook.AccountingBookApi` | 1 | `base-data` |
| 动态建模平台 / 组织管理 / 业务单元 | `platform.organization.businessunit.BusinessUnitApi` | 2 | `bill` |
| 动态建模平台 / 组织管理 / 业务单元 | `platform.organization.businessunit.BusinessUnitCreationApi` | 1 | `base-data` |
| 动态建模平台 / 组织管理 / 成本域 | `platform.organization.costregion.CostRegionApi` | 1 | `base-data` |
| 动态建模平台 / 组织管理 / 部门 | `platform.organization.department.DepartmentApi` | 1 | `base-data` |
| 供应链 / 库存管理 / 盘点单 | `supplychain.inventory.count.InventoryCountApi` | 3 | `bill` |
| 供应链 / 库存管理 / 其他入库单 | `supplychain.inventory.generalin.GeneralInApi` | 3 | `bill` |
| 供应链 / 库存管理 / 其他入库单 | `supplychain.inventory.generalin.GeneralInCreationApi` | 1 | `base-data` |
| 供应链 / 库存管理 / 其他出库单 | `supplychain.inventory.generalout.GeneralOutApi` | 4 | `bill` |
| 供应链 / 库存管理 / 其他出库单 | `supplychain.inventory.generalout.GeneralOutCreationApi` | 1 | `base-data` |
| 供应链 / 库存管理 / 出库申请 | `supplychain.inventory.issueapplication.IssueApplicationApi` | 2 | `bill` |
| 供应链 / 库存管理 / 采购入库单 | `supplychain.inventory.purchasein.PurchaseInApi` | 5 | `bill` |
| 供应链 / 库存管理 / 库存存量 | `supplychain.inventory.stock.StockApi` | 1 | `base-data` |
| 供应链 / 库存管理 / 调拨入库单 | `supplychain.inventory.transferin.TransferInApi` | 3 | `bill` |
| 供应链 / 库存管理 / 调拨出库单 | `supplychain.inventory.transferout.TransferOutApi` | 3 | `bill` |
| 供应链 / 采购管理 / 到货单 | `supplychain.purchase.arrival.ArrivalApi` | 2 | `bill` |
| 供应链 / 采购管理 / 到货单 | `supplychain.purchase.arrival.SrmArrivalApi` | 1 | `srm` |
| 供应链 / 采购管理 / 二次开发接口（4068） | `supplychain.purchase.custom.ArrivalApprovalApi` | 1 | `srm` |
| 供应链 / 采购管理 / 二次开发接口（4068） | `supplychain.purchase.custom.BohApi` | 3 | `base-data` |
| 供应链 / 采购管理 / 二次开发接口（4068） | `supplychain.purchase.custom.PurchaseInvoiceApi` | 2 | `base-data` |
| 供应链 / 采购管理 / 二次开发接口（4068） | `supplychain.purchase.custom.PurchaseReferenceApi` | 5 | `base-data` |
| 供应链 / 采购管理 / 二次开发接口（4068） | `supplychain.purchase.custom.SrmPurchaseOrderApi` | 3 | `srm` |
| 供应链 / 采购管理 / 二次开发接口（4068） | `supplychain.purchase.custom.WastageApi` | 1 | `base-data` |
| 供应链 / 采购管理 / 采购订单 | `supplychain.purchase.order.PurchaseOrderApi` | 4 | `bill` |
| 供应链 / 采购管理 / 请购单 | `supplychain.purchase.requisition.PurchaseRequisitionApi` | 1 | `bill` |
| 供应链 / 销售管理 / 销售订单 | `supplychain.sales.order.SalesOrderApi` | 2 | `bill` |

同一单据使用不同认证组时，同包下提供独立 API。例如到货单的查询和状态更新使用 `ArrivalApi`，参照采购订单新增到货单使用 `SrmArrivalApi`。请购单和 `wastagedorderzqSave` 单据确认未在当前工作台检索到对应节点，暂按业务含义及接口路径分别归入采购管理的请购单和二次开发接口。

完整方法和路径见 [迁移清单](contract-audit/operations.csv)。每组共享一个子容器及 Token 管理器；组之间即使配置编号相同，也不会复用 Token。配置编号必须稳定地对应一份账号配置，运行中切换账号请使用新的编号或重建客户端上下文。


## 外部配置

配置应放在使用方应用或外部配置文件中。`base-url` 填服务根地址，不追加 `/nccloud`。如果各组服务地址不同，可分别设置 `bip.groups.<组名>.base-url`。

```yaml
bip:
  enable: true
  base-url: ${BIP_BASE_URL}
  logging:
    level: NONE
  groups:
    base-data:
      config-no: ${BIP_BASE_DATA_CONFIG_NO}
    bill:
      config-no: ${BIP_BILL_CONFIG_NO}
    srm:
      config-no: ${BIP_SRM_CONFIG_NO}
    payment:
      config-no: ${BIP_PAYMENT_CONFIG_NO}
```

开启用到的组即可。使用包扫描时会注册全部 API，但未获取的代理不会触发登录。显式 `clients` 注册时，需要同时注册该组对应的登录 API。

```java
@Configuration
@EnableFeignClients(basePackages = "cn.smallstrides.feign.spring.bip")
public class BipIntegrationConfiguration {
  @Bean
  public BipPropertiesDao bipPropertiesDao(AccountRepository accounts) {
    // AccountRepository belongs to your application. Return a stable BipProperties
    // implementation using a database, secret manager, or external configuration.
    return accounts::findBipProperties;
  }
}
```

使用方提供 `BipPropertiesDao` Bean，根据编号返回 `BipProperties`。需要实现 `configNo()`、`clientId()`、`clientSecret()`、`publicKey()`、`userCode()`、`bizCenter()`。`publicKey` 为原接口使用的 Base64 X.509 RSA 公钥；不要预先 URL 编码密钥或密码。`Clock` 无需注册到 Spring。

## 调用示例

```java
@Autowired
private SupplierApi supplierApi;

public BipResponse<List<SupplierQueryBipResponse>> querySuppliers() {
  SupplierQueryBipRequest filters = new SupplierQueryBipRequest();
  filters.setCode(Collections.singletonList("SUPPLIER-CODE"));

  BipPageRequest page = new BipPageRequest();
  page.setPageIndex(0);
  page.setPageSize(100);

  BipUfinterface<SupplierQueryBipRequest> body = new BipUfinterface<>();
  body.setData(filters);
  body.setPageInfo(page);

  BipRequest<SupplierQueryBipRequest> request = new BipRequest<>();
  request.setUfinterface(body);
  return supplierApi.querySupplier(request);
}
```

`BipRequest<T>` 对应 `{"ufinterface":{"sender":"default","data":...,"pageInfo":...}}`。主数据写入使用 `BipRequestEnvelope<T>`，只包装 `ufinterface`；`custCreateSupplier` 保持原来的直接请求体。批量单据请求使用 `BipDataRequest<T>`。成本价查询可调用 `PurchaseReferenceApi.queryAllCostPrices(filters)` 保留原有全量分页，也可以通过原始方法显式传入分页。具体签名以各 API 方法为准，分页不会自动添加到原来未发送分页的接口。

返回完整 `BipResponse<T>`，包括 `success`、`code`、`message`、`data`、`errorStack` 和 `pageInfo`。外层失败或 HTTP 错误抛出 `BipException`；从 1.1.1 起，`getMessage()` 在错误码后附加响应顶层的非空文本 `message`，换行折叠为空格。登录失败、消息缺失或命中敏感字段时仅显示错误码。通过 `getCode()` 读取错误码，通过 `getDetails()` 显式读取原始业务详情，避免直接记录完整详情。外层成功时，库保留每一条失败记录，不替调用方判断整批成功与否，也不触发补偿或通知。

原源码两处 `pk_country` 同时绑定字符串和对象，无法可靠解码。本模块将其合并为 `JsonNode`，保留实际形状。原来没有明确返回类型的接口使用 `JsonNode`。原有响应推送元数据保留为无业务依赖的 `BipResponseMetadata`，不会自动填充。

## 新增采购订单

注入 `PurchaseOrderApi`。用友 OpenAPI 维护中的 40040201 对应 `POST /nccloud/api/pu/order/operation/save`，使用 `bill` 组认证。请求必须包含 `data` 数组，每个元素包括 `po_order` 表头和 `po_order_b` 明细数组。以下示例列出全部八个必填业务字段，编码请换成目标环境中的值。

```java
PurchaseOrderSaveHeader header = new PurchaseOrderSaveHeader();
header.setPk_supplier("SUP");
header.setPk_dept("DEPT");
header.setVtrantypecode("21-01");
header.setPk_org("ORG");
PurchaseOrderSaveLine line = new PurchaseOrderSaveLine();
line.setPk_material("MAT");
line.setNastnum(new BigDecimal("1.25"));
line.setNqtorigprice(new BigDecimal("10.00"));
line.setNqtorigtaxprice(new BigDecimal("11.30"));
PurchaseOrderSaveRequest item = new PurchaseOrderSaveRequest();
item.setHeader(header);
item.setLines(Collections.singletonList(line));
BipDataRequest<PurchaseOrderSaveRequest> batch = new BipDataRequest<>();
batch.setData(Collections.singletonList(item));
BipResponse<PurchaseOrderSaveResult> result = purchaseOrderApi.savePurchaseOrder(batch);
```

数量和报价以 `BigDecimal` 设置，按工作台示例序列化为十进制字符串。返回参数表将 `data` 定义为对象，`getHeader()` 对应 `pu.po_order`，`getLines()` 对应 `pu.po_order_b`。工作台未提供有效返回示例，当前沿用通用成功码 `1000000000`，测试使用模拟响应。

## 新增请购单

注入 `PurchaseRequisitionApi`，使用 `bill` 组账号向 `/nccloud/api/pu/buyingreq/operation/save` 发送 POST 请求。单张单据也使用数组。表头必填库存组织 `pk_org`，每行必填物料版本 `pk_material` 和数量 `nastnum`。其他必输项取决于用友环境的业务配置。

```java
PurchaseRequisitionRequest.Header header = new PurchaseRequisitionRequest.Header();
header.setPk_org("ORG");
header.setVtrantypecode("25-05");

PurchaseRequisitionRequest.Line line = new PurchaseRequisitionRequest.Line();
line.setPk_material("MAT");
line.setNastnum(new BigDecimal("1.25"));

PurchaseRequisitionRequest request = new PurchaseRequisitionRequest();
request.setHeader(header);
request.setLines(Collections.singletonList(line));
PurchaseRequisitionSaveResponse result =
    purchaseRequisitionApi.savePurchaseRequisition(Collections.singletonList(request));
```

`result.getData()` 保留每张单据的结果。表头存在时用 `getHeader().getVbillcode()` 读取单号，明细由 `getLines()` 返回。未列入示例的单据、表头及明细字段可通过 `getAdditionalFields()` 获取。请购单保存接受 `success=true` 且 `code` 为 `1` 或 `1000000000` 的响应。示例中的发票路径与请购业务不符，本接口使用指定的请购单路径。

## 认证、日志与测试

保留原登录协议、RSA OAEP 参数、117 字节分段和盐化签名算法。Token 使用服务端 `expires_in`，提前最多 60 秒失效；刷新通过原有 `client_credentials` 重新登录。登录失败不会缓存失败结果，下一次调用可重试。业务请求关闭自动重试与重定向，避免写接口重复执行。

`bip.logging.level` 支持 `NONE`、`BASIC`、`HEADERS`、`FULL`，在客户端创建时生效。还需使用方日志后端为 `cn.smallstrides.feign.spring.bip.http` 开启 `DEBUG`。`FULL` 打印脱敏后的地址、请求头、请求体和响应体；实际传输内容不受影响。不要在业务代码中直接输出登录响应或异常详情。

```sh
./gradlew :feign-spring-yongyou-bip:test :feign-spring-yongyou-bip:javadoc
```

测试使用临时 RSA 密钥和内存 HTTP 对端，不需要真实账号，也不会创建真实业务单据。覆盖全部 72 个方法的路由和账号分组，以及签名、加密、Token 并发刷新、完整响应、错误不重试、DTO 解码和日志脱敏。服务端业务字段约束仍需使用方在自己的测试环境验收。
