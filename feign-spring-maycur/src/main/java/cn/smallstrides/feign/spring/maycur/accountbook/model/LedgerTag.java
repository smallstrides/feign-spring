package cn.smallstrides.feign.spring.maycur.accountbook.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Expense dynamic tag and localized labels.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LedgerTag {
  /** Biz code. */
  private String bizCode;

  /** Label. */
  private String label;

  /** Label en. */
  private String labelEn;

  /** Label zh. */
  private String labelZh;

  /** Color. */
  private String color;

  /** Pre defined tag. */
  private Boolean preDefinedTag;

  /** Tag type. */
  private String tagType;

  /** Sample-only tag name distinct from the localized label fields. */
  private String name;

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
   * @return Label.
   */
  @JsonProperty("label")
  public String getLabel() {
    return label;
  }

  /**
   * @param value Label.
   */
  @JsonProperty("label")
  public void setLabel(String value) {
    this.label = value;
  }

  /**
   * @return Label en.
   */
  @JsonProperty("labelEn")
  public String getLabelEn() {
    return labelEn;
  }

  /**
   * @param value Label en.
   */
  @JsonProperty("labelEn")
  public void setLabelEn(String value) {
    this.labelEn = value;
  }

  /**
   * @return Label zh.
   */
  @JsonProperty("labelZh")
  public String getLabelZh() {
    return labelZh;
  }

  /**
   * @param value Label zh.
   */
  @JsonProperty("labelZh")
  public void setLabelZh(String value) {
    this.labelZh = value;
  }

  /**
   * @return Color.
   */
  @JsonProperty("color")
  public String getColor() {
    return color;
  }

  /**
   * @param value Color.
   */
  @JsonProperty("color")
  public void setColor(String value) {
    this.color = value;
  }

  /**
   * @return Pre defined tag.
   */
  @JsonProperty("preDefinedTag")
  public Boolean getPreDefinedTag() {
    return preDefinedTag;
  }

  /**
   * @param value Pre defined tag.
   */
  @JsonProperty("preDefinedTag")
  public void setPreDefinedTag(Boolean value) {
    this.preDefinedTag = value;
  }

  /**
   * @return Tag type.
   */
  @JsonProperty("tagType")
  public String getTagType() {
    return tagType;
  }

  /**
   * @param value Tag type.
   */
  @JsonProperty("tagType")
  public void setTagType(String value) {
    this.tagType = value;
  }

  /**
   * @return Sample-only tag name distinct from the localized label fields.
   */
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  /**
   * @param value Sample-only tag name distinct from the localized label fields.
   */
  @JsonProperty("name")
  public void setName(String value) {
    this.name = value;
  }
}
