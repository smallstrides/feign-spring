package cn.smallstrides.feign.spring.maycur.accountbook;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurResponse;
import cn.smallstrides.feign.spring.maycur.accountbook.model.*;
import org.springframework.web.bind.annotation.*;

/**
 * Expense and deposit ledger APIs sharing enterprise authentication; no guessed authentication
 * variants are introduced.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-accountbookapi",
    contextId = "maycur-business",
    qualifiers = "maycur-accountbookapiFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface AccountBookApi {
  /**
   * Queries expense ledger pages, retaining linked date, participant and tax fields.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/account-book/expense/search", consumes = "application/json")
  MaycurResponse<ExpenseBookPage> expenses(@RequestBody ExpenseBookRequest request);

  /**
   * Queries deposit/guarantee ledgers with explicit filters and no automatic pagination.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(value = "/api/openapi/account-book/deposit/search", consumes = "application/json")
  MaycurResponse<DepositBookPage> deposits(@RequestBody DepositBookRequest request);

  /**
   * Updates at most 50 external voucher references and returns independent success/error
   * collections.
   *
   * @param request documented request fields
   * @return typed service result; failures retain the full envelope
   */
  @PostMapping(
      value = "/api/openapi/account-book/deposit/external-voucher/update",
      consumes = "application/json")
  MaycurResponse<DepositVoucherResult> updateDepositVouchers(
      @RequestBody DepositVoucherRequest request);
}
