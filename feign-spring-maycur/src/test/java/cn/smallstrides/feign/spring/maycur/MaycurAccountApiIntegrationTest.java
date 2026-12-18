package cn.smallstrides.feign.spring.maycur;

import static org.junit.Assert.*;

import cn.smallstrides.feign.spring.EnableFeignClients;
import cn.smallstrides.feign.spring.maycur.account.AccountApi;
import cn.smallstrides.feign.spring.maycur.account.model.*;
import cn.smallstrides.feign.spring.maycur.accountbook.AccountBookApi;
import cn.smallstrides.feign.spring.maycur.accountbook.model.*;
import cn.smallstrides.feign.spring.maycur.login.MaycurLoginApi;
import java.math.BigDecimal;
import java.util.*;

/**
 * Verifies account and ledger contracts, particularly per-item failures under ACK envelopes.
 *
 * @author smallstrides
 */
public class MaycurAccountApiIntegrationTest extends MaycurHttpTestSupport {
  @Override
  protected Class<?> clients() {
    return Clients.class;
  }

  /** A failed account row remains visible even when the outer import succeeds. */
  @org.junit.Test
  public void retainsEnterpriseAccountImportRowFailures() {
    result =
        "{\"code\":\"ACK\",\"success\":true,\"data\":[{\"code\":\"1\",\"errMsg\":\"invalid"
            + " account\",\"bankAcctName\":\"Synthetic\",\"bankCode\":null}]}";
    EnterpriseAccountInput item = new EnterpriseAccountInput();
    item.setPayerPaymentType("literal-payment-label");
    item.setBankAcctName("Synthetic");
    item.setAccountBizCode("ACCOUNT");
    item.setLegalEntityAuthzs("ENTITY-A，ENTITY-B");
    item.setAbroadBankCodeEN("BANK");
    item.setIbanNumber("synthetic-iban");
    item.setAbaNumber("synthetic-aba");
    EnterpriseAccountImportResult response =
        context
            .getBean(AccountApi.class)
            .importEnterpriseAccounts(Collections.singletonList(item))
            .getData()
            .get(0);
    assertEquals("POST", method);
    assertEquals("/api/openapi/enterprise/account/import", path);
    assertTrue(body.isArray());
    assertTrue(body.get(0).path("legalEntityAuthzs").isTextual());
    assertEquals("synthetic-iban", body.get(0).path("ibanNumber").asText());
    assertEquals("1", response.getCode());
    assertEquals("invalid account", response.getErrMsg());
    assertEquals(1, calls.get());
  }

  /** Enterprise account lookup retains list-specific names and sample-only branch numbers. */
  @org.junit.Test
  public void listsEnterpriseAccounts() {
    result =
        "{\"code\":\"ACK\",\"data\":[{\"payerPaymentType\":\"BANK\",\"bankAcctName\":\"Synthetic\",\"authzLegalEntityBizCodes\":[\"ENTITY\"],\"bankAutomaticEnable\":false,\"bankCodeEN\":\"BANK\",\"bankBranchNo\":\"BRANCH\"}]}";
    EnterpriseAccountQueryRequest request = new EnterpriseAccountQueryRequest();
    request.setKeyword("Synthetic");
    EnterpriseAccount account =
        context.getBean(AccountApi.class).enterpriseAccounts(request).getData().get(0);
    assertEquals("/api/openapi/enterprise/account/list", path);
    assertEquals("Synthetic", body.path("keyword").asText());
    assertEquals("ENTITY", account.getAuthzLegalEntityBizCodes().get(0));
    assertEquals("BRANCH", account.getBankBranchNo());
    assertEquals(Boolean.FALSE, account.getBankAutomaticEnable());
    assertEquals("BANK", account.getBankCodeEN());
  }

