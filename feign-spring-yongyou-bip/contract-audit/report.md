# BIP migration coverage

The source inventory contains 70 public business operations across five services and 67 distinct routes. All 70 operations are migrated. Four login proxies serve the base-data, bill, SRM and payment account contexts. The CSV includes every source service/method, destination interface, route, account group, request and response type.

## Model reconciliation

The source model inventory includes 3,603 declared fields. Of these, 3,584 belong to the 130 migrated bean files. The other 19 are represented by the complete response envelope and pagination (10), login result (7), and SRM status enum (2). Two duplicate aliases are consolidated, leaving 3,582 fields in the migrated bean files: SupplierQueryBipResponse.pkCountryCurrency and EnterpriseCustomerQueryBipResponse.currency both duplicated pk_country. The retained pk_country uses JsonNode to preserve scalar and object payloads. This is a deliberate source defect repair, not a guessed currency mapping.

Database-dependent AbstractPush behavior is replaced by the six-field dependency-free BipResponseMetadata carrier. The business callback interfaces LineResultBipResponse and RefreshLineNoRequest are excluded; their wire fields remain in the implementing DTOs. DTO helper methods that drive application push logic are not client protocol contracts.

## Deliberate behavior boundaries

- Base-data query wrappers preserve sender/data/pageInfo. BOH tracing retains its nested source request shape.
- Master-data wrappers contain only ufinterface. custCreateSupplier remains an unwrapped request.
- The two purchase-plan query methods no longer accept the pagination argument that the source ignored.
- Payment requests do not receive the source's hardcoded 2024 start date or a current-date mutation.
- Batch row errors are returned to callers without notifications, database lookups, or automatic retries.
- Unknown source return shapes use JsonNode. All operations return BipResponse with the original data type inside it.
- Custom package names identify enterprise integration boundaries, not independently verified platform-wide availability.

## Validation

The test suite exercises all 70 routes through container-created proxies and verifies all four account contexts. It also checks an independent legacy signature vector, RSA decryption of the transmitted query secret, Unicode body signing, token reuse, expiration and concurrent refresh, failure retry on subsequent calls, outer error details, row results, no automatic HTTP replay, every model and nested class through Jackson, ambiguous aliases, and BASIC/FULL log redaction without changing payload bytes.

No real credentials, business imports, or live platform requests are used. Compatibility is verified with the original implementation; this migration does not claim certification against every server deployment.
