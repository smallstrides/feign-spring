# Organization contract notes

These 38 enterprise operations were checked against the frozen official articles,
inline tables, linked type descriptions and sample key/type shapes. Explicit field
bindings, source SHA-256 and required test names are in contract-reviews.json. The
raw documents remain in the ignored local snapshot; no sample personal values are
copied into source code or tests.

## Department contracts

- [Batch synchronization](https://openapi-ng.maycur.com/org/department/batchSaveDepartment.html)
  sends a top-level array, not a wrapper object. Fields include visibility targets,
  dynamic custom fields, updateCustomObject, isCompany and language names. Null means
  omitted; empty lists/objects, empty strings and explicit false retain their
  documented clearing/update semantics. Visibility target type and business code
  are modeled separately. Department sortNumber must be between 0 and 10000 exclusive.
- [Deletion](https://openapi-ng.maycur.com/org/department/batchDeleteDepartment.html)
  is DELETE with an identifier array, at most 200 entries, and independent failures.
  Departments containing active staff cannot be deleted; this remains a server rule.
- [Category synchronization](https://openapi-ng.maycur.com/org/department/group/batchSaveDepartmentGroup.html)
  is an array of category records, each with at most 500 linked departments.
  includeChildDept is a literal string flag, not an invented boolean conversion.
- [V1 search](https://openapi-ng.maycur.com/org/department/departmentListSearch.html)
  uses offset and returns total/offset/pageSize. [V2 search](https://openapi-ng.maycur.com/org/department/departmentListSearchV2.html)
  uses pageNo and update bounds; its updatedBy field means update timestamp. Both
  have a page size maximum of 100 and default of 50. Requests do not paginate implicitly.
- [Child lookup](https://openapi-ng.maycur.com/org/department/departmentQuery.html)
  wraps results in data.departments. hasDepartments is string in the table and boolean
  in the example; JsonNode preserves either scalar without discarding information.
- [Root lookup](https://openapi-ng.maycur.com/org/department/getDepartmentRoot.html)
  is a bodyless GET. Language names remain an open-ended map of strings.

## Employee contracts

- [Full synchronization](https://openapi-ng.maycur.com/org/employee/batchSaveEmployee.html),
  [partial synchronization](https://openapi-ng.maycur.com/org/employee/batchSaveEmployee-part.html)
  and [DingTalk synchronization](https://openapi-ng.maycur.com/org/employee/batchSaveEmployee-dingtalk.html)
  have separate request types. Endpoint-local fields take precedence over the older
  shared EmployeeForm page. This includes expectedResignationDate, updateCustomObject,
  fillOptionDefault and i18nName where documented. Batch maximum is 200. Partial-sync
  transmitted departments replace the membership set; omitted fields do not.
- [Employee resignation](https://openapi-ng.maycur.com/org/employee/batchDeleteEmployee.html)
  sends an identifier array using DELETE, at most 200 entries.
- [Details](https://openapi-ng.maycur.com/org/employee/employeeDetails.html)
  accept at most 100 IDs. The table specifies idInfo as a list, but the example uses
  one object. The response model accepts either shape as a typed list; synchronization
  requests retain the documented list shape. No acceptance of singleton request
  documents is inferred from this response-only discrepancy.
- Details include every documented payment account field. The misspelling persoanal
  remains literal. The repeated identification row maps to the same Java property.
  Sample-only residences.includeChildPlace and accounts.accountType are included;
  no undocumented accountType enum is inferred. Payment/identity fields may contain
  sensitive data; FULL logging is owned and enabled by the application.
- [V1 employee list](https://openapi-ng.maycur.com/org/employee/employeeListQuery.html)
  includes pagination metadata from its example. [V2](https://openapi-ng.maycur.com/org/employee/employeeListQueryV2.html)
  uses pageNo and includes the table-only updatedBy update timestamp. Page size is
  at most 100, default 50. [Department-tree employees](https://openapi-ng.maycur.com/org/employee/queryEmployeesByDepartmentCode.html)
  retain all matching department business codes.
- [Employee department lookup](https://openapi-ng.maycur.com/org/employee/queryDepartmentByemployeeId.html)
  has array roots on both request and data; fullName is a string on this operation.
  Its prose says no batch support while the limit says 100. The array contract is
  preserved and the contradictory batching guidance remains unresolved.
- [Membership changes](https://openapi-ng.maycur.com/org/employee/removeEmployeesFromDepartment.html)
  use a departmentChangeInfos wrapper and at most 200 items. Replacement departments
  are needed when removal would leave the employee without a department; the server
  owns this state-dependent check.
- [ID mapping](https://openapi-ng.maycur.com/org/employee/employeeIdMapDingtalk.html)
  supports at most five IDs, a JSON ids array and the idType URL selector (empId default,
  userId for DingTalk). Optional args/linkDetail/nonBizError envelope metadata is retained.
- [Resignation authorization](https://openapi-ng.maycur.com/org/employee/authorizeWhenDimissing.html)
  takes literal yyyy-MM-dd HH:mm:ss expiry text. The returned data is an object with
  code per the example; prose calling it a string is imprecise. No timezone is inferred.

## User group, position, grade and role contracts

- [User group save](https://openapi-ng.maycur.com/org/userGroup/editUserGroup.html)
  requires a userGroups wrapper (example-only wrapper evidence), at most 10 groups and
  at most 50 subgroups per import. The default subgroup has a distinct small schema.
  fullReload is required in the table but described with a false default; send it
  explicitly. True replaces existing subgroups and may affect workflow assignments.
- User group conditions preserve all department scopes, internal/external references,
  comparisons and default membership fields. The table uses referenceDatas.detailBizCodes,
  while the example uses details; both names are retained separately. The table's
  loanFormlAmount and example's loanFormAmount are likewise distinct. Acceptance of
  either variant must be confirmed upstream; no silent alias or automatic duplication
  is applied. NACK data can be an array of group-specific error details and is retained.
- [Default membership overwrite](https://openapi-ng.maycur.com/org/userGroup/updateUserGroupDefaultGroup.html)
  requires a data wrapper, at most 10 groups, and overwrites only default membership.
  It is distinct from [incremental addition](https://openapi-ng.maycur.com/org/userGroup/addUserSubgroupAssignee.html)
  and [incremental removal](https://openapi-ng.maycur.com/org/userGroup/deleteUserSubgroupAssignee.html).
- [Subgroup deletion](https://openapi-ng.maycur.com/org/userGroup/deleteUserSubgroup.html)
  never assumes omission means delete-all. Default subgroup deletion is disallowed by
  the server. [Group deletion](https://openapi-ng.maycur.com/org/userGroup/deleteUserGroup.html)
  is a bodyless path DELETE.
- [Category V1](https://openapi-ng.maycur.com/org/userGroup/queryUserGroupByCategory.html),
  [category V2](https://openapi-ng.maycur.com/org/userGroup/queryUserGroupByCategoryV2.html)
  and [subgroup queries](https://openapi-ng.maycur.com/org/userGroup/querySubUserGroup.html)
  have integer business identifiers in tables but string examples. JsonNode preserves
  the supplied scalar representation; no particular server coercion is assumed.
  V1 has sample-only hasNextPage. Affiliated companies remain modeled although marked
  pending rollout. Subgroup isDefault is table-only and is not omitted.
- [Legacy member lookup](https://openapi-ng.maycur.com/org/userGroup/queryUserSubgroupAssignee.html)
  is PUT with extensive pagination metadata; [V2](https://openapi-ng.maycur.com/org/userGroup/queryUserSubgroupAssigneeV2.html)
  is POST with a smaller page shape. Pagination is numeric per table; examples use
  strings inconsistently. Page size maximum is 100, pageNo minimum is 1.
- [Positions](https://openapi-ng.maycur.com/org/userGroup/batchSavePosition.html)
  use a positions wrapper; [grades](https://openapi-ng.maycur.com/org/userGroup/batchSaveLevel.html)
  use classPositions. Both support at most 30 records and require name or nameEn.
  Each has separate query and path DELETE operations. Query hasNextPage is sample-only.
  Grade priority is numeric and superior is a business code. Queries preserve inclusive
  update bounds without inventing an undocumented timestamp unit.
- [Role list](https://openapi-ng.maycur.com/org/role/roleQuerey.html) is a bodyless GET
  returning an array. [Assignments](https://openapi-ng.maycur.com/org/role/queryRoleAssignment.html)
  retain all pagination fields and nested permission groups. Type is USER/GROUP/DEPARTMENT;
  page size maximum is 100. An empty dataPermGroupCode means unrestricted data visibility.

## Verification boundaries

All organization operations use local HTTP tests through container-created proxies.
They reuse enterprise authentication, preserve NACK details and never automatically
retry writes. This is local contract evidence, not tenant authorization or live API
verification. Document conflicts are retained above instead of guessed away.
