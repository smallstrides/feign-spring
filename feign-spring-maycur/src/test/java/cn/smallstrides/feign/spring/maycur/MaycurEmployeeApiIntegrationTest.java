package cn.smallstrides.feign.spring.maycur;

import static org.junit.Assert.*;

import cn.smallstrides.feign.spring.EnableFeignClients;
import cn.smallstrides.feign.spring.maycur.login.MaycurLoginApi;
import cn.smallstrides.feign.spring.maycur.organization.employee.EmployeeApi;
import cn.smallstrides.feign.spring.maycur.organization.employee.model.*;
import com.fasterxml.jackson.databind.*;
import com.sun.net.httpserver.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.MapPropertySource;

/**
 * Verifies department wire contracts through the public container-created APIs.
 *
 * @author smallstrides
 */
public class MaycurEmployeeApiIntegrationTest {
  private HttpServer server;
  private AnnotationConfigApplicationContext context;
  private final ObjectMapper mapper = new ObjectMapper();
  private final AtomicInteger logins = new AtomicInteger();
  private final AtomicInteger calls = new AtomicInteger();
  private volatile String path;
  private volatile String method;
  private volatile JsonNode body;
  private volatile String token;
  private volatile String query;
  private volatile String result =
      "{\"code\":\"ACK\",\"success\":true,\"errorCode\":null,\"message\":\"ok\",\"data\":{\"businessCode\":\"root-local\",\"name\":\"Root\",\"nameZh\":\"Local"
          + " root\",\"nameEn\":\"Root\",\"i18nName\":{\"ja\":\"Local\",\"new-language\":\"Future\"}}}";
  private volatile int status = 200;

  /** Creates a synthetic enterprise endpoint without contacting the live service. */
  @Before
  public void start() throws Exception {
    server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    server.createContext(
        "/api/openapi/auth/login",
        e -> {
          logins.incrementAndGet();
          reply(
              e,
              200,
              "{\"code\":\"ACK\",\"data\":{\"entCode\":\"enterprise-local\",\"tokenId\":\"token-local\"}}");
        });
    server.createContext(
        "/",
        e -> {
          calls.incrementAndGet();
          path = e.getRequestURI().getPath();
          query = e.getRequestURI().getRawQuery();
          method = e.getRequestMethod();
          body = mapper.readTree(e.getRequestBody());
          token = e.getRequestHeaders().getFirst("tokenId");
          reply(e, status, result);
        });
    server.start();
    context = new AnnotationConfigApplicationContext();
    Map<String, Object> settings = new HashMap<>();
    settings.put("maycur.enable", true);
    settings.put("maycur.base-url", "http://127.0.0.1:" + server.getAddress().getPort());
    context
        .getEnvironment()
        .getPropertySources()
        .addFirst(new MapPropertySource("department-test", settings));
    context.registerBean(
        MaycurProperties.class,
        () ->
            new MaycurProperties() {
              public String configNo() {
                return "enterprise-local";
              }

              public String appCode() {
                return "app-local";
              }

              public String appSecret() {
                return "secret-local";
              }
            });
    context.register(Clients.class);
    context.refresh();
  }

  /** Releases the scoped proxies and loopback endpoint. */
  @After
  public void stop() {
    if (context != null) context.close();
    if (server != null) server.stop(0);
  }

  /**
   * Full employee sync keeps typed nested objects, explicit false and newer endpoint-only fields.
   */
  @Test
  public void synchronizesEmployeesWithCompleteNestedFields() {
    result = "{\"code\":\"ACK\",\"success\":true,\"data\":null}";
    SaveEmployeeRequest item = new SaveEmployeeRequest();
    item.setEmployeeId("EMP");
    item.setEmployeeName("Employee");
    item.setAllowEmailAndPhoneBeNull(true);
    item.setFillOptionDefault(false);
    item.setUpdateCustomObject(false);
    item.setExpectedResignationDate("2030-01-01");
    item.setI18nName(Collections.singletonMap("new-language", "Local name"));
    EmployeeDepartment department = new EmployeeDepartment();
    department.setBusinessCode("DEPT");
    department.setDefaultDepartment(false);
    department.setSupervisorEmployeeId("SUP");
    department.setPositionBizCode("POS");
    item.setDepartments(Collections.singletonList(department));
    EmployeeIdentityDocument id = new EmployeeIdentityDocument();
    id.setIdType("OTHER");
    id.setIdNumber("synthetic-id");
    item.setIdInfo(Collections.singletonList(id));
    EmployeeEnglishName name = new EmployeeEnglishName();
    name.setFirstName("Synthetic");
    name.setLastName("Employee");
    item.setEnName(name);
    context.getBean(EmployeeApi.class).save(Collections.singletonList(item));
    assertEquals("POST", method);
    assertEquals("/api/openapi/employee/batch", path);
    assertTrue(body.isArray());
    JsonNode sent = body.get(0);
    assertTrue(sent.has("fillOptionDefault"));
    assertFalse(sent.path("fillOptionDefault").asBoolean());
    assertEquals("2030-01-01", sent.path("expectedResignationDate").asText());
    assertTrue(sent.path("idInfo").isArray());
    assertEquals("SUP", sent.path("departments").get(0).path("supervisorEmployeeId").asText());
    assertEquals("Local name", sent.path("i18nName").path("new-language").asText());
    assertFalse(sent.has("phoneNo"));
  }

