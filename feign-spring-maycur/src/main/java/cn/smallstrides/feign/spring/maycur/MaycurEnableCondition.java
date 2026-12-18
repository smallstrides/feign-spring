package cn.smallstrides.feign.spring.maycur;

import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;

/**
 * Enables Maycur client configuration explicitly, following the Alibaba Cloud module pattern.
 *
 * @author smallstrides
 */
public class MaycurEnableCondition implements Condition {
  /** {@inheritDoc} */
  @Override
  public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
    return "true".equalsIgnoreCase(context.getEnvironment().getProperty("maycur.enable"));
  }
}
