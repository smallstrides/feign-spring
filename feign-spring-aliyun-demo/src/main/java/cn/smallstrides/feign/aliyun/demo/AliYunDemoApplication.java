package cn.smallstrides.feign.aliyun.demo;

import cn.smallstrides.feign.spring.EnableFeignClients;
import cn.smallstrides.feign.spring.aliyun.ecs.describeregions.DescribeRegionsApi;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Starts the Alibaba Cloud Feign demo application.
 *
 * @author smallstrides
 */
@SpringBootApplication
@EnableFeignClients(clients = DescribeRegionsApi.class)
public class AliYunDemoApplication {
  /**
   * Sets the args.
   *
   * @param args Spring Boot arguments
   */
  public static void main(String[] args) {
    SpringApplication.run(AliYunDemoApplication.class, args);
  }
}
