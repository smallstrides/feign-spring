package cn.smallstrides.feign.spring.bip.login;

import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.login.model.*;
import org.springframework.web.bind.annotation.*;

/**
 * Shared source login contract, inherited by four container-managed account-group proxies.
 *
 * @author smallstrides
 */
public interface BipLoginOperations {
  /**
   * @param request raw login parameter values, encoded once by the query-map encoder
   * @return complete login response
   */
  @PostMapping(value = "/nccloud/opm/accesstoken", consumes = "application/x-www-form-urlencoded")
  BipResponse<BipLoginResult> login(@ModelAttribute BipLoginRequest request);
}
