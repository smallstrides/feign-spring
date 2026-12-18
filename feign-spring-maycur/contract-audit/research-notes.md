# Maycur official-source discovery findings

Verified from raw https://openapi-ng.maycur.com/ and https://openapi-ng.maycur.com/search_index.json. Root HTML has 553 anchors, 550 HTML/root link instances, 546 unique HTML/root links under this filter. Search JSON contains two `store` keys: the first is Lunr document token storage (arrays), the second is actual page metadata/body storage (objects). Extract the latter with JSONDecoder.raw_decode, avoiding recursion through the deep trie. Search page store has 360 entries. Union navigation and search sources, then recursively follow content links; search alone is incomplete.

Verified separate scopes:
- https://openapi-ng.maycur.com/platform/formSubType/formSubTypeQuery.html documents POST api/platform/formSubType/query (source omits leading slash). Include /platform docs.
- https://openapi-ng.maycur.com/other/calloutIntegration-2.0.html contains THREE outbound APIs: POST /api/openapi/auth/login, GET /api/openapi/callback, PUT /api/openapi/callback. Base https://todo.maycur.com, response code 200 and tokenId header. Separate host/service identity matters for deduplication.
- https://openapi-ng.maycur.com/other/calloutConfig.html describes customer-side webhook configuration and callback payload schemas. Classify inbound, not outbound Feign.
- https://openapi-ng.maycur.com/other/listAllThirdParty.html is regular outbound GET /api/openapi/platform/list, despite platform appearing in URI.

Search store prefixes: {'develop-guide': 3, 'auth': 6, 'org': 40, 'account': 4, 'legal-entity': 8, 'reference-data-detail': 8, 'cascade': 3, 'tradingpartner': 8, 'location': 1, 'tax-management': 2, 'expense': 11, 'expense-type': 1, 'accountbook': 5, 'invoice': 8, 'sign': 2, 'forms': 177, 'voucher': 22, 'pay': 19, 'exchangerate': 2, 'budget': 30}

Search-only URLs: []

Nav-only prefixes: {'integrated-external': 65, 'forms': 8, 'credit': 2, 'cost': 4, 'platform': 23, 'customPrint': 8, 'other': 16, 'carmileage': 3, 'integration': 23, 'form-data-interaction': 11, 'chat': 1, 'accrual': 6, 'allowance': 2, 'custom': 2, 'tradingpartner': 1, 'org': 4, 'budget': 2, 'legal-entity': 1, '.': 1, 'invoice': 1, 'reference-data-detail': 1, 'voucher': 1}

The web text parser omits GitBook sidebar links entirely; raw HTML is required. Web tool could not retrieve sitemap.xml, SUMMARY.md, gitbook/gitbook.js; that is not proof of HTTP absence. No complete endpoint count asserted.


# Independent snapshot audit

Source: crawl.json captured 2026-12-11T04:15:15Z and its gzip payloads only. No network requests. 570 recorded page URLs: 560 successful, 10 failed (404). Successful payloads include 546 HTML articles and 14 raw Markdown files. Important: raw Markdown is served with an HTML content type; do not infer format from MIME alone.

## Independent rough endpoint count

Extracted only `.markdown-section` body text, then searched for `api/openapi/…`, `api/platform/…`, and `openapi/…` with optional initial slash. Removed query strings and normalized initial slash, deduplicating per article. Result: **357 article/path occurrences across 328 articles; 339 globally distinct path strings**. This is an intentionally rough verification count, not a final method/path census: concrete example IDs, historical aliases and form-type variants still inflate it; different HTTP methods on one route can increase a final count. It also excludes browser-only `/sso`, callback URLs and `/api/web/…` references. A stricter initial `/api/(openapi|platform)` search alone yielded 343 unnormalized tokens across 311 articles, demonstrating substantial omissions from simplistic prefix matching.

## Concrete parser traps

