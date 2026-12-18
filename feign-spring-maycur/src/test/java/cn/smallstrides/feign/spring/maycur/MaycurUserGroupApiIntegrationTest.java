package cn.smallstrides.feign.spring.maycur;

import static org.junit.Assert.*;

import cn.smallstrides.feign.spring.EnableFeignClients;
import cn.smallstrides.feign.spring.maycur.login.MaycurLoginApi;
import cn.smallstrides.feign.spring.maycur.organization.grade.GradeApi;
import cn.smallstrides.feign.spring.maycur.organization.grade.model.*;
import cn.smallstrides.feign.spring.maycur.organization.position.PositionApi;
import cn.smallstrides.feign.spring.maycur.organization.position.model.*;
import cn.smallstrides.feign.spring.maycur.organization.role.RoleApi;
import cn.smallstrides.feign.spring.maycur.organization.role.model.*;
import cn.smallstrides.feign.spring.maycur.organization.usergroup.UserGroupApi;
import cn.smallstrides.feign.spring.maycur.organization.usergroup.model.*;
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
public class MaycurUserGroupApiIntegrationTest {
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

  /** Saving user groups requires the userGroups wrapper and a distinct default subgroup schema. */
  @Test
  public void savesNestedUserGroupsWithoutChangingAmbiguousFields() {
    result = "{\"code\":\"ACK\",\"success\":true,\"data\":null}";
    UserGroupInput group = new UserGroupInput();
    group.setName("Local group");
    group.setBizCode("GROUP");
    group.setFullReload(false);
    DefaultSubgroupInput defaults = new DefaultSubgroupInput();
    defaults.setEmployeeIds(Collections.singletonList("employee"));
    group.setDefaultSubUserGroup(defaults);
    LoanAmountCondition amount = new LoanAmountCondition();
    amount.setLoanFormAmount("1.20");
    amount.setLoanFormlAmount("2.30");
    amount.setLoanFormAmountComparison(">");
    UserGroupCondition condition = new UserGroupCondition();
    condition.setLoanFormAmountCondition(amount);
    condition.setNotExpression(false);
    InternalReferenceCondition reference = new InternalReferenceCondition();
    reference.setBizCode("REF");
    reference.setDetails(Collections.singletonList("example-key"));
    reference.setDetailBizCodes(Collections.singletonList("table-key"));
    condition.setReferenceDatas(Collections.singletonList(reference));
    UserSubgroupInput subgroup = new UserSubgroupInput();
    subgroup.setName("Subgroup");
    subgroup.setBizCode("SUB");
    subgroup.setConditions(Collections.singletonList(condition));
    group.setSubUserGroups(Collections.singletonList(subgroup));
    SaveUserGroupsRequest request = new SaveUserGroupsRequest();
    request.setUserGroups(Collections.singletonList(group));
    context.getBean(UserGroupApi.class).save(request);
    assertEquals("POST", method);
    assertEquals("/api/openapi/usergroup", path);
    assertTrue(body.isObject());
    JsonNode sent = body.path("userGroups").get(0);
    assertTrue(sent.has("fullReload"));
    assertFalse(sent.path("fullReload").asBoolean());
    assertFalse(sent.path("defaultSubUserGroup").has("name"));
    JsonNode conditions = sent.path("subUserGroups").get(0).path("conditions").get(0);
    assertEquals(
        "1.20", conditions.path("loanFormAmountCondition").path("loanFormAmount").asText());
    assertEquals(
        "2.30", conditions.path("loanFormAmountCondition").path("loanFormlAmount").asText());
    assertEquals(
        "table-key",
        conditions.path("referenceDatas").get(0).path("detailBizCodes").get(0).asText());
  }

