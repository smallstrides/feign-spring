# 用友 BIP

本模块迁移原项目五个 BIP Service 的全部 **70 个业务方法、67 条不同路径**，另提供四组独立的登录代理。范围是原项目已实现的接口，不代表用友平台的全部开放接口。

直接从 Spring 容器注入 API；认证复用框架的 `DefaultAuthenticationTokenManager`。库不创建业务门面，不访问数据库，不发送通知，也不改变调用方传入的日期或逐项处理结果。

## 接口分组

| 包 / API | 方法数 | 配置组 |
| --- | ---: | --- |
| `basedata.BaseDataApi` | 8 | `base-data` |
| `bill.BillApi` | 32 | `bill` |
| `bill.BillBaseDataApi` | 9 | `base-data` |
| `masterdata.MasterDataApi` | 12 | `base-data` |
| `payment.PaymentApi` | 1 | `payment` |
| `custom.boh.BohApi` | 1 | `base-data` |
| `custom.invoice.InvoiceApi` | 2 | `base-data` |
| `custom.srm.SrmApi` | 5 | `srm` |

完整方法和路径见 [迁移清单](contract-audit/operations.csv)。每组共享一个子容器及 Token 管理器；组之间即使配置编号相同，也不会复用 Token。配置编号必须稳定地对应一份账号配置，运行中切换账号请使用新的编号或重建客户端上下文。

`custom.invoice`、`custom.srm` 来自原企业接口集成；`custom.boh` 保留原项目 BOH 业务约定。这里的分包是集成边界，不代表已确认每条服务器路径都属于非标准接口。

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
private BaseDataApi baseDataApi;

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
  return baseDataApi.querySupplier(request);
}
```

`BipRequest<T>` 对应 `{"ufinterface":{"sender":"default","data":...,"pageInfo":...}}`。主数据写入使用 `BipRequestEnvelope<T>`，只包装 `ufinterface`；`custCreateSupplier` 保持原来的直接请求体。批量单据请求使用 `BipDataRequest<T>`。成本价查询可调用 `BillBaseDataApi.queryAllCostPrices(filters)` 保留原有全量分页，也可以通过原始方法显式传入分页。具体签名以各 API 方法为准，分页不会自动添加到原来未发送分页的接口。

返回完整 `BipResponse<T>`，包括 `success`、`code`、`message`、`data`、`errorStack` 和 `pageInfo`。外层失败或 HTTP 错误抛出 `BipException`；通过 `getCode()` 与 `getDetails()` 获取诊断信息。外层成功时，库保留每一条失败记录，不替调用方判断整批成功与否，也不触发补偿或通知。

原源码两处 `pk_country` 同时绑定字符串和对象，无法可靠解码。本模块将其合并为 `JsonNode`，保留实际形状。原来没有明确返回类型的接口使用 `JsonNode`。原有响应推送元数据保留为无业务依赖的 `BipResponseMetadata`，不会自动填充。

## 认证、日志与测试

保留原登录协议、RSA OAEP 参数、117 字节分段和盐化签名算法。Token 使用服务端 `expires_in`，提前最多 60 秒失效；刷新通过原有 `client_credentials` 重新登录。登录失败不会缓存失败结果，下一次调用可重试。业务请求关闭自动重试与重定向，避免写接口重复执行。

`bip.logging.level` 支持 `NONE`、`BASIC`、`HEADERS`、`FULL`，在客户端创建时生效。还需使用方日志后端为 `cn.smallstrides.feign.spring.bip.http` 开启 `DEBUG`。`FULL` 打印脱敏后的地址、请求头、请求体和响应体；实际传输内容不受影响。不要在业务代码中直接输出登录响应或异常详情。

```sh
./gradlew :feign-spring-yongyou-bip:test :feign-spring-yongyou-bip:javadoc
```

测试使用临时 RSA 密钥和内存 HTTP 对端，不需要真实账号，也不会创建真实业务单据。覆盖全部 70 个方法的路由和账号分组，以及签名、加密、Token 并发刷新、完整响应、错误不重试、DTO 解码和日志脱敏。服务端业务字段约束仍需使用方在自己的测试环境验收。
