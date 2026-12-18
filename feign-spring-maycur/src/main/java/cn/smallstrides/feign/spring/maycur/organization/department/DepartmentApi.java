package cn.smallstrides.feign.spring.maycur.organization.department;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurBatchResult;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.organization.department.model.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Enterprise department APIs sharing the existing enterprise authentication; no facade or separate
 * login implementation.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-departmentapi",
    contextId = "maycur-business",
    qualifiers = "maycur-departmentapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface DepartmentApi {
  /**
   * Retrieves the root department without a request body.
   *
   * @return typed service result; failures retain the full envelope
   */
  @GetMapping(value = "/api/openapi/org/root/department")
  MaycurResponse<RootDepartment> root();

  /**
   * Searches departments with offset pagination; no automatic pagination.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/org/department/search", consumes = "application/json")
  MaycurResponse<DepartmentPage> search(@RequestBody DepartmentSearchRequest request);

  /**
   * Searches departments using pageNo and millisecond update bounds.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/org/department/search/v2", consumes = "application/json")
  MaycurResponse<DepartmentV2Page> searchV2(@RequestBody DepartmentSearchV2Request request);

  /**
   * Queries only first-level children of the selected department.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/dept/child", consumes = "application/json")
  MaycurResponse<DepartmentChildren> children(@RequestBody DepartmentChildrenRequest request);

  /**
   * Synchronizes a top-level array of departments; null, empty and false values remain distinct.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/org/department/batch", consumes = "application/json")
  MaycurResponse<MaycurBatchResult> save(@RequestBody List<SaveDepartmentRequest> request);

  /**
   * Deletes at most 200 department identifiers in a JSON array; items can fail independently.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @DeleteMapping(value = "/api/openapi/org/department/batch", consumes = "application/json")
  MaycurResponse<MaycurBatchResult> delete(@RequestBody List<DeleteDepartmentRequest> request);

  /**
   * Creates or updates department categories in one explicit batch.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/org/department/group/batch", consumes = "application/json")
  MaycurResponse<MaycurBatchResult> saveGroups(
      @RequestBody List<SaveDepartmentGroupRequest> request);
}
