package cn.smallstrides.feign.aliyun.demo;

import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.DescribeRegionsApi;
import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.request.DescribeRegionsRequest;
import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.response.DescribeRegionsResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RestController;

/**
 * Delegates local region queries to the Alibaba Cloud client.
 *
 * @author smallstrides
 */
@RestController
public class AliYunDemoController {
  private final DescribeRegionsApi api;

  /**
   * Sets the api.
   *
   * @param api region client configured with ACS3 signing
   */
  public AliYunDemoController(DescribeRegionsApi api) {
    this.api = api;
  }

  /**
   * Queries regions with optional instanceChargeType, resourceType, and acceptLanguage filters.
   *
   * @param request optional region filters
   * @return request ID and region details returned by Alibaba Cloud
   */
  @GetMapping("/demo/aliyun/regions")
  public DescribeRegionsResponse describeRegions(@ModelAttribute DescribeRegionsRequest request) {
    return api.describeRegions(request);
  }
}
