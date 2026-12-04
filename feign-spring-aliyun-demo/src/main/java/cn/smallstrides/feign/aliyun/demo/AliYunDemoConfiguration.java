package cn.smallstrides.feign.aliyun.demo;

import cn.smallstrides.feign.spring.aliyun.AliYunProperties;
import feign.Request;
import java.util.concurrent.TimeUnit;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.util.Assert;

/**
 * Supplies demo credentials and network timeout options.
 *
 * @author smallstrides
 */
@Configuration
public class AliYunDemoConfiguration {
  /**
   * Loads credentials from application configuration and fails initialization if required values
   * are absent.
   */
  @Bean
  public AliYunProperties aliYunProperties(Environment environment) {
    String keyId =
        requiredCredential(environment, "aliyun.access-key-id", "ALIBABA_CLOUD_ACCESS_KEY_ID");
    String secret =
        requiredCredential(
            environment, "aliyun.access-key-secret", "ALIBABA_CLOUD_ACCESS_KEY_SECRET");
    String token = environment.getProperty("aliyun.security-token", "");
    return new AliYunProperties() {
      @Override
      public String configNo() {
        return "aliyun-demo";
      }

      @Override
      public String accessKeyId() {
        return keyId;
      }

      @Override
      public String accessKeySecret() {
        return secret;
      }

      @Override
      public String securityToken() {
        return token;
      }
    };
  }

  /** Sets connection and read timeouts to bound network waits. */
  @Bean
  public Request.Options aliyunRequestOptions() {
    return new Request.Options(10, TimeUnit.SECONDS, 30, TimeUnit.SECONDS, false);
  }

  /** Validates environment configuration without including credential values in errors. */
  private static String requiredCredential(
      Environment environment, String property, String variable) {
    String value = environment.getProperty(property);
    Assert.hasText(value, "Please configure " + variable);
    return value;
  }
}
