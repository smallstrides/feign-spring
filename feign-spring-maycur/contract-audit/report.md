# Maycur full-contract census

**Status: implementation in progress; this report is not full SDK completion or live-service sign-off.**

Source: [official Maycur documentation](https://openapi-ng.maycur.com/).
Capture started 2026-12-11T04:15:15Z. Original page hashes and capture times are recorded in snapshot-manifest.json.
The scope is all same-site HTML/Markdown documentation linked by navigation, article links and search metadata. It cannot establish that upstream has no unlinked or unpublished interfaces.

## Measured baseline

| Measure | Count |
| --- | ---: |
| Discovered document URLs | 571 |
| Successfully fetched documents | 560 |
| Failed linked documents (all 404) | 11 |
| Method/path/service operation candidates | 356 |
| Candidates with an explicit recoverable HTTP method | 353 |
| Source tables, including enums/errors | 1538 |
| Extracted field rows | 9708 |
| Expanded field-path candidates | 11651 |
| Parsed example shapes | 974 |
| Examples needing syntax review | 79 |
| Independently extracted page/path observations | 360 |
| Independent observations absent from primary extractor | 0 |
| Existing Java API operations | 70 |
| Locally verified source contracts in this ledger | 67 |
| Candidates without Java implementations | 281 |
| Existing operations still awaiting full contract review | 3 |
| Operations explicitly excluded by the user | 5 |

The organization family contributes 38 implemented enterprise operations (departments, employees, user groups, positions, grades and roles). Their 478 source field rows and sample-only keys have explicit bindings; details are in organization-contract-notes.md. Other families remain in progress.

An additional 26 company/account/ledger/rate/location/tax/cost/credit operations have 529 explicit source-row bindings, including linked schemas and combined-field expansion. See foundation-contract-notes.md. Raw JSON is retained only for explicitly undocumented or conflicting nested shapes.

Operation candidates are provisional. They include one browser SSO route and separate-service duplicates. A same method/path does not establish the same authentication or host contract. Existing Java presence is not counted as full field coverage. Reviewed contracts have explicit table/example field bindings and passing local protocol tests; this is not a live verification claim.

## Discovery and independent reconciliation

- Navigation exposes 546 distinct HTML/root targets in the independent scan. Search metadata lists only 360 pages; 186 navigation pages are absent from search.
- Recursive article traversal also discovers 14 raw Markdown payloads served with an HTML MIME type. Their links were rendered and followed separately.
- The independent route scanner observes 360 page/path pairs. The primary parser accounts for all of them. This cross-check tests discovery, not semantic field correctness.
- Primary-only observations remain explicit: the DingTalk SSO reference, browser /sso redirect and a returned /api/web document link. They are not silently converted into outbound SDK methods.
- The independent review caught and corrected a prefix bug (api/ inside openapi/), metadata in list items, a route without /api, shared method declarations and variable-name versus display-label columns.
- Source examples are retained as keys/types only, never copied credential values. One request-wrapper table conflicts with a flat example; see catalog/example-issues.json.

## Operation ledger by source family

| Source family | Candidate count |
| --- | ---: |
| account | 4 |
| accountbook | 4 |
| accrual | 6 |
| auth | 2 |
| budget | 31 |
| carmileage | 3 |
| cascade | 3 |
| chat | 1 |
| cost | 4 |
| credit | 2 |
| custom | 2 |
| develop-guide | 1 |
| exchangerate | 2 |
| expense | 11 |
| expense-type | 1 |
| forms | 99 |
| integration | 23 |
| invoice | 7 |
| legal-entity | 8 |
| location | 1 |
| org | 38 |
| other | 17 |
| pay | 21 |
| platform | 18 |
| reference-data-detail | 8 |
| sign | 2 |
| tax-management | 2 |
| tradingpartner | 9 |
| voucher | 26 |

The inbound/external-integration pages also remain in catalog/pages.json and fields.json even when they define no fixed Maycur-hosted route. Inbound callback reception is outside the library scope by user decision; source pages remain visible and are not counted as implemented. See scope-decisions.json.

## Missing methods and scope decisions

User decision: isolate platform credentials, base URL and token cache. Todo 2.0 and 3.0 message APIs are excluded and their implementation has been removed. Only outbound calls to Maycur are in scope; do not implement callback handlers or inbound payload DTOs.

| Route | Source | Required action |
| --- | --- | --- |
| `/api/openapi/voucher/accountingsubject/customoption/delete/attribute` | [source](https://openapi-ng.maycur.com/voucher/voucherAccountingSubjectCustomoptionDelete.html) | HTTP method not specified; obtain authoritative confirmation |
| `/openapi/callout/query` | [source](https://openapi-ng.maycur.com/other/calloutFailureQuery.html) | HTTP method not specified; obtain authoritative confirmation |
| `/sso` | [source](https://openapi-ng.maycur.com/auth/independentUserSsoLogInDesc.html) | Browser redirect scope, not an assumed Feign method |

## Other specific contract gaps

| Route | Issue | Source |
| --- | --- | --- |
| `/api/openapi/corp-unsettled/verify/items` | Endpoint prose says entToken while the global call guide specifies tokenId and entCode. The endpoint does not define how entToken maps to the existing login credentials. | [source](https://openapi-ng.maycur.com/accountbook/corpUnsettledVerifyItemSearch.html) |

Do not guess POST from a JSON body or DELETE from a route name. These gaps block the affected contracts, not source discovery.

## Broken schema references

| URL | Status |
| --- | --- |
| https://openapi-ng.maycur.com/forms/forms/inputFields/noTaxInput.md | 404 |
| https://openapi-ng.maycur.com/forms/inputFields/customObject.md | 404 |
| https://openapi-ng.maycur.com/forms/queryFields/customObject.md | 404 |
| https://openapi-ng.maycur.com/integrated-external/webhook/Input.md | 404 |
| https://openapi-ng.maycur.com/integrated-external/webhook/customObject.md | 404 |
| https://openapi-ng.maycur.com/integrated-external/webhook/eInput.md | 404 |
| https://openapi-ng.maycur.com/integrated-external/webhook/t.md | 404 |
| https://openapi-ng.maycur.com/integration/flow/queryFields/attachmentInput.md | 404 |
| https://openapi-ng.maycur.com/platform/enterprise/commonClasses/responseCode.md | 404 |
| https://openapi-ng.maycur.com/platform/messages/commonClasses/responseCode.md | 404 |
| https://openapi-ng.maycur.com/queryFields/customObject.md | 404 |

The independent notes identify likely replacements for several obvious relative-link typos. These are evidence associations, not silent redirects. Ambiguous CustomObject and attachment references remain unresolved. The extra Markdown-only CustomObject link was discovered after the independent 570-URL snapshot, bringing the closure to 571.

## Field and schema gaps

| Category | Count |
| --- | ---: |
| documented_dynamic_shape | 134 |
| linked_type_unavailable | 135 |
| multiple_possible_type_tables | 7 |
| unexpanded_object_shape | 155 |
| unresolved_named_type | 392 |

These are field-level occurrences, not unique missing model counts. Documented dynamic custom fields are separated from unresolved named types. Type-link graphs are source candidates; table-relative paths must still be checked against actual wire examples. Request headers, conditional requirements, enum tables and error-code tables remain part of review.
There are 121 tables needing classification, often enums, errors or special headers. Their rows are preserved in pages.json rather than discarded.
The earlier live query returned text/plain for JSON and a richer PageHelper envelope than the example. Such implementation/production differences must be added as reviewed evidence, not used to rewrite unrelated contracts.

## Implementation gates and delivery order

1. Finish page/table classification, reconcile likely link repairs, and confirm the two unspecified HTTP methods. Keep disputed contracts blocked with source pointers.
2. Establish separate enterprise, platform and legacy message-service authentication contexts. Callback verification/decryption is an inbound capability with application-owned HTTP handlers.
3. Audit the existing login, reimbursement import and signing query mappings against all request/response paths, then mark only reviewed paths complete.
4. Implement independent vertical batches by the source families above: API, colocated request/response models, English Javadoc, protocol fixtures and source-to-code coverage in each batch.
5. Implement complex payment, contract, workflow, invoice and external-integration schemas after their shared models are reviewed; retain dynamic fields only where the source genuinely defines dynamic structure.
6. Re-run source-to-code comparison, parser tests, library tests, JDK 8/17 and strict Javadoc. Live verification status stays separate from local tests. No live write is part of automated verification.

## Acceptance criteria

- Every discovered page has a status and category; every failed reference is resolved or explicitly approved as unavailable.
- Every operation candidate has a reviewed direction/service identity and an exact method/path mapping, or a documented browser-only/external-contract disposition.
- Every request/response/header/file/error field and referenced model has a reviewed source-to-Java mapping. Example-only fields and ambiguous types are accounted for.
- No pending issue or unknown field is hidden by a generic Map/Object fallback. Deliberately dynamic structures remain documented.
- Each completed interface has success, failure, serialization, authentication and relevant pagination/file tests. Passing tests alone do not close source gaps.

See [tool usage](README.md), [operation CSV](operations.csv), [machine catalog](catalog/operations.json), [field rows](catalog/fields.json), [schema graph](catalog/schema-graph.json) and [independent notes](research-notes.md).