  /** Partial sync and DingTalk sync keep their own routes and endpoint-specific field sets. */
  @Test
  public void synchronizesPartialAndDingTalkRecords() {
    result = "{\"code\":\"ACK\",\"data\":null}";
    EmployeeApi api = context.getBean(EmployeeApi.class);
    UpdateEmployeeRequest partial = new UpdateEmployeeRequest();
    partial.setEmployeeId("EMP");
    partial.setDepartments(Collections.emptyList());
    partial.setEmployeeName("");
    api.update(Collections.singletonList(partial));
    assertEquals("/api/openapi/employee/part/batch", path);
    assertTrue(body.isArray());
    assertTrue(body.get(0).path("departments").isEmpty());
    assertEquals("", body.get(0).path("employeeName").asText());
    DingTalkEmployeeRequest dingTalk = new DingTalkEmployeeRequest();
    dingTalk.setEmployeeId("EMP");
    dingTalk.setExpectedResignationDate("2030-01-01");
    dingTalk.setUpdateCustomObject(false);
    api.saveDingTalk(Collections.singletonList(dingTalk));
    assertEquals("/api/openapi/employee/dingTalk/batch", path);
    assertTrue(body.get(0).has("updateCustomObject"));
    assertFalse(body.get(0).has("employeeName"));
    assertEquals(1, logins.get());
  }

  /** Batch resignation is a DELETE with an identifier array and no extra wrapper. */
  @Test
  public void resignsEmployeesByIdentifierArray() {
    result = "{\"code\":\"ACK\",\"data\":null}";
    EmployeeIdentifier id = new EmployeeIdentifier();
    id.setEmployeeId("EMP");
    context.getBean(EmployeeApi.class).resign(Collections.singletonList(id));
    assertEquals("DELETE", method);
    assertEquals("/api/openapi/employee/batch", path);
    assertTrue(body.isArray());
    assertEquals("EMP", body.get(0).path("employeeId").asText());
  }

  /** Detail responses accept the sample's singleton document while retaining all payment fields. */
  @Test
  public void decodesDetailedAccountsAndBothDocumentShapes() {
    result =
        "{\"code\":\"ACK\",\"data\":[{\"employeeId\":\"EMP\",\"idInfo\":{\"idType\":\"OTHER\",\"idNumber\":\"synthetic-id\"},\"residences\":[{\"placeCode\":\"synthetic-place\",\"includeChildPlace\":true}],\"accounts\":[{\"bankAcctName\":\"Synthetic"
            + " Account\",\"bankAcctNumber\":\"synthetic-number\",\"paymentType\":\"BANK\",\"defaultAccount\":false,\"accountType\":\"sample-only\",\"persoanal\":false,\"certificationTypeCode\":\"OTHER\",\"accountBizCode\":\"ACCOUNT\",\"iban\":\"synthetic-iban\",\"swiftCode\":\"synthetic-swift\",\"acceptCcyDetail\":[\"CNY\"]}]}]}";
    EmployeeDetailsRequest request = new EmployeeDetailsRequest();
    request.setEmployeeIds(Collections.singletonList("EMP"));
    request.setDetailedAccountInfo(true);
    EmployeeApi api = context.getBean(EmployeeApi.class);
    EmployeeDetail employee = api.details(request).getData().get(0);
    assertEquals("/api/openapi/employee/details", path);
    assertTrue(body.path("detailedAccountInfo").asBoolean());
    assertEquals("OTHER", employee.getIdInfo().get(0).getIdType());
    assertTrue(employee.getResidences().get(0).getIncludeChildPlace());
    EmployeeAccount account = employee.getAccounts().get(0);
    assertEquals("synthetic-iban", account.getIban());
    assertEquals(Boolean.FALSE, account.getPersoanal());
    assertEquals("ACCOUNT", account.getAccountBizCode());
    assertEquals("sample-only", account.getAccountType());
    assertEquals("CNY", account.getAcceptCcyDetail().get(0));
    result =
        "{\"code\":\"ACK\",\"data\":[{\"employeeId\":\"EMP\",\"idInfo\":[{\"idType\":\"OTHER\",\"idNumber\":\"synthetic-id\"}]}]}";
    assertEquals(
        "synthetic-id", api.details(request).getData().get(0).getIdInfo().get(0).getIdNumber());
  }

