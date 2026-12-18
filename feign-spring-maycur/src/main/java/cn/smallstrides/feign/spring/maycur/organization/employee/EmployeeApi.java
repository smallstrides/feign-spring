package cn.smallstrides.feign.spring.maycur.organization.employee;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurBatchResult;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.organization.employee.model.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * All enterprise employee operations. Uses the existing enterprise authentication and never
 * constructs manual Feign proxies.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-employeeapi",
    contextId = "maycur-business",
    qualifiers = "maycur-employeeapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface EmployeeApi {
  /**
   * Synchronizes complete employee records in a top-level JSON array.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/employee/batch", consumes = "application/json")
  MaycurResponse<MaycurBatchResult> save(@RequestBody List<SaveEmployeeRequest> request);

  /**
   * Synchronizes selected employee fields; transmitted departments become the final membership set.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/employee/part/batch", consumes = "application/json")
  MaycurResponse<MaycurBatchResult> update(@RequestBody List<UpdateEmployeeRequest> request);

  /**
   * Synchronizes DingTalk-specific employee records using its distinct request model.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/employee/dingTalk/batch", consumes = "application/json")
  MaycurResponse<MaycurBatchResult> saveDingTalk(
      @RequestBody List<DingTalkEmployeeRequest> request);

  /**
   * Marks at most 200 employees as resigned with independent item failures.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @DeleteMapping(value = "/api/openapi/employee/batch", consumes = "application/json")
  MaycurResponse<MaycurBatchResult> resign(@RequestBody List<EmployeeIdentifier> request);

  /**
   * Retrieves up to 100 employee details, optionally including payment accounts.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/employee/details", consumes = "application/json")
  MaycurResponse<List<EmployeeDetail>> details(@RequestBody EmployeeDetailsRequest request);

  /**
   * Queries the employee list with offset-based pagination.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/employee/basic/information", consumes = "application/json")
  MaycurResponse<EmployeePage> list(@RequestBody EmployeeListRequest request);

  /**
   * Queries the employee list using a one-based page number.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/employee/basic/information/v2", consumes = "application/json")
  MaycurResponse<EmployeeV2Page> listV2(@RequestBody EmployeeListV2Request request);

  /**
   * Queries employees in a department tree with explicit pagination.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(
      value = "/api/openapi/employee/basic/queryByDepartmentCode",
      consumes = "application/json")
  MaycurResponse<DepartmentEmployeePage> byDepartment(
      @RequestBody EmployeesByDepartmentRequest request);

  /**
   * Queries employee departments using a top-level identifier array; source batch guidance is
   * contradictory.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/employee/dept", consumes = "application/json")
  MaycurResponse<List<EmployeeDepartmentDetail>> departments(
      @RequestBody List<EmployeeIdentifier> request);

  /**
   * Removes selected department memberships and optionally assigns replacements.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(
      value = "/api/openapi/employee/changeDepartments/batch",
      consumes = "application/json")
  MaycurResponse<MaycurBatchResult> changeDepartments(
      @RequestBody ChangeEmployeeDepartmentsRequest request);

  /**
   * Maps up to five IDs; omitted idType defaults to empId, while userId selects DingTalk user IDs.
   *
   * @param idType empId or userId, or null for the server default
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/employee/search/user/ids", consumes = "application/json")
  MaycurResponse<List<EmployeeIdMapping>> mapIds(
      @RequestParam(value = "idType", required = false) String idType,
      @RequestBody EmployeeIdMappingRequest request);

  /**
   * Creates or updates an explicit resignation delegation; the code is required for an update.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/auth/resign", consumes = "application/json")
  MaycurResponse<ResignationDelegationResult> authorizeResignation(
      @RequestBody ResignationDelegationRequest request);
}
