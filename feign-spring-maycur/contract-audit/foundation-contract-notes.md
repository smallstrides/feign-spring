# Company, account and foundation contract notes

These 26 operations have explicit frozen-source table/example bindings in
contract-reviews.json. Their public proxies are tested against local HTTP servers.
This is local protocol evidence, not live tenant authorization or upstream sign-off.
Money and rate JSON values are parsed with USE_BIG_DECIMAL_FOR_FLOATS before typed
conversion, avoiding irreversible intermediate binary-floating-point rounding.

## Company titles and default accounts

Sources: [import](https://openapi-ng.maycur.com/legal-entity/legalEntityImport.html),
[list](https://openapi-ng.maycur.com/legal-entity/legalEntityListQuery.html),
[delete](https://openapi-ng.maycur.com/legal-entity/legalEntityBatchDel.html),
[auxiliaries](https://openapi-ng.maycur.com/legal-entity/legalEntityAuxiliaryImport.html),
[visibility add](https://openapi-ng.maycur.com/legal-entity/legalEntityAuthImport.html),
[visibility delete](https://openapi-ng.maycur.com/legal-entity/legalEntityAuthScopeBatchDel.html),
[visibility query](https://openapi-ng.maycur.com/legal-entity/legalEntityAuthScopeSearch.html),
[default payment accounts](https://openapi-ng.maycur.com/legal-entity/legalEntityDefaultPaymentAccount.html).

- Import is a naked array, maximum 100 records. Auxiliary import is a naked array of
  at most 20 company records, each with at most 50 auxiliary titles. Deletion uses
  a bizCodes object. Visibility add/delete use objects; incremental addition is at
  most 50 subjects. Visibility queries use POST and page size at most 50.
- USER_GROUP is literal, with underscore. Existing DEPARTMENT_GROUP values are not
  forcibly normalized. Returned employee visibility may use EMPLOYEE despite STAFF
  being the request filter. Strings preserve those wire values.
- includeChildDept belongs to the main company record on listing despite a repeated
  row inside the subject table. Affiliated company import uses businessCode, whereas
  the listing example uses bizCode/name. These have separate types.
- Import sample-only extraProperties is dynamic JSON. Localized title maps remain
  open-ended. alternateFailureTime is a millisecond Long per the field description.
- Default account paymentScope is string in its table and array in the sample; JsonNode
  preserves either shape. CurrencyStatic and ReferenceAuthz are named but have no
  owning linked schema on this page. Their raw JSON values are retained. Sample-only
  legalEntityAuthzs likewise has only an empty array, so arbitrary JSON elements are
  preserved. No guessed nested field definitions or silent aliases are introduced.
- The standalone affiliatedCompanyList scope table is retained in a separate typed
  property. Sample-only default account fields are retained separately, including
  entCode/paymentCode/bankCityCode/subsidiaryCode/bankCountry/iban/swiftCode/accountBizCode/active.

## Rates, location and taxes

Sources: [rate import](https://openapi-ng.maycur.com/exchangerate/BatchUploadSystemExchangeRate.html),
[rate lookup](https://openapi-ng.maycur.com/exchangerate/ExchangeRateFind.html),
[location](https://openapi-ng.maycur.com/location/placeFullCodeQuery.html),
[tax sync](https://openapi-ng.maycur.com/tax-management/batchSync.html),
[tax query](https://openapi-ng.maycur.com/tax-management/query.html).

- Rate import wraps an array in data; lookup wraps one pair in data. Import returns
  per-item from/to/errorMsg/errorCode rows even under ACK/success=true. Numeric rates
  retain exact decimals. No unspecified batch cap, positivity bound or local rounding
  mode is imposed. Effective dates are milliseconds; omitted import date uses the
  server's tomorrow default, without inventing a client timezone.
- Location requests are naked string arrays. Hierarchies are returned by the service,
  never reconstructed by splitting input codes. No undocumented batch limit is added.
- Tax sync has an authorities/type/rates hierarchy, with maximum 100 authorities and
  1000 types/rates; any error rolls back the batch. Source combined name/date rows are
  expanded to both actual fields. Null/empty/update semantics remain distinct. Rate
  10 means 10 percent; dates are literal yyyy-MM-dd strings.
- Tax success envelopes can omit success. Sync data contains succeeded/errors, and
  NACK details retain authorityCode/taxTypeCode/taxRateCode/errorCode/message. Query
  data contains total and its own nested data array, with separate taxRate/taxType/
  authority objects. Query pageNumber starts at 1; pageSize is 1..200, default 50.

## Cost and credit

Sources: [dimensions](https://openapi-ng.maycur.com/cost/CostDimGroupQuery.html),
[dimension details](https://openapi-ng.maycur.com/cost/CostDimGroupDetail.html),
[holidays](https://openapi-ng.maycur.com/cost/CostHolidayQuery.html),
[rules](https://openapi-ng.maycur.com/cost/ExpenseRuleQuery.html),
[credit adjustment](https://openapi-ng.maycur.com/credit/creditAdjust.html),
[credit detail](https://openapi-ng.maycur.com/credit/employeeCreditDetail.html).

- Corrupted List\\ labels in dimension tables resolve to typed arrays through explicit
  inline tables and samples. Detail options contain their own places array. No unstated
  dimension page-size cap or enabledOnly default is invented.
- Holiday dates remain strings. Rule queries require a details wrapper. Returned rows
  contain employee and result arrays; amount/currency/dateList/duration are nested in
  each result despite the flattened field table. dateList is string in the table and
  timestamp array in the sample; raw JSON preserves either representation. DALIY_ALONE
  keeps its documented spelling. Date and city dimensions depend on the selected rule.
- Credit adjustment wraps employeeCreditScoreDtoList and accepts at most 100 entries.
  Any invalid item aborts all changes; NACK data retains the original submitted DTO.
  formDataCode is sample-only. ACK can omit success; data null is valid on success.
- Credit detail scores are exact decimals. The optional time object has millisecond
  endpoints. Adjustment details need not be present when time is omitted. Returned
  adjustDate strings retain their representation and timezone is not inferred.

## Payment accounts and ledgers

Sources: [enterprise import](https://openapi-ng.maycur.com/account/accountImport.html),
[enterprise list](https://openapi-ng.maycur.com/account/enterpriseAccountList.html),
[personal import](https://openapi-ng.maycur.com/account/personAccount/batchImportAccount.html),
[personal delete](https://openapi-ng.maycur.com/account/personAccount/deleteEmployeeAccount.html),
[expense ledger](https://openapi-ng.maycur.com/accountbook/accountBookExpenseSearch.html),
[deposit search](https://openapi-ng.maycur.com/accountbook/depositBookSearch.html),
[voucher update](https://openapi-ng.maycur.com/accountbook/depositBookExternalVoucherUpdate.html).

- Enterprise import is an array, maximum 100; result row code is string 0/1. Outer ACK
  can contain failed rows. legalEntityAuthzs remains a comma-separated string, unlike
  the listing authzLegalEntityBizCodes array. Listing bankCodeEN and import abroadBankCodeEN
  are not silently aliased. Null-only sample bankCode is retained as raw metadata.
- Personal import is an array of empId/accountList records, maximum 100. hasErrorMsg
  and errorMsgDetail can report failures under ACK/success=true. Every country-specific
  capitalized name is preserved explicitly. payeeAccountType is sample-only and differs
  from abroadPayeeAccountType. Certificate enumeration rows and an overseas-fields
  section heading are not mistaken for JSON properties. Country template requiredness
  remains upstream because the referenced country template URL is not supplied.
- Personal delete is a JSON object with employeeId/accounts. Failure idx is preserved;
  no undocumented zero/one-based convention is inferred. Success data can be {}.
- Expense pages include sample-only total/offset/pageSize and linked DateInput,
  CoverUserDto, WithholdingTaxOutput schemas. All nine withholding/VAT fields and their
  currency/amount/amountStr values remain typed. Date range timezone fields follow the
  original example even where the machine parser's rowspan columns are malformed.
- MonetaryAmount sample-only customExchangeRate/amountStr and tag name are retained.
  currentTimeStr is null-only in the example and retained as raw JSON metadata.
- Deposit filters use typed custom search records. Six business-code filter arrays are
  capped at 50, responsible employee IDs at 20; pages default 50/max100. Dynamic shared
  fields remain a JSON map. Bad-debt snapshot and remaining amounts stay separate.
- Voucher update has at most 50 items; empty voucher text clears it, maximum 256 chars.
  Success idx is explicitly zero-based. OpenApiErrorData has no owning table/link or
  nonempty example; List<JsonNode> retains complete errors without inventing keys.

## Actual outstanding authentication question

[Corporate unsettled verification](https://openapi-ng.maycur.com/accountbook/corpUnsettledVerifyItemSearch.html)
locally names entToken while the global calling guide specifies tokenId/entCode. It
provides no endpoint-local header mapping to the login response. This one candidate
remains unimplemented pending clarification, recorded in contract-gaps.json. No new
credential system or guessed interceptor is introduced; other operations proceed.
