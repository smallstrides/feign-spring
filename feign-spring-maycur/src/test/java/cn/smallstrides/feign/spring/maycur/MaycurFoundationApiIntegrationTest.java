package cn.smallstrides.feign.spring.maycur;

import static org.junit.Assert.*;

import cn.smallstrides.feign.spring.EnableFeignClients;
import cn.smallstrides.feign.spring.maycur.cost.CostApi;
import cn.smallstrides.feign.spring.maycur.cost.model.*;
import cn.smallstrides.feign.spring.maycur.credit.CreditApi;
import cn.smallstrides.feign.spring.maycur.credit.model.*;
import cn.smallstrides.feign.spring.maycur.exchangerate.ExchangeRateApi;
import cn.smallstrides.feign.spring.maycur.exchangerate.model.*;
import cn.smallstrides.feign.spring.maycur.location.LocationApi;
import cn.smallstrides.feign.spring.maycur.location.model.*;
import cn.smallstrides.feign.spring.maycur.login.MaycurLoginApi;
import cn.smallstrides.feign.spring.maycur.tax.TaxManagementApi;
import cn.smallstrides.feign.spring.maycur.tax.model.*;
import java.math.BigDecimal;
import java.util.*;

/**
 * Verifies rates, locations, tax, cost and credit endpoints through enterprise proxy calls.
 *
 * @author smallstrides
 */
public class MaycurFoundationApiIntegrationTest extends MaycurHttpTestSupport {
  @Override
  protected Class<?> clients() {
    return Clients.class;
  }

  /**
   * ACK rate imports may still contain per-item errors; decimal precision must survive the wire.
   */
  @org.junit.Test
  public void preservesRateImportErrorsInsideAck() {
    result =
        "{\"code\":\"ACK\",\"success\":true,\"data\":[{\"from\":\"USD\",\"to\":\"CNY\",\"errorMsg\":\"invalid"
            + " date\",\"errorCode\":\"INVALID\"}]}";
    RateInput item = new RateInput();
    item.setFrom("USD");
    item.setTo("CNY");
    item.setRate(new BigDecimal("12345678901234567.1234567890123456"));
    RateSaveRequest request = new RateSaveRequest();
    request.setData(Collections.singletonList(item));
    List<RateSaveFailure> failures = context.getBean(ExchangeRateApi.class).save(request).getData();
    assertEquals("POST", method);
    assertEquals("/api/openapi/currency/exchange-rate/save", path);
    assertTrue(body.isObject());
    assertEquals(
        new BigDecimal("12345678901234567.1234567890123456"),
        body.path("data").get(0).path("rate").decimalValue());
    assertFalse(body.path("data").get(0).has("effectiveDate"));
    assertEquals("invalid date", failures.get(0).getErrorMsg());
    assertEquals(1, calls.get());
  }

  /** Response decimals must keep their full precision before conversion into typed payloads. */
  @org.junit.Test
  public void queriesRatesWithoutDecimalPrecisionLoss() {
    result =
        "{\"code\":\"ACK\",\"data\":[{\"fromCurrency\":\"USD\",\"toCurrency\":\"CNY\",\"exchangeRate\":12345678901234567.1234567890123456,\"rateType\":\"CUSTOM\",\"startedAt\":1,\"endAt\":0}]}";
    RateQuery query = new RateQuery();
    query.setFrom("USD");
    query.setTo("CNY");
    query.setEffectiveDate(1L);
    RateQueryRequest request = new RateQueryRequest();
    request.setData(query);
    ExchangeRate rate = context.getBean(ExchangeRateApi.class).query(request).getData().get(0);
    assertEquals("/api/openapi/currency/sys-exchange-rate", path);
    assertTrue(body.path("data").isObject());
    assertEquals(new BigDecimal("12345678901234567.1234567890123456"), rate.getExchangeRate());
    assertEquals(Long.valueOf(0), rate.getEndAt());
  }

  /**
   * Location lookup must send a naked string array and use the service-provided hierarchy order.
   */
  @org.junit.Test
  public void queriesLocationHierarchiesWithArrayBody() {
    result =
        "{\"code\":\"ACK\",\"data\":[{\"fullCode\":\"world-local\",\"dhCode\":\"eco-local\",\"fullCodes\":[\"world\",\"world-local\"]}]}";
    PlaceHierarchy place =
        context
            .getBean(LocationApi.class)
            .hierarchies(Collections.singletonList("world-local"))
            .getData()
            .get(0);
    assertEquals("/api/openapi/location/parent/level/info", path);
    assertTrue(body.isArray());
    assertEquals("world-local", body.get(0).asText());
    assertEquals("eco-local", place.getDhCode());
    assertEquals("world", place.getFullCodes().get(0));
  }