  /** V1 employee list includes page metadata that exists only in the response example. */
  @Test
  public void queriesLegacyEmployeePage() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"total\":1,\"offset\":0,\"pageSize\":10,\"hasNextPage\":false,\"list\":[{\"employeeId\":\"EMP\",\"employeeName\":\"Employee\",\"email\":\"synthetic@example.invalid\",\"phoneNo\":\"synthetic-phone\",\"status\":\"ENABLE\"}]}}";
    EmployeeListRequest request = new EmployeeListRequest();
    request.setOffset(0);
    request.setPageSize(10);
    request.setUpdateTime(1L);
    EmployeePage page = context.getBean(EmployeeApi.class).list(request).getData();
    assertEquals("/api/openapi/employee/basic/information", path);
    assertFalse(body.has("pageNo"));
    assertEquals(Integer.valueOf(1), page.getTotal());
    assertFalse(page.getHasNextPage());
    assertEquals("ENABLE", page.getList().get(0).getStatus());
  }

  /** V2 keeps updatedBy as the documented timestamp and preserves arbitrary language names. */
  @Test
  public void queriesV2EmployeeUpdateTimestamps() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"hasNextPage\":true,\"list\":[{\"employeeId\":\"EMP\",\"updatedBy\":1700000000000,\"i18nName\":{\"new-language\":\"Local\"}}]}}";
    EmployeeListV2Request request = new EmployeeListV2Request();
    request.setPageNo(1);
    EmployeeV2Page page = context.getBean(EmployeeApi.class).listV2(request).getData();
    assertEquals("/api/openapi/employee/basic/information/v2", path);
    assertEquals(1, body.path("pageNo").asInt());
    assertTrue(page.getHasNextPage());
    assertEquals(Long.valueOf(1700000000000L), page.getList().get(0).getUpdatedBy());
    assertEquals("Local", page.getList().get(0).getI18nName().get("new-language"));
  }

  /** Department-tree employee queries retain all returned memberships. */
  @Test
  public void queriesEmployeesInDepartmentTree() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"hasNextPage\":false,\"list\":[{\"employeeId\":\"EMP\",\"status\":\"DISABLE\",\"departmentBizCodes\":[\"PARENT\",\"CHILD\"]}]}}";
    EmployeesByDepartmentRequest request = new EmployeesByDepartmentRequest();
    request.setDepartmentBizCode("PARENT");
    DepartmentEmployeePage page =
        context.getBean(EmployeeApi.class).byDepartment(request).getData();
    assertEquals("/api/openapi/employee/basic/queryByDepartmentCode", path);
    assertEquals("PARENT", body.path("departmentBizCode").asText());
    assertEquals(2, page.getList().get(0).getDepartmentBizCodes().size());
  }

  /** Employee department lookup uses an array body and returns a distinct string fullName. */
  @Test
  public void queriesEmployeeDepartmentDetails() {
    result =
        "{\"code\":\"ACK\",\"data\":[{\"businessCode\":\"DEPT\",\"code\":\"INTERNAL\",\"name\":\"Local\",\"heirCode\":\"PARENT\",\"fullName\":\"Root/Local\",\"nameEn\":\"Local\",\"i18nName\":{\"ja\":\"Local\"}}]}";
    EmployeeIdentifier employee = new EmployeeIdentifier();
    employee.setEmployeeId("EMP");
    EmployeeDepartmentDetail department =
        context
            .getBean(EmployeeApi.class)
            .departments(Collections.singletonList(employee))
            .getData()
            .get(0);
    assertEquals("/api/openapi/employee/dept", path);
    assertTrue(body.isArray());
    assertEquals("Root/Local", department.getFullName());
    assertEquals("PARENT", department.getHeirCode());
  }

  /** Membership removal has a departmentChangeInfos wrapper and explicit replacement codes. */
  @Test
  public void changesEmployeeDepartmentMemberships() {
    result = "{\"code\":\"ACK\",\"data\":null}";
    EmployeeDepartmentChange item = new EmployeeDepartmentChange();
    item.setEmployeeId("EMP");
    item.setRemoveFromDepartmentBizCodes(Collections.singletonList("OLD"));
    item.setAddIntoDepartmentBizCodes(Collections.singletonList("NEW"));
    ChangeEmployeeDepartmentsRequest request = new ChangeEmployeeDepartmentsRequest();
    request.setDepartmentChangeInfos(Collections.singletonList(item));
    context.getBean(EmployeeApi.class).changeDepartments(request);
    assertEquals("/api/openapi/employee/changeDepartments/batch", path);
    assertTrue(body.isObject());
    assertEquals(
        "NEW",
        body.path("departmentChangeInfos")
            .get(0)
            .path("addIntoDepartmentBizCodes")
            .get(0)
            .asText());
  }

  /** ID mapping combines a URL selector with a JSON body and retains sample-only metadata. */
  @Test
  public void mapsDingTalkAndEmployeeIds() {
    result =
        "{\"code\":\"ACK\",\"data\":[{\"employeeId\":\"EMP\",\"userId\":\"DING\"}],\"args\":null,\"linkDetail\":true,\"nonBizError\":false}";
    EmployeeIdMappingRequest request = new EmployeeIdMappingRequest();
    request.setIds(Collections.singletonList("DING"));
    EmployeeApi api = context.getBean(EmployeeApi.class);
    MaycurResponse<List<EmployeeIdMapping>> response = api.mapIds("userId", request);
    assertEquals("/api/openapi/employee/search/user/ids", path);
    assertEquals("idType=userId", query);
    assertEquals("DING", body.path("ids").get(0).asText());
    assertEquals("EMP", response.getData().get(0).getEmployeeId());
    assertEquals(Boolean.TRUE, response.getLinkDetail());
    assertEquals(Boolean.FALSE, response.getNonBizError());
    api.mapIds(null, request);
    assertNull(query);
  }

  /** Resignation delegation keeps its literal local-time string and response code object. */
  @Test
  public void authorizesResignationDelegation() {
    result = "{\"code\":\"ACK\",\"data\":{\"code\":\"AUTH-local\"}}";
    ResignationDelegationRequest request = new ResignationDelegationRequest();
    request.setCode("AUTH-local");
    request.setExpireDate("2030-01-01 12:30:00");
    DelegationEmployee from = new DelegationEmployee();
    from.setEmployeeId("FROM");
    from.setEmployeeName("Former employee");
    DelegationEmployee to = new DelegationEmployee();
    to.setEmployeeId("TO");
    request.setDelegatorUser(from);
    request.setDelegateeUser(to);
    ResignationDelegationResult response =
        context.getBean(EmployeeApi.class).authorizeResignation(request).getData();
    assertEquals("/api/openapi/auth/resign", path);
    assertEquals("2030-01-01 12:30:00", body.path("expireDate").asText());
    assertEquals("TO", body.path("delegateeUser").path("employeeId").asText());
    assertEquals("AUTH-local", response.getCode());
  }

  /** Batch failures retain item details and perform only one state-changing request. */
  @Test
  public void preservesEmployeeBatchFailureDetails() {
    result =
        "{\"code\":\"NACK\",\"success\":false,\"data\":{\"errorData\":[{\"key\":\"EMP\",\"errorCode\":\"INVALID\",\"errorMessage\":\"invalid"
            + " employee\"}]}}";
    SaveEmployeeRequest item = new SaveEmployeeRequest();
    item.setEmployeeId("EMP");
    MaycurException error =
        assertThrows(
            MaycurException.class,
            () -> context.getBean(EmployeeApi.class).save(Collections.singletonList(item)));
    assertEquals("NACK", error.getCode());
    assertEquals(
        "invalid employee",
        error.getDetails().path("data").path("errorData").get(0).path("errorMessage").asText());
    assertEquals(1, calls.get());
  }

  /** Sends synthetic JSON; production media types may be inconsistent. */
  private static void reply(HttpExchange exchange, int status, String text)
      throws java.io.IOException {
    byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
    exchange
        .getResponseHeaders()
        .set(
            "Content-Type",
            exchange.getRequestURI().getPath().endsWith("/auth/login")
                ? "application/json"
                : "text/plain;charset=UTF-8");
    exchange.sendResponseHeaders(status, bytes.length);
    exchange.getResponseBody().write(bytes);
    exchange.close();
  }

  @EnableFeignClients(clients = {MaycurLoginApi.class, EmployeeApi.class})
  static class Clients {}
}
