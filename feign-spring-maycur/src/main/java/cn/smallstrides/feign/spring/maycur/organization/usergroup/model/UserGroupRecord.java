package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Basic user group query result, without subgroup definitions.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserGroupRecord {
  /** Biz code. */
  private String bizCode;

  /** Name. */
  private String name;

  /** Name en. */
  private String nameEn;

  /** Comment. */
  private String comment;

  /** Affiliated company list. */
  private List<GroupCompany> affiliatedCompanyList;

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
   * @return Affiliated company list.
   */
  public List<GroupCompany> getAffiliatedCompanyList() {
    return affiliatedCompanyList;
  }

  /**
   * @param value Affiliated company list.
   */
  public void setAffiliatedCompanyList(List<GroupCompany> value) {
    this.affiliatedCompanyList = value;
  }
}
