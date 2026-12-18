package cn.smallstrides.feign.spring.maycur.organization.grade;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.organization.grade.model.*;
import org.springframework.web.bind.annotation.*;

/**
 * Enterprise grade synchronization, query and deletion.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-gradeapi",
    contextId = "maycur-business",
    qualifiers = "maycur-gradeapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface GradeApi {
  /**
   * Synchronizes at most 30 records in the documented object wrapper.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PutMapping(value = "/api/openapi/class/position", consumes = "application/json")
  MaycurResponse<Void> save(@RequestBody SaveGradeRequest request);

  /**
   * Queries records without automatic pagination.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/class/position/query", consumes = "application/json")
  MaycurResponse<GradePage> query(@RequestBody GradeQueryRequest request);

  /**
   * Deletes a business code through the URL path; no JSON body.
   *
   * @param businessCode documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @DeleteMapping(value = "/api/openapi/class/position/{businessCode}")
  MaycurResponse<Void> delete(@PathVariable("businessCode") String businessCode);
}
