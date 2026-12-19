package cn.smallstrides.feign.spring.bip.login.model;

import com.fasterxml.jackson.annotation.*;
import java.util.*;

/**
 * Login URL parameters. Ciphertext is URL-encoded exactly once by Feign.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BipLoginRequest {
  /** Wire field grant_type. */
  private String grant_type;

  /** Wire field client_id. */
  private String client_id;

  /** Wire field client_secret. */
  private String client_secret;

  /** Wire field usercode. */
  private String usercode;

  /** Wire field biz_center. */
  private String biz_center;

  /** Wire field signature. */
  private String signature;

  /**
   * @return wire field grant_type
   */
  @JsonProperty("grant_type")
  public String getGrant_type() {
    return grant_type;
  }

  /**
   * @param value wire field grant_type
   */
  @JsonProperty("grant_type")
  public void setGrant_type(String value) {
    grant_type = value;
  }

  /**
   * @return wire field client_id
   */
  @JsonProperty("client_id")
  public String getClient_id() {
    return client_id;
  }

  /**
   * @param value wire field client_id
   */
  @JsonProperty("client_id")
  public void setClient_id(String value) {
    client_id = value;
  }

  /**
   * @return wire field client_secret
   */
  @JsonProperty("client_secret")
  public String getClient_secret() {
    return client_secret;
  }

  /**
   * @param value wire field client_secret
   */
  @JsonProperty("client_secret")
  public void setClient_secret(String value) {
    client_secret = value;
  }

  /**
   * @return wire field usercode
   */
  @JsonProperty("usercode")
  public String getUsercode() {
    return usercode;
  }

  /**
   * @param value wire field usercode
   */
  @JsonProperty("usercode")
  public void setUsercode(String value) {
    usercode = value;
  }

  /**
   * @return wire field biz_center
   */
  @JsonProperty("biz_center")
  public String getBiz_center() {
    return biz_center;
  }

  /**
   * @param value wire field biz_center
   */
  @JsonProperty("biz_center")
  public void setBiz_center(String value) {
    biz_center = value;
  }

  /**
   * @return wire field signature
   */
  @JsonProperty("signature")
  public String getSignature() {
    return signature;
  }

  /**
   * @param value wire field signature
   */
  @JsonProperty("signature")
  public void setSignature(String value) {
    signature = value;
  }
}
