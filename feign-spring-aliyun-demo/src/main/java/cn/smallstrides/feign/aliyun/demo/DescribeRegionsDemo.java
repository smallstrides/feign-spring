package cn.smallstrides.feign.aliyun.demo;

import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.DescribeRegionsApi;
import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.response.DescribeRegionsResponse;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Starts the Spring client context, calls DescribeRegions, and closes the context.
 *
 * @author smallstrides
 */
public class DescribeRegionsDemo {
  /**
   * Sets the args.
   *
   * @param args Spring Boot configuration overrides
   */
  public static void main(String[] args) {
    try (ConfigurableApplicationContext context =
        new SpringApplicationBuilder(AliYunDemoApplication.class)
            .web(WebApplicationType.NONE)
            .run(args)) {
      DescribeRegionsResponse response =
          context.getBean(DescribeRegionsApi.class).describeRegions();
      printRegions(response);
    }
  }

  /** Prints query results without exposing signatures or access credentials. */
  private static void printRegions(DescribeRegionsResponse response) {
    System.out.println("DescribeRegions RequestId=" + response.getRequestId());
    if (response.getRegions() == null || response.getRegions().getRegion() == null) {
      throw new IllegalStateException("DescribeRegions response is missing Regions.Region");
    }
    System.out.println("Region count=" + response.getRegions().getRegion().size());
    for (DescribeRegionsResponse.Region region : response.getRegions().getRegion()) {
      System.out.println(
          region.getRegionId()
              + " | "
              + region.getLocalName()
              + " | "
              + region.getRegionEndpoint());
    }
  }
}