- Six endpoints on one page: https://openapi-ng.maycur.com/pay/SettlementMarkAsPaid.html — “支付节点标记已完成” / “接口地址”: POST settle routes for reimburse, loan, installment, each both with and without `{employeeId}`. Preserve both path arities.
- Six endpoints with NO leading slash: https://openapi-ng.maycur.com/voucher/voucherMappingImport.html — “不匹配数据映射写入” / “一、员工” and subsequent entity sections. POST `api/openapi/voucher/mapping/{employee,department,optiongroup,optionitem,currency,tradingpartner}/import`. The one request method applies across multiple later sections.
- Five literal form-type routes, method after the list: https://openapi-ng.maycur.com/integration/flow/webhook/updateCustomFields/updateAttachment.html — “修改单据自定义字段（附件）” / “接口地址”: PUT `/api/openapi/form/attachment/update/{REIMBURSE,CONTRACT,PRECONSUME,LOAN,REPAYMENT}`. Generalizing to one placeholder should retain the documented allowed values.
- Method and URL may occur inside table cells, inline code, or lowercase method text: https://openapi-ng.maycur.com/accrual/accrualStandingBookQuery_V2.html — “预提台账查询接口 V2” / “接口地址”, lowercase `post`; `/api/openapi/expense/accrual/standingbook/query/V2`. Preserve route case.
- Missing `/api` is documented: https://openapi-ng.maycur.com/carmileage/carMileageDetail.html — heading “里程保存接口” despite GET detail route `/openapi/carmileage/detail/{carMileageCode}`. Neighbor carMileageList.html and carMileageSave.html repeat that misleading heading but document distinct list/save routes. Do not deduplicate on title.
- Platform APIs are separate outbound families: https://openapi-ng.maycur.com/platform/sso.html — “平台级接口调用说明” / “接口地址”: POST `/api/platform/auth/authorize`; https://openapi-ng.maycur.com/platform/receive/receiveReimburse.html — “平台级报销单导入接口”: POST `/api/platform/receive/reimburse`. Auth and enterprise context differ from ordinary OpenAPI.
- Mixed directions on one page: https://openapi-ng.maycur.com/integration/flow/erternal-scene/externalSystemCandidiate.html — “获取外部系统审批人”: initial POST is Maycur calling the customer; later “异步模式重置审批人接口地址” and resetForEachCandidate document customer-to-Maycur endpoints. Whole-page direction labels lose APIs.
- Callback page also has outbound APIs: https://openapi-ng.maycur.com/other/calloutIntegration-3.0.html — “待办消息对接-3.0（回调模式）”: callback HTTP method is configurable (GET/POST/PUT etc.); later `/api/openapi/callout/v3/query` and `/api/openapi/callout/v3/update` are callable APIs. Do not emit every method word as a route.
- Separate old message-service authentication: https://openapi-ng.maycur.com/other/calloutIntegration-2.0.html — “待办消息对接-2.0” / “三、鉴权”: POST `/api/openapi/auth/login`; the documented example host differs from the normal gateway. Count method/path with host/service context where paths collide, and never copy sample tokens.
- Keep placeholders and strip query examples: https://openapi-ng.maycur.com/legal-entity/legalEntityListQuery.html — “公司抬头查询” / “接口地址”: template and timestamp-filled examples are one route. https://openapi-ng.maycur.com/integration/flow/erternal-scene/processLogView.html — “获取单据流程预演”: concrete sample IDs duplicate the parameterized route. Do not turn browser `/approve/…` links or returned file URLs into HTTP APIs.
- Raw Markdown example: https://openapi-ng.maycur.com/forms/inputFields/attachInput.md — “AttachInput” schema; https://openapi-ng.maycur.com/forms/queryFields/withholdingTaxOutput.md — schema-only raw body. All 14 need source coverage even though article selection returns nothing.

## Ten failed references: alternatives and uncertainty

All links below identify available documents; these are suggested evidence associations, not silent redirect mappings.

