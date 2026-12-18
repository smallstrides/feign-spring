# Maycur integration

Enterprise authentication, reimbursement import and completed-signing queries.
Java 8 bytecode; supported development JDKs: 8 and 17. Maintainer: smallstrides.

## Package structure

```text
cn.smallstrides.feign.spring.maycur
├── MaycurProperties / MaycurPropertiesDao
├── MaycurConfiguration / MaycurEnableCondition
├── MaycurAuthenticationToken / MaycurAuthenticationTokenStrategy
├── MaycurAuthRequestInterceptor / MaycurResponseDecoder / MaycurException
├── MaycurLoginFeignConfiguration / MaycurLoggingConfiguration / MaycurSlf4jLogger
├── login
│   └── MaycurLoginApi
├── reimburse
│   ├── ReimburseImportApi
│   └── model: ReimburseImportRequest, ReimburseImportResponse and nested payload types
└── sign
    ├── SmartSignQueryApi
    └── model: SmartSignQueryRequest, SmartSignQueryResponse, SmartSignPage, SmartSignRecord
```

Shared authentication contracts remain in the core library's authentication package.
Each business domain keeps request and response types together in its model package.
The Maycur demo module has been removed; the library tests remain local and isolated.

## Application integration

Depend on `project(':feign-spring-maycur')` inside this multi-module build. The calling
application registers the API proxies and provides a stable credential bean:

```java
import cn.smallstrides.feign.spring.EnableFeignClients;
import cn.smallstrides.feign.spring.maycur.MaycurProperties;
import cn.smallstrides.feign.spring.maycur.login.MaycurLoginApi;
import cn.smallstrides.feign.spring.maycur.reimburse.ReimburseImportApi;
import cn.smallstrides.feign.spring.maycur.sign.SmartSignQueryApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
@EnableFeignClients(clients = {
    MaycurLoginApi.class, ReimburseImportApi.class, SmartSignQueryApi.class
})
class MaycurIntegrationConfiguration {
  @Bean
  MaycurProperties maycurProperties(Environment environment) {
    String code = environment.getRequiredProperty("maycur.app-code");
    String secret = environment.getRequiredProperty("maycur.app-secret");
    return new MaycurProperties() {
      public String configNo() { return "expense-account-production"; }
      public String appCode() { return code; }
      public String appSecret() { return secret; }
    };
  }
}
```

Set `maycur.enable=true` and `maycur.base-url` in the application's environment.
The base URL is the HTTPS origin supplied by Maycur, without `/api/openapi`; endpoint
mappings already include that prefix. Credentials may come from environment variables,
a secret manager or application storage; the library does not own that storage.
MaycurPropertiesDao is an optional lookup contract, following the Alibaba Cloud module.

Inject the business interfaces directly; there is no additional client facade or
manual proxy construction. Import and query APIs share the maycur-business context
and cached account token, with separate bean qualifiers. Keep account configuration
stable; applications supporting multiple accounts must define isolated client contexts.

## Enterprise authentication

