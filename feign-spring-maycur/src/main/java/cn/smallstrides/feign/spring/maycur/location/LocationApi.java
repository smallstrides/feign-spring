package cn.smallstrides.feign.spring.maycur.location;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.location.model.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Enterprise location hierarchy lookup.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-locationapi",
    contextId = "maycur-business",
    qualifiers = "maycur-locationapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface LocationApi {
  /**
   * Looks up address hierarchies using the documented naked array of fullCode strings.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/location/parent/level/info", consumes = "application/json")
  MaycurResponse<List<PlaceHierarchy>> hierarchies(@RequestBody List<String> request);
}
