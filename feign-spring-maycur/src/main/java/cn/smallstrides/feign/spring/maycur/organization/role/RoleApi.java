package cn.smallstrides.feign.spring.maycur.organization.role;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.organization.role.model.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Enterprise role lookup APIs using shared authentication.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-roleapi",
    contextId = "maycur-business",
    qualifiers = "maycur-roleapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface RoleApi {
  /**
   * Lists enterprise roles with no body.
   *
   * @return typed service result; failures retain the full envelope
   */
  @GetMapping(value = "/api/openapi/role/list")
  MaycurResponse<List<RoleRecord>> list();

  /**
   * Queries role assignment groups and nested assignments.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/role/assignment", consumes = "application/json")
  MaycurResponse<RoleAssignmentPage> assignments(@RequestBody RoleAssignmentRequest request);
}
