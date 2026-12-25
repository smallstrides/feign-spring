package cn.smallstrides.feign.spring.bip.platform.basedata.supplier.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for SupplierBankAccount.
 *
 * @author smallstrides
 */
@com.fasterxml.jackson.annotation.JsonInclude(
    com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL)
public class SupplierBankAccount {
  /** Wire field supp_code. */
  @JsonProperty("supp_code")
  private String supp_code;

  /**
   * @return supp_code
   */
  @JsonProperty("supp_code")
  public String getSupp_code() {
    return supp_code;
  }

  /**
   * @param value supp_code
   */
  @JsonProperty("supp_code")
  public void setSupp_code(String value) {
    this.supp_code = value;
  }

  /** Wire field supp_name. */
  @JsonProperty("supp_name")
  private String supp_name;

  /**
   * @return supp_name
   */
  @JsonProperty("supp_name")
  public String getSupp_name() {
    return supp_name;
  }

  /**
   * @param value supp_name
   */
  @JsonProperty("supp_name")
  public void setSupp_name(String value) {
    this.supp_name = value;
  }

  /** Wire field bankinfor. */
  @JsonProperty("bankinfor")
  private List<BankInfor> bankinfor;

  /**
   * @return bankinfor
   */
  @JsonProperty("bankinfor")
  public List<BankInfor> getBankinfor() {
    return bankinfor;
  }

  /**
   * @param value bankinfor
   */
  @JsonProperty("bankinfor")
  public void setBankinfor(List<BankInfor> value) {
    this.bankinfor = value;
  }

  /**
   * Wire model for BankInfor.
   *
   * @author smallstrides
   */
  public static class BankInfor {
    /** Wire field supp_code. */
    @JsonProperty("supp_code")
    private String supp_code;

    /**
     * @return supp_code
     */
    @JsonProperty("supp_code")
    public String getSupp_code() {
      return supp_code;
    }

    /**
     * @param value supp_code
     */
    @JsonProperty("supp_code")
    public void setSupp_code(String value) {
      this.supp_code = value;
    }

    /** Wire field supp_name. */
    @JsonProperty("supp_name")
    private String supp_name;

    /**
     * @return supp_name
     */
    @JsonProperty("supp_name")
    public String getSupp_name() {
      return supp_name;
    }

    /**
     * @param value supp_name
     */
    @JsonProperty("supp_name")
    public void setSupp_name(String value) {
      this.supp_name = value;
    }

    /** Wire field accname. */
    @JsonProperty("accname")
    private String accname;

    /**
     * @return accname
     */
    @JsonProperty("accname")
    public String getAccname() {
      return accname;
    }

    /**
     * @param value accname
     */
    @JsonProperty("accname")
    public void setAccname(String value) {
      this.accname = value;
    }

    /** Wire field accnum. */
    @JsonProperty("accnum")
    private String accnum;

    /**
     * @return accnum
     */
    @JsonProperty("accnum")
    public String getAccnum() {
      return accnum;
    }

    /**
     * @param value accnum
     */
    @JsonProperty("accnum")
    public void setAccnum(String value) {
      this.accnum = value;
    }

    /** Wire field bankdoc_code. */
    @JsonProperty("bankdoc_code")
    private String bankdoc_code;

    /**
     * @return bankdoc_code
     */
    @JsonProperty("bankdoc_code")
    public String getBankdoc_code() {
      return bankdoc_code;
    }

    /**
     * @param value bankdoc_code
     */
    @JsonProperty("bankdoc_code")
    public void setBankdoc_code(String value) {
      this.bankdoc_code = value;
    }

    /** Wire field bankdoc_name. */
    @JsonProperty("bankdoc_name")
    private String bankdoc_name;

    /**
     * @return bankdoc_name
     */
    @JsonProperty("bankdoc_name")
    public String getBankdoc_name() {
      return bankdoc_name;
    }

    /**
     * @param value bankdoc_name
     */
    @JsonProperty("bankdoc_name")
    public void setBankdoc_name(String value) {
      this.bankdoc_name = value;
    }

