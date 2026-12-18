package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.FeignBuilderCustomizer;
import cn.smallstrides.feign.spring.HttpMessageConverterCodec;
import feign.Request;
import feign.Retryer;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Import;

/**
 * Login-only client configuration, isolated from business authentication interceptors.
 *
 * @author smallstrides
 */
@Conditional(MaycurEnableCondition.class)
@Import(MaycurLoggingConfiguration.class)
public class MaycurLoginFeignConfiguration {
  /**
   * @return one JSON codec bean serving both encoder and decoder roles
   */
  @Bean
  public HttpMessageConverterCodec maycurLoginCodec() {
    return new HttpMessageConverterCodec();
  }

  /**
   * Excludes inherited interceptors so authentication cannot recursively authenticate itself.
   *
   * @return login-only no-retry, no-redirect and configurable-logging policy
   */
  @Bean
  public FeignBuilderCustomizer maycurLoginPolicy() {
    return builder ->
        builder
            .requestInterceptors(Collections.emptyList())
            .retryer(Retryer.NEVER_RETRY)
            .options(new Request.Options(10, TimeUnit.SECONDS, 30, TimeUnit.SECONDS, false));
  }
}