  /** Tax synchronization retains nested fields and accepts the documented ACK without success. */
  @org.junit.Test
  public void synchronizesTaxHierarchyWithoutRequiringSuccessFlag() {
    result = "{\"code\":\"ACK\",\"message\":\"ok\",\"data\":{\"succeeded\":1,\"errors\":[]}}";
    TaxRate rate = new TaxRate();
    rate.setTaxRateCode("RATE");
    rate.setRate(new BigDecimal("10.25"));
    rate.setType("standard");
    rate.setDescription("");
    rate.setExpireBeginAt("");
    rate.setExpireEndAt("2030-01-01");
    rate.setExpenseTypes(Collections.emptyList());
    rate.setTradingPartners(Collections.emptyList());
    rate.setEnabled(false);
    TaxTypeInput type = new TaxTypeInput();
    type.setTaxTypeCode("TYPE");
    type.setNameZh("Type");
    type.setNameEn("");
    type.setCalcMethod("ratio");
    type.setWithholdingTax(false);
    type.setTaxRates(Collections.singletonList(rate));
    TaxAuthorityInput authority = new TaxAuthorityInput();
    authority.setAuthorityCode("AUTHORITY");
    authority.setNameZh("Authority");
    authority.setNameEn("");
    authority.setFullCode("world-local");
    authority.setOrgCodes(Collections.emptyList());
    authority.setTaxTypes(Collections.singletonList(type));
    TaxSyncRequest request = new TaxSyncRequest();
    request.setAuthorities(Collections.singletonList(authority));
    MaycurResponse<TaxSyncResult> response =
        context.getBean(TaxManagementApi.class).synchronize(request);
    assertEquals("/api/openapi/tax/management/batch-sync", path);
    assertNull(response.getSuccess());
    assertEquals(Integer.valueOf(1), response.getData().getSucceeded());
    assertTrue(response.getData().getErrors().isEmpty());
    assertTrue(body.path("authorities").get(0).path("orgCodes").isEmpty());
    com.fasterxml.jackson.databind.JsonNode sent =
        body.path("authorities").get(0).path("taxTypes").get(0).path("taxRates").get(0);
    assertEquals("", sent.path("expireBeginAt").asText());
    assertTrue(sent.has("enabled"));
    assertFalse(sent.path("enabled").asBoolean());
  }

