package cn.smallstrides.feign.spring.maycur.login;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurLoginFeignConfiguration;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

/**
 * Unauthenticated enterprise login contract, isolated from business interceptors.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-login",
    url = "${maycur.base-url}",
    configuration = MaycurLoginFeignConfiguration.class)
public interface MaycurLoginApi {
  /**
   * Acquires an enterprise token.
   *
   * @param request appCode, timestamp and SHA-256 secret
   * @return the login response (flat credentials or a data envelope)
   */
  @PostMapping(value = "/api/openapi/auth/login", consumes = "application/json")
  JsonNode login(@RequestBody Map<String, Object> request);
}
