package cn.smallstrides.feign.aliyun.demo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.request.DescribeRegionsRequest;
import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.response.DescribeRegionsResponse;
import feign.Client;
import feign.Request;
import feign.Response;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import org.junit.Test;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

/**
 * Verifies configuration, signing, query objects, and decoding through a Spring client context.
 *
 * @author smallstrides
 */
public class AliYunDemoApplicationTest {
  @Test
  public void controllerUsesSignedAliyunClient() {
    try (ConfigurableApplicationContext context =
        new SpringApplicationBuilder(AliYunDemoApplication.class, StubTransport.class)
            .web(WebApplicationType.NONE)
            .run(
                "--aliyun.access-key-id=test-id",
                "--aliyun.access-key-secret=test-secret",
                "--spring.main.banner-mode=off")) {
      DescribeRegionsRequest request = new DescribeRegionsRequest();
      request.setAcceptLanguage("en-US");
      DescribeRegionsResponse response =
          context.getBean(AliYunDemoController.class).describeRegions(request);
      assertEquals("stub-request", response.getRequestId());
      assertEquals("cn-qingdao", response.getRegions().getRegion().get(0).getRegionId());
    }
  }

  /**
   * Registers a test transport without cloud access or real credentials.
   *
   * @author smallstrides
   */
  public static class StubTransport {
    @Bean
    public Client client() {
      return (request, options) -> {
        assertEquals(Request.HttpMethod.POST, request.httpMethod());
        assertTrue(request.url().contains("AcceptLanguage=en-US"));
        assertEquals("DescribeRegions", request.headers().get("x-acs-action").iterator().next());
        assertEquals("2014-05-26", request.headers().get("x-acs-version").iterator().next());
        assertTrue(
            request
                .headers()
                .get("Authorization")
                .iterator()
                .next()
                .startsWith("ACS3-HMAC-SHA256 Credential=test-id,"));
        return Response.builder()
            .status(200)
            .reason("OK")
            .request(request)
            .headers(
                Collections.singletonMap(
                    "Content-Type", Collections.singletonList("application/json")))
            .body(
                "{\"RequestId\":\"stub-request\",\"Regions\":{\"Region\":[{\"RegionId\":\"cn-qingdao\"}]}}",
                StandardCharsets.UTF_8)
            .build();
      };
    }
  }
}
