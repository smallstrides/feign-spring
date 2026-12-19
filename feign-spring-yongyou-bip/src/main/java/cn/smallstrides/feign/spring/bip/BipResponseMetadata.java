package cn.smallstrides.feign.spring.bip;

/**
 * Optional legacy response metadata; it performs no business actions.
 *
 * @author smallstrides
 */
public class BipResponseMetadata {
  /** Wire metadata pushType. */
  private String pushType;

  /**
   * @return pushType
   */
  public String getPushType() {
    return pushType;
  }

  /**
   * @param value pushType
   */
  public void setPushType(String value) {
    pushType = value;
  }

  /** Wire metadata pushStatus. */
  private String pushStatus;

  /**
   * @return pushStatus
   */
  public String getPushStatus() {
    return pushStatus;
  }

  /**
   * @param value pushStatus
   */
  public void setPushStatus(String value) {
    pushStatus = value;
  }

  /** Wire metadata pushDesc. */
  private String pushDesc;

  /**
   * @return pushDesc
   */
  public String getPushDesc() {
    return pushDesc;
  }

  /**
   * @param value pushDesc
   */
  public void setPushDesc(String value) {
    pushDesc = value;
  }

  /** Wire metadata lastPushDateTime. */
  private java.util.Date lastPushDateTime;

  /**
   * @return lastPushDateTime
   */
  public java.util.Date getLastPushDateTime() {
    return lastPushDateTime;
  }

  /**
   * @param value lastPushDateTime
   */
  public void setLastPushDateTime(java.util.Date value) {
    lastPushDateTime = value;
  }

  /** Wire metadata pushTime. */
  private Integer pushTime;

  /**
   * @return pushTime
   */
  public Integer getPushTime() {
    return pushTime;
  }

  /**
   * @param value pushTime
   */
  public void setPushTime(Integer value) {
    pushTime = value;
  }

  /** Wire metadata responseBodyString. */
  private String responseBodyString;

  /**
   * @return responseBodyString
   */
  public String getResponseBodyString() {
    return responseBodyString;
  }

  /**
   * @param value responseBodyString
   */
  public void setResponseBodyString(String value) {
    responseBodyString = value;
  }
}