| Failed URL suffix | Existing alternative and heading | Assessment |
|---|---|---|
| /forms/forms/inputFields/noTaxInput.md | https://openapi-ng.maycur.com/forms/inputFields/noTaxInput.html — 不含税组件 | Clear doubled-directory/extension error; source label NoTaxInput. |
| /forms/inputFields/customObject.md | https://openapi-ng.maycur.com/forms/inputFields/customObject.html — 写入的自定义表单对象 | Clear same directory/basename, but query context on tradingpartner/listTradingPartner_V2.html deserves schema-direction review. |
| /integrated-external/webhook/Input.md | https://openapi-ng.maycur.com/integrated-external/webhook/singleTextInput.html — 单行文本 | Clear label SingleTextInput on allocationInfoInput and allocationListInput. |
| /integrated-external/webhook/eInput.md | https://openapi-ng.maycur.com/integrated-external/webhook/expenseTypeInput.html — 费用类别类型 | Clear label ExpenseTypeInput on applicationDetailListInput. |
| /integrated-external/webhook/t.md | https://openapi-ng.maycur.com/integrated-external/webhook/amountInput.html — 金额类型 | Label is consistently AmountInput on allocationInfoInput, allocationListInput, applicationDetailListInput, invoiceTaxInput. Clear same-family replacement supported by matching type label. |
| /integrated-external/webhook/customObject.md | https://openapi-ng.maycur.com/forms/inputFields/customObject.html — 写入的自定义表单对象; also forms/queryFields/customObject.html — 查询的自定义表单对象 | Ambiguous: procurementDetailInput only says CustomObject; no unique same-family replacement established. |
| /integration/flow/queryFields/attachmentInput.md | https://openapi-ng.maycur.com/forms/queryFields/attachmentInput.html — 附件类型; https://openapi-ng.maycur.com/forms/inputFields/attachInput.md — AttachInput | Ambiguous: source processLogView.html labels AttachInput, while path says queryFields; compare actual fields before choosing. |
| /platform/enterprise/commonClasses/responseCode.md | https://openapi-ng.maycur.com/platform/commonClasses/responseCode.html — 平台级接口响应码说明 | Clear incorrect relative directory; label matches. |
| /platform/messages/commonClasses/responseCode.md | https://openapi-ng.maycur.com/platform/commonClasses/responseCode.html — 平台级接口响应码说明 | Clear incorrect relative directory; label matches. |
| /queryFields/customObject.md | https://openapi-ng.maycur.com/forms/queryFields/customObject.html — 查询的自定义表单对象; pay/queryFields and reference-data-detail/queryFields also exist | Ambiguous missing parent context from allowance/allowanceExternalLink.html. Do not equate every CustomObject schema. |

The ten failures are linked schema/error-code references, not obvious standalone endpoint pages; that reduces but does not eliminate unresolved contract-field risk. A no-missing-API claim should distinguish crawl closure, endpoint extraction completeness, and schema completeness.

## Explicit reconciliation with main catalog

Machine-readable independent article/path records: `/private/tmp/maycur-independent-paths.json`. Initial article-only pass was 357 records; the completed file adds two raw-Markdown cross-references and one separately documented nonstandard prefix route (360 records). Each added record marks its evidence category. Raw Markdown references are endpoint mentions, not new operation definitions.

At comparison time the main catalog had 356 page/path source associations. Initial independent-minus-main had eight records: five real route spelling mismatches, two concrete example paths, and one cross-reference. Main-minus-independent had seven: the five incorrectly spelled alternatives and two references in raw Markdown. Details are stored in `/private/tmp/maycur-path-difference.json` (the initial 357-record comparison).

Critical regex issue: main PATH matches `api/` inside literal `openapi/`, producing `/api/carmileage/...` from `/openapi/carmileage/...`. Five affected pages are carMileageDetail, carMileageList, carMileageSave, expenseThirdPartyQuery, and calloutFailureQuery. Preserve literal documentation spelling; do not silently supply `/api`.

Additional real fixed-route candidate outside both standard prefixes: https://openapi-ng.maycur.com/integration/flow/webhook/queryFormTasks.html — “查询单据任务接口文档” / “接口信息” explicitly documents **POST `/form/{formType}/tasks`**. This is a Feign candidate with unresolved gateway prefix, unlike the browser SSO links.

Scanned all successful HTML article table bodies for `/api/` or `/openapi/` path text: **zero matches**. Therefore the main extractor's table skip has no demonstrated route omission in this snapshot (it remains a design limitation). Raw Markdown withholdingTaxOutput.md contains references to two already documented POST APIs; they are not additional operations. expenseUpdate.html references the creation POST `/api/openapi/receive/expense` in its notes; this is not a former update alias. Concrete user-group and process-log sample paths likewise should not become separate operations.
