package cn.smallstrides.feign.spring.bip;

import org.springframework.context.annotation.*;
import org.springframework.core.type.AnnotatedTypeMetadata;

/**
 * Explicitly enables BIP provider configuration following the existing provider modules.
 *
 * @author smallstrides
 */
public final class BipEnableCondition implements Condition {
  @Override
  public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
    return "true".equalsIgnoreCase(context.getEnvironment().getProperty("bip.enable"));
  }
}
