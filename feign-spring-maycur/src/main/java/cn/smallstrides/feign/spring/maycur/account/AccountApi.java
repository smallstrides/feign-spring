package cn.smallstrides.feign.spring.maycur.account;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.account.model.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Enterprise and personal account APIs using shared enterprise authentication. Payloads can contain
 * sensitive payment data.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-accountapi",
    contextId = "maycur-business",
    qualifiers = "maycur-accountapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface AccountApi {
  /**
   * Imports up to 100 enterprise accounts; inspect each returned row code even under ACK.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/enterprise/account/import", consumes = "application/json")
  MaycurResponse<List<EnterpriseAccountImportResult>> importEnterpriseAccounts(
      @RequestBody List<EnterpriseAccountInput> request);

  /**
   * Lists enterprise payment accounts with optional keyword filtering.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/enterprise/account/list", consumes = "application/json")
  MaycurResponse<List<EnterpriseAccount>> enterpriseAccounts(
      @RequestBody EnterpriseAccountQueryRequest request);

  /**
   * Imports personal accounts; inspect hasErrorMsg and errorMsgDetail even when the outer envelope
   * succeeds.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/personal/account/detail", consumes = "application/json")
  MaycurResponse<PersonalAccountImportResult> importPersonalAccounts(
      @RequestBody List<PersonalAccountImportRequest> request);

  /**
   * Deletes selected personal accounts using the documented JSON object, never automatic retries.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @DeleteMapping(value = "/api/openapi/personal/account", consumes = "application/json")
  MaycurResponse<PersonalAccountDeleteResult> deletePersonalAccounts(
      @RequestBody DeletePersonalAccountsRequest request);
}
