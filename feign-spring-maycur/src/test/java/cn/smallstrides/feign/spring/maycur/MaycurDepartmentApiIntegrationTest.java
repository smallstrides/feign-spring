package cn.smallstrides.feign.spring.maycur;

import static org.junit.Assert.*;

import cn.smallstrides.feign.spring.EnableFeignClients;
import cn.smallstrides.feign.spring.maycur.login.MaycurLoginApi;
import cn.smallstrides.feign.spring.maycur.organization.department.DepartmentApi;
import cn.smallstrides.feign.spring.maycur.organization.department.model.*;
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
public class MaycurDepartmentApiIntegrationTest {
  private HttpServer server;
  private AnnotationConfigApplicationContext context;
  private final ObjectMapper mapper = new ObjectMapper();
  private final AtomicInteger logins = new AtomicInteger();
  private final AtomicInteger calls = new AtomicInteger();
  private volatile String path;
  private volatile String method;
  private volatile JsonNode body;
  private volatile String token;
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

  /** Root queries preserve typed fields and open-ended language keys, without a request body. */
  @Test
  public void queriesRootWithSharedEnterpriseAuthentication() {
    DepartmentApi api = context.getBean(DepartmentApi.class);
    MaycurResponse<RootDepartment> response = api.root();
    api.root();
    assertEquals("GET", method);
    assertEquals("/api/openapi/org/root/department", path);
    assertTrue(body == null || body.isMissingNode());
    assertEquals("token-local", token);
    assertEquals(1, logins.get());
    assertEquals("root-local", response.getData().getBusinessCode());
    assertEquals("Future", response.getData().getI18nName().get("new-language"));
    assertEquals(Boolean.TRUE, response.getSuccess());
  }

