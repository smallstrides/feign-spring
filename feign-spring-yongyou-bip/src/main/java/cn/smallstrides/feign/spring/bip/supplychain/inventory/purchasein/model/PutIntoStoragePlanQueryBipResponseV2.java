package cn.smallstrides.feign.spring.bip.supplychain.inventory.purchasein.model;

import cn.smallstrides.feign.spring.bip.BipResponseMetadata;
import cn.smallstrides.feign.spring.bip.supplychain.model.CodeInfoResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Wire model for PutIntoStoragePlanQueryBipResponseV2.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStoragePlanQueryBipResponseV2 extends BipResponseMetadata {
  /** Wire field ic.PurchaseInHeadVO. */
  @JsonProperty("ic.PurchaseInHeadVO")
  private PurchaseInHeadVO purchaseInHeadVO;

  /**
   * @return ic.PurchaseInHeadVO
   */
  @JsonProperty("ic.PurchaseInHeadVO")
  public PurchaseInHeadVO getPurchaseInHeadVO() {
    return purchaseInHeadVO;
  }

  /**
   * @param value ic.PurchaseInHeadVO
   */
  @JsonProperty("ic.PurchaseInHeadVO")
  public void setPurchaseInHeadVO(PurchaseInHeadVO value) {
    this.purchaseInHeadVO = value;
  }

  /** Wire field ic.PurchaseInBodyVO. */
  @JsonProperty("ic.PurchaseInBodyVO")
  private List<PurchaseInBodyVO> purchaseInBodyVOList;

  /**
   * @return ic.PurchaseInBodyVO
   */
  @JsonProperty("ic.PurchaseInBodyVO")
  public List<PurchaseInBodyVO> getPurchaseInBodyVOList() {
    return purchaseInBodyVOList;
  }

  /**
   * @param value ic.PurchaseInBodyVO
   */
  @JsonProperty("ic.PurchaseInBodyVO")
  public void setPurchaseInBodyVOList(List<PurchaseInBodyVO> value) {
    this.purchaseInBodyVOList = value;
  }

  /** Wire field expendParametersByYulian001. */
  @JsonProperty("expendParametersByYulian001")
  private Map<String, JsonNode> expendParametersByYulian001 = new HashMap<>();

  /**
   * @return expendParametersByYulian001
   */
  @JsonProperty("expendParametersByYulian001")
  public Map<String, JsonNode> getExpendParametersByYulian001() {
    return expendParametersByYulian001;
  }

  /**
   * @param value expendParametersByYulian001
   */
  @JsonProperty("expendParametersByYulian001")
  public void setExpendParametersByYulian001(Map<String, JsonNode> value) {
    this.expendParametersByYulian001 = value;
  }

  /**
   * Wire model for PurchaseInHeadVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PurchaseInHeadVO {
    /** Wire field fbillflag. */
    @JsonProperty("fbillflag")
    private String fbillflag;

    /**
     * @return fbillflag
     */
    @JsonProperty("fbillflag")
    public String getFbillflag() {
      return fbillflag;
    }

    /**
     * @param value fbillflag
     */
    @JsonProperty("fbillflag")
    public void setFbillflag(String value) {
      this.fbillflag = value;
    }

    /** Wire field corpoid. */
    @JsonProperty("corpoid")
    private CodeInfoResponse corpoid;

    /**
     * @return corpoid
     */
    @JsonProperty("corpoid")
    public CodeInfoResponse getCorpoid() {
      return corpoid;
    }

    /**
     * @param value corpoid
     */
    @JsonProperty("corpoid")
    public void setCorpoid(CodeInfoResponse value) {
      this.corpoid = value;
    }

    /** Wire field ctaxcountryid. */
    @JsonProperty("ctaxcountryid")
    private CodeInfoResponse ctaxcountryid;

    /**
     * @return ctaxcountryid
     */
    @JsonProperty("ctaxcountryid")
    public CodeInfoResponse getCtaxcountryid() {
      return ctaxcountryid;
    }

    /**
     * @param value ctaxcountryid
     */
    @JsonProperty("ctaxcountryid")
    public void setCtaxcountryid(CodeInfoResponse value) {
      this.ctaxcountryid = value;
    }

    /** Wire field ctrantypeid. */
    @JsonProperty("ctrantypeid")
    private String ctrantypeid;

    /**
     * @return ctrantypeid
     */
    @JsonProperty("ctrantypeid")
    public String getCtrantypeid() {
      return ctrantypeid;
    }

    /**
     * @param value ctrantypeid
     */
    @JsonProperty("ctrantypeid")
    public void setCtrantypeid(String value) {
      this.ctrantypeid = value;
    }

    /** Wire field dmakedate. */
    @JsonProperty("dmakedate")
    private String dmakedate;

    /**
     * @return dmakedate
     */
    @JsonProperty("dmakedate")
    public String getDmakedate() {
      return dmakedate;
    }

    /**
     * @param value dmakedate
     */
    @JsonProperty("dmakedate")
    public void setDmakedate(String value) {
      this.dmakedate = value;
    }

    /** Wire field ntotalpiece. */
    @JsonProperty("ntotalpiece")
    private String ntotalpiece;

    /**
     * @return ntotalpiece
     */
    @JsonProperty("ntotalpiece")
    public String getNtotalpiece() {
      return ntotalpiece;
    }

    /**
     * @param value ntotalpiece
     */
    @JsonProperty("ntotalpiece")
    public void setNtotalpiece(String value) {
      this.ntotalpiece = value;
    }

    /** Wire field cfanaceorgvid. */
    @JsonProperty("cfanaceorgvid")
    private CodeInfoResponse cfanaceorgvid;

    /**
     * @return cfanaceorgvid
     */
    @JsonProperty("cfanaceorgvid")
    public CodeInfoResponse getCfanaceorgvid() {
      return cfanaceorgvid;
    }

    /**
     * @param value cfanaceorgvid
     */
    @JsonProperty("cfanaceorgvid")
    public void setCfanaceorgvid(CodeInfoResponse value) {
      this.cfanaceorgvid = value;
    }

    /** Wire field crececountryid. */
    @JsonProperty("crececountryid")
    private CodeInfoResponse crececountryid;

    /**
     * @return crececountryid
     */
    @JsonProperty("crececountryid")
    public CodeInfoResponse getCrececountryid() {
      return crececountryid;
    }

    /**
     * @param value crececountryid
     */
    @JsonProperty("crececountryid")
    public void setCrececountryid(CodeInfoResponse value) {
      this.crececountryid = value;
    }

    /** Wire field cvendorid. */
    @JsonProperty("cvendorid")
    private CodeInfoResponse cvendorid;

    /**
     * @return cvendorid
     */
    @JsonProperty("cvendorid")
    public CodeInfoResponse getCvendorid() {
      return cvendorid;
    }

    /**
     * @param value cvendorid
     */
    @JsonProperty("cvendorid")
    public void setCvendorid(CodeInfoResponse value) {
      this.cvendorid = value;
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

    /** Wire field ccostdomainid. */
    @JsonProperty("ccostdomainid")
    private CodeInfoResponse ccostdomainid;

    /**
     * @return ccostdomainid
     */
    @JsonProperty("ccostdomainid")
    public CodeInfoResponse getCcostdomainid() {
      return ccostdomainid;
    }

    /**
     * @param value ccostdomainid
     */
    @JsonProperty("ccostdomainid")
    public void setCcostdomainid(CodeInfoResponse value) {
      this.ccostdomainid = value;
    }

    /** Wire field cbiztype. */
    @JsonProperty("cbiztype")
    private String cbiztype;

    /**
     * @return cbiztype
     */
    @JsonProperty("cbiztype")
    public String getCbiztype() {
      return cbiztype;
    }

    /**
     * @param value cbiztype
     */
    @JsonProperty("cbiztype")
    public void setCbiztype(String value) {
      this.cbiztype = value;
    }

    /** Wire field cpayfinorgoid. */
    @JsonProperty("cpayfinorgoid")
    private CodeInfoResponse cpayfinorgoid;

    /**
     * @return cpayfinorgoid
     */
    @JsonProperty("cpayfinorgoid")
    public CodeInfoResponse getCpayfinorgoid() {
      return cpayfinorgoid;
    }

    /**
     * @param value cpayfinorgoid
     */
    @JsonProperty("cpayfinorgoid")
    public void setCpayfinorgoid(CodeInfoResponse value) {
      this.cpayfinorgoid = value;
    }

    /** Wire field creator. */
    @JsonProperty("creator")
    private CodeInfoResponse creator;

    /**
     * @return creator
     */
    @JsonProperty("creator")
    public CodeInfoResponse getCreator() {
      return creator;
    }

    /**
     * @param value creator
     */
    @JsonProperty("creator")
    public void setCreator(CodeInfoResponse value) {
      this.creator = value;
    }

    /** Wire field cwarehouseid. */
    @JsonProperty("cwarehouseid")
    private CodeInfoResponse cwarehouseid;

    /**
     * @return cwarehouseid
     */
    @JsonProperty("cwarehouseid")
    public CodeInfoResponse getCwarehouseid() {
      return cwarehouseid;
    }

    /**
     * @param value cwarehouseid
     */
    @JsonProperty("cwarehouseid")
    public void setCwarehouseid(CodeInfoResponse value) {
      this.cwarehouseid = value;
    }

    /** Wire field vtrantypecode. */
    @JsonProperty("vtrantypecode")
    private String vtrantypecode;

    /**
     * @return vtrantypecode
     */
    @JsonProperty("vtrantypecode")
    public String getVtrantypecode() {
      return vtrantypecode;
    }

    /**
     * @param value vtrantypecode
     */
    @JsonProperty("vtrantypecode")
    public void setVtrantypecode(String value) {
      this.vtrantypecode = value;
    }

    /** Wire field cvendorvid. */
    @JsonProperty("cvendorvid")
    private CodeInfoResponse cvendorvid;

    /**
     * @return cvendorvid
     */
    @JsonProperty("cvendorvid")
    public CodeInfoResponse getCvendorvid() {
      return cvendorvid;
    }

    /**
     * @param value cvendorvid
     */
    @JsonProperty("cvendorvid")
    public void setCvendorvid(CodeInfoResponse value) {
      this.cvendorvid = value;
    }

    /** Wire field csendcountryid. */
    @JsonProperty("csendcountryid")
    private CodeInfoResponse csendcountryid;

    /**
     * @return csendcountryid
     */
    @JsonProperty("csendcountryid")
    public CodeInfoResponse getCsendcountryid() {
      return csendcountryid;
    }

    /**
     * @param value csendcountryid
     */
    @JsonProperty("csendcountryid")
    public void setCsendcountryid(CodeInfoResponse value) {
      this.csendcountryid = value;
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

    /** Wire field ts. */
    @JsonProperty("ts")
    private String ts;

    /**
     * @return ts
     */
    @JsonProperty("ts")
    public String getTs() {
      return ts;
    }

    /**
     * @param value ts
     */
    @JsonProperty("ts")
    public void setTs(String value) {
      this.ts = value;
    }

    /** Wire field pk_group. */
    @JsonProperty("pk_group")
    private CodeInfoResponse pk_group;

    /**
     * @return pk_group
     */
    @JsonProperty("pk_group")
    public CodeInfoResponse getPk_group() {
      return pk_group;
    }

    /**
     * @param value pk_group
     */
    @JsonProperty("pk_group")
    public void setPk_group(CodeInfoResponse value) {
      this.pk_group = value;
    }

    /** Wire field cpayfinorgvid. */
    @JsonProperty("cpayfinorgvid")
    private CodeInfoResponse cpayfinorgvid;

    /**
     * @return cpayfinorgvid
     */
    @JsonProperty("cpayfinorgvid")
    public CodeInfoResponse getCpayfinorgvid() {
      return cpayfinorgvid;
    }

    /**
     * @param value cpayfinorgvid
     */
    @JsonProperty("cpayfinorgvid")
    public void setCpayfinorgvid(CodeInfoResponse value) {
      this.cpayfinorgvid = value;
    }

    /** Wire field ntotalnum. */
    @JsonProperty("ntotalnum")
    private String ntotalnum;

    /**
     * @return ntotalnum
     */
    @JsonProperty("ntotalnum")
    public String getNtotalnum() {
      return ntotalnum;
    }

    /**
     * @param value ntotalnum
     */
    @JsonProperty("ntotalnum")
    public void setNtotalnum(String value) {
      this.ntotalnum = value;
    }

    /** Wire field pk_org. */
    @JsonProperty("pk_org")
    private CodeInfoResponse pk_org;

    /**
     * @return pk_org
     */
    @JsonProperty("pk_org")
    public CodeInfoResponse getPk_org() {
      return pk_org;
    }

    /**
     * @param value pk_org
     */
    @JsonProperty("pk_org")
    public void setPk_org(CodeInfoResponse value) {
      this.pk_org = value;
    }

    /** Wire field cgeneralhid. */
    @JsonProperty("cgeneralhid")
    private String cgeneralhid;

    /**
     * @return cgeneralhid
     */
    @JsonProperty("cgeneralhid")
    public String getCgeneralhid() {
      return cgeneralhid;
    }

    /**
     * @param value cgeneralhid
     */
    @JsonProperty("cgeneralhid")
    public void setCgeneralhid(String value) {
      this.cgeneralhid = value;
    }

    /** Wire field ntotalweight. */
    @JsonProperty("ntotalweight")
    private String ntotalweight;

    /**
     * @return ntotalweight
     */
    @JsonProperty("ntotalweight")
    public String getNtotalweight() {
      return ntotalweight;
    }

    /**
     * @param value ntotalweight
     */
    @JsonProperty("ntotalweight")
    public void setNtotalweight(String value) {
      this.ntotalweight = value;
    }

    /** Wire field bitinbill. */
    @JsonProperty("bitinbill")
    private String bitinbill;

    /**
     * @return bitinbill
     */
    @JsonProperty("bitinbill")
    public String getBitinbill() {
      return bitinbill;
    }

    /**
     * @param value bitinbill
     */
    @JsonProperty("bitinbill")
    public void setBitinbill(String value) {
      this.bitinbill = value;
    }

    /** Wire field btriatradeflag. */
    @JsonProperty("btriatradeflag")
    private String btriatradeflag;

    /**
     * @return btriatradeflag
     */
    @JsonProperty("btriatradeflag")
    public String getBtriatradeflag() {
      return btriatradeflag;
    }

    /**
     * @param value btriatradeflag
     */
    @JsonProperty("btriatradeflag")
    public void setBtriatradeflag(String value) {
      this.btriatradeflag = value;
    }

    /** Wire field billmaker. */
    @JsonProperty("billmaker")
    private CodeInfoResponse billmaker;

    /**
     * @return billmaker
     */
    @JsonProperty("billmaker")
    public CodeInfoResponse getBillmaker() {
      return billmaker;
    }

    /**
     * @param value billmaker
     */
    @JsonProperty("billmaker")
    public void setBillmaker(CodeInfoResponse value) {
      this.billmaker = value;
    }

    /** Wire field fbuysellflag. */
    @JsonProperty("fbuysellflag")
    private Integer fbuysellflag;

    /**
     * @return fbuysellflag
     */
    @JsonProperty("fbuysellflag")
    public Integer getFbuysellflag() {
      return fbuysellflag;
    }

    /**
     * @param value fbuysellflag
     */
    @JsonProperty("fbuysellflag")
    public void setFbuysellflag(Integer value) {
      this.fbuysellflag = value;
    }

    /** Wire field cfanaceorgoid. */
    @JsonProperty("cfanaceorgoid")
    private CodeInfoResponse cfanaceorgoid;

    /**
     * @return cfanaceorgoid
     */
    @JsonProperty("cfanaceorgoid")
    public CodeInfoResponse getCfanaceorgoid() {
      return cfanaceorgoid;
    }

    /**
     * @param value cfanaceorgoid
     */
    @JsonProperty("cfanaceorgoid")
    public void setCfanaceorgoid(CodeInfoResponse value) {
      this.cfanaceorgoid = value;
    }

    /** Wire field creationtime. */
    @JsonProperty("creationtime")
    private String creationtime;

    /**
     * @return creationtime
     */
    @JsonProperty("creationtime")
    public String getCreationtime() {
      return creationtime;
    }

    /**
     * @param value creationtime
     */
    @JsonProperty("creationtime")
    public void setCreationtime(String value) {
      this.creationtime = value;
    }

    /** Wire field pk_org_v. */
    @JsonProperty("pk_org_v")
    private CodeInfoResponse pk_org_v;

    /**
     * @return pk_org_v
     */
    @JsonProperty("pk_org_v")
    public CodeInfoResponse getPk_org_v() {
      return pk_org_v;
    }

    /**
     * @param value pk_org_v
     */
    @JsonProperty("pk_org_v")
    public void setPk_org_v(CodeInfoResponse value) {
      this.pk_org_v = value;
    }

    /** Wire field freplenishflag. */
    @JsonProperty("freplenishflag")
    private String freplenishflag;

    /**
     * @return freplenishflag
     */
    @JsonProperty("freplenishflag")
    public String getFreplenishflag() {
      return freplenishflag;
    }

    /**
     * @param value freplenishflag
     */
    @JsonProperty("freplenishflag")
    public void setFreplenishflag(String value) {
      this.freplenishflag = value;
    }

    /** Wire field corpvid. */
    @JsonProperty("corpvid")
    private CodeInfoResponse corpvid;

    /**
     * @return corpvid
     */
    @JsonProperty("corpvid")
    public CodeInfoResponse getCorpvid() {
      return corpvid;
    }

    /**
     * @param value corpvid
     */
    @JsonProperty("corpvid")
    public void setCorpvid(CodeInfoResponse value) {
      this.corpvid = value;
    }

    /** Wire field ntotalvolume. */
    @JsonProperty("ntotalvolume")
    private String ntotalvolume;

    /**
     * @return ntotalvolume
     */
    @JsonProperty("ntotalvolume")
    public String getNtotalvolume() {
      return ntotalvolume;
    }

    /**
     * @param value ntotalvolume
     */
    @JsonProperty("ntotalvolume")
    public void setNtotalvolume(String value) {
      this.ntotalvolume = value;
    }

    /** Wire field iprintcount. */
    @JsonProperty("iprintcount")
    private JsonNode iprintcount;

    /**
     * @return iprintcount
     */
    @JsonProperty("iprintcount")
    public JsonNode getIprintcount() {
      return iprintcount;
    }

    /**
     * @param value iprintcount
     */
    @JsonProperty("iprintcount")
    public void setIprintcount(JsonNode value) {
      this.iprintcount = value;
    }

    /** Wire field vnote. */
    @JsonProperty("vnote")
    private String vnote;

    /**
     * @return vnote
     */
    @JsonProperty("vnote")
    public String getVnote() {
      return vnote;
    }

    /**
     * @param value vnote
     */
    @JsonProperty("vnote")
    public void setVnote(String value) {
      this.vnote = value;
    }

    /** Wire field vdef9. */
    @JsonProperty("vdef9")
    private String vdef9;

    /**
     * @return vdef9
     */
    @JsonProperty("vdef9")
    public String getVdef9() {
      return vdef9;
    }

    /**
     * @param value vdef9
     */
    @JsonProperty("vdef9")
    public void setVdef9(String value) {
      this.vdef9 = value;
    }
  }

  /**
   * Wire model for PurchaseInBodyVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PurchaseInBodyVO {
    /** Wire field cbodytranstypecode. */
    @JsonProperty("cbodytranstypecode")
    private String cbodytranstypecode;

    /**
     * @return cbodytranstypecode
     */
    @JsonProperty("cbodytranstypecode")
    public String getCbodytranstypecode() {
      return cbodytranstypecode;
    }

    /**
     * @param value cbodytranstypecode
     */
    @JsonProperty("cbodytranstypecode")
    public void setCbodytranstypecode(String value) {
      this.cbodytranstypecode = value;
    }

    /** Wire field ccurrencyid. */
    @JsonProperty("ccurrencyid")
    private CodeInfoResponse ccurrencyid;

    /**
     * @return ccurrencyid
     */
    @JsonProperty("ccurrencyid")
    public CodeInfoResponse getCcurrencyid() {
      return ccurrencyid;
    }

    /**
     * @param value ccurrencyid
     */
    @JsonProperty("ccurrencyid")
    public void setCcurrencyid(CodeInfoResponse value) {
      this.ccurrencyid = value;
    }

    /** Wire field ftaxtypeflag. */
    @JsonProperty("ftaxtypeflag")
    private Integer ftaxtypeflag;

    /**
     * @return ftaxtypeflag
     */
    @JsonProperty("ftaxtypeflag")
    public Integer getFtaxtypeflag() {
      return ftaxtypeflag;
    }

    /**
     * @param value ftaxtypeflag
     */
    @JsonProperty("ftaxtypeflag")
    public void setFtaxtypeflag(Integer value) {
      this.ftaxtypeflag = value;
    }

    /** Wire field nshouldassistnum. */
    @JsonProperty("nshouldassistnum")
    private String nshouldassistnum;

    /**
     * @return nshouldassistnum
     */
    @JsonProperty("nshouldassistnum")
    public String getNshouldassistnum() {
      return nshouldassistnum;
    }

    /**
     * @param value nshouldassistnum
     */
    @JsonProperty("nshouldassistnum")
    public void setNshouldassistnum(String value) {
      this.nshouldassistnum = value;
    }

    /** Wire field pk_creqwareid. */
    @JsonProperty("pk_creqwareid")
    private CodeInfoResponse pk_creqwareid;

    /**
     * @return pk_creqwareid
     */
    @JsonProperty("pk_creqwareid")
    public CodeInfoResponse getPk_creqwareid() {
      return pk_creqwareid;
    }

    /**
     * @param value pk_creqwareid
     */
    @JsonProperty("pk_creqwareid")
    public void setPk_creqwareid(CodeInfoResponse value) {
      this.pk_creqwareid = value;
    }

    /** Wire field nnosubtaxrate. */
    @JsonProperty("nnosubtaxrate")
    private String nnosubtaxrate;

    /**
     * @return nnosubtaxrate
     */
    @JsonProperty("nnosubtaxrate")
    public String getNnosubtaxrate() {
      return nnosubtaxrate;
    }

    /**
     * @param value nnosubtaxrate
     */
    @JsonProperty("nnosubtaxrate")
    public void setNnosubtaxrate(String value) {
      this.nnosubtaxrate = value;
    }

    /** Wire field bbarcodeclose. */
    @JsonProperty("bbarcodeclose")
    private String bbarcodeclose;

    /**
     * @return bbarcodeclose
     */
    @JsonProperty("bbarcodeclose")
    public String getBbarcodeclose() {
      return bbarcodeclose;
    }

    /**
     * @param value bbarcodeclose
     */
    @JsonProperty("bbarcodeclose")
    public void setBbarcodeclose(String value) {
      this.bbarcodeclose = value;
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

    /** Wire field dbizdate. */
    @JsonProperty("dbizdate")
    private String dbizdate;

    /**
     * @return dbizdate
     */
    @JsonProperty("dbizdate")
    public String getDbizdate() {
      return dbizdate;
    }

    /**
     * @param value dbizdate
     */
    @JsonProperty("dbizdate")
    public void setDbizdate(String value) {
      this.dbizdate = value;
    }

    /** Wire field ts. */
    @JsonProperty("ts")
    private String ts;

    /**
     * @return ts
     */
    @JsonProperty("ts")
    public String getTs() {
      return ts;
    }

    /**
     * @param value ts
     */
    @JsonProperty("ts")
    public void setTs(String value) {
      this.ts = value;
    }

    /** Wire field cgeneralhid. */
    @JsonProperty("cgeneralhid")
    private String cgeneralhid;

    /**
     * @return cgeneralhid
     */
    @JsonProperty("cgeneralhid")
    public String getCgeneralhid() {
      return cgeneralhid;
    }

    /**
     * @param value cgeneralhid
     */
    @JsonProperty("cgeneralhid")
    public void setCgeneralhid(String value) {
      this.cgeneralhid = value;
    }

    /** Wire field bcompare. */
    @JsonProperty("bcompare")
    private String bcompare;

    /**
     * @return bcompare
     */
    @JsonProperty("bcompare")
    public String getBcompare() {
      return bcompare;
    }

    /**
     * @param value bcompare
     */
    @JsonProperty("bcompare")
    public void setBcompare(String value) {
      this.bcompare = value;
    }

    /** Wire field bfixedasset. */
    @JsonProperty("bfixedasset")
    private String bfixedasset;

    /**
     * @return bfixedasset
     */
    @JsonProperty("bfixedasset")
    public String getBfixedasset() {
      return bfixedasset;
    }

    /**
     * @param value bfixedasset
     */
    @JsonProperty("bfixedasset")
    public void setBfixedasset(String value) {
      this.bfixedasset = value;
    }

    /** Wire field cfanaceorgoid. */
    @JsonProperty("cfanaceorgoid")
    private CodeInfoResponse cfanaceorgoid;

    /**
     * @return cfanaceorgoid
     */
    @JsonProperty("cfanaceorgoid")
    public CodeInfoResponse getCfanaceorgoid() {
      return cfanaceorgoid;
    }

    /**
     * @param value cfanaceorgoid
     */
    @JsonProperty("cfanaceorgoid")
    public void setCfanaceorgoid(CodeInfoResponse value) {
      this.cfanaceorgoid = value;
    }

    /** Wire field corpvid. */
    @JsonProperty("corpvid")
    private CodeInfoResponse corpvid;

    /**
     * @return corpvid
     */
    @JsonProperty("corpvid")
    public CodeInfoResponse getCorpvid() {
      return corpvid;
    }

    /**
     * @param value corpvid
     */
    @JsonProperty("corpvid")
    public void setCorpvid(CodeInfoResponse value) {
      this.corpvid = value;
    }

    /** Wire field ctaxcodeid. */
    @JsonProperty("ctaxcodeid")
    private CodeInfoResponse ctaxcodeid;

    /**
     * @return ctaxcodeid
     */
    @JsonProperty("ctaxcodeid")
    public CodeInfoResponse getCtaxcodeid() {
      return ctaxcodeid;
    }

    /**
     * @param value ctaxcodeid
     */
    @JsonProperty("ctaxcodeid")
    public void setCtaxcodeid(CodeInfoResponse value) {
      this.ctaxcodeid = value;
    }

    /** Wire field nchangestdrate. */
    @JsonProperty("nchangestdrate")
    private String nchangestdrate;

    /**
     * @return nchangestdrate
     */
    @JsonProperty("nchangestdrate")
    public String getNchangestdrate() {
      return nchangestdrate;
    }

    /**
     * @param value nchangestdrate
     */
    @JsonProperty("nchangestdrate")
    public void setNchangestdrate(String value) {
      this.nchangestdrate = value;
    }

    /** Wire field nitemdiscountrate. */
    @JsonProperty("nitemdiscountrate")
    private String nitemdiscountrate;

    /**
     * @return nitemdiscountrate
     */
    @JsonProperty("nitemdiscountrate")
    public String getNitemdiscountrate() {
      return nitemdiscountrate;
    }

    /**
     * @param value nitemdiscountrate
     */
    @JsonProperty("nitemdiscountrate")
    public void setNitemdiscountrate(String value) {
      this.nitemdiscountrate = value;
    }

    /** Wire field nassistnum. */
    @JsonProperty("nassistnum")
    private String nassistnum;

    /**
     * @return nassistnum
     */
    @JsonProperty("nassistnum")
    public String getNassistnum() {
      return nassistnum;
    }

    /**
     * @param value nassistnum
     */
    @JsonProperty("nassistnum")
    public void setNassistnum(String value) {
      this.nassistnum = value;
    }

    /** Wire field corpoid. */
    @JsonProperty("corpoid")
    private CodeInfoResponse corpoid;

    /**
     * @return corpoid
     */
    @JsonProperty("corpoid")
    public CodeInfoResponse getCorpoid() {
      return corpoid;
    }

    /**
     * @param value corpoid
     */
    @JsonProperty("corpoid")
    public void setCorpoid(CodeInfoResponse value) {
      this.corpoid = value;
    }

    /** Wire field vqtunitrate. */
    @JsonProperty("vqtunitrate")
    private String vqtunitrate;

    /**
     * @return vqtunitrate
     */
    @JsonProperty("vqtunitrate")
    public String getVqtunitrate() {
      return vqtunitrate;
    }

    /**
     * @param value vqtunitrate
     */
    @JsonProperty("vqtunitrate")
    public void setVqtunitrate(String value) {
      this.vqtunitrate = value;
    }

    /** Wire field cgeneralbid. */
    @JsonProperty("cgeneralbid")
    private String cgeneralbid;

    /**
     * @return cgeneralbid
     */
    @JsonProperty("cgeneralbid")
    public String getCgeneralbid() {
      return cgeneralbid;
    }

    /**
     * @param value cgeneralbid
     */
    @JsonProperty("cgeneralbid")
    public void setCgeneralbid(String value) {
      this.cgeneralbid = value;
    }

    /** Wire field nshouldnum. */
    @JsonProperty("nshouldnum")
    private String nshouldnum;

    /**
     * @return nshouldnum
     */
    @JsonProperty("nshouldnum")
    public String getNshouldnum() {
      return nshouldnum;
    }

    /**
     * @param value nshouldnum
     */
    @JsonProperty("nshouldnum")
    public void setNshouldnum(String value) {
      this.nshouldnum = value;
    }

    /** Wire field castunitid. */
    @JsonProperty("castunitid")
    private CodeInfoResponse castunitid;

    /**
     * @return castunitid
     */
    @JsonProperty("castunitid")
    public CodeInfoResponse getCastunitid() {
      return castunitid;
    }

    /**
     * @param value castunitid
     */
    @JsonProperty("castunitid")
    public void setCastunitid(CodeInfoResponse value) {
      this.castunitid = value;
    }

    /** Wire field borrowinflag. */
    @JsonProperty("borrowinflag")
    private String borrowinflag;

    /**
     * @return borrowinflag
     */
    @JsonProperty("borrowinflag")
    public String getBorrowinflag() {
      return borrowinflag;
    }

    /**
     * @param value borrowinflag
     */
    @JsonProperty("borrowinflag")
    public void setBorrowinflag(String value) {
      this.borrowinflag = value;
    }

    /** Wire field cunitid. */
    @JsonProperty("cunitid")
    private CodeInfoResponse cunitid;

    /**
     * @return cunitid
     */
    @JsonProperty("cunitid")
    public CodeInfoResponse getCunitid() {
      return cunitid;
    }

    /**
     * @param value cunitid
     */
    @JsonProperty("cunitid")
    public void setCunitid(CodeInfoResponse value) {
      this.cunitid = value;
    }

    /** Wire field cvendorid. */
    @JsonProperty("cvendorid")
    private CodeInfoResponse cvendorid;

    /**
     * @return cvendorid
     */
    @JsonProperty("cvendorid")
    public CodeInfoResponse getCvendorid() {
      return cvendorid;
    }

    /**
     * @param value cvendorid
     */
    @JsonProperty("cvendorid")
    public void setCvendorid(CodeInfoResponse value) {
      this.cvendorid = value;
    }

    /** Wire field bonroadflag. */
    @JsonProperty("bonroadflag")
    private String bonroadflag;

    /**
     * @return bonroadflag
     */
    @JsonProperty("bonroadflag")
    public String getBonroadflag() {
      return bonroadflag;
    }

    /**
     * @param value bonroadflag
     */
    @JsonProperty("bonroadflag")
    public void setBonroadflag(String value) {
      this.bonroadflag = value;
    }

    /** Wire field bsourcelargess. */
    @JsonProperty("bsourcelargess")
    private String bsourcelargess;

    /**
     * @return bsourcelargess
     */
    @JsonProperty("bsourcelargess")
    public String getBsourcelargess() {
      return bsourcelargess;
    }

    /**
     * @param value bsourcelargess
     */
    @JsonProperty("bsourcelargess")
    public void setBsourcelargess(String value) {
      this.bsourcelargess = value;
    }

    /** Wire field bassetcard. */
    @JsonProperty("bassetcard")
    private String bassetcard;

    /**
     * @return bassetcard
     */
    @JsonProperty("bassetcard")
    public String getBassetcard() {
      return bassetcard;
    }

    /**
     * @param value bassetcard
     */
    @JsonProperty("bassetcard")
    public void setBassetcard(String value) {
      this.bassetcard = value;
    }

    /** Wire field corigcurrencyid. */
    @JsonProperty("corigcurrencyid")
    private CodeInfoResponse corigcurrencyid;

    /**
     * @return corigcurrencyid
     */
    @JsonProperty("corigcurrencyid")
    public CodeInfoResponse getCorigcurrencyid() {
      return corigcurrencyid;
    }

    /**
     * @param value corigcurrencyid
     */
    @JsonProperty("corigcurrencyid")
    public void setCorigcurrencyid(CodeInfoResponse value) {
      this.corigcurrencyid = value;
    }

    /** Wire field flargess. */
    @JsonProperty("flargess")
    private String flargess;

    /**
     * @return flargess
     */
    @JsonProperty("flargess")
    public String getFlargess() {
      return flargess;
    }

    /**
     * @param value flargess
     */
    @JsonProperty("flargess")
    public void setFlargess(String value) {
      this.flargess = value;
    }

    /** Wire field cvendorvid. */
    @JsonProperty("cvendorvid")
    private CodeInfoResponse cvendorvid;

    /**
     * @return cvendorvid
     */
    @JsonProperty("cvendorvid")
    public CodeInfoResponse getCvendorvid() {
      return cvendorvid;
    }

    /**
     * @param value cvendorvid
     */
    @JsonProperty("cvendorvid")
    public void setCvendorvid(CodeInfoResponse value) {
      this.cvendorvid = value;
    }

    /** Wire field pk_group. */
    @JsonProperty("pk_group")
    private CodeInfoResponse pk_group;

    /**
     * @return pk_group
     */
    @JsonProperty("pk_group")
    public CodeInfoResponse getPk_group() {
      return pk_group;
    }

    /**
     * @param value pk_group
     */
    @JsonProperty("pk_group")
    public void setPk_group(CodeInfoResponse value) {
      this.pk_group = value;
    }

    /** Wire field creqstoorgvid. */
    @JsonProperty("creqstoorgvid")
    private CodeInfoResponse creqstoorgvid;

    /**
     * @return creqstoorgvid
     */
    @JsonProperty("creqstoorgvid")
    public CodeInfoResponse getCreqstoorgvid() {
      return creqstoorgvid;
    }

    /**
     * @param value creqstoorgvid
     */
    @JsonProperty("creqstoorgvid")
    public void setCreqstoorgvid(CodeInfoResponse value) {
      this.creqstoorgvid = value;
    }

    /** Wire field pk_org. */
    @JsonProperty("pk_org")
    private CodeInfoResponse pk_org;

    /**
     * @return pk_org
     */
    @JsonProperty("pk_org")
    public CodeInfoResponse getPk_org() {
      return pk_org;
    }

    /**
     * @param value pk_org
     */
    @JsonProperty("pk_org")
    public void setPk_org(CodeInfoResponse value) {
      this.pk_org = value;
    }

    /** Wire field nvolume. */
    @JsonProperty("nvolume")
    private String nvolume;

    /**
     * @return nvolume
     */
    @JsonProperty("nvolume")
    public String getNvolume() {
      return nvolume;
    }

    /**
     * @param value nvolume
     */
    @JsonProperty("nvolume")
    public void setNvolume(String value) {
      this.nvolume = value;
    }

    /** Wire field bopptaxflag. */
    @JsonProperty("bopptaxflag")
    private String bopptaxflag;

    /**
     * @return bopptaxflag
     */
    @JsonProperty("bopptaxflag")
    public String getBopptaxflag() {
      return bopptaxflag;
    }

    /**
     * @param value bopptaxflag
     */
    @JsonProperty("bopptaxflag")
    public void setBopptaxflag(String value) {
      this.bopptaxflag = value;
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

    /** Wire field cbodywarehouseid. */
    @JsonProperty("cbodywarehouseid")
    private CodeInfoResponse cbodywarehouseid;

    /**
     * @return cbodywarehouseid
     */
    @JsonProperty("cbodywarehouseid")
    public CodeInfoResponse getCbodywarehouseid() {
      return cbodywarehouseid;
    }

    /**
     * @param value cbodywarehouseid
     */
    @JsonProperty("cbodywarehouseid")
    public void setCbodywarehouseid(CodeInfoResponse value) {
      this.cbodywarehouseid = value;
    }

    /** Wire field cmaterialvid. */
    @JsonProperty("cmaterialvid")
    private CodeInfoResponse cmaterialvid;

    /**
     * @return cmaterialvid
     */
    @JsonProperty("cmaterialvid")
    public CodeInfoResponse getCmaterialvid() {
      return cmaterialvid;
    }

    /**
     * @param value cmaterialvid
     */
    @JsonProperty("cmaterialvid")
    public void setCmaterialvid(CodeInfoResponse value) {
      this.cmaterialvid = value;
    }

    /** Wire field pk_org_v. */
    @JsonProperty("pk_org_v")
    private CodeInfoResponse pk_org_v;

    /**
     * @return pk_org_v
     */
    @JsonProperty("pk_org_v")
    public CodeInfoResponse getPk_org_v() {
      return pk_org_v;
    }

    /**
     * @param value pk_org_v
     */
    @JsonProperty("pk_org_v")
    public void setPk_org_v(CodeInfoResponse value) {
      this.pk_org_v = value;
    }

    /** Wire field nweight. */
    @JsonProperty("nweight")
    private String nweight;

    /**
     * @return nweight
     */
    @JsonProperty("nweight")
    public String getNweight() {
      return nweight;
    }

    /**
     * @param value nweight
     */
    @JsonProperty("nweight")
    public void setNweight(String value) {
      this.nweight = value;
    }

    /** Wire field vchangerate. */
    @JsonProperty("vchangerate")
    private String vchangerate;

    /**
     * @return vchangerate
     */
    @JsonProperty("vchangerate")
    public String getVchangerate() {
      return vchangerate;
    }

    /**
     * @param value vchangerate
     */
    @JsonProperty("vchangerate")
    public void setVchangerate(String value) {
      this.vchangerate = value;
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

    /** Wire field cqtunitid. */
    @JsonProperty("cqtunitid")
    private CodeInfoResponse cqtunitid;

    /**
     * @return cqtunitid
     */
    @JsonProperty("cqtunitid")
    public CodeInfoResponse getCqtunitid() {
      return cqtunitid;
    }

    /**
     * @param value cqtunitid
     */
    @JsonProperty("cqtunitid")
    public void setCqtunitid(CodeInfoResponse value) {
      this.cqtunitid = value;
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

    /** Wire field cmaterialoid. */
    @JsonProperty("cmaterialoid")
    private CodeInfoResponse cmaterialoid;

    /**
     * @return cmaterialoid
     */
    @JsonProperty("cmaterialoid")
    public CodeInfoResponse getCmaterialoid() {
      return cmaterialoid;
    }

    /**
     * @param value cmaterialoid
     */
    @JsonProperty("cmaterialoid")
    public void setCmaterialoid(CodeInfoResponse value) {
      this.cmaterialoid = value;
    }

    /** Wire field creqstoorgoid. */
    @JsonProperty("creqstoorgoid")
    private CodeInfoResponse creqstoorgoid;

    /**
     * @return creqstoorgoid
     */
    @JsonProperty("creqstoorgoid")
    public CodeInfoResponse getCreqstoorgoid() {
      return creqstoorgoid;
    }

    /**
     * @param value creqstoorgoid
     */
    @JsonProperty("creqstoorgoid")
    public void setCreqstoorgoid(CodeInfoResponse value) {
      this.creqstoorgoid = value;
    }

    /** Wire field csourcebillhid. */
    @JsonProperty("csourcebillhid")
    private String csourcebillhid;

    /**
     * @return csourcebillhid
     */
    @JsonProperty("csourcebillhid")
    public String getCsourcebillhid() {
      return csourcebillhid;
    }

    /**
     * @param value csourcebillhid
     */
    @JsonProperty("csourcebillhid")
    public void setCsourcebillhid(String value) {
      this.csourcebillhid = value;
    }

    /** Wire field vnote. */
    @JsonProperty("vnote")
    private String vnote;

    /**
     * @return vnote
     */
    @JsonProperty("vnote")
    public String getVnote() {
      return vnote;
    }

    /**
     * @param value vnote
     */
    @JsonProperty("vnote")
    public void setVnote(String value) {
      this.vnote = value;
    }
  }
}
