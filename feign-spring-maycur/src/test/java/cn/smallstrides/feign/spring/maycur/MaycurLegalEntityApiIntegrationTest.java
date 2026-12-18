package cn.smallstrides.feign.spring.maycur;

import static org.junit.Assert.*;

import cn.smallstrides.feign.spring.EnableFeignClients;
import cn.smallstrides.feign.spring.maycur.legalentity.LegalEntityApi;
import cn.smallstrides.feign.spring.maycur.legalentity.model.*;
import cn.smallstrides.feign.spring.maycur.login.MaycurLoginApi;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.*;

/**
 * Verifies company title and visibility contracts through public enterprise API proxies.
 *
 * @author smallstrides
 */
public class MaycurLegalEntityApiIntegrationTest extends MaycurHttpTestSupport {
  @Override
  protected Class<?> clients() {
    return Clients.class;
  }

  /** GET filters are URL parameters and full company metadata remains typed. */
  @org.junit.Test
  public void listsLegalEntitiesWithUpdateBounds() {
    result =
        "{\"code\":\"ACK\",\"success\":true,\"data\":[{\"bizCode\":\"ENTITY\",\"invoiceTitle\":\"Local\",\"invoiceTitleZh\":\"Local\",\"invoiceTitleEn\":\"Local\",\"createdAt\":1,\"updatedAt\":2,\"alternateFailureTime\":3,\"includeChildDept\":false,\"dataAuthz\":[{\"bizCode\":\"GROUP\",\"type\":\"USER_GROUP\"}],\"affiliatedCompanyList\":[{\"bizCode\":\"COMPANY\",\"name\":\"Company\"}],\"acceptCcys\":[\"CNY\"],\"i18nInvoiceTitle\":{\"new-language\":\"Title\"}}]}";
    LegalEntityQueryRequest request = new LegalEntityQueryRequest();
    request.setUpdateStart(1L);
    request.setUpdateEnd(2L);
    LegalEntityRecord record = context.getBean(LegalEntityApi.class).list(request).getData().get(0);
    assertEquals("GET", method);
    assertEquals("/api/openapi/legalEntity/data", path);
    assertTrue(query.contains("updateStart=1"));
    assertTrue(query.contains("updateEnd=2"));
    assertTrue(body == null || body.isMissingNode());
    assertEquals("USER_GROUP", record.getDataAuthz().get(0).getType());
    assertEquals(Boolean.FALSE, record.getIncludeChildDept());
    assertEquals("COMPANY", record.getAffiliatedCompanyList().get(0).getBizCode());
    assertEquals("Title", record.getI18nInvoiceTitle().get("new-language"));
    assertEquals(Long.valueOf(3), record.getAlternateFailureTime());
  }

  /**
   * Company import is a naked array, with millisecond expiry, aliases and dynamic extension fields.
   */
  @org.junit.Test
  public void importsLegalEntityArray() {
    LegalEntityInput item = new LegalEntityInput();
    item.setBizCode("ENTITY");
    item.setInvoiceTitle("Alias");
    item.setInvoiceTitleZh("Title");
    item.setAlternateFailureTime(1700000000000L);
    item.setIncludeChildDept(false);
    item.setAcceptCcys(Collections.emptyList());
    item.setExtraProperties(
        Collections.singletonMap("future", mapper.createObjectNode().put("flag", true)));
    LegalEntityCompanyInput company = new LegalEntityCompanyInput();
    company.setBusinessCode("COMPANY");
    item.setAffiliatedCompanyList(Collections.singletonList(company));
    context.getBean(LegalEntityApi.class).save(Collections.singletonList(item));
    assertEquals("POST", method);
    assertEquals("/api/openapi/legalEntity/data/detail", path);
    assertTrue(body.isArray());
    JsonNode sent = body.get(0);
    assertEquals(1700000000000L, sent.path("alternateFailureTime").asLong());
    assertTrue(sent.has("includeChildDept"));
    assertFalse(sent.path("includeChildDept").asBoolean());
    assertTrue(sent.path("acceptCcys").isEmpty());
    assertEquals(
        "COMPANY", sent.path("affiliatedCompanyList").get(0).path("businessCode").asText());
    assertTrue(sent.path("extraProperties").path("future").path("flag").asBoolean());
  }

  /** Delete uses an explicit bizCodes object rather than an array root. */
  @org.junit.Test
  public void deletesOnlyRequestedLegalEntities() {
    DeleteLegalEntitiesRequest request = new DeleteLegalEntitiesRequest();
    request.setBizCodes(Collections.singletonList("ENTITY"));
    context.getBean(LegalEntityApi.class).delete(request);
    assertEquals("DELETE", method);
    assertEquals("/api/openapi/legalEntity", path);
    assertTrue(body.isObject());
    assertEquals("ENTITY", body.path("bizCodes").get(0).asText());
  }

  /** Auxiliary imports preserve the outer array and nested localized company records. */
  @org.junit.Test
  public void importsAuxiliaryCompanyTitles() {
    LegalEntityAuxiliary item = new LegalEntityAuxiliary();
    item.setBizCode("AUX");
    item.setInvoiceTitleEn("Auxiliary");
    item.setI18nInvoiceTitle(Collections.singletonMap("new-language", "Name"));
    SaveLegalEntityAuxiliariesRequest parent = new SaveLegalEntityAuxiliariesRequest();
    parent.setLegalEntityBizCode("ENTITY");
    parent.setLegalEntityAuxiliaries(Collections.singletonList(item));
    context.getBean(LegalEntityApi.class).saveAuxiliaries(Collections.singletonList(parent));
    assertEquals("/api/openapi/legalEntity/auxiliaries/save", path);
    assertTrue(body.isArray());
    assertEquals(
        "Name",
        body.get(0)
            .path("legalEntityAuxiliaries")
            .get(0)
            .path("i18nInvoiceTitle")
            .path("new-language")
            .asText());
  }

