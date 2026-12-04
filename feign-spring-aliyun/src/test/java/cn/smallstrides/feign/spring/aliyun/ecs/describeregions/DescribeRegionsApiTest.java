package cn.smallstrides.feign.spring.aliyun.ecs.describeregions;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import cn.smallstrides.feign.spring.HttpMessageConverterCodec;
import cn.smallstrides.feign.spring.SpringMvcContract;
import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.request.DescribeRegionsRequest;
import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.response.DescribeRegionsResponse;
import feign.Feign;
import feign.Request;
import feign.Response;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import org.junit.Test;

/**
 * Verifies requests and JSON decoding through the actual Feign contract without contacting Alibaba
 * Cloud.
 *
 * @author smallstrides
 */
public class DescribeRegionsApiTest {
  @Test
  public void sendsFiltersAndDecodesRegionDetails() {
    Request[] captured = new Request[1];
    String json =
        "{\"RequestId\":\"request-123\",\"Regions\":{\"Region\":[{"
            + "\"RegionId\":\"cn-qingdao\",\"LocalName\":\"华北1（青岛）\","
            + "\"RegionEndpoint\":\"ecs.cn-qingdao.aliyuncs.com\",\"Status\":\"available\"}]}}";
    DescribeRegionsRequest request = new DescribeRegionsRequest();
    request.setInstanceChargeType("PrePaid");
    request.setResourceType("disk");
    request.setAcceptLanguage("en-US");
    final DescribeRegionsResponse response = client(captured, json).describeRegions(request);
    assertEquals(Request.HttpMethod.POST, captured[0].httpMethod());
    assertQueryParameters(
        captured[0],
        "Format=JSON",
        "InstanceChargeType=PrePaid",
        "ResourceType=disk",
        "AcceptLanguage=en-US");
    assertNull(captured[0].body());
    assertEquals("DescribeRegions", captured[0].headers().get("Action").iterator().next());
    assertEquals("2014-05-26", captured[0].headers().get("Version").iterator().next());
    assertEquals("request-123", response.getRequestId());
    DescribeRegionsResponse.Region region = response.getRegions().getRegion().get(0);
    assertEquals("cn-qingdao", region.getRegionId());
    assertEquals("华北1（青岛）", region.getLocalName());
    assertEquals("ecs.cn-qingdao.aliyuncs.com", region.getRegionEndpoint());
    assertEquals("available", region.getStatus());
  }

  @Test
  public void defaultCallOmitsOptionalFiltersAndSupportsEmptyRegions() {
    Request[] captured = new Request[1];
    final DescribeRegionsResponse response =
        client(captured, "{\"RequestId\":\"empty\",\"Regions\":{\"Region\":[]}}").describeRegions();
    assertQueryParameters(captured[0], "Format=JSON");
    assertTrue(response.getRegions().getRegion().isEmpty());
  }

  @Test
  public void allowsPartialFilters() {
    Request[] captured = new Request[1];
    DescribeRegionsRequest request = new DescribeRegionsRequest();
    request.setAcceptLanguage("ja");
    client(captured, "{\"Regions\":{\"Region\":[]}}").describeRegions(request);
    assertQueryParameters(captured[0], "Format=JSON", "AcceptLanguage=ja");
  }

  /** Compares query parameter sets because object encoding does not guarantee ordering. */
  private static void assertQueryParameters(Request request, String... expected) {
    URI uri = URI.create(request.url());
    assertEquals("https", uri.getScheme());
    assertEquals("ecs.aliyuncs.com", uri.getHost());
    assertEquals("/", uri.getPath());
    assertEquals(
        new HashSet<>(Arrays.asList(expected)),
        new HashSet<>(Arrays.asList(uri.getRawQuery().split("&"))));
  }

  /** Builds a client with in-memory transport and the production contract and decoder. */
  private static DescribeRegionsApi client(Request[] captured, String json) {
    return Feign.builder()
        .contract(new SpringMvcContract())
        .decoder(new HttpMessageConverterCodec())
        .client(
            (request, options) -> {
              captured[0] = request;
              return Response.builder()
                  .status(200)
                  .reason("OK")
                  .request(request)
                  .headers(
                      Collections.singletonMap(
                          "Content-Type", Collections.singletonList("application/json")))
                  .body(json, StandardCharsets.UTF_8)
                  .build();
            })
        .target(DescribeRegionsApi.class, "https://ecs.aliyuncs.com");
  }
}
