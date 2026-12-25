package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;


/**
 * SRM purchase order statuses; WAIT_PULL is a query filter only.
 *
 * @author smallstrides
 */
public enum SrmPurchaseOrderBillStatus {
  /** Awaiting SRM retrieval; invalid as an update target. */
  WAIT_PULL("0", "Awaiting SRM retrieval"),
  /** Approval in progress. */
  APPROVING("1", "Approval in progress"),
  /** Rejected. */
  REJECTED("2", "Rejected"),
  /** Approved. */
  APPROVED("3", "Approved");
  private final String code;
  private final String desc;

  SrmPurchaseOrderBillStatus(String code, String desc) {
    this.code = code;
    this.desc = desc;
  }

  /**
   * @return wire status code
   */
  public String getCode() {
    return code;
  }

  /**
   * @return English status description
   */
  public String getDesc() {
    return desc;
  }

  /**
   * @param code wire status
   * @return matching status or null when unknown
   */
  public static SrmPurchaseOrderBillStatus getByCode(String code) {
    for (SrmPurchaseOrderBillStatus s : values()) if (s.code.equals(code)) return s;
    return null;
  }
}
