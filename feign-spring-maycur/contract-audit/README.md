# Maycur contract audit

This directory maintains the source census before full SDK implementation. It is
not a claim that all interfaces or fields are implemented. Generated data retains
original source labels and descriptions as evidence; prose and tool comments are
English. No live account or business API is accessed by these tools.

## Reproduce the census

Requires Python 3.9+ and the dependencies in requirements.txt. From the repository
root, capture public documents and parse the immutable local files:

```sh
python3 feign-spring-maycur/contract-audit/fetch.py
python3 feign-spring-maycur/contract-audit/audit.py \
  --snapshot build/maycur-contract-audit \
  --output build/maycur-contract-audit/catalog --repo .
python3 feign-spring-maycur/contract-audit/expand.py \
  build/maycur-contract-audit/catalog
python3 feign-spring-maycur/contract-audit/examples.py \
  --snapshot build/maycur-contract-audit \
  --catalog build/maycur-contract-audit/catalog
python3 -m unittest discover -s feign-spring-maycur/contract-audit -p 'test_*.py'
```

Review regenerated data before replacing the checked-in catalog. Fetching again
captures the current upstream state, not a historical version. Preserve the local
build/maycur-contract-audit raw directory if exact replay of this snapshot matters;
the checked-in snapshot manifest records URLs, capture times and raw-byte SHA-256.
The parser refuses to process a raw file whose digest differs from that manifest.
Raw public HTML/Markdown is gzip-compressed in build/, not added to source archives.

## Artifacts

- report.md: findings, counts, source gaps and acceptance gates.
- catalog/pages.json: every discovered page, source tables and endpoint mentions.
- catalog/operations.json: method/path/service-scope candidates and their evidence.
- catalog/fields.json: table rows, requiredness, type, descriptions and type links.
- catalog/schema-graph.json and field-paths.json: recursive type candidates and
  unresolved paths; these are not verified JSON wire shapes.
- catalog/issues.json: unreadable links, unclassified tables and missing methods.
- catalog/code-mappings.json: independently scanned Java mapping annotations.
- catalog/reconciliation.json: independent route extraction compared against the
  primary parser's mentions, with reviewed exceptions kept explicit.
- snapshot-manifest.json: frozen crawl provenance without duplicating raw documents.

## Rules

An API is not counted as implemented just because a matching Java method exists.
The existing three methods remain code_present_not_contract_verified until their
request, response, errors, headers and shared schemas are compared with the ledger.
A same-path API under a different service host is an ambiguous match, not coverage.

Operation IDs distinguish method, literal route, host hints and source family.
Parameters in route templates are retained. Missing leading /api is never repaired
by guessing. Unknown methods remain unknown. Browser SSO routes and webhook schemas
remain visible for scope review instead of being silently treated as Feign clients.

Field paths are table-relative candidates until examples and component relationships
are reviewed. A documented dynamic customObject is kept separate from unresolved
named types. Broken references and ambiguous model tables block contract sign-off.
Do not replace an unresolved contract with an untyped Map merely to increase coverage.

Final sign-off requires zero unaccounted source pages, no unreviewed operations,
zero unapproved missing model paths, review of all conditional requirements and
automated protocol tests. Unit-test line coverage is a separate measure.

Verify the checked-in baseline and its raw source digests with:

```sh
python3 feign-spring-maycur/contract-audit/verify.py --snapshot build/maycur-contract-audit
```

examples.json stores only keys/types, never sample credential values. Source examples
that are not strict JSON remain flagged instead of silently repaired. A single
request-wrapper table conflicting with a flat sample produces an explicit issue.

After regenerating and reviewing the catalog, render its report and operation CSV:

```sh
python3 feign-spring-maycur/contract-audit/report.py
```

The default report reads the checked-in baseline. To review a freshly generated
build-directory catalog, copy only reviewed data or use a separate directory with
its catalog and snapshot manifest; do not silently replace the baseline.

Explicitly reviewed contracts are recorded in contract-reviews.json. After running
the relevant Gradle tests, validate their independent source-row/example-path to
Java-field bindings and passed protocol test names:

```sh
python3 feign-spring-maycur/contract-audit/coverage.py --repo .
```

This promotes only those contracts to verified_local_contract. It is not an assertion
that every source table, field path or interface is complete. A source hash change,
new unbound field, removed Java property or missing protocol test makes the gate fail.

### Multi-operation and callback pages

A reviewed operation must account for every field row on its source pages. Fields
belonging to another operation, or inbound callbacks excluded by the user, carry an
explicit reason in `excluded_field_rows`; exclusions are not counted as field coverage.
Source examples are scoped independently with `excluded_examples`. A field cannot be
both bound and excluded, and missing rows or unexplained exclusions fail verification.

### Organization evidence

The organization family has explicit reviewed bindings for 38 operations and 478
source table rows. `organization-contract-notes.md` records source discrepancies and
scope. Generic enterprise envelopes keep concrete payload types; endpoint models
include sample-only fields. Array-root table rows bind to real annotated API body
parameters, not invented DTO fields. The verifier rejects a missing body parameter.
The employee-detail reviewed example shape removes only full-line comments and
trailing commas from non-strict source JSON; the raw source and parse error remain.
Implementation counts in report.md distinguish missing code, code pending field
review, locally verified contracts and user exclusions. Discovery totals are not an
implementation-completeness claim.
