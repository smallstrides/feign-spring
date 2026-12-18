package cn.smallstrides.feign.spring.maycur.organization.grade.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * One grade to synchronize. Name and English name cannot both be empty.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GradeInput {
  /** Name. */
  private String name;

  /** Name en. */
  private String nameEn;

  /** Business code. */
  private String businessCode;

  /** Description. */
  private String description;

  /** Priority. */
  private Integer priority;

  /** Superior. */
  private String superior;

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

  /**
   * @return Priority.
   */
  public Integer getPriority() {
    return priority;
  }

  /**
   * @param value Priority.
   */
  public void setPriority(Integer value) {
    this.priority = value;
  }

  /**
   * @return Superior.
   */
  public String getSuperior() {
    return superior;
  }

  /**
   * @param value Superior.
   */
  public void setSuperior(String value) {
    this.superior = value;
  }
}
