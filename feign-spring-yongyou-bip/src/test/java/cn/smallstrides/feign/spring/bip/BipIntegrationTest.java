package cn.smallstrides.feign.spring.bip;

import cn.smallstrides.feign.spring.EnableFeignClients;
import cn.smallstrides.feign.spring.authentication.*;
import cn.smallstrides.feign.spring.bip.login.*;
import cn.smallstrides.feign.spring.bip.login.model.BipLoginResult;
import cn.smallstrides.feign.spring.bip.platform.basedata.supplier.SupplierApi;
import cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.SupplierQueryBipRequest;
import cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model.SupplierQueryBipResponse;
import cn.smallstrides.feign.spring.bip.platform.organization.businessunit.BusinessUnitApi;
import cn.smallstrides.feign.spring.bip.platform.organization.businessunit.model.BusinessUnitQueryBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.PurchaseInApi;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStorageRefreshLineBipRequest;
import cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model.PutIntoStorageRefreshLineBipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.order.PurchaseOrderApi;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PurchaseOrderSaveHeader;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PurchaseOrderSaveLine;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PurchaseOrderSaveRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model.PurchaseOrderSaveResult;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.requisition.PurchaseRequisitionApi;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.requisition.model.PurchaseRequisitionRequest;
import cn.smallstrides.feign.spring.bip.supplychain.purchase.requisition.model.PurchaseRequisitionSaveResponse;
import com.fasterxml.jackson.databind.*;
import feign.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.MGF1ParameterSpec;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import javax.crypto.*;
import javax.crypto.spec.*;
import org.junit.Test;
import org.springframework.context.annotation.*;
import org.springframework.core.env.MapPropertySource;
import static org.junit.Assert.*;

/**
 * Verifies container-created proxies against an independent in-memory HTTP peer.
 *
 * @author smallstrides
 */
public class BipIntegrationTest {
  /** Explicit registration exercises inherited login contracts and separate account contexts. */
  @Configuration
  @EnableFeignClients(
      clients = {
        SupplierApi.class,
        BusinessUnitApi.class,
        PurchaseInApi.class,
        PurchaseRequisitionApi.class,
        PurchaseOrderApi.class,
        BipBaseDataLoginApi.class,
        BipBillLoginApi.class
      })
  public static class Clients {}

