package cn.smallstrides.feign.spring.maycur.reimburse;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.maycur.MaycurConfiguration;
import cn.smallstrides.feign.spring.maycur.MaycurException;
import cn.smallstrides.feign.spring.maycur.reimburse.model.ReimburseImportRequest;
import cn.smallstrides.feign.spring.maycur.reimburse.model.ReimburseImportResponse;
import org.springframework.web.bind.annotation.*;

/**
 * Declarative reimbursement import API with automatic authentication and business-error handling.
 *
 * @author smallstrides
 */
@FeignClient(
    name = "maycur-reimburse",
    contextId = "maycur-business",
    qualifiers = "maycur-reimburseFeignClient",
    url = "${maycur.base-url}",
    configuration = MaycurConfiguration.class)
public interface ReimburseImportApi {
  /**
   * Imports one reimbursement. Never automatically replay an uncertain result.
   *
   * @param request complete import body
   * @return the successful import result
   * @throws MaycurException if authentication, transport or business validation fails
   */
  @PostMapping(value = "/api/openapi/receive/reimburse", consumes = "application/json")
  ReimburseImportResponse importReimburse(@RequestBody ReimburseImportRequest request);
}
