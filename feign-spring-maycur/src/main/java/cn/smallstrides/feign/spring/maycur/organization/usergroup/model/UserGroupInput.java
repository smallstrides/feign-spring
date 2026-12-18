package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * User group input. Send fullReload explicitly; false is incremental, true replaces existing
 * subgroups.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserGroupInput {
  /** Name. */
  private String name;

  /** Name en. */
  private String nameEn;

  /** Biz code. */
  private String bizCode;

  /** Category name. */
  private String categoryName;

  /** Comment. */
  private String comment;

  /** Affiliated company biz codes. */
  private List<String> affiliatedCompanyBizCodes;

  /** Source. */
  private String source;

  /** Sub user groups. */
  private List<UserSubgroupInput> subUserGroups;

  /** Default sub user group. */
  private DefaultSubgroupInput defaultSubUserGroup;

  /** Full reload. */
  private Boolean fullReload;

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
   * @return Biz code.
   */
  public String getBizCode() {
    return bizCode;
  }

  /**
   * @param value Biz code.
   */
  public void setBizCode(String value) {
    this.bizCode = value;
  }

  /**
   * @return Category name.
   */
  public String getCategoryName() {
    return categoryName;
  }

  /**
   * @param value Category name.
   */
  public void setCategoryName(String value) {
    this.categoryName = value;
  }

  /**
   * @return Comment.
   */
  public String getComment() {
    return comment;
  }

  /**
   * @param value Comment.
   */
  public void setComment(String value) {
    this.comment = value;
  }

  /**
   * @return Affiliated company biz codes.
   */
  public List<String> getAffiliatedCompanyBizCodes() {
    return affiliatedCompanyBizCodes;
  }

  /**
   * @param value Affiliated company biz codes.
   */
  public void setAffiliatedCompanyBizCodes(List<String> value) {
    this.affiliatedCompanyBizCodes = value;
  }

  /**
   * @return Source.
   */
  public String getSource() {
    return source;
  }

  /**
   * @param value Source.
   */
  public void setSource(String value) {
    this.source = value;
  }

  /**
   * @return Sub user groups.
   */
  public List<UserSubgroupInput> getSubUserGroups() {
    return subUserGroups;
  }

  /**
   * @param value Sub user groups.
   */
  public void setSubUserGroups(List<UserSubgroupInput> value) {
    this.subUserGroups = value;
  }

  /**
   * @return Default sub user group.
   */
  public DefaultSubgroupInput getDefaultSubUserGroup() {
    return defaultSubUserGroup;
  }

  /**
   * @param value Default sub user group.
   */
  public void setDefaultSubUserGroup(DefaultSubgroupInput value) {
    this.defaultSubUserGroup = value;
  }

  /**
   * @return Full reload.
   */
  public Boolean getFullReload() {
    return fullReload;
  }

  /**
   * @param value Full reload.
   */
  public void setFullReload(Boolean value) {
    this.fullReload = value;
  }
}
