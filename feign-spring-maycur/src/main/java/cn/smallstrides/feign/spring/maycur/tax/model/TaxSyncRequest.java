package cn.smallstrides.feign.spring.maycur.tax.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Transactional tax synchronization; at most 100 authorities and 1000 types/rates. Empty and
 * omitted values remain distinct.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaxSyncRequest {
  /** Authorities. */
  private List<TaxAuthorityInput> authorities;

  /**
   * @return Authorities.
   */
  @JsonProperty("authorities")
  public List<TaxAuthorityInput> getAuthorities() {
    return authorities;
  }

  /**
   * @param value Authorities.
   */
  @JsonProperty("authorities")
  public void setAuthorities(List<TaxAuthorityInput> value) {
    this.authorities = value;
  }
}
