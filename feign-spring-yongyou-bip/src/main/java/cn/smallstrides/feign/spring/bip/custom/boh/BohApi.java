package cn.smallstrides.feign.spring.bip.custom.boh;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.*;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.custom.boh.model.BillTraceQueryByBohNoBipRequest;
import cn.smallstrides.feign.spring.bip.custom.boh.model.BillTraceQueryByBohNoBipResponse;
import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * Container-managed base-data operations.
 *
 * @author smallstrides
 */
@org.springframework.context.annotation.Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-bohapi",
    contextId = "bip-base-data",
    qualifiers = "bip-bohapiFeignClient",
    url = "${bip.groups.base-data.base-url:${bip.base-url}}",
    configuration = BipBaseDataConfiguration.class)
public interface BohApi {
  /**
   * Calls queryBillTraceByBohNo.
   *
   * @param request complete wire request
   * @return complete envelope including individual row results
   */
  @PostMapping(value = "/nccloud/api/uapbd/stock/flow/queryflow", consumes = "application/json")
  BipResponse<List<BillTraceQueryByBohNoBipResponse>> queryBillTraceByBohNo(
      @RequestBody BipRequest<BillTraceQueryByBohNoBipRequest> request);
}
