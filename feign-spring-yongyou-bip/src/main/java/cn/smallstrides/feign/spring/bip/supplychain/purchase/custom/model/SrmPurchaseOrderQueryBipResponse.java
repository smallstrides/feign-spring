package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for SrmPurchaseOrderQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SrmPurchaseOrderQueryBipResponse {
  /** Wire field pk_order. */
  @JsonProperty("pk_order")
  private String pk_order;

  /**
   * @return pk_order
   */
  @JsonProperty("pk_order")
  public String getPk_order() {
    return pk_order;
  }

  /**
   * @param value pk_order
   */
  @JsonProperty("pk_order")
  public void setPk_order(String value) {
    this.pk_order = value;
  }

  /** Wire field vbillcode. */
  @JsonProperty("vbillcode")
  private String vbillcode;

  /**
   * @return vbillcode
   */
  @JsonProperty("vbillcode")
  public String getVbillcode() {
    return vbillcode;
  }

  /**
   * @param value vbillcode
   */
  @JsonProperty("vbillcode")
  public void setVbillcode(String value) {
    this.vbillcode = value;
  }

  /** Wire field breturn. */
  @JsonProperty("breturn")
  private String breturn;

  /**
   * @return breturn
   */
  @JsonProperty("breturn")
  public String getBreturn() {
    return breturn;
  }

  /**
   * @param value breturn
   */
  @JsonProperty("breturn")
  public void setBreturn(String value) {
    this.breturn = value;
  }

  /** Wire field dbilldate. */
  @JsonProperty("dbilldate")
  private String dbilldate;

  /**
   * @return dbilldate
   */
  @JsonProperty("dbilldate")
  public String getDbilldate() {
    return dbilldate;
  }

  /**
   * @param value dbilldate
   */
  @JsonProperty("dbilldate")
  public void setDbilldate(String value) {
    this.dbilldate = value;
  }

  /** Wire field pk_org. */
  @JsonProperty("pk_org")
  private String pk_org;

  /**
   * @return pk_org
   */
  @JsonProperty("pk_org")
  public String getPk_org() {
    return pk_org;
  }

  /**
   * @param value pk_org
   */
  @JsonProperty("pk_org")
  public void setPk_org(String value) {
    this.pk_org = value;
  }

  /** Wire field orgcode. */
  @JsonProperty("orgcode")
  private String orgcode;

  /**
   * @return orgcode
   */
  @JsonProperty("orgcode")
  public String getOrgcode() {
    return orgcode;
  }

  /**
   * @param value orgcode
   */
  @JsonProperty("orgcode")
  public void setOrgcode(String value) {
    this.orgcode = value;
  }

  /** Wire field orgname. */
  @JsonProperty("orgname")
  private String orgname;

  /**
   * @return orgname
   */
  @JsonProperty("orgname")
  public String getOrgname() {
    return orgname;
  }

  /**
   * @param value orgname
   */
  @JsonProperty("orgname")
  public void setOrgname(String value) {
    this.orgname = value;
  }

  /** Wire field pk_dept. */
  @JsonProperty("pk_dept")
  private String pk_dept;

  /**
   * @return pk_dept
   */
  @JsonProperty("pk_dept")
  public String getPk_dept() {
    return pk_dept;
  }

  /**
   * @param value pk_dept
   */
  @JsonProperty("pk_dept")
  public void setPk_dept(String value) {
    this.pk_dept = value;
  }

  /** Wire field pk_dept_v. */
  @JsonProperty("pk_dept_v")
  private String pk_dept_v;

  /**
   * @return pk_dept_v
   */
  @JsonProperty("pk_dept_v")
  public String getPk_dept_v() {
    return pk_dept_v;
  }

  /**
   * @param value pk_dept_v
   */
  @JsonProperty("pk_dept_v")
  public void setPk_dept_v(String value) {
    this.pk_dept_v = value;
  }

  /** Wire field deptcode. */
  @JsonProperty("deptcode")
  private String deptcode;

  /**
   * @return deptcode
   */
  @JsonProperty("deptcode")
  public String getDeptcode() {
    return deptcode;
  }

  /**
   * @param value deptcode
   */
  @JsonProperty("deptcode")
  public void setDeptcode(String value) {
    this.deptcode = value;
  }

  /** Wire field deptname. */
  @JsonProperty("deptname")
  private String deptname;

  /**
   * @return deptname
   */
  @JsonProperty("deptname")
  public String getDeptname() {
    return deptname;
  }

  /**
   * @param value deptname
   */
  @JsonProperty("deptname")
  public void setDeptname(String value) {
    this.deptname = value;
  }

  /** Wire field cemployeeid. */
  @JsonProperty("cemployeeid")
  private String cemployeeid;

  /**
   * @return cemployeeid
   */
  @JsonProperty("cemployeeid")
  public String getCemployeeid() {
    return cemployeeid;
  }

  /**
   * @param value cemployeeid
   */
  @JsonProperty("cemployeeid")
  public void setCemployeeid(String value) {
    this.cemployeeid = value;
  }

  /** Wire field psncode. */
  @JsonProperty("psncode")
  private String psncode;

  /**
   * @return psncode
   */
  @JsonProperty("psncode")
  public String getPsncode() {
    return psncode;
  }

  /**
   * @param value psncode
   */
  @JsonProperty("psncode")
  public void setPsncode(String value) {
    this.psncode = value;
  }

  /** Wire field psnname. */
  @JsonProperty("psnname")
  private String psnname;

  /**
   * @return psnname
   */
  @JsonProperty("psnname")
  public String getPsnname() {
    return psnname;
  }

  /**
   * @param value psnname
   */
  @JsonProperty("psnname")
  public void setPsnname(String value) {
    this.psnname = value;
  }

  /** Wire field pk_supplier. */
  @JsonProperty("pk_supplier")
  private String pk_supplier;

  /**
   * @return pk_supplier
   */
  @JsonProperty("pk_supplier")
  public String getPk_supplier() {
    return pk_supplier;
  }

  /**
   * @param value pk_supplier
   */
  @JsonProperty("pk_supplier")
  public void setPk_supplier(String value) {
    this.pk_supplier = value;
  }

  /** Wire field suppliercode. */
  @JsonProperty("suppliercode")
  private String suppliercode;

  /**
   * @return suppliercode
   */
  @JsonProperty("suppliercode")
  public String getSuppliercode() {
    return suppliercode;
  }

  /**
   * @param value suppliercode
   */
  @JsonProperty("suppliercode")
  public void setSuppliercode(String value) {
    this.suppliercode = value;
  }

  /** Wire field suppliername. */
  @JsonProperty("suppliername")
  private String suppliername;

  /**
   * @return suppliername
   */
  @JsonProperty("suppliername")
  public String getSuppliername() {
    return suppliername;
  }

  /**
   * @param value suppliername
   */
  @JsonProperty("suppliername")
  public void setSuppliername(String value) {
    this.suppliername = value;
  }

  /** Wire field pk_invcsupllier. */
  @JsonProperty("pk_invcsupllier")
  private String pk_invcsupllier;

  /**
   * @return pk_invcsupllier
   */
  @JsonProperty("pk_invcsupllier")
  public String getPk_invcsupllier() {
    return pk_invcsupllier;
  }

  /**
   * @param value pk_invcsupllier
   */
  @JsonProperty("pk_invcsupllier")
  public void setPk_invcsupllier(String value) {
    this.pk_invcsupllier = value;
  }

  /** Wire field kpsuppliercode. */
  @JsonProperty("kpsuppliercode")
  private String kpsuppliercode;

  /**
   * @return kpsuppliercode
   */
  @JsonProperty("kpsuppliercode")
  public String getKpsuppliercode() {
    return kpsuppliercode;
  }

  /**
   * @param value kpsuppliercode
   */
  @JsonProperty("kpsuppliercode")
  public void setKpsuppliercode(String value) {
    this.kpsuppliercode = value;
  }

  /** Wire field kpsuppliername. */
  @JsonProperty("kpsuppliername")
  private String kpsuppliername;

  /**
   * @return kpsuppliername
   */
  @JsonProperty("kpsuppliername")
  public String getKpsuppliername() {
    return kpsuppliername;
  }

  /**
   * @param value kpsuppliername
   */
  @JsonProperty("kpsuppliername")
  public void setKpsuppliername(String value) {
    this.kpsuppliername = value;
  }

  /** Wire field corigcurrencyid. */
  @JsonProperty("corigcurrencyid")
  private String corigcurrencyid;

  /**
   * @return corigcurrencyid
   */
  @JsonProperty("corigcurrencyid")
  public String getCorigcurrencyid() {
    return corigcurrencyid;
  }

  /**
   * @param value corigcurrencyid
   */
  @JsonProperty("corigcurrencyid")
  public void setCorigcurrencyid(String value) {
    this.corigcurrencyid = value;
  }

  /** Wire field currcode. */
  @JsonProperty("currcode")
  private String currcode;

  /**
   * @return currcode
   */
  @JsonProperty("currcode")
  public String getCurrcode() {
    return currcode;
  }

  /**
   * @param value currcode
   */
  @JsonProperty("currcode")
  public void setCurrcode(String value) {
    this.currcode = value;
  }

  /** Wire field currname. */
  @JsonProperty("currname")
  private String currname;

  /**
   * @return currname
   */
  @JsonProperty("currname")
  public String getCurrname() {
    return currname;
  }

  /**
   * @param value currname
   */
  @JsonProperty("currname")
  public void setCurrname(String value) {
    this.currname = value;
  }

  /** Wire field paycode. */
  @JsonProperty("paycode")
  private String paycode;

  /**
   * @return paycode
   */
  @JsonProperty("paycode")
  public String getPaycode() {
    return paycode;
  }

  /**
   * @param value paycode
   */
  @JsonProperty("paycode")
  public void setPaycode(String value) {
    this.paycode = value;
  }

  /** Wire field payname. */
  @JsonProperty("payname")
  private String payname;

  /**
   * @return payname
   */
  @JsonProperty("payname")
  public String getPayname() {
    return payname;
  }

  /**
   * @param value payname
   */
  @JsonProperty("payname")
  public void setPayname(String value) {
    this.payname = value;
  }

  /** Wire field billtypecode. */
  @JsonProperty("billtypecode")
  private String billtypecode;

  /**
   * @return billtypecode
   */
  @JsonProperty("billtypecode")
  public String getBilltypecode() {
    return billtypecode;
  }

  /**
   * @param value billtypecode
   */
  @JsonProperty("billtypecode")
  public void setBilltypecode(String value) {
    this.billtypecode = value;
  }

  /** Wire field billtypename. */
  @JsonProperty("billtypename")
  private String billtypename;

  /**
   * @return billtypename
   */
  @JsonProperty("billtypename")
  public String getBilltypename() {
    return billtypename;
  }

  /**
   * @param value billtypename
   */
  @JsonProperty("billtypename")
  public void setBilltypename(String value) {
    this.billtypename = value;
  }

  /** Wire field user_code. */
  @JsonProperty("user_code")
  private String user_code;

  /**
   * @return user_code
   */
  @JsonProperty("user_code")
  public String getUser_code() {
    return user_code;
  }

  /**
   * @param value user_code
   */
  @JsonProperty("user_code")
  public void setUser_code(String value) {
    this.user_code = value;
  }

  /** Wire field user_name. */
  @JsonProperty("user_name")
  private String user_name;

  /**
   * @return user_name
   */
  @JsonProperty("user_name")
  public String getUser_name() {
    return user_name;
  }

  /**
   * @param value user_name
   */
  @JsonProperty("user_name")
  public void setUser_name(String value) {
    this.user_name = value;
  }

  /** Wire field approve. */
  @JsonProperty("approve")
  private String approve;

  /**
   * @return approve
   */
  @JsonProperty("approve")
  public String getApprove() {
    return approve;
  }

  /**
   * @param value approve
   */
  @JsonProperty("approve")
  public void setApprove(String value) {
    this.approve = value;
  }

  /** Wire field approvetime. */
  @JsonProperty("approvetime")
  private String approvetime;

  /**
   * @return approvetime
   */
  @JsonProperty("approvetime")
  public String getApprovetime() {
    return approvetime;
  }

  /**
   * @param value approvetime
   */
  @JsonProperty("approvetime")
  public void setApprovetime(String value) {
    this.approvetime = value;
  }

  /** Wire field bfinalclose. */
  @JsonProperty("bfinalclose")
  private String bfinalclose;

  /**
   * @return bfinalclose
   */
  @JsonProperty("bfinalclose")
  public String getBfinalclose() {
    return bfinalclose;
  }

  /**
   * @param value bfinalclose
   */
  @JsonProperty("bfinalclose")
  public void setBfinalclose(String value) {
    this.bfinalclose = value;
  }

  /** Wire field ntotalorigmny. */
  @JsonProperty("ntotalorigmny")
  private String ntotalorigmny;

  /**
   * @return ntotalorigmny
   */
  @JsonProperty("ntotalorigmny")
  public String getNtotalorigmny() {
    return ntotalorigmny;
  }

  /**
   * @param value ntotalorigmny
   */
  @JsonProperty("ntotalorigmny")
  public void setNtotalorigmny(String value) {
    this.ntotalorigmny = value;
  }

  /** Wire field item. */
  @JsonProperty("item")
  private List<Item> item;

  /**
   * @return item
   */
  @JsonProperty("item")
  public List<Item> getItem() {
    return item;
  }

  /**
   * @param value item
   */
  @JsonProperty("item")
  public void setItem(List<Item> value) {
    this.item = value;
  }

  /**
   * Wire model for Item.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class Item {
    /** Wire field pk_order. */
    @JsonProperty("pk_order")
    private String pk_order;

    /**
     * @return pk_order
     */
    @JsonProperty("pk_order")
    public String getPk_order() {
      return pk_order;
    }

    /**
     * @param value pk_order
     */
    @JsonProperty("pk_order")
    public void setPk_order(String value) {
      this.pk_order = value;
    }

    /** Wire field pk_order_b. */
    @JsonProperty("pk_order_b")
    private String pk_order_b;

    /**
     * @return pk_order_b
     */
    @JsonProperty("pk_order_b")
    public String getPk_order_b() {
      return pk_order_b;
    }

    /**
     * @param value pk_order_b
     */
    @JsonProperty("pk_order_b")
    public void setPk_order_b(String value) {
      this.pk_order_b = value;
    }

    /** Wire field barriveclose. */
    @JsonProperty("barriveclose")
    private String barriveclose;

    /**
     * @return barriveclose
     */
    @JsonProperty("barriveclose")
    public String getBarriveclose() {
      return barriveclose;
    }

    /**
     * @param value barriveclose
     */
    @JsonProperty("barriveclose")
    public void setBarriveclose(String value) {
      this.barriveclose = value;
    }

    /** Wire field crowno. */
    @JsonProperty("crowno")
    private String crowno;

    /**
     * @return crowno
     */
    @JsonProperty("crowno")
    public String getCrowno() {
      return crowno;
    }

    /**
     * @param value crowno
     */
    @JsonProperty("crowno")
    public void setCrowno(String value) {
      this.crowno = value;
    }

    /** Wire field blargess. */
    @JsonProperty("blargess")
    private String blargess;

    /**
     * @return blargess
     */
    @JsonProperty("blargess")
    public String getBlargess() {
      return blargess;
    }

    /**
     * @param value blargess
     */
    @JsonProperty("blargess")
    public void setBlargess(String value) {
      this.blargess = value;
    }

    /** Wire field pk_material. */
    @JsonProperty("pk_material")
    private String pk_material;

    /**
     * @return pk_material
     */
    @JsonProperty("pk_material")
    public String getPk_material() {
      return pk_material;
    }

    /**
     * @param value pk_material
     */
    @JsonProperty("pk_material")
    public void setPk_material(String value) {
      this.pk_material = value;
    }

    /** Wire field materialcode. */
    @JsonProperty("materialcode")
    private String materialcode;

    /**
     * @return materialcode
     */
    @JsonProperty("materialcode")
    public String getMaterialcode() {
      return materialcode;
    }

    /**
     * @param value materialcode
     */
    @JsonProperty("materialcode")
    public void setMaterialcode(String value) {
      this.materialcode = value;
    }

    /** Wire field materialname. */
    @JsonProperty("materialname")
    private String materialname;

    /**
     * @return materialname
     */
    @JsonProperty("materialname")
    public String getMaterialname() {
      return materialname;
    }

    /**
     * @param value materialname
     */
    @JsonProperty("materialname")
    public void setMaterialname(String value) {
      this.materialname = value;
    }

    /** Wire field materialspec. */
    @JsonProperty("materialspec")
    private String materialspec;

    /**
     * @return materialspec
     */
    @JsonProperty("materialspec")
    public String getMaterialspec() {
      return materialspec;
    }

    /**
     * @param value materialspec
     */
    @JsonProperty("materialspec")
    public void setMaterialspec(String value) {
      this.materialspec = value;
    }

    /** Wire field materialtype. */
    @JsonProperty("materialtype")
    private String materialtype;

    /**
     * @return materialtype
     */
    @JsonProperty("materialtype")
    public String getMaterialtype() {
      return materialtype;
    }

    /**
     * @param value materialtype
     */
    @JsonProperty("materialtype")
    public void setMaterialtype(String value) {
      this.materialtype = value;
    }

    /** Wire field measdoccode. */
    @JsonProperty("measdoccode")
    private String measdoccode;

    /**
     * @return measdoccode
     */
    @JsonProperty("measdoccode")
    public String getMeasdoccode() {
      return measdoccode;
    }

    /**
     * @param value measdoccode
     */
    @JsonProperty("measdoccode")
    public void setMeasdoccode(String value) {
      this.measdoccode = value;
    }

    /** Wire field measdocname. */
    @JsonProperty("measdocname")
    private String measdocname;

    /**
     * @return measdocname
     */
    @JsonProperty("measdocname")
    public String getMeasdocname() {
      return measdocname;
    }

    /**
     * @param value measdocname
     */
    @JsonProperty("measdocname")
    public void setMeasdocname(String value) {
      this.measdocname = value;
    }

    /** Wire field pk_arrvstoorg. */
    @JsonProperty("pk_arrvstoorg")
    private String pk_arrvstoorg;

    /**
     * @return pk_arrvstoorg
     */
    @JsonProperty("pk_arrvstoorg")
    public String getPk_arrvstoorg() {
      return pk_arrvstoorg;
    }

    /**
     * @param value pk_arrvstoorg
     */
    @JsonProperty("pk_arrvstoorg")
    public void setPk_arrvstoorg(String value) {
      this.pk_arrvstoorg = value;
    }

    /** Wire field pk_arrvstoorg_v. */
    @JsonProperty("pk_arrvstoorg_v")
    private String pk_arrvstoorg_v;

    /**
     * @return pk_arrvstoorg_v
     */
    @JsonProperty("pk_arrvstoorg_v")
    public String getPk_arrvstoorg_v() {
      return pk_arrvstoorg_v;
    }

    /**
     * @param value pk_arrvstoorg_v
     */
    @JsonProperty("pk_arrvstoorg_v")
    public void setPk_arrvstoorg_v(String value) {
      this.pk_arrvstoorg_v = value;
    }

    /** Wire field stockcode. */
    @JsonProperty("stockcode")
    private String stockcode;

    /**
     * @return stockcode
     */
    @JsonProperty("stockcode")
    public String getStockcode() {
      return stockcode;
    }

    /**
     * @param value stockcode
     */
    @JsonProperty("stockcode")
    public void setStockcode(String value) {
      this.stockcode = value;
    }

    /** Wire field stockname. */
    @JsonProperty("stockname")
    private String stockname;

    /**
     * @return stockname
     */
    @JsonProperty("stockname")
    public String getStockname() {
      return stockname;
    }

    /**
     * @param value stockname
     */
    @JsonProperty("stockname")
    public void setStockname(String value) {
      this.stockname = value;
    }

    /** Wire field pk_recvstordoc. */
    @JsonProperty("pk_recvstordoc")
    private String pk_recvstordoc;

    /**
     * @return pk_recvstordoc
     */
    @JsonProperty("pk_recvstordoc")
    public String getPk_recvstordoc() {
      return pk_recvstordoc;
    }

    /**
     * @param value pk_recvstordoc
     */
    @JsonProperty("pk_recvstordoc")
    public void setPk_recvstordoc(String value) {
      this.pk_recvstordoc = value;
    }

    /** Wire field stordoccode. */
    @JsonProperty("stordoccode")
    private String stordoccode;

    /**
     * @return stordoccode
     */
    @JsonProperty("stordoccode")
    public String getStordoccode() {
      return stordoccode;
    }

    /**
     * @param value stordoccode
     */
    @JsonProperty("stordoccode")
    public void setStordoccode(String value) {
      this.stordoccode = value;
    }

    /** Wire field stordocname. */
    @JsonProperty("stordocname")
    private String stordocname;

    /**
     * @return stordocname
     */
    @JsonProperty("stordocname")
    public String getStordocname() {
      return stordocname;
    }

    /**
     * @param value stordocname
     */
    @JsonProperty("stordocname")
    public void setStordocname(String value) {
      this.stordocname = value;
    }

    /** Wire field dplanarrvdate. */
    @JsonProperty("dplanarrvdate")
    private String dplanarrvdate;

    /**
     * @return dplanarrvdate
     */
    @JsonProperty("dplanarrvdate")
    public String getDplanarrvdate() {
      return dplanarrvdate;
    }

    /**
     * @param value dplanarrvdate
     */
    @JsonProperty("dplanarrvdate")
    public void setDplanarrvdate(String value) {
      this.dplanarrvdate = value;
    }

    /** Wire field nqtunitnum. */
    @JsonProperty("nqtunitnum")
    private String nqtunitnum;

    /**
     * @return nqtunitnum
     */
    @JsonProperty("nqtunitnum")
    public String getNqtunitnum() {
      return nqtunitnum;
    }

    /**
     * @param value nqtunitnum
     */
    @JsonProperty("nqtunitnum")
    public void setNqtunitnum(String value) {
      this.nqtunitnum = value;
    }

    /** Wire field nnum. */
    @JsonProperty("nnum")
    private String nnum;

    /**
     * @return nnum
     */
    @JsonProperty("nnum")
    public String getNnum() {
      return nnum;
    }

    /**
     * @param value nnum
     */
    @JsonProperty("nnum")
    public void setNnum(String value) {
      this.nnum = value;
    }

    /** Wire field nastnum. */
    @JsonProperty("nastnum")
    private String nastnum;

    /**
     * @return nastnum
     */
    @JsonProperty("nastnum")
    public String getNastnum() {
      return nastnum;
    }

    /**
     * @param value nastnum
     */
    @JsonProperty("nastnum")
    public void setNastnum(String value) {
      this.nastnum = value;
    }

    /** Wire field ntaxrate. */
    @JsonProperty("ntaxrate")
    private String ntaxrate;

    /**
     * @return ntaxrate
     */
    @JsonProperty("ntaxrate")
    public String getNtaxrate() {
      return ntaxrate;
    }

    /**
     * @param value ntaxrate
     */
    @JsonProperty("ntaxrate")
    public void setNtaxrate(String value) {
      this.ntaxrate = value;
    }

    /** Wire field nqtorigtaxprice. */
    @JsonProperty("nqtorigtaxprice")
    private String nqtorigtaxprice;

    /**
     * @return nqtorigtaxprice
     */
    @JsonProperty("nqtorigtaxprice")
    public String getNqtorigtaxprice() {
      return nqtorigtaxprice;
    }

    /**
     * @param value nqtorigtaxprice
     */
    @JsonProperty("nqtorigtaxprice")
    public void setNqtorigtaxprice(String value) {
      this.nqtorigtaxprice = value;
    }

    /** Wire field nqtorigprice. */
    @JsonProperty("nqtorigprice")
    private String nqtorigprice;

    /**
     * @return nqtorigprice
     */
    @JsonProperty("nqtorigprice")
    public String getNqtorigprice() {
      return nqtorigprice;
    }

    /**
     * @param value nqtorigprice
     */
    @JsonProperty("nqtorigprice")
    public void setNqtorigprice(String value) {
      this.nqtorigprice = value;
    }

    /** Wire field ntax. */
    @JsonProperty("ntax")
    private String ntax;

    /**
     * @return ntax
     */
    @JsonProperty("ntax")
    public String getNtax() {
      return ntax;
    }

    /**
     * @param value ntax
     */
    @JsonProperty("ntax")
    public void setNtax(String value) {
      this.ntax = value;
    }

    /** Wire field norigmny. */
    @JsonProperty("norigmny")
    private String norigmny;

    /**
     * @return norigmny
     */
    @JsonProperty("norigmny")
    public String getNorigmny() {
      return norigmny;
    }

    /**
     * @param value norigmny
     */
    @JsonProperty("norigmny")
    public void setNorigmny(String value) {
      this.norigmny = value;
    }

    /** Wire field norigtaxmny. */
    @JsonProperty("norigtaxmny")
    private String norigtaxmny;

    /**
     * @return norigtaxmny
     */
    @JsonProperty("norigtaxmny")
    public String getNorigtaxmny() {
      return norigtaxmny;
    }

    /**
     * @param value norigtaxmny
     */
    @JsonProperty("norigtaxmny")
    public void setNorigtaxmny(String value) {
      this.norigtaxmny = value;
    }
  }
}
