package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Responsibility participant from the linked CoverUserDto schema.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LedgerCoverUser {
  /** User code. */
  private String userCode;

  /** User name. */
  private String userName;

  /** User employee no. */
  private String userEmployeeNo;

  /** User source id. */
  private String userSourceId;

  /**
   * @return User code.
   */
  @JsonProperty("userCode")
  public String getUserCode() {
    return userCode;
  }

  /**
   * @param value User code.
   */
  @JsonProperty("userCode")
  public void setUserCode(String value) {
    this.userCode = value;
  }

  /**
   * @return User name.
   */
  @JsonProperty("userName")
  public String getUserName() {
    return userName;
  }

  /**
   * @param value User name.
   */
  @JsonProperty("userName")
  public void setUserName(String value) {
    this.userName = value;
  }

  /**
   * @return User employee no.
   */
  @JsonProperty("userEmployeeNo")
  public String getUserEmployeeNo() {
    return userEmployeeNo;
  }

  /**
   * @param value User employee no.
   */
  @JsonProperty("userEmployeeNo")
  public void setUserEmployeeNo(String value) {
    this.userEmployeeNo = value;
  }

  /**
   * @return User source id.
   */
  @JsonProperty("userSourceId")
  public String getUserSourceId() {
    return userSourceId;
  }

  /**
   * @param value User source id.
   */
  @JsonProperty("userSourceId")
  public void setUserSourceId(String value) {
    this.userSourceId = value;
  }
}