  /** Personal country fields retain exact capitalized JSON names and partial failures under ACK. */
  @org.junit.Test
  public void importsPersonalAccountsWithExactWireNames() {
    result =
        "{\"code\":\"ACK\",\"success\":true,\"data\":{\"hasErrorMsg\":true,\"errorMsgDetail\":[{\"empId\":\"EMP\",\"errorMsg\":[\"invalid"
            + " bank\",\"invalid country\"]}]}}";
    PersonalAccountInput account = new PersonalAccountInput();
    account.setPaymentType("BANK");
    account.setAccountName("Synthetic");
    account.setAccountNumber("synthetic-number");
    account.setDefaultAccount(false);
    account.setCCI("cci-local");
    account.setBankID("bank-local");
    account.setCUITNo("cuit-local");
    account.setCBUNo("cbu-local");
    account.setDNI_PASSPORT("id-local");
    account.setIFSC("ifsc-local");
    account.setBSBNumber("bsb-local");
    account.setRNN("rnn-local");
    account.setEDRPOU("edrpou-local");
    account.setUsedForCrossBorderRemittance(false);
    account.setPayeeAccountType("sample-type");
    PersonalAccountImportRequest request = new PersonalAccountImportRequest();
    request.setEmpId("EMP");
    request.setAccountList(Collections.singletonList(account));
    PersonalAccountImportResult result =
        context
            .getBean(AccountApi.class)
            .importPersonalAccounts(Collections.singletonList(request))
            .getData();
    assertEquals("/api/openapi/personal/account/detail", path);
    assertTrue(body.isArray());
    com.fasterxml.jackson.databind.JsonNode sent = body.get(0).path("accountList").get(0);
    assertEquals("cci-local", sent.path("CCI").asText());
    assertFalse(sent.has("cci"));
    assertEquals("id-local", sent.path("DNI_PASSPORT").asText());
    assertEquals("ifsc-local", sent.path("IFSC").asText());
    assertEquals("bank-local", sent.path("bankID").asText());
    assertTrue(sent.has("defaultAccount"));
    assertFalse(sent.path("defaultAccount").asBoolean());
    assertTrue(result.getHasErrorMsg());
    assertEquals(2, result.getErrorMsgDetail().get(0).getErrorMsg().size());
  }

  /** Personal deletion sends an employee/accounts wrapper and accepts an empty success object. */
  @org.junit.Test
  public void deletesExplicitPersonalAccounts() {
    result = "{\"code\":\"ACK\",\"data\":{}}";
    PersonalAccountIdentity account = new PersonalAccountIdentity();
    account.setPaymentType("BANK");
    account.setAccountName("Synthetic");
    account.setAccountNumber("synthetic-number");
    DeletePersonalAccountsRequest request = new DeletePersonalAccountsRequest();
    request.setEmployeeId("EMP");
    request.setAccounts(Collections.singletonList(account));
    assertNull(
        context.getBean(AccountApi.class).deletePersonalAccounts(request).getData().getErrorData());
    assertEquals("DELETE", method);
    assertEquals("/api/openapi/personal/account", path);
    assertTrue(body.isObject());
    assertEquals("EMP", body.path("employeeId").asText());
  }

  /** Deletion errors preserve their operation-specific idx without renaming it to errorIndex. */
  @org.junit.Test
  public void retainsPersonalDeletionErrorIndexes() {
    result =
        "{\"code\":\"NACK\",\"success\":false,\"data\":{\"errorData\":[{\"idx\":0,\"errorCode\":\"200003\",\"errorMessage\":\"absent"
            + " account\"}]}}";
    DeletePersonalAccountsRequest request = new DeletePersonalAccountsRequest();
    request.setEmployeeId("EMP");
    request.setAccounts(Collections.emptyList());
    MaycurException error =
        assertThrows(
            MaycurException.class,
            () -> context.getBean(AccountApi.class).deletePersonalAccounts(request));
    assertEquals(0, error.getDetails().path("data").path("errorData").get(0).path("idx").asInt());
    assertEquals(1, calls.get());
  }

  /** Expense ledgers include linked dates, responsibility users and all withholding/VAT fields. */
  @org.junit.Test
  public void queriesExpenseLedgersWithLinkedTaxSchemas() {
    result =
        "{\"code\":\"ACK\",\"requestId\":null,\"data\":{\"hasNextPage\":false,\"total\":1,\"offset\":0,\"pageSize\":10,\"list\":[{\"code\":\"EXPENSE\",\"consumeTime\":{\"currentTime\":1,\"timeZoneId\":\"UTC\",\"currentTimeStr\":null,\"timeRange\":{\"startDate\":1,\"endDate\":2,\"startDateZoneId\":\"UTC\",\"endDateZoneId\":\"UTC\"}},\"receiptAmount\":{\"amount\":12345678901234567.1234,\"currency\":\"USD\",\"customExchangeRate\":1.2345,\"amountStr\":\"formatted\"},\"dynaTags\":[{\"bizCode\":\"TAG\",\"name\":\"Tag\",\"preDefinedTag\":false}],\"corpExpenseResponsibleUsers\":[{\"userCode\":\"USER\",\"userName\":\"Employee\",\"userEmployeeNo\":\"EMP\",\"userSourceId\":\"SOURCE\"}],\"withholdingTax\":[{\"consumeAmount\":{\"currency\":\"USD\",\"amount\":1060,\"amountStr\":\"1060\"},\"taxAuthorityName\":\"Authority\",\"taxRate\":10,\"withholdingTaxAmount\":{\"currency\":\"USD\",\"amount\":100},\"currentPayableAmount\":{\"currency\":\"USD\",\"amount\":900},\"withholdingTaxBearer\":\"EXTERNAL\",\"vatTaxRate\":6,\"vatAmount\":{\"currency\":\"USD\",\"amount\":60},\"vatTaxBearer\":\"COMPANY\"}]}]}}";
    ExpenseBookRequest request = new ExpenseBookRequest();
    request.setStartCreateDate(1L);
    request.setEndCreateDate(2L);
    request.setPageNo(1);
    ExpenseBookPage page = context.getBean(AccountBookApi.class).expenses(request).getData();
    assertEquals("/api/openapi/account-book/expense/search", path);
    assertEquals(Long.valueOf(1), page.getTotal());
    ExpenseBookRecord record = page.getList().get(0);
    assertEquals(new BigDecimal("12345678901234567.1234"), record.getReceiptAmount().getAmount());
    assertEquals("UTC", record.getConsumeTime().getTimeRange().getEndDateZoneId());
    assertEquals("EMP", record.getCorpExpenseResponsibleUsers().get(0).getUserEmployeeNo());
    assertEquals("Tag", record.getDynaTags().get(0).getName());
    assertEquals("COMPANY", record.getWithholdingTax().get(0).getVatTaxBearer());
    assertEquals(
        new BigDecimal("60"), record.getWithholdingTax().get(0).getVatAmount().getAmount());
  }

