package cn.smallstrides.feign.spring.aliyun.ecs.describeregions.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * ECS region response preserving the Regions.Region nesting.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class DescribeRegionsResponse {
  @JsonProperty("RequestId")
  private String requestId;

  @JsonProperty("Regions")
  private Regions regions;

  /**
   * Returns the request ID for troubleshooting.
   *
   * @return request ID for troubleshooting
   */
  public String getRequestId() {
    return requestId;
  }

  /**
   * Sets the request ID.
   *
   * @param requestId request ID
   */
  public void setRequestId(String requestId) {
    this.requestId = requestId;
  }

  /**
   * Returns the region list container.
   *
   * @return region list container
   */
  public Regions getRegions() {
    return regions;
  }

  /**
   * Sets the regions.
   *
   * @param regions region list container
   */
  public void setRegions(Regions regions) {
    this.regions = regions;
  }

  /**
   * The Regions object in the Alibaba Cloud response.
   *
   * @author smallstrides
   */
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Regions {
    @JsonProperty("Region")
    private List<Region> region;

    /**
     * Returns the region details.
     *
     * @return region details
     */
    public List<Region> getRegion() {
      return region;
    }

    /**
     * Sets the region details.
     *
     * @param region region details
     */
    public void setRegion(List<Region> region) {
      this.region = region;
    }
  }

  /**
   * Identifiers, display name, endpoint, and availability for a region.
   *
   * @author smallstrides
   */
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Region {
    @JsonProperty("RegionId")
    private String regionId;

    @JsonProperty("LocalName")
    private String localName;

    @JsonProperty("RegionEndpoint")
    private String regionEndpoint;

    @JsonProperty("Status")
    private String status;

    /**
     * Returns the region ID, for example cn-qingdao.
     *
     * @return region ID, for example cn-qingdao
     */
    public String getRegionId() {
      return regionId;
    }

    /**
     * Sets the region ID.
     *
     * @param regionId region ID
     */
    public void setRegionId(String regionId) {
      this.regionId = regionId;
    }

    /**
     * Returns the localized region name.
     *
     * @return localized region name
     */
    public String getLocalName() {
      return localName;
    }

    /**
     * Sets the localized region name.
     *
     * @param localName region name
     */
    public void setLocalName(String localName) {
      this.localName = localName;
    }

    /**
     * Returns the ECS endpoint for the region.
     *
     * @return ECS endpoint for the region
     */
    public String getRegionEndpoint() {
      return regionEndpoint;
    }

    /**
     * Sets the region endpoint.
     *
     * @param regionEndpoint ECS endpoint for the region
     */
    public void setRegionEndpoint(String regionEndpoint) {
      this.regionEndpoint = regionEndpoint;
    }

    /**
     * Returns the availability: available or soldOut.
     *
     * @return availability: available or soldOut
     */
    public String getStatus() {
      return status;
    }

    /**
     * Sets the status.
     *
     * @param status resource availability
     */
    public void setStatus(String status) {
      this.status = status;
    }
  }
}
