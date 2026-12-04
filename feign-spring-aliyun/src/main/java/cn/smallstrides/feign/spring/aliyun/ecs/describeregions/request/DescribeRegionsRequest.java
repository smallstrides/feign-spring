package cn.smallstrides.feign.spring.aliyun.ecs.describeregions.request;

import feign.Param;

/**
 * Region filters; null fields are omitted so Alibaba Cloud applies its defaults.
 *
 * @author smallstrides
 */
public class DescribeRegionsRequest {
  @Param("InstanceChargeType")
  private String instanceChargeType;

  @Param("ResourceType")
  private String resourceType;

  @Param("AcceptLanguage")
  private String acceptLanguage;

  /**
   * Returns the instance billing model.
   *
   * @return billing model; defaults to PostPaid on the server
   */
  public String getInstanceChargeType() {
    return instanceChargeType;
  }

  /**
   * Sets the billing model; null uses the server default PostPaid.
   *
   * @param instanceChargeType PrePaid, PostPaid, SpotWithPriceLimit, or SpotAsPriceGo
   */
  public void setInstanceChargeType(String instanceChargeType) {
    this.instanceChargeType = instanceChargeType;
  }

  /**
   * Returns the resource type filter.
   *
   * @return resource type; defaults to instance on the server
   */
  public String getResourceType() {
    return resourceType;
  }

  /**
   * Sets the resource type; null uses the server default instance.
   *
   * @param resourceType instance, disk, reservedinstance, or scu
   */
  public void setResourceType(String resourceType) {
    this.resourceType = resourceType;
  }

  /**
   * Returns the language used for region names.
   *
   * @return region name language; defaults to zh-CN on the server
   */
  public String getAcceptLanguage() {
    return acceptLanguage;
  }

  /**
   * Sets the region name language; null uses the server default zh-CN.
   *
   * @param acceptLanguage zh-CN, zh-TW, en-US, ja, fr, de, or ko
   */
  public void setAcceptLanguage(String acceptLanguage) {
    this.acceptLanguage = acceptLanguage;
  }
}
