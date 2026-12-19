package cn.smallstrides.feign.spring.bip;

import static org.junit.Assert.*;

import cn.smallstrides.feign.spring.EnableFeignClients;
import cn.smallstrides.feign.spring.authentication.*;
import cn.smallstrides.feign.spring.bip.basedata.BaseDataApi;
import cn.smallstrides.feign.spring.bip.basedata.model.*;
import cn.smallstrides.feign.spring.bip.bill.BillApi;
import cn.smallstrides.feign.spring.bip.bill.model.*;
import cn.smallstrides.feign.spring.bip.login.*;
import cn.smallstrides.feign.spring.bip.login.model.*;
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
        BaseDataApi.class,
        BillApi.class,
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
      BaseDataApi api = context.getBean(BaseDataApi.class);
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
      context.getBean(BillApi.class).queryBusinessUnit(new BusinessUnitQueryBipRequest());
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
          context.getBean(BillApi.class).refreshLinePutIntoStorage(batch).getData();
      assertEquals(2, rows.size());
      assertEquals("rejected row", rows.get(1).getMessage());
      unavailable.set(true);
      try {
        context.getBean(BillApi.class).queryBusinessUnit(new BusinessUnitQueryBipRequest());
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
}