  /** V1 uses an offset and keeps all department metadata, including nullable supervisors. */
  @Test
  public void searchesV1WithOffsetAndCompleteDepartmentFields() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"total\":3,\"offset\":2,\"pageSize\":1,\"hasNextPage\":false,\"list\":[{\"businessCode\":\"DEPT-local\",\"name\":\"Local\",\"nameZh\":\"Local\",\"nameEn\":\"Local\",\"managerEmployeeIds\":null,\"parentBizCode\":\"parent\",\"fullName\":[\"Root\",\"Local\"],\"fullNameEn\":[],\"enabled\":false,\"controlProperties\":[\"loan_dept_scene\"],\"i18nName\":{\"ja\":\"Local\"}}]}}";
    DepartmentSearchRequest request = new DepartmentSearchRequest();
    request.setOffset(2);
    request.setPageSize(1);
    request.setKeyword("local");
    MaycurResponse<DepartmentPage> response = context.getBean(DepartmentApi.class).search(request);
    assertEquals("POST", method);
    assertEquals("/api/openapi/org/department/search", path);
    assertEquals(2, body.path("offset").asInt());
    assertFalse(body.has("pageNo"));
    assertEquals(Integer.valueOf(3), response.getData().getTotal());
    DepartmentRecord record = response.getData().getList().get(0);
    assertEquals(Boolean.FALSE, record.getEnabled());
    assertNull(record.getManagerEmployeeIds());
    assertEquals("loan_dept_scene", record.getControlProperties().get(0));
    assertEquals(2, record.getFullName().size());
  }

  /** V2 has a page number, update bounds and dynamic custom fields rather than an offset. */
  @Test
  public void searchesV2WithUpdatedFieldsAndPageNumber() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"hasNextPage\":true,\"list\":[{\"businessCode\":\"DEPT\",\"updatedBy\":1700000000000,\"customObject\":{\"CF-local\":{\"nested\":[1,false]}}}]}}";
    DepartmentSearchV2Request request = new DepartmentSearchV2Request();
    request.setPageNo(2);
    request.setPageSize(1);
    request.setUpdateStartAt(1L);
    request.setUpdateEndAt(2L);
    MaycurResponse<DepartmentV2Page> response =
        context.getBean(DepartmentApi.class).searchV2(request);
    assertEquals("/api/openapi/org/department/search/v2", path);
    assertFalse(body.has("offset"));
    assertEquals(1L, body.path("updateStartAt").asLong());
    assertTrue(response.getData().getHasNextPage());
    assertEquals(Long.valueOf(1700000000000L), response.getData().getList().get(0).getUpdatedBy());
    assertFalse(
        response
            .getData()
            .getList()
            .get(0)
            .getCustomObject()
            .get("CF-local")
            .path("nested")
            .get(1)
            .asBoolean());
  }

  /** Child queries retain the example's boolean hasDepartments despite the table's string type. */
  @Test
  public void queriesFirstLevelChildren() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"departments\":[{\"bizCode\":\"child\",\"name\":\"Child\",\"hasDepartments\":true,\"userCount\":3,\"nameEn\":\"Child\",\"i18nName\":{\"ja\":\"Child\"}}]}}";
    DepartmentChildrenRequest request = new DepartmentChildrenRequest();
    request.setBizCode("parent");
    MaycurResponse<DepartmentChildren> response =
        context.getBean(DepartmentApi.class).children(request);
    assertEquals("/api/openapi/dept/child", path);
    assertEquals("parent", body.path("bizCode").asText());
    assertTrue(response.getData().getDepartments().get(0).getHasDepartments().isBoolean());
    assertEquals(Integer.valueOf(3), response.getData().getDepartments().get(0).getUserCount());
  }

  /**
   * Batch sync sends a top-level array and keeps explicit false, empty arrays and dynamic fields.
   */
  @Test
  public void savesDepartmentBatchAsArray() {
    result = "{\"code\":\"ACK\",\"success\":true,\"data\":null}";
    SaveDepartmentRequest request = new SaveDepartmentRequest();
    request.setBusinessCode("DEPT");
    request.setNewBusinessCode("DEPT-NEW");
    request.setName("Local");
    request.setEnabled(false);
    request.setIsCompany(false);
    request.setManagerEmployeeIds(Collections.emptyList());
    request.setUpdateCustomObject(true);
    request.setCustomObject(
        Collections.singletonMap("CF-local", mapper.createObjectNode().put("value", 1)));
    DepartmentVisibilityTarget target = new DepartmentVisibilityTarget();
    target.setType("STAFF");
    target.setBizCode("employee-local");
    request.setSpecifyDeptAndUsers(Collections.singletonList(target));
    assertNull(
        context.getBean(DepartmentApi.class).save(Collections.singletonList(request)).getData());
    assertEquals("POST", method);
    assertEquals("/api/openapi/org/department/batch", path);
    assertTrue(body.isArray());
    JsonNode item = body.get(0);
    assertFalse(item.path("isCompany").asBoolean());
    assertTrue(item.has("isCompany"));
    assertTrue(item.path("managerEmployeeIds").isEmpty());
    assertEquals("STAFF", item.path("specifyDeptAndUsers").get(0).path("type").asText());
    assertEquals(1, item.path("customObject").path("CF-local").path("value").asInt());
    assertFalse(item.has("parentBizCode"));
  }

  /** Delete uses a JSON array in a DELETE request, never query parameters or a wrapper object. */
  @Test
  public void deletesDepartmentBatchAsArray() {
    result = "{\"code\":\"ACK\",\"success\":true,\"data\":null}";
    DeleteDepartmentRequest item = new DeleteDepartmentRequest();
    item.setBusinessCode("DEPT");
    context.getBean(DepartmentApi.class).delete(Collections.singletonList(item));
    assertEquals("DELETE", method);
    assertEquals("/api/openapi/org/department/batch", path);
    assertTrue(body.isArray());
    assertEquals("DEPT", body.get(0).path("businessCode").asText());
  }

  /** Department categories have their own batch route and preserve literal include-child flags. */
  @Test
  public void savesDepartmentCategories() {
    result = "{\"code\":\"ACK\",\"success\":true,\"data\":null}";
    SaveDepartmentGroupRequest item = new SaveDepartmentGroupRequest();
    item.setBusinessCode("GROUP");
    item.setNameEn("Group");
    item.setDescription("");
    item.setIncludeChildDept("literal-flag");
    item.setDepartmentBusinessCodes(Collections.emptyList());
    context.getBean(DepartmentApi.class).saveGroups(Collections.singletonList(item));
    assertEquals("/api/openapi/org/department/group/batch", path);
    assertTrue(body.isArray());
    assertEquals("", body.get(0).path("description").asText());
    assertEquals("literal-flag", body.get(0).path("includeChildDept").asText());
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

  @EnableFeignClients(clients = {MaycurLoginApi.class, DepartmentApi.class})
  static class Clients {}
}
