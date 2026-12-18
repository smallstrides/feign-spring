"""Render an honest first-pass audit report and a reviewable operation ledger."""
import argparse,collections,csv,json
from pathlib import Path


def generate(directory):
    catalog=directory/'catalog'
    load=lambda n:json.loads((catalog/n).read_text())
    summary=load('summary.json');ops=load('operations.json');pages=load('pages.json');graph=load('schema-graph.json');examples=load('examples.json');reconciliation=load('reconciliation.json');example_issues=load('example-issues.json')
    counts=collections.Counter(x['sources'][0]['page'].split('.com/')[1].split('/')[0] for x in ops)
    reasons=collections.Counter(x['reason'] for x in graph['unresolved'])
    failures=[p for p in pages if p['status']!=200]
    unknown=[x for x in ops if x['method'] is None]
    report=['# Maycur full-contract census','',
        '**Status: implementation in progress; this report is not full SDK completion or live-service sign-off.**','',
        'Source: [official Maycur documentation](https://openapi-ng.maycur.com/).',
        'Capture started '+summary['captured_at']+'. Original page hashes and capture times are recorded in snapshot-manifest.json.',
        'The scope is all same-site HTML/Markdown documentation linked by navigation, article links and search metadata. It cannot establish that upstream has no unlinked or unpublished interfaces.','',
        '## Measured baseline','',
        '| Measure | Count |','| --- | ---: |',
        f"| Discovered document URLs | {summary['pages_discovered']} |",
        f"| Successfully fetched documents | {summary['pages_fetched']} |",
        f"| Failed linked documents (all 404) | {summary['fetch_failures']} |",
        f"| Method/path/service operation candidates | {len(ops)} |",
        f"| Candidates with an explicit recoverable HTTP method | {summary['method_resolved']} |",
        f"| Source tables, including enums/errors | {summary['tables']} |",
        f"| Extracted field rows | {summary['field_rows']} |",
        f"| Expanded field-path candidates | {len(load('field-paths.json'))} |",
        f"| Parsed example shapes | {sum(x['status']=='parsed' for x in examples)} |",
        f"| Examples needing syntax review | {sum(x['status']!='parsed' for x in examples)} |",
        f"| Independently extracted page/path observations | {reconciliation['independent_page_path_count']} |",
        f"| Independent observations absent from primary extractor | {len(reconciliation['independent_missing_from_primary'])} |",
        f"| Existing Java API operations | {summary['code_operations']} |",
        f"| Locally verified source contracts in this ledger | {summary['contract_verified_operations']} |",
        f"| Candidates without Java implementations | {sum(x['status']=='unimplemented' for x in ops)} |",
        f"| Existing operations still awaiting full contract review | {sum(x['status']=='code_present_not_contract_verified' for x in ops)} |",
        f"| Operations explicitly excluded by the user | {sum(x['status']=='excluded_by_user' for x in ops)} |",'',
        'The organization family contributes 38 implemented enterprise operations (departments, employees, user groups, positions, grades and roles). Their 478 source field rows and sample-only keys have explicit bindings; details are in organization-contract-notes.md. Other families remain in progress.','',
        'An additional 26 company/account/ledger/rate/location/tax/cost/credit operations have 529 explicit source-row bindings, including linked schemas and combined-field expansion. See foundation-contract-notes.md. Raw JSON is retained only for explicitly undocumented or conflicting nested shapes.','',
        'Operation candidates are provisional. They include one browser SSO route and separate-service duplicates. A same method/path does not establish the same authentication or host contract. Existing Java presence is not counted as full field coverage. Reviewed contracts have explicit table/example field bindings and passing local protocol tests; this is not a live verification claim.','',
        '## Discovery and independent reconciliation','',
        '- Navigation exposes 546 distinct HTML/root targets in the independent scan. Search metadata lists only 360 pages; 186 navigation pages are absent from search.',
        '- Recursive article traversal also discovers 14 raw Markdown payloads served with an HTML MIME type. Their links were rendered and followed separately.',
        '- The independent route scanner observes 360 page/path pairs. The primary parser accounts for all of them. This cross-check tests discovery, not semantic field correctness.',
        '- Primary-only observations remain explicit: the DingTalk SSO reference, browser /sso redirect and a returned /api/web document link. They are not silently converted into outbound SDK methods.',
        '- The independent review caught and corrected a prefix bug (api/ inside openapi/), metadata in list items, a route without /api, shared method declarations and variable-name versus display-label columns.',
        '- Source examples are retained as keys/types only, never copied credential values. One request-wrapper table conflicts with a flat example; see catalog/example-issues.json.','',
        '## Operation ledger by source family','',
        '| Source family | Candidate count |','| --- | ---: |']
    for family,n in sorted(counts.items()):report.append(f'| {family} | {n} |')
    report += ['', 'The inbound/external-integration pages also remain in catalog/pages.json and fields.json even when they define no fixed Maycur-hosted route. Inbound callback reception is outside the library scope by user decision; source pages remain visible and are not counted as implemented. See scope-decisions.json.','',
        '## Missing methods and scope decisions','', 'User decision: isolate platform credentials, base URL and token cache. Todo 2.0 and 3.0 message APIs are excluded and their implementation has been removed. Only outbound calls to Maycur are in scope; do not implement callback handlers or inbound payload DTOs.','', '| Route | Source | Required action |','| --- | --- | --- |']
    for op in unknown:
        action='Browser redirect scope, not an assumed Feign method' if op['path']=='/sso' else 'HTTP method not specified; obtain authoritative confirmation'
        report.append(f"| `{op['path']}` | [source]({op['sources'][0]['page']}) | {action} |")
    gaps=directory/'contract-gaps.json'
    if gaps.exists():
        report += ['', '## Other specific contract gaps','', '| Route | Issue | Source |','| --- | --- | --- |']
        for gap in json.loads(gaps.read_text()):
            report.append(f"| `{gap['path']}` | {gap['issue']} | [source]({gap['source_url']}) |")
    report += ['', 'Do not guess POST from a JSON body or DELETE from a route name. These gaps block the affected contracts, not source discovery.','',
        '## Broken schema references','', '| URL | Status |','| --- | --- |']
    for page in failures:report.append(f"| {page['url']} | {page['status']} |")
    report += ['', 'The independent notes identify likely replacements for several obvious relative-link typos. These are evidence associations, not silent redirects. Ambiguous CustomObject and attachment references remain unresolved. The extra Markdown-only CustomObject link was discovered after the independent 570-URL snapshot, bringing the closure to 571.','',
        '## Field and schema gaps','', '| Category | Count |','| --- | ---: |']
    for reason,n in sorted(reasons.items()):report.append(f'| {reason} | {n} |')
    report += ['',
        'These are field-level occurrences, not unique missing model counts. Documented dynamic custom fields are separated from unresolved named types. Type-link graphs are source candidates; table-relative paths must still be checked against actual wire examples. Request headers, conditional requirements, enum tables and error-code tables remain part of review.',
        f"There are {summary['issues_by_kind'].get('unclassified_table',0)} tables needing classification, often enums, errors or special headers. Their rows are preserved in pages.json rather than discarded.",
        'The earlier live query returned text/plain for JSON and a richer PageHelper envelope than the example. Such implementation/production differences must be added as reviewed evidence, not used to rewrite unrelated contracts.','',
        '## Implementation gates and delivery order','',
        '1. Finish page/table classification, reconcile likely link repairs, and confirm the two unspecified HTTP methods. Keep disputed contracts blocked with source pointers.',
        '2. Establish separate enterprise, platform and legacy message-service authentication contexts. Callback verification/decryption is an inbound capability with application-owned HTTP handlers.',
        '3. Audit the existing login, reimbursement import and signing query mappings against all request/response paths, then mark only reviewed paths complete.',
        '4. Implement independent vertical batches by the source families above: API, colocated request/response models, English Javadoc, protocol fixtures and source-to-code coverage in each batch.',
        '5. Implement complex payment, contract, workflow, invoice and external-integration schemas after their shared models are reviewed; retain dynamic fields only where the source genuinely defines dynamic structure.',
        '6. Re-run source-to-code comparison, parser tests, library tests, JDK 8/17 and strict Javadoc. Live verification status stays separate from local tests. No live write is part of automated verification.','',
        '## Acceptance criteria','',
        '- Every discovered page has a status and category; every failed reference is resolved or explicitly approved as unavailable.',
        '- Every operation candidate has a reviewed direction/service identity and an exact method/path mapping, or a documented browser-only/external-contract disposition.',
        '- Every request/response/header/file/error field and referenced model has a reviewed source-to-Java mapping. Example-only fields and ambiguous types are accounted for.',
        '- No pending issue or unknown field is hidden by a generic Map/Object fallback. Deliberately dynamic structures remain documented.',
        '- Each completed interface has success, failure, serialization, authentication and relevant pagination/file tests. Passing tests alone do not close source gaps.','',
        'See [tool usage](README.md), [operation CSV](operations.csv), [machine catalog](catalog/operations.json), [field rows](catalog/fields.json), [schema graph](catalog/schema-graph.json) and [independent notes](research-notes.md).','']
    (directory/'report.md').write_text('\n'.join(report))
    with (directory/'operations.csv').open('w',newline='') as stream:
        writer=csv.writer(stream);writer.writerow(['id','method','path','scope','host_hints','status','contract_review','source_urls'])
        for op in ops:writer.writerow([op['id'],op['method'] or 'UNSPECIFIED',op['path'],op['scope'],';'.join(op['host_hints']),op['status'],op['contract_review'],';'.join(sorted({s['page'] for s in op['sources']}))])
    print('Rendered report and',len(ops),'operation ledger rows.')

if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('--directory',type=Path,default=Path(__file__).resolve().parent);generate(p.parse_args().directory)
