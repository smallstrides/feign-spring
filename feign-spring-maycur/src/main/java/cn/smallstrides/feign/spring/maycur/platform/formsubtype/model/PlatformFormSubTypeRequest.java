package cn.smallstrides.feign.spring.maycur.platform.formsubtype.model;

import com.fasterxml.jackson.annotation.*;

/**
 * Platform form-subtype query with server-owned optional pagination defaults.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PlatformFormSubTypeRequest {
  /** Required target enterprise code, also sent as the entCode header. */
  @JsonProperty("entCode")
  private String entCode;

  /**
   * @return Required target enterprise code, also sent as the entCode header.
   */
  public String getEntCode() {
    return entCode;
  }

  /**
   * @param value Required target enterprise code, also sent as the entCode header.
   */
  public void setEntCode(String value) {
    entCode = value;
  }

  /** Required employee job number, not the internal employee code. */
  @JsonProperty("employeeId")
  private String employeeId;

  /**
   * @return Required employee job number, not the internal employee code.
   */
  public String getEmployeeId() {
    return employeeId;
  }

  /**
   * @param value Required employee job number, not the internal employee code.
   */
  public void setEmployeeId(String value) {
    employeeId = value;
  }

  /** Optional category: REIMBURSE, PRECONSUME, LOAN, CONTRACT or REPAYMENT. */
  @JsonProperty("formType")
  private String formType;

  /**
   * @return Optional category: REIMBURSE, PRECONSUME, LOAN, CONTRACT or REPAYMENT.
   */
  public String getFormType() {
    return formType;
  }

  /**
   * @param value Optional category: REIMBURSE, PRECONSUME, LOAN, CONTRACT or REPAYMENT.
   */
  public void setFormType(String value) {
    formType = value;
  }

  /** Optional page number; service default 1. */
  @JsonProperty("pageNo")
  private Integer pageNo;

  /**
   * @return Optional page number; service default 1.
   */
  public Integer getPageNo() {
    return pageNo;
  }

  /**
   * @param value Optional page number; service default 1.
   */
  public void setPageNo(Integer value) {
    pageNo = value;
  }

  /** Optional page size; service default 100, no maximum documented. */
  @JsonProperty("pageSize")
  private Integer pageSize;

  /**
   * @return Optional page size; service default 100, no maximum documented.
   */
  public Integer getPageSize() {
    return pageSize;
  }

  /**
   * @param value Optional page size; service default 100, no maximum documented.
   */
  public void setPageSize(Integer value) {
    pageSize = value;
  }

  /** Validates required identifiers and positive pagination before authentication. */
  public void validate() {
    if (entCode == null
        || entCode.trim().isEmpty()
        || employeeId == null
        || employeeId.trim().isEmpty())
      throw new IllegalArgumentException("entCode and employeeId are required");
    if (pageNo != null && pageNo < 1 || pageSize != null && pageSize < 1)
      throw new IllegalArgumentException("Pagination values must be positive");
  }
}
