package cn.smallstrides.feign.spring.aliyun;

import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;

/**
 * Enables Alibaba Cloud client configuration explicitly.
 *
 * @author smallstrides
 */
public class AliYunEnableCondition implements Condition {

  /** {@inheritDoc} */
  @Override
  public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
    // Read the opt-in setting from the environment.
    String enable = context.getEnvironment().getProperty("aliyun.enable");
    // Enable configuration only when explicitly set to true.
    return "true".equalsIgnoreCase(enable);
  }
}
