package cn.smallstrides.feign.spring.aliyun.ecs.describeregions;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.aliyun.AliYunConfiguration;
import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.request.DescribeRegionsRequest;
import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.response.DescribeRegionsResponse;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Queries ECS regions.
 *
 * @see <a
 *     href="https://help.aliyun.com/zh/ecs/developer-reference/api-ecs-2014-05-26-describeregions">DescribeRegions
 *     API documentation</a>
 * @author smallstrides
 */
@FeignClient(
    name = "ecs-regions",
    url = "https://ecs.aliyuncs.com",
    configuration = AliYunConfiguration.class)
public interface DescribeRegionsApi {

  /**
   * Queries regions using server defaults: pay-as-you-go instances and Simplified Chinese names.
   *
   * @return request ID and region list
   */
  default DescribeRegionsResponse describeRegions() {
    return describeRegions(new DescribeRegionsRequest());
  }

  /**
   * Queries regions by billing model, resource type, and language; unset fields use server
   * defaults.
   *
   * @param request region filters; unset fields use server defaults
   * @return request ID and region list; availability is exposed by {@link
   *     DescribeRegionsResponse.Region#getStatus()}
   */
  @PostMapping(
      value = "/",
      params = "Format=JSON",
      headers = {"Action=DescribeRegions", "Version=2014-05-26"},
      produces = "application/json")
  DescribeRegionsResponse describeRegions(@ModelAttribute DescribeRegionsRequest request);
}
