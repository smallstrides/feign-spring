package cn.smallstrides.feign.spring.bip.supplychain.purchase.requisition.model;

import cn.smallstrides.feign.spring.bip.BipResponse;
import cn.smallstrides.feign.spring.bip.supplychain.model.CodeInfoResponse;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Complete requisition save response, including every returned document and line.
 *
 * @author smallstrides
 */
public class PurchaseRequisitionSaveResponse
    extends BipResponse<List<PurchaseRequisitionSaveResponse.Result>> {
  /** @return whether the server reported a successful save using either supported code */
  @Override
  public boolean successful() {
    return super.successful() || (Boolean.TRUE.equals(getSuccess()) && "1".equals(getCode()));
  }

  /** Keeps additional server-specific fields without discarding row diagnostics.
   * @author smallstrides
   */
  public abstract static class Extensible {
    private final Map<String, JsonNode> additionalFields = new LinkedHashMap<>();

    /** @return additional fields in server order */
    @JsonAnyGetter
    public Map<String, JsonNode> getAdditionalFields() {
      return additionalFields;
    }

    /** @param name original field name
     * @param value original field value
     */
    @JsonAnySetter
    public void putAdditionalField(String name, JsonNode value) {
      additionalFields.put(name, value);
    }
  }

  /** One saved requisition.
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  public static class Result extends Extensible {

    /** BIP field header. */
    @JsonAlias("po_praybill")
    @JsonProperty("pu.po_praybill")
    private Header header;

    /** @return pu.po_praybill */
    public Header getHeader() {
      return header;
    }

    /** @param value pu.po_praybill */
    public void setHeader(Header value) {
      this.header = value;
    }

    /** BIP field lines. */
    @JsonAlias("po_praybill_b")
    @JsonProperty("pu.po_praybill_b")
    private List<Line> lines;

    /** @return pu.po_praybill_b */
    public List<Line> getLines() {
      return lines;
    }

    /** @param value pu.po_praybill_b */
    public void setLines(List<Line> value) {
      this.lines = value;
    }
  }

  /** Saved header with decimal strings preserved as returned.
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  public static class Header extends Extensible {

    /** BIP field ts. */
    @JsonProperty("ts")
    private String ts;

    /** @return ts */
    public String getTs() {
      return ts;
    }

    /** @param value ts */
    public void setTs(String value) {
      this.ts = value;
    }

    /** BIP field dmakedate. */
    @JsonProperty("dmakedate")
    private String dmakedate;

    /** @return dmakedate */
    public String getDmakedate() {
      return dmakedate;
    }

    /** @param value dmakedate */
    public void setDmakedate(String value) {
      this.dmakedate = value;
    }

    /** BIP field pk_purchaseorg. */
    @JsonProperty("pk_purchaseorg")
    private CodeInfoResponse pk_purchaseorg;

    /** @return pk_purchaseorg */
    public CodeInfoResponse getPk_purchaseorg() {
      return pk_purchaseorg;
    }

    /** @param value pk_purchaseorg */
    public void setPk_purchaseorg(CodeInfoResponse value) {
      this.pk_purchaseorg = value;
    }

    /** BIP field finvoicetype. */
    @JsonProperty("finvoicetype")
    private Integer finvoicetype;

    /** @return finvoicetype */
    public Integer getFinvoicetype() {
      return finvoicetype;
    }

    /** @param value finvoicetype */
    public void setFinvoicetype(Integer value) {
      this.finvoicetype = value;
    }

    /** BIP field ctaxcountryid. */
    @JsonProperty("ctaxcountryid")
    private CodeInfoResponse ctaxcountryid;

    /** @return ctaxcountryid */
    public CodeInfoResponse getCtaxcountryid() {
      return ctaxcountryid;
    }

    /** @param value ctaxcountryid */
    public void setCtaxcountryid(CodeInfoResponse value) {
      this.ctaxcountryid = value;
    }

    /** BIP field pk_stockorg_v. */
    @JsonProperty("pk_stockorg_v")
    private CodeInfoResponse pk_stockorg_v;

    /** @return pk_stockorg_v */
    public CodeInfoResponse getPk_stockorg_v() {
      return pk_stockorg_v;
    }

    /** @param value pk_stockorg_v */
    public void setPk_stockorg_v(CodeInfoResponse value) {
      this.pk_stockorg_v = value;
    }

    /** BIP field finvoiceclass. */
    @JsonProperty("finvoiceclass")
    private Integer finvoiceclass;

    /** @return finvoiceclass */
    public Integer getFinvoiceclass() {
      return finvoiceclass;
    }

    /** @param value finvoiceclass */
    public void setFinvoiceclass(Integer value) {
      this.finvoiceclass = value;
    }

    /** BIP field pk_invoice. */
    @JsonProperty("pk_invoice")
    private String pk_invoice;

    /** @return pk_invoice */
    public String getPk_invoice() {
      return pk_invoice;
    }

    /** @param value pk_invoice */
    public void setPk_invoice(String value) {
      this.pk_invoice = value;
    }

    /** BIP field csendcountryid. */
    @JsonProperty("csendcountryid")
    private CodeInfoResponse csendcountryid;

    /** @return csendcountryid */
    public CodeInfoResponse getCsendcountryid() {
      return csendcountryid;
    }

    /** @param value csendcountryid */
    public void setCsendcountryid(CodeInfoResponse value) {
      this.csendcountryid = value;
    }

    /** BIP field billmaker. */
    @JsonProperty("billmaker")
    private CodeInfoResponse billmaker;

    /** @return billmaker */
    public CodeInfoResponse getBillmaker() {
      return billmaker;
    }

    /** @param value billmaker */
    public void setBillmaker(CodeInfoResponse value) {
      this.billmaker = value;
    }

    /** BIP field btriatradeflag. */
    @JsonProperty("btriatradeflag")
    private String btriatradeflag;

    /** @return btriatradeflag */
    public String getBtriatradeflag() {
      return btriatradeflag;
    }

    /** @param value btriatradeflag */
    public void setBtriatradeflag(String value) {
      this.btriatradeflag = value;
    }

    /** BIP field dbilldate. */
    @JsonProperty("dbilldate")
    private String dbilldate;

    /** @return dbilldate */
    public String getDbilldate() {
      return dbilldate;
    }

    /** @param value dbilldate */
    public void setDbilldate(String value) {
      this.dbilldate = value;
    }

    /** BIP field ctrantypeid. */
    @JsonProperty("ctrantypeid")
    private String ctrantypeid;

    /** @return ctrantypeid */
    public String getCtrantypeid() {
      return ctrantypeid;
    }

    /** @param value ctrantypeid */
    public void setCtrantypeid(String value) {
      this.ctrantypeid = value;
    }

    /** BIP field pk_group. */
    @JsonProperty("pk_group")
    private CodeInfoResponse pk_group;

    /** @return pk_group */
    public CodeInfoResponse getPk_group() {
      return pk_group;
    }

    /** @param value pk_group */
    public void setPk_group(CodeInfoResponse value) {
      this.pk_group = value;
    }

    /** BIP field pk_dept_v. */
    @JsonProperty("pk_dept_v")
    private CodeInfoResponse pk_dept_v;

    /** @return pk_dept_v */
    public CodeInfoResponse getPk_dept_v() {
      return pk_dept_v;
    }

    /** @param value pk_dept_v */
    public void setPk_dept_v(CodeInfoResponse value) {
      this.pk_dept_v = value;
    }

    /** BIP field pk_org_v. */
    @JsonProperty("pk_org_v")
    private CodeInfoResponse pk_org_v;

    /** @return pk_org_v */
    public CodeInfoResponse getPk_org_v() {
      return pk_org_v;
    }

    /** @param value pk_org_v */
    public void setPk_org_v(CodeInfoResponse value) {
      this.pk_org_v = value;
    }

    /** BIP field pk_stockorg. */
    @JsonProperty("pk_stockorg")
    private CodeInfoResponse pk_stockorg;

    /** @return pk_stockorg */
    public CodeInfoResponse getPk_stockorg() {
      return pk_stockorg;
    }

    /** @param value pk_stockorg */
    public void setPk_stockorg(CodeInfoResponse value) {
      this.pk_stockorg = value;
    }

    /** BIP field pk_purchaseorg_v. */
    @JsonProperty("pk_purchaseorg_v")
    private CodeInfoResponse pk_purchaseorg_v;

    /** @return pk_purchaseorg_v */
    public CodeInfoResponse getPk_purchaseorg_v() {
      return pk_purchaseorg_v;
    }

    /** @param value pk_purchaseorg_v */
    public void setPk_purchaseorg_v(CodeInfoResponse value) {
      this.pk_purchaseorg_v = value;
    }

    /** BIP field corigcurrencyid. */
    @JsonProperty("corigcurrencyid")
    private CodeInfoResponse corigcurrencyid;

    /** @return corigcurrencyid */
    public CodeInfoResponse getCorigcurrencyid() {
      return corigcurrencyid;
    }

    /** @param value corigcurrencyid */
    public void setCorigcurrencyid(CodeInfoResponse value) {
      this.corigcurrencyid = value;
    }

    /** BIP field ngroupexchgrate. */
    @JsonProperty("ngroupexchgrate")
    private String ngroupexchgrate;

    /** @return ngroupexchgrate */
    public String getNgroupexchgrate() {
      return ngroupexchgrate;
    }

    /** @param value ngroupexchgrate */
    public void setNgroupexchgrate(String value) {
      this.ngroupexchgrate = value;
    }

    /** BIP field pk_dept. */
    @JsonProperty("pk_dept")
    private CodeInfoResponse pk_dept;

    /** @return pk_dept */
    public CodeInfoResponse getPk_dept() {
      return pk_dept;
    }

    /** @param value pk_dept */
    public void setPk_dept(CodeInfoResponse value) {
      this.pk_dept = value;
    }

    /** BIP field bopptaxflag. */
    @JsonProperty("bopptaxflag")
    private String bopptaxflag;

    /** @return bopptaxflag */
    public String getBopptaxflag() {
      return bopptaxflag;
    }

    /** @param value bopptaxflag */
    public void setBopptaxflag(String value) {
      this.bopptaxflag = value;
    }

    /** BIP field darrivedate. */
    @JsonProperty("darrivedate")
    private String darrivedate;

    /** @return darrivedate */
    public String getDarrivedate() {
      return darrivedate;
    }

    /** @param value darrivedate */
    public void setDarrivedate(String value) {
      this.darrivedate = value;
    }

    /** BIP field creator. */
    @JsonProperty("creator")
    private CodeInfoResponse creator;

    /** @return creator */
    public CodeInfoResponse getCreator() {
      return creator;
    }

    /** @param value creator */
    public void setCreator(CodeInfoResponse value) {
      this.creator = value;
    }

    /** BIP field pk_org. */
    @JsonProperty("pk_org")
    private CodeInfoResponse pk_org;

    /** @return pk_org */
    public CodeInfoResponse getPk_org() {
      return pk_org;
    }

    /** @param value pk_org */
    public void setPk_org(CodeInfoResponse value) {
      this.pk_org = value;
    }

    /** BIP field pk_paytosupplier. */
    @JsonProperty("pk_paytosupplier")
    private CodeInfoResponse pk_paytosupplier;

    /** @return pk_paytosupplier */
    public CodeInfoResponse getPk_paytosupplier() {
      return pk_paytosupplier;
    }

    /** @param value pk_paytosupplier */
    public void setPk_paytosupplier(CodeInfoResponse value) {
      this.pk_paytosupplier = value;
    }

    /** BIP field pk_busitype. */
    @JsonProperty("pk_busitype")
    private String pk_busitype;

    /** @return pk_busitype */
    public String getPk_busitype() {
      return pk_busitype;
    }

    /** @param value pk_busitype */
    public void setPk_busitype(String value) {
      this.pk_busitype = value;
    }

    /** BIP field ccurrencyid. */
    @JsonProperty("ccurrencyid")
    private CodeInfoResponse ccurrencyid;

    /** @return ccurrencyid */
    public CodeInfoResponse getCcurrencyid() {
      return ccurrencyid;
    }

    /** @param value ccurrencyid */
    public void setCcurrencyid(CodeInfoResponse value) {
      this.ccurrencyid = value;
    }

    /** BIP field ntotalorigmny. */
    @JsonProperty("ntotalorigmny")
    private String ntotalorigmny;

    /** @return ntotalorigmny */
    public String getNtotalorigmny() {
      return ntotalorigmny;
    }

    /** @param value ntotalorigmny */
    public void setNtotalorigmny(String value) {
      this.ntotalorigmny = value;
    }

    /** BIP field nexchangerate. */
    @JsonProperty("nexchangerate")
    private String nexchangerate;

    /** @return nexchangerate */
    public String getNexchangerate() {
      return nexchangerate;
    }

    /** @param value nexchangerate */
    public void setNexchangerate(String value) {
      this.nexchangerate = value;
    }

    /** BIP field vbillcode. */
    @JsonProperty("vbillcode")
    private String vbillcode;

    /** @return vbillcode */
    public String getVbillcode() {
      return vbillcode;
    }

    /** @param value vbillcode */
    public void setVbillcode(String value) {
      this.vbillcode = value;
    }

    /** BIP field pk_supplier. */
    @JsonProperty("pk_supplier")
    private CodeInfoResponse pk_supplier;

    /** @return pk_supplier */
    public CodeInfoResponse getPk_supplier() {
      return pk_supplier;
    }

    /** @param value pk_supplier */
    public void setPk_supplier(CodeInfoResponse value) {
      this.pk_supplier = value;
    }

    /** BIP field crececountryid. */
    @JsonProperty("crececountryid")
    private CodeInfoResponse crececountryid;

    /** @return crececountryid */
    public CodeInfoResponse getCrececountryid() {
      return crececountryid;
    }

    /** @param value crececountryid */
    public void setCrececountryid(CodeInfoResponse value) {
      this.crececountryid = value;
    }

    /** BIP field creationtime. */
    @JsonProperty("creationtime")
    private String creationtime;

    /** @return creationtime */
    public String getCreationtime() {
      return creationtime;
    }

    /** @param value creationtime */
    public void setCreationtime(String value) {
      this.creationtime = value;
    }

    /** BIP field fbuysellflag. */
    @JsonProperty("fbuysellflag")
    private Integer fbuysellflag;

    /** @return fbuysellflag */
    public Integer getFbuysellflag() {
      return fbuysellflag;
    }

    /** @param value fbuysellflag */
    public void setFbuysellflag(Integer value) {
      this.fbuysellflag = value;
    }

    /** BIP field vtrantypecode. */
    @JsonProperty("vtrantypecode")
    private String vtrantypecode;

    /** @return vtrantypecode */
    public String getVtrantypecode() {
      return vtrantypecode;
    }

    /** @param value vtrantypecode */
    public void setVtrantypecode(String value) {
      this.vtrantypecode = value;
    }

    /** BIP field ntotalastnum. */
    @JsonProperty("ntotalastnum")
    private String ntotalastnum;

    /** @return ntotalastnum */
    public String getNtotalastnum() {
      return ntotalastnum;
    }

    /** @param value ntotalastnum */
    public void setNtotalastnum(String value) {
      this.ntotalastnum = value;
    }

    /** BIP field nglobalexchgrate. */
    @JsonProperty("nglobalexchgrate")
    private String nglobalexchgrate;

    /** @return nglobalexchgrate */
    public String getNglobalexchgrate() {
      return nglobalexchgrate;
    }

    /** @param value nglobalexchgrate */
    public void setNglobalexchgrate(String value) {
      this.nglobalexchgrate = value;
    }

    /** BIP field ftaxtypeflagh. */
    @JsonProperty("ftaxtypeflagh")
    private Integer ftaxtypeflagh;

    /** @return ftaxtypeflagh */
    public Integer getFtaxtypeflagh() {
      return ftaxtypeflagh;
    }

    /** @param value ftaxtypeflagh */
    public void setFtaxtypeflagh(Integer value) {
      this.ftaxtypeflagh = value;
    }
  }

  /** Saved line with decimal strings preserved as returned.
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  public static class Line extends Extensible {

    /** BIP field ntaxmny. */
    @JsonProperty("ntaxmny")
    private String ntaxmny;

    /** @return ntaxmny */
    public String getNtaxmny() {
      return ntaxmny;
    }

    /** @param value ntaxmny */
    public void setNtaxmny(String value) {
      this.ntaxmny = value;
    }

    /** BIP field norigprice. */
    @JsonProperty("norigprice")
    private String norigprice;

    /** @return norigprice */
    public String getNorigprice() {
      return norigprice;
    }

    /** @param value norigprice */
    public void setNorigprice(String value) {
      this.norigprice = value;
    }

    /** BIP field nastorigtaxprice. */
    @JsonProperty("nastorigtaxprice")
    private String nastorigtaxprice;

    /** @return nastorigtaxprice */
    public String getNastorigtaxprice() {
      return nastorigtaxprice;
    }

    /** @param value nastorigtaxprice */
    public void setNastorigtaxprice(String value) {
      this.nastorigtaxprice = value;
    }

    /** BIP field pk_material. */
    @JsonProperty("pk_material")
    private CodeInfoResponse pk_material;

    /** @return pk_material */
    public CodeInfoResponse getPk_material() {
      return pk_material;
    }

    /** @param value pk_material */
    public void setPk_material(CodeInfoResponse value) {
      this.pk_material = value;
    }

    /** BIP field ftaxtypeflag. */
    @JsonProperty("ftaxtypeflag")
    private Integer ftaxtypeflag;

    /** @return ftaxtypeflag */
    public Integer getFtaxtypeflag() {
      return ftaxtypeflag;
    }

    /** @param value ftaxtypeflag */
    public void setFtaxtypeflag(Integer value) {
      this.ftaxtypeflag = value;
    }

    /** BIP field pk_group. */
    @JsonProperty("pk_group")
    private CodeInfoResponse pk_group;

    /** @return pk_group */
    public CodeInfoResponse getPk_group() {
      return pk_group;
    }

    /** @param value pk_group */
    public void setPk_group(CodeInfoResponse value) {
      this.pk_group = value;
    }

    /** BIP field castunitid. */
    @JsonProperty("castunitid")
    private CodeInfoResponse castunitid;

    /** @return castunitid */
    public CodeInfoResponse getCastunitid() {
      return castunitid;
    }

    /** @param value castunitid */
    public void setCastunitid(CodeInfoResponse value) {
      this.castunitid = value;
    }

    /** BIP field nnosubtaxrate. */
    @JsonProperty("nnosubtaxrate")
    private String nnosubtaxrate;

    /** @return nnosubtaxrate */
    public String getNnosubtaxrate() {
      return nnosubtaxrate;
    }

    /** @param value nnosubtaxrate */
    public void setNnosubtaxrate(String value) {
      this.nnosubtaxrate = value;
    }

    /** BIP field norigtaxprice. */
    @JsonProperty("norigtaxprice")
    private String norigtaxprice;

    /** @return norigtaxprice */
    public String getNorigtaxprice() {
      return norigtaxprice;
    }

    /** @param value norigtaxprice */
    public void setNorigtaxprice(String value) {
      this.norigtaxprice = value;
    }

    /** BIP field ncaltaxmny. */
    @JsonProperty("ncaltaxmny")
    private String ncaltaxmny;

    /** @return ncaltaxmny */
    public String getNcaltaxmny() {
      return ncaltaxmny;
    }

    /** @param value ncaltaxmny */
    public void setNcaltaxmny(String value) {
      this.ncaltaxmny = value;
    }

    /** BIP field ctaxcodeid. */
    @JsonProperty("ctaxcodeid")
    private CodeInfoResponse ctaxcodeid;

    /** @return ctaxcodeid */
    public CodeInfoResponse getCtaxcodeid() {
      return ctaxcodeid;
    }

    /** @param value ctaxcodeid */
    public void setCtaxcodeid(CodeInfoResponse value) {
      this.ctaxcodeid = value;
    }

    /** BIP field norigtaxmny. */
    @JsonProperty("norigtaxmny")
    private String norigtaxmny;

    /** @return norigtaxmny */
    public String getNorigtaxmny() {
      return norigtaxmny;
    }

    /** @param value norigtaxmny */
    public void setNorigtaxmny(String value) {
      this.norigtaxmny = value;
    }

    /** BIP field pk_supplier. */
    @JsonProperty("pk_supplier")
    private CodeInfoResponse pk_supplier;

    /** @return pk_supplier */
    public CodeInfoResponse getPk_supplier() {
      return pk_supplier;
    }

    /** @param value pk_supplier */
    public void setPk_supplier(CodeInfoResponse value) {
      this.pk_supplier = value;
    }

    /** BIP field ntaxprice. */
    @JsonProperty("ntaxprice")
    private String ntaxprice;

    /** @return ntaxprice */
    public String getNtaxprice() {
      return ntaxprice;
    }

    /** @param value ntaxprice */
    public void setNtaxprice(String value) {
      this.ntaxprice = value;
    }

    /** BIP field nastnum. */
    @JsonProperty("nastnum")
    private String nastnum;

    /** @return nastnum */
    public String getNastnum() {
      return nastnum;
    }

    /** @param value nastnum */
    public void setNastnum(String value) {
      this.nastnum = value;
    }

    /** BIP field ts. */
    @JsonProperty("ts")
    private String ts;

    /** @return ts */
    public String getTs() {
      return ts;
    }

    /** @param value ts */
    public void setTs(String value) {
      this.ts = value;
    }

    /** BIP field frowtype. */
    @JsonProperty("frowtype")
    private Integer frowtype;

    /** @return frowtype */
    public Integer getFrowtype() {
      return frowtype;
    }

    /** @param value frowtype */
    public void setFrowtype(Integer value) {
      this.frowtype = value;
    }

    /** BIP field pk_invoice. */
    @JsonProperty("pk_invoice")
    private String pk_invoice;

    /** @return pk_invoice */
    public String getPk_invoice() {
      return pk_invoice;
    }

    /** @param value pk_invoice */
    public void setPk_invoice(String value) {
      this.pk_invoice = value;
    }

    /** BIP field nprice. */
    @JsonProperty("nprice")
    private String nprice;

    /** @return nprice */
    public String getNprice() {
      return nprice;
    }

    /** @param value nprice */
    public void setNprice(String value) {
      this.nprice = value;
    }

    /** BIP field ntaxrate. */
    @JsonProperty("ntaxrate")
    private String ntaxrate;

    /** @return ntaxrate */
    public String getNtaxrate() {
      return ntaxrate;
    }

    /** @param value ntaxrate */
    public void setNtaxrate(String value) {
      this.ntaxrate = value;
    }

    /** BIP field nnosubtax. */
    @JsonProperty("nnosubtax")
    private String nnosubtax;

    /** @return nnosubtax */
    public String getNnosubtax() {
      return nnosubtax;
    }

    /** @param value nnosubtax */
    public void setNnosubtax(String value) {
      this.nnosubtax = value;
    }

    /** BIP field pk_invoice_b. */
    @JsonProperty("pk_invoice_b")
    private String pk_invoice_b;

    /** @return pk_invoice_b */
    public String getPk_invoice_b() {
      return pk_invoice_b;
    }

    /** @param value pk_invoice_b */
    public void setPk_invoice_b(String value) {
      this.pk_invoice_b = value;
    }

    /** BIP field dbilldate. */
    @JsonProperty("dbilldate")
    private String dbilldate;

    /** @return dbilldate */
    public String getDbilldate() {
      return dbilldate;
    }

    /** @param value dbilldate */
    public void setDbilldate(String value) {
      this.dbilldate = value;
    }

    /** BIP field pk_org_v. */
    @JsonProperty("pk_org_v")
    private CodeInfoResponse pk_org_v;

    /** @return pk_org_v */
    public CodeInfoResponse getPk_org_v() {
      return pk_org_v;
    }

    /** @param value pk_org_v */
    public void setPk_org_v(CodeInfoResponse value) {
      this.pk_org_v = value;
    }

    /** BIP field nastorigprice. */
    @JsonProperty("nastorigprice")
    private String nastorigprice;

    /** @return nastorigprice */
    public String getNastorigprice() {
      return nastorigprice;
    }

    /** @param value nastorigprice */
    public void setNastorigprice(String value) {
      this.nastorigprice = value;
    }

    /** BIP field nnum. */
    @JsonProperty("nnum")
    private String nnum;

    /** @return nnum */
    public String getNnum() {
      return nnum;
    }

    /** @param value nnum */
    public void setNnum(String value) {
      this.nnum = value;
    }

    /** BIP field nasttaxprice. */
    @JsonProperty("nasttaxprice")
    private String nasttaxprice;

    /** @return nasttaxprice */
    public String getNasttaxprice() {
      return nasttaxprice;
    }

    /** @param value nasttaxprice */
    public void setNasttaxprice(String value) {
      this.nasttaxprice = value;
    }

    /** BIP field pk_apfinanceorg. */
    @JsonProperty("pk_apfinanceorg")
    private CodeInfoResponse pk_apfinanceorg;

    /** @return pk_apfinanceorg */
    public CodeInfoResponse getPk_apfinanceorg() {
      return pk_apfinanceorg;
    }

    /** @param value pk_apfinanceorg */
    public void setPk_apfinanceorg(CodeInfoResponse value) {
      this.pk_apfinanceorg = value;
    }

    /** BIP field pk_org. */
    @JsonProperty("pk_org")
    private CodeInfoResponse pk_org;

    /** @return pk_org */
    public CodeInfoResponse getPk_org() {
      return pk_org;
    }

    /** @param value pk_org */
    public void setPk_org(CodeInfoResponse value) {
      this.pk_org = value;
    }

    /** BIP field nnumwrbck. */
    @JsonProperty("nnumwrbck")
    private String nnumwrbck;

    /** @return nnumwrbck */
    public String getNnumwrbck() {
      return nnumwrbck;
    }

    /** @param value nnumwrbck */
    public void setNnumwrbck(String value) {
      this.nnumwrbck = value;
    }

    /** BIP field crowno. */
    @JsonProperty("crowno")
    private String crowno;

    /** @return crowno */
    public String getCrowno() {
      return crowno;
    }

    /** @param value crowno */
    public void setCrowno(String value) {
      this.crowno = value;
    }

    /** BIP field cunitid. */
    @JsonProperty("cunitid")
    private CodeInfoResponse cunitid;

    /** @return cunitid */
    public CodeInfoResponse getCunitid() {
      return cunitid;
    }

    /** @param value cunitid */
    public void setCunitid(CodeInfoResponse value) {
      this.cunitid = value;
    }

    /** BIP field ncalcostmny. */
    @JsonProperty("ncalcostmny")
    private String ncalcostmny;

    /** @return ncalcostmny */
    public String getNcalcostmny() {
      return ncalcostmny;
    }

    /** @param value ncalcostmny */
    public void setNcalcostmny(String value) {
      this.ncalcostmny = value;
    }

    /** BIP field norigmny. */
    @JsonProperty("norigmny")
    private String norigmny;

    /** @return norigmny */
    public String getNorigmny() {
      return norigmny;
    }

    /** @param value norigmny */
    public void setNorigmny(String value) {
      this.norigmny = value;
    }

    /** BIP field ntax. */
    @JsonProperty("ntax")
    private String ntax;

    /** @return ntax */
    public String getNtax() {
      return ntax;
    }

    /** @param value ntax */
    public void setNtax(String value) {
      this.ntax = value;
    }

    /** BIP field nastprice. */
    @JsonProperty("nastprice")
    private String nastprice;

    /** @return nastprice */
    public String getNastprice() {
      return nastprice;
    }

    /** @param value nastprice */
    public void setNastprice(String value) {
      this.nastprice = value;
    }

    /** BIP field pk_apfinanceorg_v. */
    @JsonProperty("pk_apfinanceorg_v")
    private CodeInfoResponse pk_apfinanceorg_v;

    /** @return pk_apfinanceorg_v */
    public CodeInfoResponse getPk_apfinanceorg_v() {
      return pk_apfinanceorg_v;
    }

    /** @param value pk_apfinanceorg_v */
    public void setPk_apfinanceorg_v(CodeInfoResponse value) {
      this.pk_apfinanceorg_v = value;
    }

    /** BIP field nmny. */
    @JsonProperty("nmny")
    private String nmny;

    /** @return nmny */
    public String getNmny() {
      return nmny;
    }

    /** @param value nmny */
    public void setNmny(String value) {
      this.nmny = value;
    }

    /** BIP field vchangerate. */
    @JsonProperty("vchangerate")
    private String vchangerate;

    /** @return vchangerate */
    public String getVchangerate() {
      return vchangerate;
    }

    /** @param value vchangerate */
    public void setVchangerate(String value) {
      this.vchangerate = value;
    }
  }
}
