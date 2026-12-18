package cn.smallstrides.feign.spring.maycur.sign.model;

import com.fasterxml.jackson.annotation.*;

/**
 * Flat request body matching the completed-signing query example.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SmartSignQueryRequest {
  /** Inclusive start milliseconds; serialized as a string to match the documented example. */
  @JsonFormat(shape = JsonFormat.Shape.STRING)
  private Long completeStartTime;

  /**
   * @return Inclusive start milliseconds; serialized as a string to match the documented example.
   */
  public Long getCompleteStartTime() {
    return completeStartTime;
  }

  /**
   * @param value Inclusive start milliseconds; serialized as a string to match the documented
   *     example.
   */
  public void setCompleteStartTime(Long value) {
    completeStartTime = value;
  }

  /** Inclusive end milliseconds; supplied together with the start time. */
  @JsonFormat(shape = JsonFormat.Shape.STRING)
  private Long completeEndTime;

  /**
   * @return Inclusive end milliseconds; supplied together with the start time.
   */
  public Long getCompleteEndTime() {
    return completeEndTime;
  }

  /**
   * @param value Inclusive end milliseconds; supplied together with the start time.
   */
  public void setCompleteEndTime(Long value) {
    completeEndTime = value;
  }

  /** Zero-based record offset. */
  private Integer start;

  /**
   * @return Zero-based record offset.
   */
  public Integer getStart() {
    return start;
  }

  /**
   * @param value Zero-based record offset.
   */
  public void setStart(Integer value) {
    start = value;
  }

  /** Page size between 1 and 100. */
  private Integer length;

  /**
   * @return Page size between 1 and 100.
   */
  public Integer getLength() {
    return length;
  }

  /**
   * @param value Page size between 1 and 100.
   */
  public void setLength(Integer value) {
    length = value;
  }

  /** Rejects missing bounds and invalid pagination before authentication or HTTP. */
  public void validate() {
    if (completeStartTime == null || completeEndTime == null)
      throw new IllegalArgumentException("Both completion times are required");
    if (completeStartTime < 0 || completeEndTime < completeStartTime)
      throw new IllegalArgumentException("Invalid completion time range");
    if (start == null || start < 0 || length == null || length < 1 || length > 100)
      throw new IllegalArgumentException("start must be nonnegative and length must be 1..100");
  }
}
