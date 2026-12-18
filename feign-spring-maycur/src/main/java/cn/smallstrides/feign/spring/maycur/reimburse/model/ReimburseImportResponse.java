package cn.smallstrides.feign.spring.maycur.reimburse.model;

/**
 * Successful reimbursement import result.
 *
 * @author smallstrides
 */
public final class ReimburseImportResponse {
  private final String formCode;

  /**
   * Creates a successfully imported document result.
   *
   * @param formCode imported document number
   */
  public ReimburseImportResponse(String formCode) {
    this.formCode = formCode;
  }

  /**
   * @return the imported reimbursement form code
   */
  public String getFormCode() {
    return formCode;
  }
}
