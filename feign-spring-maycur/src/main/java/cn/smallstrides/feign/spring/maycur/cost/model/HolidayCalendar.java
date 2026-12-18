package cn.smallstrides.feign.spring.maycur.cost.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Holiday calendar dates retained as yyyy-MM-dd strings.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HolidayCalendar {
  /** Code. */
  private String code;

  /** Biz code. */
  private String bizCode;

  /** Name. */
  private String name;

  /** Holiday date list. */
  private List<String> holidayDateList;

  /**
   * @return Code.
   */
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  /**
   * @param value Code.
   */
  @JsonProperty("code")
  public void setCode(String value) {
    this.code = value;
  }

  /**
   * @return Biz code.
   */
  @JsonProperty("bizCode")
  public String getBizCode() {
    return bizCode;
  }

  /**
   * @param value Biz code.
   */
  @JsonProperty("bizCode")
  public void setBizCode(String value) {
    this.bizCode = value;
  }

  /**
   * @return Name.
   */
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  /**
   * @param value Name.
   */
  @JsonProperty("name")
  public void setName(String value) {
    this.name = value;
  }

  /**
   * @return Holiday date list.
   */
  @JsonProperty("holidayDateList")
  public List<String> getHolidayDateList() {
    return holidayDateList;
  }

  /**
   * @param value Holiday date list.
   */
  @JsonProperty("holidayDateList")
  public void setHolidayDateList(List<String> value) {
    this.holidayDateList = value;
  }
}