  /**
   * Checks exact signed bytes, login encoding, token reuse, group isolation and row-level results.
   */
  @Test
  public void containerProxiesSignAndIsolateAccounts() throws Exception {
    KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
    generator.initialize(2048);
    KeyPair keys = generator.generateKeyPair();
    String publicKey = Base64.getEncoder().encodeToString(keys.getPublic().getEncoded());
    AtomicInteger logins = new AtomicInteger();
    AtomicInteger calls = new AtomicInteger();
    AtomicBoolean unavailable = new AtomicBoolean();
    Map<String, String> tokens = new ConcurrentHashMap<>();
    Client peer =
        (request, options) -> {
          try {
            URI uri = URI.create(request.url());
            if (uri.getPath().endsWith("accesstoken")) {
              assertFalse(request.headers().containsKey("access_token"));
              Map<String, String> q = query(uri.getRawQuery());
              assertEquals("client_credentials", q.get("grant_type"));
              assertEquals("plain-secret", decrypt(q.get("client_secret"), keys));
              assertEquals(
                  BipCryptography.sign(q.get("client_id") + "plain-secret" + publicKey, publicKey),
                  q.get("signature"));
              String token = "token-" + logins.incrementAndGet();
              tokens.put(q.get("client_id"), token);
              return response(
                  request,
                  "{\"success\":true,\"code\":\"1000000000\",\"data\":{\"access_token\":\""
                      + token
                      + "\",\"expires_in\":7200}}",
                  200);
            }
            String client = header(request, "client_id");
            String body = new String(request.body(), StandardCharsets.UTF_8);
            assertEquals(tokens.get(client), header(request, "access_token"));
            assertEquals(
                BipCryptography.sign(client + body + publicKey, publicKey),
                header(request, "signature"));
            assertFalse(options.isFollowRedirects());
            calls.incrementAndGet();
            if (unavailable.get())
              return response(request, "{\"message\":\"temporarily unavailable\"}", 503);
            if (uri.getPath().endsWith("/savefromarrive")) {
              JsonNode rows = new ObjectMapper().readTree(body).path("data");
              assertEquals("row-A", rows.at("/0/ic_purchasein_b/0/csourceid").asText());
              return response(
                  request,
                  "{\"success\":true,\"code\":\"1000000000\",\"data\":[{\"status\":\"1\"},{\"status\":\"0\",\"message\":\"rejected"
                      + " row\"}]}",
                  200);
            }
            if (uri.getPath().contains("supplier")) {
              JsonNode json = new ObjectMapper().readTree(body);
              assertEquals("default", json.path("ufinterface").path("sender").asText());
              assertEquals(
                  "测试", json.path("ufinterface").path("data").path("name").get(0).asText());
            }
            return response(
                request,
                "{\"success\":true,\"code\":\"1000000000\",\"message\":\"ok\",\"pageInfo\":{\"pageIndex\":\"0\",\"total\":1},\"data\":[]}",
                200);
          } catch (Exception e) {
            throw new AssertionError(e);
          }
        };
    try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
      Map<String, Object> values = new HashMap<>();
      values.put("bip.enable", "true");
      values.put("bip.base-url", "http://bip.local");
      values.put("bip.groups.base-data.config-no", "same-id");
      values.put("bip.groups.bill.config-no", "same-id");
      context.getEnvironment().getPropertySources().addFirst(new MapPropertySource("test", values));
      // Same storage key in different API groups still creates independent cache slots.
      context.registerBean(
          BipPropertiesDao.class, () -> no -> account(no, "client-local", publicKey));
      context.registerBean(Client.class, () -> peer);
      context.register(Clients.class);
      context.refresh();
      SupplierApi api = context.getBean(SupplierApi.class);
      BipRequest<SupplierQueryBipRequest> request = new BipRequest<>();
      BipUfinterface<SupplierQueryBipRequest> wrapper = new BipUfinterface<>();
      SupplierQueryBipRequest data = new SupplierQueryBipRequest();
      data.setName(Collections.singletonList("测试"));
      wrapper.setData(data);
      request.setUfinterface(wrapper);
      BipResponse<List<SupplierQueryBipResponse>> result = api.querySupplier(request);
      assertEquals(Integer.valueOf(1), result.getPageInfo().getTotal());
      assertEquals("ok", result.getMessage());
      // Reuse the same credentials for the next call; cache lookup must avoid a second login.
      api.querySupplier(request);
      assertEquals(1, logins.get());
      context.getBean(BusinessUnitApi.class).queryBusinessUnit(new BusinessUnitQueryBipRequest());
      assertEquals(2, logins.get());
      assertEquals(3, calls.get());
      PutIntoStorageRefreshLineBipRequest.PurchaseInBody line =
          new PutIntoStorageRefreshLineBipRequest.PurchaseInBody();
      line.setCsourceid("row-A");
      PutIntoStorageRefreshLineBipRequest item = new PutIntoStorageRefreshLineBipRequest();
      item.setIc_purchasein_b(Collections.singletonList(line));
      BipDataRequest<PutIntoStorageRefreshLineBipRequest> batch = new BipDataRequest<>();
      batch.setData(Collections.singletonList(item));
      List<PutIntoStorageRefreshLineBipResponse> rows =
          context.getBean(PurchaseInApi.class).refreshLinePutIntoStorage(batch).getData();
      assertEquals(2, rows.size());
      assertEquals("rejected row", rows.get(1).getMessage());
      unavailable.set(true);
      try {
        context.getBean(BusinessUnitApi.class).queryBusinessUnit(new BusinessUnitQueryBipRequest());
        fail();
      } catch (BipException expected) {
        assertEquals("HTTP_503", expected.getCode());
        assertEquals("temporarily unavailable", expected.getDetails().path("message").asText());
      }
      assertEquals(5, calls.get());
    }
  }

  /** Expiry follows expires_in, refresh is single-flight, and a failed acquisition can retry. */
  @Test
  public void expiryAndConcurrentRefreshUseCoreManager() throws Exception {
    KeyPairGenerator g = KeyPairGenerator.getInstance("RSA");
    g.initialize(2048);
    String key = Base64.getEncoder().encodeToString(g.generateKeyPair().getPublic().getEncoded());
    AtomicInteger count = new AtomicInteger();
    AtomicReference<Instant> now = new AtomicReference<>(Instant.parse("2026-01-01T00:00:00Z"));
    Clock clock =
        new Clock() {
          public ZoneId getZone() {
            return ZoneOffset.UTC;
          }

          public Clock withZone(ZoneId z) {
            return this;
          }

          public Instant instant() {
            return now.get();
          }
        };
    BipLoginOperations login =
        request -> {
          int n = count.incrementAndGet();
          if (n == 1) throw new BipException("TEMPORARY", null);
          BipResponse<BipLoginResult> r = new BipResponse<>();
          r.setSuccess(true);
          r.setCode("1000000000");
          BipLoginResult d = new BipLoginResult();
          d.setAccessToken("token-" + n);
          d.setExpiresIn(100L);
          r.setData(d);
          return r;
        };
    DefaultAuthenticationTokenManager manager =
        new DefaultAuthenticationTokenManager(
            Collections.singletonMap("bip", new BipAuthenticationTokenStrategy(login, clock)));
    BipProperties p = account("id", "client", key);
    try {
      manager.authenticationCredential(p);
      fail();
    } catch (BipException expected) {
      assertEquals("TEMPORARY", expected.getCode());
    }
    AuthenticationToken first = manager.authenticationCredential(p);
    assertSame(first, manager.authenticationCredential(p));
    now.set(now.get().plusSeconds(90));
    ExecutorService pool = Executors.newFixedThreadPool(8);
    try {
      List<Future<AuthenticationToken>> futures = new ArrayList<>();
      for (int i = 0; i < 24; i++)
        futures.add(pool.submit(() -> manager.authenticationCredential(p)));
      AuthenticationToken refreshed = futures.get(0).get();
      assertNotSame(first, refreshed);
      for (Future<AuthenticationToken> f : futures) assertSame(refreshed, f.get());
      assertEquals(3, count.get());
    } finally {
      pool.shutdownNow();
    }
  }

  /** Include the BIP permission error without copying the complete envelope into logs. */
  @Test
  public void failureMessage_permissionDenied_includesBusinessMessage() {
    String message = "第三方应用【WMS】没有【/nccloud/api/pu/buyingreq/operation/save】的权限";
    JsonNode details =
        new ObjectMapper().createObjectNode().put("message", message).put("errorStack", "hidden");
    BipException failure = new BipException("1000000010", details);
    assertEquals("BIP request failed (1000000010): " + message, failure.getMessage());
    assertEquals("1000000010", failure.getCode());
    assertEquals(details, failure.getDetails());
  }

  /** Keep authentication failures and sensitive text out of exception messages. */
  @Test
  public void failureMessage_missingOrSensitiveMessage_keepsCodeOnly() throws Exception {
    ObjectMapper mapper = new ObjectMapper();
    for (String json :
        Arrays.asList(
            "{}", "{\"message\":null}", "{\"message\":\"  \"}", "{\"message\":{\"reason\":1}}",
            "{\"message\":\"access_token=private\"}", "{\"message\":\"client_secret=private\"}")) {
      BipException failure = new BipException("E01", mapper.readTree(json));
      assertEquals("BIP request failed (E01)", failure.getMessage());
    }
    JsonNode details = mapper.createObjectNode().put("message", "first\r\nsecond");
    assertEquals("BIP request failed (E01): first second", new BipException("E01", details).getMessage());
    assertEquals("BIP request failed (LOGIN_REJECTED)",
        new BipException("LOGIN_REJECTED", details).getMessage());
    assertEquals("BIP request failed (INVALID_RESPONSE)",
        new BipException("INVALID_RESPONSE", null).getMessage());
  }

  /**
   * Preserves outer failure details while rejecting raw booleans and accepting legacy text true.
   */
  @Test
  public void preservesFailureEnvelopeAndLegacyLiteral() throws Exception {
    BipCodec codec = new BipCodec();
    java.lang.reflect.Type type =
        new com.fasterxml.jackson.core.type.TypeReference<BipResponse<JsonNode>>() {}.getType();
    Request r =
        Request.create(
            Request.HttpMethod.POST,
            "http://local",
            Collections.emptyMap(),
            new byte[0],
            StandardCharsets.UTF_8);
    BipResponse<?> success = (BipResponse<?>) codec.decode(response(r, "\"true\"", 200), type);
    assertTrue(success.successful());
    for (String text :
        new String[] {
          "true", "not-json", "{\"success\":false,\"code\":\"E001\",\"data\":{\"row\":3}}"
        })
      try {
        codec.decode(response(r, text, 200), type);
        fail();
      } catch (BipException expected) {
        if (text.contains("E001"))
          assertEquals(3, expected.getDetails().path("data").path("row").asInt());
      }
    BipResponse<?> rows =
        (BipResponse<?>)
            codec.decode(
                response(
                    r,
                    "{\"success\":true,\"code\":\"1000000000\",\"data\":[{\"success\":false,\"message\":\"row"
                        + " failed\"}]}",
                    200),
                type);
    assertFalse(((JsonNode) rows.getData()).get(0).path("success").asBoolean());
  }

  /**
   * Creates synthetic caller-owned properties without storing credentials in configuration files.
   */
  private static BipProperties account(String no, String client, String key) {
    return new BipProperties() {
      public String configNo() {
        return no;
      }

      public String clientId() {
        return client;
      }

      public String clientSecret() {
        return "plain-secret";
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
    };
  }

  /** Reads a single transmitted header. */
  private static String header(Request r, String name) {
    return r.headers().entrySet().stream()
        .filter(e -> e.getKey().equalsIgnoreCase(name))
        .findFirst()
        .get()
        .getValue()
        .iterator()
        .next();
  }

  /** Decodes query parameters exactly once, as a server would. */
  private static Map<String, String> query(String raw) throws Exception {
    Map<String, String> result = new HashMap<>();
    for (String pair : raw.split("&")) {
      String[] p = pair.split("=", 2);
      result.put(URLDecoder.decode(p[0], "UTF-8"), URLDecoder.decode(p[1], "UTF-8"));
    }
    return result;
  }

  /** Decrypts the actual URL-decoded OAEP ciphertext using the mock server's private key. */
  private static String decrypt(String value, KeyPair keys) throws Exception {
    Cipher c = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
    c.init(
        Cipher.DECRYPT_MODE,
        keys.getPrivate(),
        new OAEPParameterSpec(
            "SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
    return new String(c.doFinal(Base64.getDecoder().decode(value)), StandardCharsets.UTF_8);
  }

  /** Simulates an HTTP response without making any external calls. */
  private static Response response(Request r, String text, int status) {
    return Response.builder()
        .request(r)
        .status(status)
        .reason("test")
        .headers(Collections.emptyMap())
        .body(text, StandardCharsets.UTF_8)
        .build();
  }

  /** Verifies the signed array, dotted response keys and endpoint-specific success code. */
  @Test
  public void savePurchaseRequisitionUsesBillAccount() throws Exception {
    KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
    generator.initialize(2048);
    String key = Base64.getEncoder().encodeToString(generator.generateKeyPair().getPublic().getEncoded());
    AtomicInteger saves = new AtomicInteger();
    Client peer = (request, options) -> {
      String path = URI.create(request.url()).getPath();
      if (path.endsWith("/accesstoken")) {
        return response(request, "{\"success\":true,\"code\":\"1000000000\","
            + "\"data\":{\"access_token\":\"bill-token\",\"expires_in\":3600}}", 200);
      }
      assertEquals("/nccloud/api/pu/buyingreq/operation/save", path);
      assertEquals(Request.HttpMethod.POST, request.httpMethod());
      assertEquals("bill-token", header(request, "access_token"));
      String body = new String(request.body(), StandardCharsets.UTF_8);
      assertEquals(BipCryptography.sign("client" + body + key, key), header(request, "signature"));
      ObjectMapper mapper = new ObjectMapper();
      JsonNode array = mapper.readTree(body);
      assertEquals(2, array.size());
      assertEquals("ORG", array.at("/0/po_praybill/pk_org").asText());
      assertEquals("CNY", array.at("/0/po_praybill/corigcurrencyid").asText());
      assertEquals("MAT", array.at("/1/po_praybill_b/0/pk_material").asText());
      assertTrue(array.at("/0/po_praybill_b/0/nastnum").isNumber());
      assertEquals("1.25", array.at("/0/po_praybill_b/0/nastnum").asText());
      assertEquals(3, array.at("/0/po_praybill_b/0/nastorigtaxprice").asInt());
      assertFalse(array.at("/0/po_praybill").has("approver"));
      if (saves.incrementAndGet() > 1) {
        return response(request, "{\"success\":false,\"code\":1,\"message\":\"rejected\"}", 200);
      }
      return response(request, "{\"success\":true,\"code\":1,\"data\":[{"
          + "\"pu.po_praybill\":{\"vbillcode\":\"REQ-1\",\"pk_org\":{\"code\":\"ORG\"}},"
          + "\"pu.po_praybill_b\":[{\"nastnum\":\"1.2500\",\"pk_material\":{\"code\":\"MAT\"}}]},"
          + "{\"message\":\"row rejected\"}]}", 200);
    };
    try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
      Map<String, Object> values = new HashMap<>();
      values.put("bip.enable", "true");
      values.put("bip.base-url", "http://bip.local");
      values.put("bip.groups.bill.config-no", "bill-id");
      context.getEnvironment().getPropertySources().addFirst(new MapPropertySource("test", values));
      context.registerBean(BipPropertiesDao.class, () -> no -> {
        assertEquals("bill-id", no);
        return account(no, "client", key);
      });
      context.registerBean(Client.class, () -> peer);
      context.register(Clients.class);
      context.refresh();
      PurchaseRequisitionApi api = context.getBean(PurchaseRequisitionApi.class);
      PurchaseRequisitionRequest item = new PurchaseRequisitionRequest();
      PurchaseRequisitionRequest.Header header = new PurchaseRequisitionRequest.Header();
      header.setPk_org("ORG");
      header.setCorigcurrencyid("CNY");
      item.setHeader(header);
      PurchaseRequisitionRequest.Line line = new PurchaseRequisitionRequest.Line();
      line.setPk_material("MAT");
      line.setNastnum(new java.math.BigDecimal("1.25"));
      line.setNastorigtaxprice(new java.math.BigDecimal("3"));
      item.setLines(Collections.singletonList(line));
      List<PurchaseRequisitionRequest> batch = Arrays.asList(item, item);
      PurchaseRequisitionSaveResponse result = api.savePurchaseRequisition(batch);
      assertTrue(result.successful());
      assertEquals("1", result.getCode());
      assertEquals("REQ-1", result.getData().get(0).getHeader().getVbillcode());
      assertEquals("MAT", result.getData().get(0).getLines().get(0).getPk_material().getCode());
      assertEquals("1.2500", result.getData().get(0).getLines().get(0).getNastnum());
      assertEquals("row rejected", result.getData().get(1).getAdditionalFields().get("message").asText());
      BipException error = assertThrows(BipException.class, () -> api.savePurchaseRequisition(batch));
      assertEquals("BIP request failed (1): rejected", error.getMessage());
      assertEquals("rejected", error.getDetails().path("message").asText());
      assertEquals(2, saves.get());
    }
  }

  /** The save example's code must never authorize an unrelated operation. */
  @Test
  public void codeOneIsScopedToRequisitions() {
    Request request = Request.create(Request.HttpMethod.POST, "http://local", Collections.emptyMap(),
        new byte[0], StandardCharsets.UTF_8);
    Response result = response(request, "{\"success\":true,\"code\":1}", 200);
    assertThrows(BipException.class, () -> new BipCodec().decode(result, BipResponse.class));
  }

  /** Checks the workbench request example and a synthetic response based on the field table. */
  @Test
  public void savePurchaseOrderUsesWrappedArrayAndDottedResultKeys() throws Exception {
    KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
    generator.initialize(2048);
    String key = Base64.getEncoder().encodeToString(generator.generateKeyPair().getPublic().getEncoded());
    AtomicInteger saves = new AtomicInteger();
    Client peer = (request, options) -> {
      String path = URI.create(request.url()).getPath();
      if (path.endsWith("/accesstoken")) {
        return response(request, "{\"success\":true,\"code\":1000000000,"
            + "\"data\":{\"access_token\":\"purchase-token\",\"expires_in\":3600}}", 200);
      }
      assertEquals("/nccloud/api/pu/order/operation/save", path);
      assertEquals(Request.HttpMethod.POST, request.httpMethod());
      assertEquals("purchase-token", header(request, "access_token"));
      String body = new String(request.body(), StandardCharsets.UTF_8);
      assertEquals(BipCryptography.sign("client" + body + key, key), header(request, "signature"));
      ObjectMapper mapper = new ObjectMapper();
      String expected = "{\"data\":[{\"po_order\":{\"pk_supplier\":\"SUP\",\"pk_dept\":\"DEPT\","
          + "\"vtrantypecode\":\"21-01\",\"pk_org\":\"ORG\"},\"po_order_b\":[{\"pk_material\":\"MAT\","
          + "\"nqtorigprice\":\"10.00\",\"nastnum\":\"1.25\",\"nqtorigtaxprice\":\"11.30\"}]}]}";
      assertEquals(mapper.readTree(expected), mapper.readTree(body));
      if (saves.incrementAndGet() > 1) {
        return response(request, "{\"success\":false,\"code\":400,\"message\":\"invalid supplier\"}", 200);
      }
      return response(request, "{\"success\":true,\"code\":1000000000,\"data\":{"
          + "\"pu.po_order\":{\"vbillcode\":\"PO-1\"},\"pu.po_order_b\":["
          + "{\"pk_material\":\"MAT\",\"nastnum\":1.25,\"nqtorigtaxprice\":\"11.30\"}]}}", 200);
    };
    try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
      Map<String, Object> values = new HashMap<>();
      values.put("bip.enable", "true");
      values.put("bip.base-url", "http://bip.local");
      values.put("bip.groups.bill.config-no", "order-account");
      context.getEnvironment().getPropertySources().addFirst(new MapPropertySource("test", values));
      context.registerBean(BipPropertiesDao.class, () -> no -> {
        assertEquals("order-account", no);
        return account(no, "client", key);
      });
      context.registerBean(Client.class, () -> peer);
      context.register(Clients.class);
      context.refresh();
      PurchaseOrderApi api = context.getBean(PurchaseOrderApi.class);
      BipDataRequest<PurchaseOrderSaveRequest> batch = purchaseOrder();
      BipResponse<PurchaseOrderSaveResult> result = api.savePurchaseOrder(batch);
      assertTrue(result.successful());
      assertEquals("PO-1", result.getData().getHeader().getVbillcode());
      PurchaseOrderSaveLine line = result.getData().getLines().get(0);
      assertEquals("MAT", line.getPk_material());
      assertEquals("1.25", line.getNastnum().toPlainString());
      assertEquals("11.30", line.getNqtorigtaxprice().toPlainString());
      BipException error = assertThrows(BipException.class, () -> api.savePurchaseOrder(batch));
      assertEquals("BIP request failed (400): invalid supplier", error.getMessage());
      assertEquals("invalid supplier", error.getDetails().path("message").asText());
      assertEquals(2, saves.get());
    }
  }

  /** Builds a synthetic order containing all eight required business fields. */
  private static BipDataRequest<PurchaseOrderSaveRequest> purchaseOrder() {
    PurchaseOrderSaveHeader header = new PurchaseOrderSaveHeader();
    header.setPk_supplier("SUP");
    header.setPk_dept("DEPT");
    header.setVtrantypecode("21-01");
    header.setPk_org("ORG");
    PurchaseOrderSaveLine line = new PurchaseOrderSaveLine();
    line.setPk_material("MAT");
    line.setNastnum(new java.math.BigDecimal("1.25"));
    line.setNqtorigprice(new java.math.BigDecimal("10.00"));
    line.setNqtorigtaxprice(new java.math.BigDecimal("11.30"));
    PurchaseOrderSaveRequest item = new PurchaseOrderSaveRequest();
    item.setHeader(header);
    item.setLines(Collections.singletonList(line));
    BipDataRequest<PurchaseOrderSaveRequest> batch = new BipDataRequest<>();
    batch.setData(Collections.singletonList(item));
    return batch;
  }
}
