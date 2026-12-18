package cn.smallstrides.feign.spring.maycur.legalentity;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.legalentity.model.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Enterprise company title, auxiliary title, visibility and default account APIs sharing the
 * existing enterprise authentication.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-legalentityapi",
    contextId = "maycur-business",
    qualifiers = "maycur-legalentityapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface LegalEntityApi {
  /**
   * Queries company titles with optional update-time URL filters.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @GetMapping(value = "/api/openapi/legalEntity/data")
  MaycurResponse<List<LegalEntityRecord>> list(@ModelAttribute LegalEntityQueryRequest request);

  /**
   * Imports at most 100 company titles as a top-level array, preserving explicit empty values.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/legalEntity/data/detail", consumes = "application/json")
  MaycurResponse<Void> save(@RequestBody List<LegalEntityInput> request);

  /**
   * Deletes explicit company title codes in an object wrapper.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @DeleteMapping(value = "/api/openapi/legalEntity", consumes = "application/json")
  MaycurResponse<Void> delete(@RequestBody DeleteLegalEntitiesRequest request);

  /**
   * Imports at most 20 company records, each with at most 50 auxiliaries.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/legalEntity/auxiliaries/save", consumes = "application/json")
  MaycurResponse<Void> saveAuxiliaries(
      @RequestBody List<SaveLegalEntityAuxiliariesRequest> request);

  /**
   * Adds visibility subjects incrementally; the object is not a top-level array.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PutMapping(
      value = "/api/openapi/legalEntity/list/legal-entity/auth-scope",
      consumes = "application/json")
  MaycurResponse<Void> addVisibility(@RequestBody AddLegalEntityVisibilityRequest request);

  /**
   * Deletes only selected visibility subjects, retaining other existing subjects.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @DeleteMapping(
      value = "/api/openapi/legalEntity/list/legal-entity/auth-scope",
      consumes = "application/json")
  MaycurResponse<Void> deleteVisibility(@RequestBody DeleteLegalEntityVisibilityRequest request);

  /**
   * Queries paginated visibility with STAFF, DEPARTMENT or USER_GROUP types.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(
      value = "/api/openapi/legalEntity/list/legal-entity/auth-scope",
      consumes = "application/json")
  MaycurResponse<LegalEntityVisibilityPage> visibility(
      @RequestBody LegalEntityVisibilityRequest request);

  /**
   * Retrieves default payment accounts; unspecified nested schemas remain raw JSON without data
   * loss.
   *
   * @param legalEntityBizCode documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @GetMapping(value = "/api/openapi/legalEntity/payment/account/default/{legalEntityBizCode}")
  MaycurResponse<List<LegalEntityPaymentAccount>> defaultPaymentAccounts(
      @PathVariable("legalEntityBizCode") String legalEntityBizCode);
}
