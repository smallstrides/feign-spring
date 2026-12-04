package cn.smallstrides.feign.spring.aliyun.ecs.securitygroup;

import cn.smallstrides.feign.spring.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Experimental security-group placeholder; not part of the supported API.
 *
 * @author smallstrides
 */
@FeignClient(name = "ecs-security-groups", url = "https://ecs.aliyuncs.com")
public interface SecurityGroupApi {

  /** Sends the unfinished security-group prototype request. */
  @PostMapping(
      value = "/",
      headers = {"Action=CreateSecurityGroup", "Version=2014-05-26"})
  void test();
}