  /**
   * Deposit filters retain typed custom searches and amounts without collapsing bad debt into
   * remaining.
   */
  @org.junit.Test
  public void queriesDepositLedgersWithCustomSearches() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"hasNextPage\":false,\"list\":[{\"depositNo\":\"DEPOSIT\",\"reimburseCode\":\"FORM\",\"noReceiptType\":\"DEPOSIT\",\"nonReceiptAmount\":{\"amount\":10.25,\"currency\":\"USD\"},\"badDebtAmount\":{\"amount\":10.25,\"currency\":\"USD\"},\"customObject\":{\"future\":{\"detailBusinessCode\":\"DETAIL\",\"businessCode\":\"REF\",\"text\":\"Value\"}},\"receiptAttachments\":[{\"name\":\"Receipt\",\"url\":\"https://example.invalid/receipt\",\"pdfUrl\":\"https://example.invalid/receipt.pdf\"}],\"ageDays\":4}]}}";
    DepositBookSearch age = new DepositBookSearch();
    age.setField("ageDays");
    age.setMin(new BigDecimal("1"));
    age.setMax(new BigDecimal("10"));
    DepositBookRequest request = new DepositBookRequest();
    request.setNumberSearches(Collections.singletonList(age));
    request.setResponsibleEmployeeIds(Collections.singletonList("EMP"));
    request.setReceiptStatuses(Collections.singletonList("NOT_RECEIVED"));
    DepositBookRecord record =
        context.getBean(AccountBookApi.class).deposits(request).getData().getList().get(0);
    assertEquals("/api/openapi/account-book/deposit/search", path);
    assertEquals("ageDays", body.path("numberSearches").get(0).path("field").asText());
    assertEquals(new BigDecimal("10.25"), record.getNonReceiptAmount().getAmount());
    assertEquals(new BigDecimal("10.25"), record.getBadDebtAmount().getAmount());
    assertEquals(
        "DETAIL", record.getCustomObject().get("future").path("detailBusinessCode").asText());
    assertEquals(
        "https://example.invalid/receipt.pdf", record.getReceiptAttachments().get(0).getPdfUrl());
  }

  /**
   * Voucher updates preserve zero-based successes and undocumented error payloads without guessing
   * keys.
   */
  @org.junit.Test
  public void updatesDepositVouchersWithIndependentOutcomes() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"successData\":[{\"idx\":0,\"reimburseCode\":\"FORM\",\"depositNo\":\"DEPOSIT\",\"externalVoucherNo\":\"\"}],\"errorData\":[{\"futureErrorCode\":\"INVALID\",\"nested\":{\"detail\":1}}]}}";
    DepositVoucherItem item = new DepositVoucherItem();
    item.setReimburseCode("FORM");
    item.setDepositNo("DEPOSIT");
    item.setExternalVoucherNo("");
    DepositVoucherRequest request = new DepositVoucherRequest();
    request.setItems(Collections.singletonList(item));
    DepositVoucherResult result =
        context.getBean(AccountBookApi.class).updateDepositVouchers(request).getData();
    assertEquals("/api/openapi/account-book/deposit/external-voucher/update", path);
    assertEquals("", body.path("items").get(0).path("externalVoucherNo").asText());
    assertEquals(Integer.valueOf(0), result.getSuccessData().get(0).getIdx());
    assertEquals("INVALID", result.getErrorData().get(0).path("futureErrorCode").asText());
    assertEquals(1, result.getErrorData().get(0).path("nested").path("detail").asInt());
    assertEquals(1, calls.get());
  }

  @EnableFeignClients(clients = {MaycurLoginApi.class, AccountApi.class, AccountBookApi.class})
  static class Clients {}
}