  /**
   * Tax query has data.total plus data.data, whose rows contain separate authority/type/rate
   * objects.
   */
  @org.junit.Test
  public void queriesTypedTaxRows() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"total\":1,\"data\":[{\"taxRate\":{\"taxRateCode\":\"RATE\",\"rate\":12.34,\"description\":\"\",\"expireBeginAt\":\"\",\"expireEndAt\":\"2030-01-01\",\"expenseTypes\":[],\"tradingPartners\":[],\"enabled\":false},\"taxType\":{\"taxTypeCode\":\"TYPE\",\"nameZh\":\"Type\",\"nameEn\":\"\",\"calcMethod\":\"ratio\",\"withholdingTax\":true},\"authority\":{\"authorityCode\":\"AUTHORITY\",\"nameZh\":\"Authority\",\"nameEn\":\"\",\"fullCode\":\"world-local\",\"orgCodes\":[]}}]}}";
    TaxQueryRequest request = new TaxQueryRequest();
    request.setAuthorityCode("AUTHORITY");
    request.setTaxTypeCode("TYPE");
    request.setTaxRateCode("RATE");
    request.setPageNumber(1);
    request.setPageSize(200);
    TaxPage page = context.getBean(TaxManagementApi.class).query(request).getData();
    assertEquals("/api/openapi/tax/management/query", path);
    assertEquals(1, body.path("pageNumber").asInt());
    assertFalse(body.has("pageNo"));
    assertEquals(Long.valueOf(1), page.getTotal());
    assertEquals(new BigDecimal("12.34"), page.getData().get(0).getTaxRate().getRate());
    assertEquals("", page.getData().get(0).getTaxRate().getExpireBeginAt());
    assertTrue(page.getData().get(0).getTaxType().getWithholdingTax());
  }

  /**
   * Failed transactional tax synchronization retains node codes and never automatically retries.
   */
  @org.junit.Test
  public void retainsTaxNodeValidationErrors() {
    result =
        "{\"code\":\"NACK\",\"data\":{\"succeeded\":0,\"errors\":[{\"authorityCode\":\"AUTHORITY\",\"taxTypeCode\":\"TYPE\",\"taxRateCode\":\"RATE\",\"errorCode\":\"INVALID\",\"message\":\"invalid"
            + " rate\"}]}}";
    TaxSyncRequest request = new TaxSyncRequest();
    request.setAuthorities(Collections.emptyList());
    MaycurException error =
        assertThrows(
            MaycurException.class,
            () -> context.getBean(TaxManagementApi.class).synchronize(request));
    assertEquals("NACK", error.getCode());
    assertEquals(
        "RATE", error.getDetails().path("data").path("errors").get(0).path("taxRateCode").asText());
    assertEquals(1, calls.get());
  }

  /** Dimension list includes exact incremental parameters and sample-backed pagination metadata. */
  @org.junit.Test
  public void queriesIncrementalDimensionGroups() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"items\":[{\"code\":\"GROUP\",\"name\":\"Group\",\"dimType\":\"PLACE\",\"isDefault\":false,\"enabled\":true,\"version\":1,\"remark\":\"note\",\"updatedAt\":2,\"optionCount\":3}],\"pageNo\":1,\"pageSize\":10,\"total\":1}}";
    DimensionQueryRequest request = new DimensionQueryRequest();
    request.setDimensionType("PLACE");
    request.setSinceUpdatedAt(1L);
    request.setEnabledOnly(false);
    request.setPageNo(1);
    request.setPageSize(10);
    DimensionPage page = context.getBean(CostApi.class).dimensions(request).getData();
    assertEquals("/api/openapi/cost/dim-groups/query", path);
    assertTrue(body.has("enabledOnly"));
    assertFalse(body.path("enabledOnly").asBoolean());
    assertEquals(Integer.valueOf(3), page.getItems().get(0).getOptionCount());
    assertEquals(Boolean.FALSE, page.getItems().get(0).getIsDefault());
  }

  /** Dimension details keep the options then places hierarchy and explicit boolean flags. */
  @org.junit.Test
  public void queriesNestedDimensionOptions() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"code\":\"GROUP\",\"isDefault\":false,\"options\":[{\"code\":\"OPTION\",\"dimGroupCode\":\"GROUP\",\"currency\":\"CNY\",\"deleted\":false,\"isDefault\":true,\"places\":[{\"conditionCode\":\"CONDITION\",\"code\":\"PLACE\",\"name\":\"Local\",\"includeChildPlace\":false}]}]}}";
    DimensionDetailRequest request = new DimensionDetailRequest();
    request.setDimensionType("PLACE");
    request.setDimGroupCode("GROUP");
    DimensionDetail detail = context.getBean(CostApi.class).dimension(request).getData();
    assertEquals("/api/openapi/cost/dim-groups/detail", path);
    assertTrue(detail.getOptions().get(0).getIsDefault());
    assertFalse(detail.getOptions().get(0).getPlaces().get(0).getIncludeChildPlace());
    assertEquals("CONDITION", detail.getOptions().get(0).getPlaces().get(0).getConditionCode());
  }

  /** Holiday dates stay strings and are not converted into an assumed timezone. */
  @org.junit.Test
  public void queriesHolidayCalendars() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"code\":\"INTERNAL\",\"bizCode\":\"CALENDAR\",\"name\":\"Calendar\",\"holidayDateList\":[\"2030-01-01\"]}}";
    HolidayQueryRequest request = new HolidayQueryRequest();
    request.setBizCode("CALENDAR");
    HolidayCalendar calendar = context.getBean(CostApi.class).holiday(request).getData();
    assertEquals("/api/openapi/cost/holiday", path);
    assertEquals("2030-01-01", calendar.getHolidayDateList().get(0));
  }

  /** Rule requests use details while amounts live under result, not beside employee. */
  @org.junit.Test
  public void queriesCostRulesWithNestedResults() {
    result =
        "{\"code\":\"ACK\",\"data\":[{\"ruleCode\":\"RULE\",\"bizCode\":\"BUSINESS\",\"employee\":{\"userCode\":\"EMP\",\"name\":\"Employee\"},\"result\":[{\"amount\":12.34,\"currency\":\"CNY\",\"dateList\":[1700000000000],\"duration\":\"DALIY_ALONE\"}]}]}";
    CostRuleQuery item = new CostRuleQuery();
    item.setBizCode("BUSINESS");
    item.setEmployeeCodes(Collections.singletonList("EMP"));
    CostRuleCity city = new CostRuleCity();
    city.setDeparture("FROM");
    city.setDestination("TO");
    item.setCity(city);
    CostRuleDate date = new CostRuleDate();
    date.setStartTime(1L);
    date.setEndTime(2L);
    item.setDate(date);
    CostRuleRequest request = new CostRuleRequest();
    request.setDetails(Collections.singletonList(item));
    CostRuleResult row = context.getBean(CostApi.class).rules(request).getData().get(0);
    assertEquals("/api/openapi/cost/rule", path);
    assertEquals("TO", body.path("details").get(0).path("city").path("destination").asText());
    assertEquals("EMP", row.getEmployee().getUserCode());
    assertEquals(new BigDecimal("12.34"), row.getResult().get(0).getAmount());
    assertTrue(row.getResult().get(0).getDateList().isArray());
    assertEquals("DALIY_ALONE", row.getResult().get(0).getDuration());
  }

  /** Credit adjustment uses a specific wrapper and accepts ACK without a success flag. */
  @org.junit.Test
  public void adjustsCreditWithoutRequiringSuccessFlag() {
    result = "{\"code\":\"ACK\",\"errorCode\":\"\",\"message\":\"ok\",\"data\":null}";
    CreditAdjustment item = new CreditAdjustment();
    item.setAdjustType("API_ADJUST");
    item.setOperatorId("OPERATOR");
    item.setUserEmployeeId("EMP");
    item.setCredit(new BigDecimal("1.25"));
    item.setFormDataCode("FORM-INTERNAL");
    CreditAdjustmentRequest request = new CreditAdjustmentRequest();
    request.setEmployeeCreditScoreDtoList(Collections.singletonList(item));
    MaycurResponse<List<CreditAdjustmentError>> response =
        context.getBean(CreditApi.class).adjust(request);
    assertEquals("/api/openapi/credit/adjust", path);
    assertEquals(
        "FORM-INTERNAL",
        body.path("employeeCreditScoreDtoList").get(0).path("formDataCode").asText());
    assertNull(response.getSuccess());
    assertNull(response.getData());
  }

  /** Credit details retain decimal scores, literal dates and optional millisecond filter bounds. */
  @org.junit.Test
  public void queriesCreditDetails() {
    result =
        "{\"code\":\"ACK\",\"data\":{\"creditScore\":12345678901234567.1234,\"creditRank\":\"LOCAL\",\"creditAdjustDetails\":[{\"userCode\":\"EMP\",\"userName\":\"Employee\",\"credit\":1.25,\"reason\":\"Local\",\"adjustType\":\"API_ADJUST\",\"adjustDate\":\"2030-01-01"
            + " 12:00:00\"}]}}";
    CreditDetailRequest request = new CreditDetailRequest();
    request.setUserCode("EMP");
    CreditQueryTime time = new CreditQueryTime();
    time.setStartTime(1L);
    time.setEndTime(2L);
    request.setCreditAdjustDetailQueryTime(time);
    CreditDetail detail = context.getBean(CreditApi.class).detail(request).getData();
    assertEquals("/api/openapi/credit/employee/detail", path);
    assertEquals(2L, body.path("creditAdjustDetailQueryTime").path("endTime").asLong());
    assertEquals(new BigDecimal("12345678901234567.1234"), detail.getCreditScore());
    assertEquals("2030-01-01 12:00:00", detail.getCreditAdjustDetails().get(0).getAdjustDate());
  }

  /**
   * Atomic adjustment failures retain the original submitted DTO and are not automatically
   * replayed.
   */
  @org.junit.Test
  public void retainsCreditAdjustmentFailureDtos() {
    result =
        "{\"code\":\"NACK\",\"success\":false,\"data\":[{\"code\":\"INVALID\",\"msg\":\"invalid"
            + " score\",\"employeeCreditScoreDto\":{\"userEmployeeId\":\"EMP\",\"credit\":-1.25}}]}";
    CreditAdjustmentRequest request = new CreditAdjustmentRequest();
    request.setEmployeeCreditScoreDtoList(Collections.emptyList());
    MaycurException error =
        assertThrows(MaycurException.class, () -> context.getBean(CreditApi.class).adjust(request));
    assertEquals("invalid score", error.getDetails().path("data").get(0).path("msg").asText());
    assertEquals(
        "EMP",
        error
            .getDetails()
            .path("data")
            .get(0)
            .path("employeeCreditScoreDto")
            .path("userEmployeeId")
            .asText());
    assertEquals(1, calls.get());
  }

  @EnableFeignClients(
      clients = {
        MaycurLoginApi.class,
        ExchangeRateApi.class,
        LocationApi.class,
        TaxManagementApi.class,
        CostApi.class,
        CreditApi.class
      })
  static class Clients {}
}