[Official reference](https://openapi-ng.maycur.com/develop-guide/api-login.html).
Login uses POST /api/openapi/auth/login with appCode, a millisecond timestamp and a
lowercase SHA-256 secret computed from appSecret:appCode:timestamp. The same captured
timestamp is signed and transmitted. Both entCode and tokenId go in business headers.

The login proxy comes from the application container and has a separate configuration
that excludes inherited request interceptors. Strategy and token-manager beans are
injected into the business interceptor. Clock.systemUTC() is used without a Clock bean;
tests pass a controlled clock directly to the strategy. The core
DefaultAuthenticationTokenManager performs DCL caching. Tokens are reused for 29 minutes,
ahead of the documented 30-minute lifetime. Refresh performs a new login. Frequent
login may lead to a one-hour block. Login parsing supports flat credentials or a data
envelope, accepts ACK/200 when a code is present, and rejects missing credentials.

## Reimbursement import

[Official reference](https://openapi-ng.maycur.com/forms/reimburse/reimburseImport.html).
Inject reimburse.ReimburseImportApi and pass a reimburse.model.ReimburseImportRequest.
The request includes the documented root fields and linked payment, contract, travel,
payable and deduction models; customObject stays dynamic. Null fields are omitted,
explicit false values are retained and monetary values use BigDecimal.

Successful ACK/success responses return the form code. NACK raises MaycurException
with a defensive copy of the original business envelope, including validation rules.
The module checks conflicting root payerAccount and collectionSchedule locally;
tenant-specific validation remains server-side. Submitted imports require existing
expense codes; expense import is outside this module. Staging still creates a real
draft, while submission may trigger approval. Callers enforce the enterprise-wide
one-call-per-second limit across threads and application instances.

The reference has inconsistent wire types: root travelPartnerInfo, associatedForm.isMine,
travel range dates and collection amountRatio preserve their supplied representation
through Object fields. Typed participant helpers are available. The participant model
uses idInfo from the field table rather than idName from its example. Confirm these
ambiguous fields with the tenant. AttachmentInput supports URL and fileKey custom entries.

## Completed signing query

[Official reference](https://openapi-ng.maycur.com/sign/smartSignQuery.html).
After injecting sign.SmartSignQueryApi, invoke it with the request from sign.model:

```java
SmartSignQueryRequest request = new SmartSignQueryRequest();
request.setCompleteStartTime(1778000000000L);
request.setCompleteEndTime(1778374832400L);
request.setStart(0);
request.setLength(100);
SmartSignQueryResponse response = smartSignQueryApi.queryCompleted(request);
```

The API sends flat JSON to POST /api/openapi/sign/query/completed. Bounds are paired
milliseconds, serialized as strings matching the example. The server expands them to
whole local days. Negative offsets, invalid ranges and page lengths outside 1..100
fail before HTTP. Pagination is explicit through data.hasNextPage; no automatic page
traversal occurs. Record time fields remain JsonNode because the reference mixes date
strings and timestamps. No timezone is inferred. Query ACK does not require the success
flag used by reimbursement import.

## Logging and failure handling

Set maycur.logging.level to NONE (default), BASIC, HEADERS or FULL. Also enable DEBUG
for the SLF4J category cn.smallstrides.feign.spring.maycur.http. The application owns
the logging backend. Both login and business proxies use this setting, resolved when
proxies are built. FULL logs JSON bodies, with secret, tokenId, refreshTokenId and
other credentials masked only in log copies. Business fields remain visible;
non-JSON log bodies are omitted. Real request/response bytes remain unchanged.

No requests are automatically retried; credential rejection never replays a business
operation. Connection/read timeouts are 10/30 seconds and redirects are disabled.
Check document state before manually repeating an uncertain import.

LOGIN_HTTP_401 identifies login rejection; HTTP_401 identifies business rejection.
JSON business responses are decoded independently of Content-Type because the query
service can label JSON as text/plain. INVALID_JSON_RESPONSE denotes malformed JSON,
RESPONSE_READ_ERROR denotes a read failure and INVALID_RESPONSE denotes invalid model
content. Error messages omit raw payloads; business details may contain personal data.
Do not log credentials or raw exception details automatically.

## Verification

```sh
./gradlew :feign-spring-maycur:build :feign-spring-maycur:javadoc
```

MaycurApiIntegrationTest uses synthetic accounts, loopback HTTP and controlled clocks.
It covers signing, container proxies, login isolation, caching, expiry, concurrency,
query pagination, nested import payloads, errors, log redaction, nonstandard media
headers and large FULL-logged responses. Builds do not call the live service.

## Full-contract census

The [contract audit report](contract-audit/report.md) inventories the public Maycur
documentation before wider implementation. Its operation and field ledgers include
source hashes, unresolved types and independent discovery reconciliation. This is
an initial baseline, not a claim that all documented interfaces are implemented.
The tooling is outside src/ and is not packaged into library artifacts.

## Third-party platform catalog

Register thirdparty.ThirdPartyPlatformApi together with login.MaycurLoginApi and
inject the API directly. listPlatforms() performs GET /api/openapi/platform/list
with enterprise authentication and no body or query parameters. The typed response
in thirdparty.model retains code, message, messageCode, errorCode, success and data
(code/name records), covering both the source table and example. This is not the
separate platform-level authentication family. The interface shares cached enterprise
credentials with the existing business APIs.

## Platform authentication and form subtype query

Platform APIs use a separate account and service origin. Register
`platform.login.MaycurPlatformLoginApi` and
`platform.formsubtype.PlatformFormSubTypeApi` with `@EnableFeignClients` and inject
the business interface directly. Provide a `MaycurPlatformProperties` bean with
`configNo()`, `platformCode()` and `platformSecret()` sourced from application
configuration. Set `maycur.platform.enable=true` and `maycur.platform.base-url` to
the platform service origin, without an API path. Enterprise settings are independent.

`PlatformFormSubTypeRequest` contains `entCode`, `employeeId` (employee job number),
optional `formType`, `pageNo` and `pageSize`. The enterprise scope comes from the
request, never from the platform account code. Responses retain pagination and all
seven documented form subtype fields. Pagination remains explicit. The documented
rate limit is 10 calls per second per enterprise; applications coordinate that limit.

Platform authorization signs `platformSecret:platformCode:timestamp` with SHA-256
and sends snake-case credential fields. Numeric `response_code=0` means successful
authorization; the business query uses its own ACK/NACK envelope. Authorization
and business requests are never retried automatically. The platform and enterprise
contexts have separate credential caches even when their configuration IDs match.

The platform documentation does not specify a fixed token lifetime or refresh route.
For a JWT access token, its returned `exp` is a cache scheduling hint, not local
signature verification. For an opaque token, override `accessTokenLifetime()` with
the actual lifetime confirmed for the account; the default is null and missing expiry
fails explicitly. When both exist, the earlier boundary applies. Cached tokens expire
one minute early and refresh through authorization. No undocumented refresh route
or fixed token lifetime is assumed.

The linked authorization table names a credential `response_message`, while its
examples use `refresh_token`. `PlatformCredentials` preserves both separately as
`legacyResponseMessage` and `refreshToken`; neither is used to invent refresh behavior.
Signature, access/refresh tokens and the ambiguous nested credential are masked in logs.
Platform APIs share the module logging setting `maycur.logging.level`.

Inbound callback reception is outside the library scope. See [scope decisions](contract-audit/scope-decisions.json).

## Organization APIs

All organization interfaces below use `MaycurConfiguration`, the existing enterprise
login proxy and the same `maycur-business` context. Register the chosen interfaces
and `MaycurLoginApi` with `@EnableFeignClients`, then inject the interfaces directly.
There is no organization-specific authentication strategy or client facade.

| Interface | Operations | Models |
| --- | ---: | --- |
| `organization.department.DepartmentApi` | 7 | `organization.department.model` |
| `organization.employee.EmployeeApi` | 12 | `organization.employee.model` |
| `organization.usergroup.UserGroupApi` | 11 | `organization.usergroup.model` |
| `organization.position.PositionApi` | 3 | `organization.position.model` |
| `organization.grade.GradeApi` | 3 | `organization.grade.model` |
| `organization.role.RoleApi` | 2 | `organization.role.model` |

The APIs return `MaycurResponse<T>` with concrete, operation-specific payload types.
ACK responses retain optional metadata and typed payloads. NACK or explicit failure
raises `MaycurException` with the original structured envelope, including per-item
failures; the exception message contains only the result code. Batch success may have
null data. State-changing requests are never automatically retried. Applications
coordinate the documented 10 requests/second limits; no hidden pagination, batching,
status changes or rate-limiter storage is introduced by these interfaces.

```java
DepartmentSearchV2Request request = new DepartmentSearchV2Request();
request.setPageNo(1);
request.setPageSize(50);
MaycurResponse<DepartmentV2Page> response = departmentApi.searchV2(request);

EmployeeDetailsRequest employeeRequest = new EmployeeDetailsRequest();
employeeRequest.setEmployeeIds(Collections.singletonList("your-employee-id"));
employeeRequest.setDetailedAccountInfo(false);
MaycurResponse<List<EmployeeDetail>> employees = employeeApi.details(employeeRequest);
```

Use models from each interface's colocated `model` package. Offset-based and
page-number-based queries have separate request/page types. Department and employee
batch synchronization/deletion send top-level arrays, whereas user groups, positions,
grades and membership changes use their documented object wrappers. Explicit false,
empty strings, empty arrays and null have distinct server-side update meanings and
are preserved. Null request fields are omitted.

Department/employee `i18nName` is a language-code map. `customObject` is a dynamic map
whose values retain complete JSON structures; no fixed configuration-specific field
names are generated. These dynamic schemas are intentional, rather than generic
fallbacks for otherwise documented response objects.

See [organization contract notes](contract-audit/organization-contract-notes.md)
for table/example differences, endpoint-specific limits, source hashes and evidence.
Local protocol tests use synthetic values only; source coverage is not live service
verification. The full integration remains incomplete beyond the reviewed operations.

## Company, account and foundation APIs

These interfaces reuse the existing enterprise login and `maycur-business` context.
Register the desired interfaces and `MaycurLoginApi` with `@EnableFeignClients`, then
inject them directly. Their request/response models are colocated under `model`.

| Interface | Operations | Purpose |
| --- | ---: | --- |
| `legalentity.LegalEntityApi` | 8 | Company titles, auxiliaries, visibility and default payment accounts |
| `account.AccountApi` | 4 | Enterprise/personal account import, lookup and deletion |
| `accountbook.AccountBookApi` | 3 | Expense/deposit ledger lookup and deposit voucher updates |
| `exchangerate.ExchangeRateApi` | 2 | Exact-decimal exchange-rate import and lookup |
| `location.LocationApi` | 1 | Service-provided full-code address hierarchies |
| `tax.TaxManagementApi` | 2 | Transactional tax synchronization and paginated lookup |
| `cost.CostApi` | 4 | Dimensions, dimension details, holidays and expense standards |
| `credit.CreditApi` | 2 | Employee credit adjustment and detail lookup |

```java
RateQuery pair = new RateQuery();
pair.setFrom("USD");
pair.setTo("CNY");
pair.setEffectiveDate(yourTimestampMillis);
RateQueryRequest request = new RateQueryRequest();
request.setData(pair);
MaycurResponse<List<ExchangeRate>> response = exchangeRateApi.query(request);
```

Use `exchangerate.model` for these models. Money, exchange rates and credit scores use
`BigDecimal`; the decoder preserves decimal precision before constructing typed models.
Request wrappers follow each source exactly: address lookup is a naked string array,
rate lookup has a `data` object, rate import has a `data` array, and personal account
import has an array of employee/account-list objects.

An ACK envelope does not establish that every rate/account row succeeded. Inspect
rate import failure rows, enterprise account result codes, personal import
`hasErrorMsg`/`errorMsgDetail`, and voucher `successData`/`errorData`. These values are
retained. NACK envelopes raise `MaycurException` with original structured details.
Tax and credit ACK responses may omit `success`; no invented mandatory flag is added.
No mutation is automatically retried and no request is split into hidden batches.

Personal account fields retain their exact case, including `CCI`, `bankID`, `CUITNo`,
`CBUNo`, `DNI_PASSPORT`, `IFSC`, `BSBNumber`, `RNN` and `EDRPOU`. Do not replace them with
inferred naming conventions. Preserve optional fields versus explicit false, empty
strings, empty arrays and clearing values as required by the server's update semantics.

See [foundation contract notes](contract-audit/foundation-contract-notes.md) for
partial-success behavior, linked schemas, unresolved source types and endpoint-specific
constraints. The corporate unsettled verification query remains in the inventory
pending authentication clarification; it is not silently exposed with a guessed token
header or a new authentication strategy. Other interfaces are unaffected by that gap.
