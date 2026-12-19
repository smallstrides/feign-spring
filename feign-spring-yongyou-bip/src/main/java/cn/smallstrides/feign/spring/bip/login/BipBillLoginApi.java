package cn.smallstrides.feign.spring.bip.login;

import cn.smallstrides.feign.spring.FeignClient;
import cn.smallstrides.feign.spring.bip.BipEnableCondition;
import cn.smallstrides.feign.spring.bip.BipLoginConfiguration;

/**
 * Container-managed bill login proxy; account contexts never share inherited interceptors.
 *
 * @author smallstrides
 */
@org.springframework.context.annotation.Conditional(BipEnableCondition.class)
@FeignClient(
    name = "bip-bill-login",
    url = "${bip.groups.bill.base-url:${bip.base-url}}",
    configuration = BipLoginConfiguration.class)
public interface BipBillLoginApi extends BipLoginOperations {}
