package cn.smallstrides.feign.spring.maycur;

import cn.smallstrides.feign.spring.*;
import feign.*;
import feign.codec.*;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import org.springframework.context.annotation.*;

/**
 * Declarative platform login codecs and no-authentication policy.
 *
 * @author smallstrides
 */
@Conditional(MaycurPlatformEnableCondition.class)
@Import(MaycurLoggingConfiguration.class)
public class MaycurPlatformLoginConfiguration {
  /**
   * @return JSON-only authorization decoder, independent of response media types
   */
  @Bean
  public Decoder maycurPlatformLoginDecoder() {
    return new MaycurResponseDecoder();
  }

  /**
   * @return JSON encoder without exposing a second Decoder bean through the codec's runtime type
   */
  @Bean
  public Encoder maycurPlatformLoginEncoder() {
    HttpMessageConverterCodec codec = new HttpMessageConverterCodec();
    return codec::encode;
  }

  /**
   * @return policy removing inherited business interceptors and automatic retries
   */
  @Bean
  public FeignBuilderCustomizer maycurPlatformLoginPolicy() {
    return builder ->
        builder
            .requestInterceptors(Collections.emptyList())
            .retryer(Retryer.NEVER_RETRY)
            .options(new Request.Options(10, TimeUnit.SECONDS, 30, TimeUnit.SECONDS, false));
  }
}
