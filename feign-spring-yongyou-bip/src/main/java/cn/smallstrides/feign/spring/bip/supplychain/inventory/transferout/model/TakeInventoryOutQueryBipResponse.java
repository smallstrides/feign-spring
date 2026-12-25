package cn.smallstrides.feign.spring.bip.supplychain.inventory.transferout.model;

import cn.smallstrides.feign.spring.bip.BipResponseMetadata;
import cn.smallstrides.feign.spring.bip.supplychain.model.CodeInfoResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for TakeInventoryOutQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TakeInventoryOutQueryBipResponse extends BipResponseMetadata {
  /** Wire field ic.TransOutHeadVO. */
  @JsonProperty("ic.TransOutHeadVO")
  private TransOutHeadVO transOutHeadVO;

  /**
   * @return ic.TransOutHeadVO
   */
  @JsonProperty("ic.TransOutHeadVO")
  public TransOutHeadVO getTransOutHeadVO() {
    return transOutHeadVO;
  }

  /**
   * @param value ic.TransOutHeadVO
   */
  @JsonProperty("ic.TransOutHeadVO")
  public void setTransOutHeadVO(TransOutHeadVO value) {
    this.transOutHeadVO = value;
  }

  /** Wire field ic.TransOutBodyVO. */
  @JsonProperty("ic.TransOutBodyVO")
  private List<TransOutBodyVO> transOutBodyVO;

  /**
   * @return ic.TransOutBodyVO
   */
  @JsonProperty("ic.TransOutBodyVO")
  public List<TransOutBodyVO> getTransOutBodyVO() {
    return transOutBodyVO;
  }

  /**
   * @param value ic.TransOutBodyVO
   */
  @JsonProperty("ic.TransOutBodyVO")
  public void setTransOutBodyVO(List<TransOutBodyVO> value) {
    this.transOutBodyVO = value;
  }

  /**
   * Wire model for TransOutHeadVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class TransOutHeadVO {
    /** Wire field trafficorgvid. */
    @JsonProperty("trafficorgvid")
    private CodeInfoResponse trafficorgvid;

    /**
     * @return trafficorgvid
     */
    @JsonProperty("trafficorgvid")
    public CodeInfoResponse getTrafficorgvid() {
      return trafficorgvid;
    }

    /**
     * @param value trafficorgvid
     */
    @JsonProperty("trafficorgvid")
    public void setTrafficorgvid(CodeInfoResponse value) {
      this.trafficorgvid = value;
    }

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

    /** Wire field cothercalbodyvid. */
    @JsonProperty("cothercalbodyvid")
    private CodeInfoResponse cothercalbodyvid;

    /**
     * @return cothercalbodyvid
     */
    @JsonProperty("cothercalbodyvid")
    public CodeInfoResponse getCothercalbodyvid() {
      return cothercalbodyvid;
    }

    /**
     * @param value cothercalbodyvid
     */
    @JsonProperty("cothercalbodyvid")
    public void setCothercalbodyvid(CodeInfoResponse value) {
      this.cothercalbodyvid = value;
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

    /** Wire field boutretflag. */
    @JsonProperty("boutretflag")
    private String boutretflag;

    /**
     * @return boutretflag
     */
    @JsonProperty("boutretflag")
    public String getBoutretflag() {
      return boutretflag;
    }

    /**
     * @param value boutretflag
     */
    @JsonProperty("boutretflag")
    public void setBoutretflag(String value) {
      this.boutretflag = value;
    }

    /** Wire field trafficorgoid. */
    @JsonProperty("trafficorgoid")
    private CodeInfoResponse trafficorgoid;

    /**
     * @return trafficorgoid
     */
    @JsonProperty("trafficorgoid")
    public CodeInfoResponse getTrafficorgoid() {
      return trafficorgoid;
    }

    /**
     * @param value trafficorgoid
     */
    @JsonProperty("trafficorgoid")
    public void setTrafficorgoid(CodeInfoResponse value) {
      this.trafficorgoid = value;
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

    /** Wire field approver. */
    @JsonProperty("approver")
    private CodeInfoResponse approver;

    /**
     * @return approver
     */
    @JsonProperty("approver")
    public CodeInfoResponse getApprover() {
      return approver;
    }

    /**
     * @param value approver
     */
    @JsonProperty("approver")
    public void setApprover(CodeInfoResponse value) {
      this.approver = value;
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

    /** Wire field cothercalbodyoid. */
    @JsonProperty("cothercalbodyoid")
    private CodeInfoResponse cothercalbodyoid;

    /**
     * @return cothercalbodyoid
     */
    @JsonProperty("cothercalbodyoid")
    public CodeInfoResponse getCothercalbodyoid() {
      return cothercalbodyoid;
    }

    /**
     * @param value cothercalbodyoid
     */
    @JsonProperty("cothercalbodyoid")
    public void setCothercalbodyoid(CodeInfoResponse value) {
      this.cothercalbodyoid = value;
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

    /** Wire field saga_frozen. */
    @JsonProperty("saga_frozen")
    private int saga_frozen;

    /**
     * @return saga_frozen
     */
    @JsonProperty("saga_frozen")
    public int getSaga_frozen() {
      return saga_frozen;
    }

    /**
     * @param value saga_frozen
     */
    @JsonProperty("saga_frozen")
    public void setSaga_frozen(int value) {
      this.saga_frozen = value;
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

    /** Wire field modifier. */
    @JsonProperty("modifier")
    private CodeInfoResponse modifier;

    /**
     * @return modifier
     */
    @JsonProperty("modifier")
    public CodeInfoResponse getModifier() {
      return modifier;
    }

    /**
     * @param value modifier
     */
    @JsonProperty("modifier")
    public void setModifier(CodeInfoResponse value) {
      this.modifier = value;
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

    /** Wire field bdirecttranflag. */
    @JsonProperty("bdirecttranflag")
    private String bdirecttranflag;

    /**
     * @return bdirecttranflag
     */
    @JsonProperty("bdirecttranflag")
    public String getBdirecttranflag() {
      return bdirecttranflag;
    }

    /**
     * @param value bdirecttranflag
     */
    @JsonProperty("bdirecttranflag")
    public void setBdirecttranflag(String value) {
      this.bdirecttranflag = value;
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

    /** Wire field fmodetype. */
    @JsonProperty("fmodetype")
    private int fmodetype;

    /**
     * @return fmodetype
     */
    @JsonProperty("fmodetype")
    public int getFmodetype() {
      return fmodetype;
    }

    /**
     * @param value fmodetype
     */
    @JsonProperty("fmodetype")
    public void setFmodetype(int value) {
      this.fmodetype = value;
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

    /** Wire field saga_status. */
    @JsonProperty("saga_status")
    private int saga_status;

    /**
     * @return saga_status
     */
    @JsonProperty("saga_status")
    public int getSaga_status() {
      return saga_status;
    }

    /**
     * @param value saga_status
     */
    @JsonProperty("saga_status")
    public void setSaga_status(int value) {
      this.saga_status = value;
    }

    /** Wire field cotherwhid. */
    @JsonProperty("cotherwhid")
    private CodeInfoResponse cotherwhid;

    /**
     * @return cotherwhid
     */
    @JsonProperty("cotherwhid")
    public CodeInfoResponse getCotherwhid() {
      return cotherwhid;
    }

    /**
     * @param value cotherwhid
     */
    @JsonProperty("cotherwhid")
    public void setCotherwhid(CodeInfoResponse value) {
      this.cotherwhid = value;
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

    /** Wire field modifiedtime. */
    @JsonProperty("modifiedtime")
    private String modifiedtime;

    /**
     * @return modifiedtime
     */
    @JsonProperty("modifiedtime")
    public String getModifiedtime() {
      return modifiedtime;
    }

    /**
     * @param value modifiedtime
     */
    @JsonProperty("modifiedtime")
    public void setModifiedtime(String value) {
      this.modifiedtime = value;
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
    private int iprintcount;

    /**
     * @return iprintcount
     */
    @JsonProperty("iprintcount")
    public int getIprintcount() {
      return iprintcount;
    }

    /**
     * @param value iprintcount
     */
    @JsonProperty("iprintcount")
    public void setIprintcount(int value) {
      this.iprintcount = value;
    }

    /** Wire field taudittime. */
    @JsonProperty("taudittime")
    private String taudittime;

    /**
     * @return taudittime
     */
    @JsonProperty("taudittime")
    public String getTaudittime() {
      return taudittime;
    }

    /**
     * @param value taudittime
     */
    @JsonProperty("taudittime")
    public void setTaudittime(String value) {
      this.taudittime = value;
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

  /**
   * Wire model for TransOutBodyVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class TransOutBodyVO {
    /** Wire field dproducedate. */
    @JsonProperty("dproducedate")
    private String dproducedate;

    /**
     * @return dproducedate
     */
    @JsonProperty("dproducedate")
    public String getDproducedate() {
      return dproducedate;
    }

    /**
     * @param value dproducedate
     */
    @JsonProperty("dproducedate")
    public void setDproducedate(String value) {
      this.dproducedate = value;
    }

    /** Wire field ntranoutnum. */
    @JsonProperty("ntranoutnum")
    private String ntranoutnum;

    /**
     * @return ntranoutnum
     */
    @JsonProperty("ntranoutnum")
    public String getNtranoutnum() {
      return ntranoutnum;
    }

    /**
     * @param value ntranoutnum
     */
    @JsonProperty("ntranoutnum")
    public void setNtranoutnum(String value) {
      this.ntranoutnum = value;
    }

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

    /** Wire field csourcetranstype. */
    @JsonProperty("csourcetranstype")
    private String csourcetranstype;

    /**
     * @return csourcetranstype
     */
    @JsonProperty("csourcetranstype")
    public String getCsourcetranstype() {
      return csourcetranstype;
    }

    /**
     * @param value csourcetranstype
     */
    @JsonProperty("csourcetranstype")
    public void setCsourcetranstype(String value) {
      this.csourcetranstype = value;
    }

    /** Wire field csourcetype. */
    @JsonProperty("csourcetype")
    private String csourcetype;

    /**
     * @return csourcetype
     */
    @JsonProperty("csourcetype")
    public String getCsourcetype() {
      return csourcetype;
    }

    /**
     * @param value csourcetype
     */
    @JsonProperty("csourcetype")
    public void setCsourcetype(String value) {
      this.csourcetype = value;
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

    /** Wire field vsourcerowno. */
    @JsonProperty("vsourcerowno")
    private String vsourcerowno;

    /**
     * @return vsourcerowno
     */
    @JsonProperty("vsourcerowno")
    public String getVsourcerowno() {
      return vsourcerowno;
    }

    /**
     * @param value vsourcerowno
     */
    @JsonProperty("vsourcerowno")
    public void setVsourcerowno(String value) {
      this.vsourcerowno = value;
    }

    /** Wire field creceivepointid. */
    @JsonProperty("creceivepointid")
    private CodeInfoResponse creceivepointid;

    /**
     * @return creceivepointid
     */
    @JsonProperty("creceivepointid")
    public CodeInfoResponse getCreceivepointid() {
      return creceivepointid;
    }

    /**
     * @param value creceivepointid
     */
    @JsonProperty("creceivepointid")
    public void setCreceivepointid(CodeInfoResponse value) {
      this.creceivepointid = value;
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

    /** Wire field ncostmny. */
    @JsonProperty("ncostmny")
    private String ncostmny;

    /**
     * @return ncostmny
     */
    @JsonProperty("ncostmny")
    public String getNcostmny() {
      return ncostmny;
    }

    /**
     * @param value ncostmny
     */
    @JsonProperty("ncostmny")
    public void setNcostmny(String value) {
      this.ncostmny = value;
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

    /** Wire field cfirsttype. */
    @JsonProperty("cfirsttype")
    private String cfirsttype;

    /**
     * @return cfirsttype
     */
    @JsonProperty("cfirsttype")
    public String getCfirsttype() {
      return cfirsttype;
    }

    /**
     * @param value cfirsttype
     */
    @JsonProperty("cfirsttype")
    public void setCfirsttype(String value) {
      this.cfirsttype = value;
    }

    /** Wire field ncostprice. */
    @JsonProperty("ncostprice")
    private String ncostprice;

    /**
     * @return ncostprice
     */
    @JsonProperty("ncostprice")
    public String getNcostprice() {
      return ncostprice;
    }

    /**
     * @param value ncostprice
     */
    @JsonProperty("ncostprice")
    public void setNcostprice(String value) {
      this.ncostprice = value;
    }

    /** Wire field vsourcebillcode. */
    @JsonProperty("vsourcebillcode")
    private String vsourcebillcode;

    /**
     * @return vsourcebillcode
     */
    @JsonProperty("vsourcebillcode")
    public String getVsourcebillcode() {
      return vsourcebillcode;
    }

    /**
     * @param value vsourcebillcode
     */
    @JsonProperty("vsourcebillcode")
    public void setVsourcebillcode(String value) {
      this.vsourcebillcode = value;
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

    /** Wire field dfirstbilldate. */
    @JsonProperty("dfirstbilldate")
    private String dfirstbilldate;

    /**
     * @return dfirstbilldate
     */
    @JsonProperty("dfirstbilldate")
    public String getDfirstbilldate() {
      return dfirstbilldate;
    }

    /**
     * @param value dfirstbilldate
     */
    @JsonProperty("dfirstbilldate")
    public void setDfirstbilldate(String value) {
      this.dfirstbilldate = value;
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

    /** Wire field btranendflag. */
    @JsonProperty("btranendflag")
    private String btranendflag;

    /**
     * @return btranendflag
     */
    @JsonProperty("btranendflag")
    public String getBtranendflag() {
      return btranendflag;
    }

    /**
     * @param value btranendflag
     */
    @JsonProperty("btranendflag")
    public void setBtranendflag(String value) {
      this.btranendflag = value;
    }

    /** Wire field pk_batchcode. */
    @JsonProperty("pk_batchcode")
    private String pk_batchcode;

    /**
     * @return pk_batchcode
     */
    @JsonProperty("pk_batchcode")
    public String getPk_batchcode() {
      return pk_batchcode;
    }

    /**
     * @param value pk_batchcode
     */
    @JsonProperty("pk_batchcode")
    public void setPk_batchcode(String value) {
      this.pk_batchcode = value;
    }

    /** Wire field dplanoutdate. */
    @JsonProperty("dplanoutdate")
    private String dplanoutdate;

    /**
     * @return dplanoutdate
     */
    @JsonProperty("dplanoutdate")
    public String getDplanoutdate() {
      return dplanoutdate;
    }

    /**
     * @param value dplanoutdate
     */
    @JsonProperty("dplanoutdate")
    public void setDplanoutdate(String value) {
      this.dplanoutdate = value;
    }

    /** Wire field cfirstbillbid. */
    @JsonProperty("cfirstbillbid")
    private String cfirstbillbid;

    /**
     * @return cfirstbillbid
     */
    @JsonProperty("cfirstbillbid")
    public String getCfirstbillbid() {
      return cfirstbillbid;
    }

    /**
     * @param value cfirstbillbid
     */
    @JsonProperty("cfirstbillbid")
    public void setCfirstbillbid(String value) {
      this.cfirstbillbid = value;
    }

    /** Wire field dplanarrivedate. */
    @JsonProperty("dplanarrivedate")
    private String dplanarrivedate;

    /**
     * @return dplanarrivedate
     */
    @JsonProperty("dplanarrivedate")
    public String getDplanarrivedate() {
      return dplanarrivedate;
    }

    /**
     * @param value dplanarrivedate
     */
    @JsonProperty("dplanarrivedate")
    public void setDplanarrivedate(String value) {
      this.dplanarrivedate = value;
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

    /** Wire field csourcebillbid. */
    @JsonProperty("csourcebillbid")
    private String csourcebillbid;

    /**
     * @return csourcebillbid
     */
    @JsonProperty("csourcebillbid")
    public String getCsourcebillbid() {
      return csourcebillbid;
    }

    /**
     * @param value csourcebillbid
     */
    @JsonProperty("csourcebillbid")
    public void setCsourcebillbid(String value) {
      this.csourcebillbid = value;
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

    /** Wire field vfirstbillcode. */
    @JsonProperty("vfirstbillcode")
    private String vfirstbillcode;

    /**
     * @return vfirstbillcode
     */
    @JsonProperty("vfirstbillcode")
    public String getVfirstbillcode() {
      return vfirstbillcode;
    }

    /**
     * @param value vfirstbillcode
     */
    @JsonProperty("vfirstbillcode")
    public void setVfirstbillcode(String value) {
      this.vfirstbillcode = value;
    }

    /** Wire field cfirstbillhid. */
    @JsonProperty("cfirstbillhid")
    private String cfirstbillhid;

    /**
     * @return cfirstbillhid
     */
    @JsonProperty("cfirstbillhid")
    public String getCfirstbillhid() {
      return cfirstbillhid;
    }

    /**
     * @param value cfirstbillhid
     */
    @JsonProperty("cfirstbillhid")
    public void setCfirstbillhid(String value) {
      this.cfirstbillhid = value;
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

    /** Wire field dvalidate. */
    @JsonProperty("dvalidate")
    private String dvalidate;

    /**
     * @return dvalidate
     */
    @JsonProperty("dvalidate")
    public String getDvalidate() {
      return dvalidate;
    }

    /**
     * @param value dvalidate
     */
    @JsonProperty("dvalidate")
    public void setDvalidate(String value) {
      this.dvalidate = value;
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

    /** Wire field cfirsttranstype. */
    @JsonProperty("cfirsttranstype")
    private String cfirsttranstype;

    /**
     * @return cfirsttranstype
     */
    @JsonProperty("cfirsttranstype")
    public String getCfirsttranstype() {
      return cfirsttranstype;
    }

    /**
     * @param value cfirsttranstype
     */
    @JsonProperty("cfirsttranstype")
    public void setCfirsttranstype(String value) {
      this.cfirsttranstype = value;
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

    /** Wire field csrcmaterialvid. */
    @JsonProperty("csrcmaterialvid")
    private CodeInfoResponse csrcmaterialvid;

    /**
     * @return csrcmaterialvid
     */
    @JsonProperty("csrcmaterialvid")
    public CodeInfoResponse getCsrcmaterialvid() {
      return csrcmaterialvid;
    }

    /**
     * @param value csrcmaterialvid
     */
    @JsonProperty("csrcmaterialvid")
    public void setCsrcmaterialvid(CodeInfoResponse value) {
      this.csrcmaterialvid = value;
    }

    /** Wire field coutcalbodyoid. */
    @JsonProperty("coutcalbodyoid")
    private CodeInfoResponse coutcalbodyoid;

    /**
     * @return coutcalbodyoid
     */
    @JsonProperty("coutcalbodyoid")
    public CodeInfoResponse getCoutcalbodyoid() {
      return coutcalbodyoid;
    }

    /**
     * @param value coutcalbodyoid
     */
    @JsonProperty("coutcalbodyoid")
    public void setCoutcalbodyoid(CodeInfoResponse value) {
      this.coutcalbodyoid = value;
    }

    /** Wire field ddeliverdate. */
    @JsonProperty("ddeliverdate")
    private String ddeliverdate;

    /**
     * @return ddeliverdate
     */
    @JsonProperty("ddeliverdate")
    public String getDdeliverdate() {
      return ddeliverdate;
    }

    /**
     * @param value ddeliverdate
     */
    @JsonProperty("ddeliverdate")
    public void setDdeliverdate(String value) {
      this.ddeliverdate = value;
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

    /** Wire field vfirstrowno. */
    @JsonProperty("vfirstrowno")
    private String vfirstrowno;

    /**
     * @return vfirstrowno
     */
    @JsonProperty("vfirstrowno")
    public String getVfirstrowno() {
      return vfirstrowno;
    }

    /**
     * @param value vfirstrowno
     */
    @JsonProperty("vfirstrowno")
    public void setVfirstrowno(String value) {
      this.vfirstrowno = value;
    }

    /** Wire field creceiveareaid. */
    @JsonProperty("creceiveareaid")
    private CodeInfoResponse creceiveareaid;

    /**
     * @return creceiveareaid
     */
    @JsonProperty("creceiveareaid")
    public CodeInfoResponse getCreceiveareaid() {
      return creceiveareaid;
    }

    /**
     * @param value creceiveareaid
     */
    @JsonProperty("creceiveareaid")
    public void setCreceiveareaid(CodeInfoResponse value) {
      this.creceiveareaid = value;
    }

    /** Wire field csrcmaterialoid. */
    @JsonProperty("csrcmaterialoid")
    private CodeInfoResponse csrcmaterialoid;

    /**
     * @return csrcmaterialoid
     */
    @JsonProperty("csrcmaterialoid")
    public CodeInfoResponse getCsrcmaterialoid() {
      return csrcmaterialoid;
    }

    /**
     * @param value csrcmaterialoid
     */
    @JsonProperty("csrcmaterialoid")
    public void setCsrcmaterialoid(CodeInfoResponse value) {
      this.csrcmaterialoid = value;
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

    /** Wire field coutcalbodyvid. */
    @JsonProperty("coutcalbodyvid")
    private CodeInfoResponse coutcalbodyvid;

    /**
     * @return coutcalbodyvid
     */
    @JsonProperty("coutcalbodyvid")
    public CodeInfoResponse getCoutcalbodyvid() {
      return coutcalbodyvid;
    }

    /**
     * @param value coutcalbodyvid
     */
    @JsonProperty("coutcalbodyvid")
    public void setCoutcalbodyvid(CodeInfoResponse value) {
      this.coutcalbodyvid = value;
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

    /** Wire field vbatchcode. */
    @JsonProperty("vbatchcode")
    private String vbatchcode;

    /**
     * @return vbatchcode
     */
    @JsonProperty("vbatchcode")
    public String getVbatchcode() {
      return vbatchcode;
    }

    /**
     * @param value vbatchcode
     */
    @JsonProperty("vbatchcode")
    public void setVbatchcode(String value) {
      this.vbatchcode = value;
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
  }
}