  /**
   * Visibility import is incremental PUT; deletion shares its URL but retains only selected
   * subjects.
   */
  @org.junit.Test
  public void addsAndDeletesVisibilitySubjects() {
    VisibilitySubject subject = new VisibilitySubject();
    subject.setBizCode("GROUP");
    subject.setType("USER_GROUP");
    AddLegalEntityVisibilityRequest add = new AddLegalEntityVisibilityRequest();
    add.setBizCode("ENTITY");
    add.setIncludeChildDept(false);
    add.setDataAuthz(Collections.singletonList(subject));
    LegalEntityApi api = context.getBean(LegalEntityApi.class);
    api.addVisibility(add);
    assertEquals("PUT", method);
    assertEquals("/api/openapi/legalEntity/list/legal-entity/auth-scope", path);
    assertEquals("USER_GROUP", body.path("dataAuthz").get(0).path("type").asText());
    DeleteLegalEntityVisibilityRequest remove = new DeleteLegalEntityVisibilityRequest();
    remove.setBizCode("ENTITY");
    remove.setDataAuthz(Collections.singletonList(subject));
    api.deleteVisibility(remove);
    assertEquals("DELETE", method);
    assertFalse(body.has("includeChildDept"));
    assertEquals(1, logins.get());
  }

  /**
   * Visibility responses include example-only pagination metadata and distinct employee type
   * strings.
   */
  @org.junit.Test
  public void queriesPaginatedVisibility() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"invoiceTitleZh\":\"Title\",\"invoiceTitleEn\":null,\"dataAuthz\":[{\"bizCode\":\"EMP\",\"type\":\"EMPLOYEE\",\"name\":\"Employee\",\"nameEn\":\"Name\",\"includeChildDept\":false}],\"pageNum\":1,\"total\":1,\"isFirstPage\":true,\"hasMore\":false}}";
    LegalEntityVisibilityRequest request = new LegalEntityVisibilityRequest();
    request.setBizCode("ENTITY");
    request.setType("STAFF");
    request.setPageNo(1);
    request.setPageSize(50);
    LegalEntityVisibilityPage page =
        context.getBean(LegalEntityApi.class).visibility(request).getData();
    assertEquals("POST", method);
    assertEquals("STAFF", body.path("type").asText());
    assertEquals("EMPLOYEE", page.getDataAuthz().get(0).getType());
    assertTrue(page.getIsFirstPage());
    assertEquals(Integer.valueOf(1), page.getTotal());
    assertFalse(page.getHasMore());
  }

  /**
   * Default account results retain sample-only fields and opaque undocumented nested structures.
   */
  @org.junit.Test
  public void queriesDefaultPaymentAccountsWithoutDroppingUnknownSchemas() {
    result =
        "{\"code\":\"ACK\",\"data\":[{\"legalEntityBizCode\":\"ENTITY\",\"legalEntityName\":\"Title\",\"accountType\":\"BANK\",\"settlementType\":\"ALL\",\"account\":{\"paymentAccountCode\":\"PAYMENT\",\"entCode\":\"enterprise\",\"paymentCode\":\"CODE\",\"bankCityCode\":\"city\",\"paymentScope\":[\"pay_employee\"],\"acceptCcyDetail\":{\"futureCurrencyField\":123},\"affiliatedEnterpriseAuthz\":{\"futureScopeField\":false},\"legalEntityAuthzs\":[{\"future\":true}],\"active\":false}}]}";
    LegalEntityPaymentAccount item =
        context.getBean(LegalEntityApi.class).defaultPaymentAccounts("ENTITY").getData().get(0);
    assertEquals("GET", method);
    assertEquals("/api/openapi/legalEntity/payment/account/default/ENTITY", path);
    DefaultPaymentAccount account = item.getAccount();
    assertEquals("PAYMENT", account.getPaymentAccountCode());
    assertEquals("pay_employee", account.getPaymentScope().get(0).asText());
    assertEquals(123, account.getAcceptCcyDetail().path("futureCurrencyField").asInt());
    assertFalse(account.getAffiliatedEnterpriseAuthz().path("futureScopeField").asBoolean());
    assertTrue(account.getLegalEntityAuthzs().get(0).path("future").asBoolean());
    assertEquals(Boolean.FALSE, account.getActive());
  }

  /** A failed write retains service details and is not retried. */
  @org.junit.Test
  public void retainsLegalEntityWriteFailures() {
    result =
        "{\"code\":\"NACK\",\"success\":false,\"message\":\"invalid"
            + " visibility\",\"data\":{\"detail\":\"missing subject\"}}";
    DeleteLegalEntitiesRequest request = new DeleteLegalEntitiesRequest();
    request.setBizCodes(Collections.singletonList("ENTITY"));
    MaycurException error =
        assertThrows(
            MaycurException.class, () -> context.getBean(LegalEntityApi.class).delete(request));
    assertEquals("NACK", error.getCode());
    assertEquals("missing subject", error.getDetails().path("data").path("detail").asText());
    assertEquals(1, calls.get());
  }

  @EnableFeignClients(clients = {MaycurLoginApi.class, LegalEntityApi.class})
  static class Clients {}
}
