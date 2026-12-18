package cn.smallstrides.feign.spring.maycur.organization.usergroup;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.organization.usergroup.model.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * All enterprise user group and subgroup operations, sharing the existing enterprise proxy context.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-usergroupapi",
    contextId = "maycur-business",
    qualifiers = "maycur-usergroupapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface UserGroupApi {
  /**
   * Creates or updates at most 10 groups using the required userGroups wrapper.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/usergroup", consumes = "application/json")
  MaycurResponse<List<UserGroupBatchFailure>> save(@RequestBody SaveUserGroupsRequest request);

  /**
   * Deletes a group by path business code, without a JSON body.
   *
   * @param bizCode documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @DeleteMapping(value = "/api/openapi/usergroup/{bizCode}")
  MaycurResponse<Void> delete(@PathVariable("bizCode") String bizCode);

  /**
   * Queries groups by category using an offset.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/usergroup/list", consumes = "application/json")
  MaycurResponse<UserGroupPage> query(@RequestBody UserGroupQueryRequest request);

  /**
   * Queries groups by category using a one-based page number.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/usergroup/list/v2", consumes = "application/json")
  MaycurResponse<UserGroupV2Page> queryV2(@RequestBody UserGroupV2QueryRequest request);

  /**
   * Queries subgroups without omitting the table-only isDefault result.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/usergroup/sub/list", consumes = "application/json")
  MaycurResponse<SubgroupPage> subgroups(@RequestBody SubgroupQueryRequest request);

  /**
   * Queries members with the documented legacy PUT method and pagination schema.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PutMapping(value = "/api/openapi/sub/group/user", consumes = "application/json")
  MaycurResponse<SubgroupMembersPage> members(@RequestBody SubgroupMembersRequest request);

  /**
   * Queries members using the V2 POST method.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/sub/group/user/v2", consumes = "application/json")
  MaycurResponse<SubgroupMembersV2Page> membersV2(@RequestBody SubgroupMembersRequest request);

  /**
   * Adds subgroup members incrementally.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PutMapping(value = "/api/openapi/user/group/sub/assignee", consumes = "application/json")
  MaycurResponse<Void> addMembers(@RequestBody ChangeSubgroupMembersRequest request);

  /**
   * Deletes selected members using a DELETE JSON object.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @DeleteMapping(value = "/api/openapi/user/group/sub/assignee", consumes = "application/json")
  MaycurResponse<Void> removeMembers(@RequestBody ChangeSubgroupMembersRequest request);

  /**
   * Deletes explicitly selected non-default subgroups.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @DeleteMapping(value = "/api/openapi/user/group/sub", consumes = "application/json")
  MaycurResponse<Void> deleteSubgroups(@RequestBody DeleteSubgroupsRequest request);

  /**
   * Overwrites default subgroup membership using a data wrapper; no automatic replay.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(
      value = "/api/openapi/usergroup/update/default/assignee",
      consumes = "application/json")
  MaycurResponse<List<UserGroupBatchFailure>> updateDefaultMembers(
      @RequestBody UpdateDefaultGroupMembersRequest request);
}
