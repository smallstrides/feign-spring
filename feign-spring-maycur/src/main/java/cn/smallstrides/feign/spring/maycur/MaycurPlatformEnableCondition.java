package cn.smallstrides.feign.spring.maycur;

import org.springframework.context.annotation.*;
import org.springframework.core.type.AnnotatedTypeMetadata;

/**
 * Enables platform authentication separately from enterprise integration.
 *
 * @author smallstrides
 */
public class MaycurPlatformEnableCondition implements Condition {
  /** {@inheritDoc} */
  @Override
  public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
    return "true".equalsIgnoreCase(context.getEnvironment().getProperty("maycur.platform.enable"));
  }
}
