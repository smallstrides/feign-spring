package cn.smallstrides.feign.spring.maycur.organization.usergroup.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Default subgroup configuration; omitted on update preserves the existing group.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DefaultSubgroupInput {
  /** Biz code. */
  private String bizCode;

  /** Employee ids. */
  private List<String> employeeIds;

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
   * @return Employee ids.
   */
  public List<String> getEmployeeIds() {
    return employeeIds;
  }

  /**
   * @param value Employee ids.
   */
  public void setEmployeeIds(List<String> value) {
    this.employeeIds = value;
  }
}