    /** Wire field bankdoc_orgnumber. */
    @JsonProperty("bankdoc_orgnumber")
    private String bankdoc_orgnumber;

    /**
     * @return bankdoc_orgnumber
     */
    @JsonProperty("bankdoc_orgnumber")
    public String getBankdoc_orgnumber() {
      return bankdoc_orgnumber;
    }

    /**
     * @param value bankdoc_orgnumber
     */
    @JsonProperty("bankdoc_orgnumber")
    public void setBankdoc_orgnumber(String value) {
      this.bankdoc_orgnumber = value;
    }

    /** Wire field banktype_code. */
    @JsonProperty("banktype_code")
    private String banktype_code;

    /**
     * @return banktype_code
     */
    @JsonProperty("banktype_code")
    public String getBanktype_code() {
      return banktype_code;
    }

    /**
     * @param value banktype_code
     */
    @JsonProperty("banktype_code")
    public void setBanktype_code(String value) {
      this.banktype_code = value;
    }

    /** Wire field banktype_name. */
    @JsonProperty("banktype_name")
    private String banktype_name;

    /**
     * @return banktype_name
     */
    @JsonProperty("banktype_name")
    public String getBanktype_name() {
      return banktype_name;
    }

    /**
     * @param value banktype_name
     */
    @JsonProperty("banktype_name")
    public void setBanktype_name(String value) {
      this.banktype_name = value;
    }

    /** Wire field accountproperty. */
    @JsonProperty("accountproperty")
    private String accountproperty;

    /**
     * @return accountproperty
     */
    @JsonProperty("accountproperty")
    public String getAccountproperty() {
      return accountproperty;
    }

    /**
     * @param value accountproperty
     */
    @JsonProperty("accountproperty")
    public void setAccountproperty(String value) {
      this.accountproperty = value;
    }

    /** Wire field curr_code. */
    @JsonProperty("curr_code")
    private String curr_code;

    /**
     * @return curr_code
     */
    @JsonProperty("curr_code")
    public String getCurr_code() {
      return curr_code;
    }

    /**
     * @param value curr_code
     */
    @JsonProperty("curr_code")
    public void setCurr_code(String value) {
      this.curr_code = value;
    }

    /** Wire field curr_name. */
    @JsonProperty("curr_name")
    private String curr_name;

    /**
     * @return curr_name
     */
    @JsonProperty("curr_name")
    public String getCurr_name() {
      return curr_name;
    }

    /**
     * @param value curr_name
     */
    @JsonProperty("curr_name")
    public void setCurr_name(String value) {
      this.curr_name = value;
    }

    /** Wire field address. */
    @JsonProperty("address")
    private String address;

    /**
     * @return address
     */
    @JsonProperty("address")
    public String getAddress() {
      return address;
    }

    /**
     * @param value address
     */
    @JsonProperty("address")
    public void setAddress(String value) {
      this.address = value;
    }

    /** Wire field contactpsn. */
    @JsonProperty("contactpsn")
    private String contactpsn;

    /**
     * @return contactpsn
     */
    @JsonProperty("contactpsn")
    public String getContactpsn() {
      return contactpsn;
    }

    /**
     * @param value contactpsn
     */
    @JsonProperty("contactpsn")
    public void setContactpsn(String value) {
      this.contactpsn = value;
    }

    /** Wire field tel. */
    @JsonProperty("tel")
    private String tel;

    /**
     * @return tel
     */
    @JsonProperty("tel")
    public String getTel() {
      return tel;
    }

    /**
     * @param value tel
     */
    @JsonProperty("tel")
    public void setTel(String value) {
      this.tel = value;
    }

    /** Wire field enablestate. */
    @JsonProperty("enablestate")
    private String enablestate;

    /**
     * @return enablestate
     */
    @JsonProperty("enablestate")
    public String getEnablestate() {
      return enablestate;
    }

    /**
     * @param value enablestate
     */
    @JsonProperty("enablestate")
    public void setEnablestate(String value) {
      this.enablestate = value;
    }
  }
}