  /** V1 category lookup preserves offset, affiliated companies and the example-only next flag. */
  @Test
  public void queriesUserGroupsWithLegacyOffset() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"total\":1,\"offset\":2,\"pageSize\":1,\"hasNextPage\":false,\"list\":[{\"bizCode\":\"GROUP\",\"name\":\"Local\",\"nameEn\":\"English\",\"comment\":\"Comment\",\"affiliatedCompanyList\":[{\"bizCode\":\"COMPANY\",\"name\":\"Company\"}]}]}}";
    UserGroupQueryRequest request = new UserGroupQueryRequest();
    request.setBizCode(mapper.getNodeFactory().textNode("CATEGORY"));
    request.setOffset(2);
    request.setPageSize(1);
    UserGroupPage page = context.getBean(UserGroupApi.class).query(request).getData();
    assertEquals("/api/openapi/usergroup/list", path);
    assertEquals(2, body.path("offset").asInt());
    assertTrue(body.path("bizCode").isTextual());
    assertEquals(Integer.valueOf(1), page.getTotal());
    assertEquals("COMPANY", page.getList().get(0).getAffiliatedCompanyList().get(0).getBizCode());
    assertEquals(Boolean.FALSE, page.getHasNextPage());
  }

  /** V2 replaces offset with pageNo and carries its own page result. */
  @Test
  public void queriesUserGroupsWithV2PageNumber() {
    result = "{\"code\":\"ACK\",\"data\":{\"hasNextPage\":false,\"list\":[]}}";
    UserGroupV2QueryRequest request = new UserGroupV2QueryRequest();
    request.setBizCode(mapper.getNodeFactory().textNode("CATEGORY"));
    request.setPageNo(1);
    assertTrue(context.getBean(UserGroupApi.class).queryV2(request).getData().getList().isEmpty());
    assertEquals("/api/openapi/usergroup/list/v2", path);
    assertEquals(1, body.path("pageNo").asInt());
    assertFalse(body.has("offset"));
  }

  /** Subgroup queries preserve the table-only isDefault field. */
  @Test
  public void queriesSubgroupDefaultFlags() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"hasNextPage\":true,\"list\":[{\"userGroupBizCode\":\"GROUP\",\"bizCode\":\"SUB\",\"isDefault\":false}]}}";
    SubgroupQueryRequest request = new SubgroupQueryRequest();
    request.setUserGroupBizCode(mapper.getNodeFactory().textNode("GROUP"));
    SubgroupPage page = context.getBean(UserGroupApi.class).subgroups(request).getData();
    assertEquals("/api/openapi/usergroup/sub/list", path);
    assertEquals(Boolean.FALSE, page.getList().get(0).getIsDefault());
    assertTrue(page.getHasNextPage());
  }

  /** Legacy member lookup is PUT and retains every pagination marker in the document. */
  @Test
  public void queriesLegacySubgroupMembers() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"name\":\"Subgroup\",\"employees\":[{\"employeeId\":\"EMP\",\"employeeName\":\"Employee\"}],\"pageNum\":1,\"pageSize\":10,\"size\":1,\"total\":1,\"pages\":1,\"firstPage\":1,\"prePage\":0,\"nextPage\":0,\"lastPage\":1,\"navigatePages\":1,\"startRow\":1,\"endRow\":1,\"isFirstPage\":true,\"isLastPage\":true,\"hasPreviousPage\":false,\"hasNextPage\":false,\"hasMore\":false}}";
    SubgroupMembersRequest request = membersRequest();
    SubgroupMembersPage page = context.getBean(UserGroupApi.class).members(request).getData();
    assertEquals("PUT", method);
    assertEquals("/api/openapi/sub/group/user", path);
    assertTrue(body.path("pageSize").isIntegralNumber());
    assertEquals("EMP", page.getEmployees().get(0).getEmployeeId());
    assertTrue(page.getIsFirstPage());
    assertEquals(Integer.valueOf(1), page.getEndRow());
    assertFalse(page.getHasMore());
  }

  /** V2 member lookup switches to POST and the smaller result schema. */
  @Test
  public void queriesV2SubgroupMembers() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"name\":\"Subgroup\",\"employees\":[],\"hasNextPage\":false}}";
    SubgroupMembersV2Page page =
        context.getBean(UserGroupApi.class).membersV2(membersRequest()).getData();
    assertEquals("POST", method);
    assertEquals("/api/openapi/sub/group/user/v2", path);
    assertTrue(page.getEmployees().isEmpty());
    assertFalse(page.getHasNextPage());
  }

  /** Incremental member addition and removal share a path but use different verbs. */
  @Test
  public void changesSubgroupMembersWithoutReplacingTheGroup() {
    result = "{\"code\":\"ACK\",\"data\":null}";
    ChangeSubgroupMembersRequest request = new ChangeSubgroupMembersRequest();
    request.setUserGroupBizCode("GROUP");
    request.setEmployeeIds(Collections.singletonList("EMP"));
    UserGroupApi api = context.getBean(UserGroupApi.class);
    api.addMembers(request);
    assertEquals("PUT", method);
    assertEquals("/api/openapi/user/group/sub/assignee", path);
    assertFalse(body.has("subUserGroupBizCode"));
    api.removeMembers(request);
    assertEquals("DELETE", method);
    assertEquals("EMP", body.path("employeeIds").get(0).asText());
    assertEquals(1, logins.get());
  }

  /** Deletion sends the exact subgroup list and never infers a delete-all request. */
  @Test
  public void deletesOnlySelectedSubgroups() {
    result = "{\"code\":\"ACK\",\"data\":null}";
    DeleteSubgroupsRequest request = new DeleteSubgroupsRequest();
    request.setUserGroupBizCode("GROUP");
    request.setSubUserGroupBizCodes(Collections.singletonList("SUB"));
    context.getBean(UserGroupApi.class).deleteSubgroups(request);
    assertEquals("DELETE", method);
    assertEquals("/api/openapi/user/group/sub", path);
    assertEquals("SUB", body.path("subUserGroupBizCodes").get(0).asText());
  }

  /** Default member overwrite uses a data wrapper, not userGroups or a naked array. */
  @Test
  public void updatesDefaultGroupMembershipWithDataWrapper() {
    result = "{\"code\":\"ACK\",\"data\":null}";
    DefaultGroupMembersInput item = new DefaultGroupMembersInput();
    item.setBizCode("GROUP");
    item.setEmployeeIds(Collections.emptyList());
    UpdateDefaultGroupMembersRequest request = new UpdateDefaultGroupMembersRequest();
    request.setData(Collections.singletonList(item));
    context.getBean(UserGroupApi.class).updateDefaultMembers(request);
    assertEquals("/api/openapi/usergroup/update/default/assignee", path);
    assertTrue(body.path("data").isArray());
    assertTrue(body.path("data").get(0).path("employeeIds").isEmpty());
    assertFalse(body.has("userGroups"));
  }

  /** Path deletion of a group is bodyless. */
  @Test
  public void deletesGroupByBusinessCode() {
    result = "{\"code\":\"ACK\",\"data\":null}";
    context.getBean(UserGroupApi.class).delete("GROUP");
    assertEquals("DELETE", method);
    assertEquals("/api/openapi/usergroup/GROUP", path);
    assertTrue(body == null || body.isMissingNode());
  }

  /** NACK array details survive decoding and the state-changing request is not retried. */
  @Test
  public void preservesPerGroupFailuresWithoutRetry() {
    result =
        "{\"code\":\"NACK\",\"success\":false,\"data\":[{\"userGroupName\":\"Local\",\"userGroupNameEn\":null,\"userGroupBizCode\":\"GROUP\",\"errorMsg\":\"invalid"
            + " scope\"}]}";
    SaveUserGroupsRequest request = new SaveUserGroupsRequest();
    request.setUserGroups(Collections.emptyList());
    MaycurException failure =
        assertThrows(
            MaycurException.class, () -> context.getBean(UserGroupApi.class).save(request));
    assertEquals("NACK", failure.getCode());
    assertEquals(
        "invalid scope", failure.getDetails().path("data").get(0).path("errorMsg").asText());
    assertEquals(1, calls.get());
  }

  /** Positions and grades have distinct object wrapper names, methods and path identifiers. */
  @Test
  public void synchronizesAndDeletesPositionsAndGrades() {
    result = "{\"code\":\"ACK\",\"data\":null}";
    PositionInput position = new PositionInput();
    position.setBusinessCode("POS");
    position.setNameEn("Position");
    SavePositionRequest positions = new SavePositionRequest();
    positions.setPositions(Collections.singletonList(position));
    PositionApi positionApi = context.getBean(PositionApi.class);
    positionApi.save(positions);
    assertEquals("PUT", method);
    assertEquals("/api/openapi/position", path);
    assertTrue(body.path("positions").isArray());
    assertFalse(body.has("classPositions"));
    positionApi.delete("POS");
    assertEquals("DELETE", method);
    assertEquals("/api/openapi/position/POS", path);
    GradeInput grade = new GradeInput();
    grade.setBusinessCode("GRADE");
    grade.setName("Grade");
    grade.setPriority(0);
    grade.setSuperior("PARENT");
    SaveGradeRequest grades = new SaveGradeRequest();
    grades.setClassPositions(Collections.singletonList(grade));
    GradeApi gradeApi = context.getBean(GradeApi.class);
    gradeApi.save(grades);
    assertEquals("/api/openapi/class/position", path);
    assertEquals(0, body.path("classPositions").get(0).path("priority").asInt());
    gradeApi.delete("GRADE");
    assertEquals("DELETE", method);
    assertEquals("/api/openapi/class/position/GRADE", path);
    assertEquals(1, logins.get());
  }

  /** Query pages preserve the sample-only hasNextPage field for both position families. */
  @Test
  public void queriesPositionsAndGradesWithUpdateBounds() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"list\":[{\"bizCode\":\"CODE\",\"name\":\"Local\",\"nameEn\":\"English\"}],\"hasNextPage\":true}}";
    PositionQueryRequest positions = new PositionQueryRequest();
    positions.setUpdatedStartAt(1L);
    positions.setUpdatedEndAt(2L);
    PositionPage page = context.getBean(PositionApi.class).query(positions).getData();
    assertEquals("/api/openapi/position/query", path);
    assertEquals(2L, body.path("updatedEndAt").asLong());
    assertTrue(page.getHasNextPage());
    assertEquals("CODE", page.getList().get(0).getBizCode());
    GradeQueryRequest grades = new GradeQueryRequest();
    grades.setPageNo(1);
    GradePage gradePage = context.getBean(GradeApi.class).query(grades).getData();
    assertEquals("/api/openapi/class/position/query", path);
    assertEquals("English", gradePage.getList().get(0).getNameEn());
  }

  /** Roles return an array; assignments retain their nested permission groups and data scope. */
  @Test
  public void queriesRolesAndNestedAssignments() {
    RoleApi api = context.getBean(RoleApi.class);
    result = "{\"code\":\"ACK\",\"data\":[{\"roleBizCode\":\"ROLE\",\"roleName\":\"Role\"}]}";
    assertEquals("ROLE", api.list().getData().get(0).getRoleBizCode());
    assertEquals("GET", method);
    assertEquals("/api/openapi/role/list", path);
    result =
        "{\"code\":\"ACK\",\"data\":{\"pageNum\":1,\"pageSize\":10,\"size\":1,\"total\":1,\"pages\":1,\"roleAssignmentDatas\":[{\"sequenceNo\":1,\"dataPermGroupCode\":\"\",\"roleAssignments\":[{\"bizCode\":\"DEPT\",\"name\":\"Department\",\"includeChildDept\":false}]}]}}";
    RoleAssignmentRequest request = new RoleAssignmentRequest();
    request.setRoleBizCode("ROLE");
    request.setType("DEPARTMENT");
    request.setPageNo(1);
    request.setPageSize(10);
    RoleAssignmentPage page = api.assignments(request).getData();
    assertEquals("POST", method);
    assertEquals("/api/openapi/role/assignment", path);
    assertEquals("DEPARTMENT", body.path("type").asText());
    assertEquals("", page.getRoleAssignmentDatas().get(0).getDataPermGroupCode());
    assertFalse(
        page.getRoleAssignmentDatas().get(0).getRoleAssignments().get(0).getIncludeChildDept());
  }

  /** Supplies only the contract's required membership selectors and pagination. */
  private SubgroupMembersRequest membersRequest() {
    SubgroupMembersRequest request = new SubgroupMembersRequest();
    request.setUserGroupBizCode("GROUP");
    request.setSubUserGroupBizCode("SUB");
    request.setPageNo(1);
    request.setPageSize(10);
    return request;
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

  @EnableFeignClients(
      clients = {
        MaycurLoginApi.class,
        UserGroupApi.class,
        PositionApi.class,
        GradeApi.class,
        RoleApi.class
      })
  static class Clients {}
}
