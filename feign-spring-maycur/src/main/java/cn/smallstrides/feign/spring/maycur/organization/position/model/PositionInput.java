package cn.smallstrides.feign.spring.maycur.organization.position.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * One position to synchronize. Name and English name cannot both be empty.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PositionInput {
  /** Name. */
  private String name;

  /** Name en. */
  private String nameEn;

  /** Business code. */
  private String businessCode;

  /** Description. */
  private String description;

  /**
   * @return Name.
   */
  public String getName() {
    return name;
  }

  /**
   * @param value Name.
   */
  public void setName(String value) {
    this.name = value;
  }

  /**
   * @return Name en.
   */
  public String getNameEn() {
    return nameEn;
  }

  /**
   * @param value Name en.
   */
  public void setNameEn(String value) {
    this.nameEn = value;
  }

  /**
   * @return Business code.
   */
  public String getBusinessCode() {
    return businessCode;
  }

  /**
   * @param value Business code.
   */
  public void setBusinessCode(String value) {
    this.businessCode = value;
  }

  /**
   * @return Description.
   */
  public String getDescription() {
    return description;
  }

  /**
   * @param value Description.
   */
  public void setDescription(String value) {
    this.description = value;
  }
}
