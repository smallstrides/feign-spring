package cn.smallstrides.feign.spring.bip;

import cn.smallstrides.feign.spring.FeignBuilderCustomizer;
import org.springframework.context.annotation.*;

/**
 * Login transport clears inherited interceptors so authentication never recursively authenticates.
 *
 * @author smallstrides
 */
@Import(BipTransportConfiguration.class)
public class BipLoginConfiguration {
  /**
   * @return final policy clearing business interceptors for the login proxy only
   */
  @Bean
  public FeignBuilderCustomizer bipLoginInterceptors() {
    return builder -> builder.requestInterceptors(java.util.Collections.emptyList());
  }
}
