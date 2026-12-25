package cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model;

import cn.smallstrides.feign.spring.bip.BipResponseMetadata;
import cn.smallstrides.feign.spring.bip.supplychain.model.CodeInfoResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import java.util.Map;

/**
 * Wire model for TakeoutStorageOtherQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TakeoutStorageOtherQueryBipResponse extends BipResponseMetadata {
  /** Wire field ic.GeneralOutHeadVO. */
  @JsonProperty("ic.GeneralOutHeadVO")
  private GeneralOutHeadVO generalOutHeadVO;

  /**
   * @return ic.GeneralOutHeadVO
   */
  @JsonProperty("ic.GeneralOutHeadVO")
  public GeneralOutHeadVO getGeneralOutHeadVO() {
    return generalOutHeadVO;
  }

  /**
   * @param value ic.GeneralOutHeadVO
   */
  @JsonProperty("ic.GeneralOutHeadVO")
  public void setGeneralOutHeadVO(GeneralOutHeadVO value) {
    this.generalOutHeadVO = value;
  }

  /** Wire field ic.GeneralOutBodyVO. */
  @JsonProperty("ic.GeneralOutBodyVO")
  private List<GeneralOutBodyVO> generalOutBodyVOList;

  /**
   * @return ic.GeneralOutBodyVO
   */
  @JsonProperty("ic.GeneralOutBodyVO")
  public List<GeneralOutBodyVO> getGeneralOutBodyVOList() {
    return generalOutBodyVOList;
  }

  /**
   * @param value ic.GeneralOutBodyVO
   */
  @JsonProperty("ic.GeneralOutBodyVO")
  public void setGeneralOutBodyVOList(List<GeneralOutBodyVO> value) {
    this.generalOutBodyVOList = value;
  }

  /** Wire field expendParametersByYulian001. */
  @JsonProperty("expendParametersByYulian001")
  private Map<String, JsonNode> expendParametersByYulian001;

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
   * Wire model for GeneralOutHeadVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class GeneralOutHeadVO {
    /** Wire field pk_group. */
    @JsonProperty("pk_group")
    private CodeInfoResponse pkGroup;

    /**
     * @return pk_group
     */
    @JsonProperty("pk_group")
    public CodeInfoResponse getPkGroup() {
      return pkGroup;
    }

    /**
     * @param value pk_group
     */
    @JsonProperty("pk_group")
    public void setPkGroup(CodeInfoResponse value) {
      this.pkGroup = value;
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
    private CodeInfoResponse pkOrg;

    /**
     * @return pk_org
     */
    @JsonProperty("pk_org")
    public CodeInfoResponse getPkOrg() {
      return pkOrg;
    }

    /**
     * @param value pk_org
     */
    @JsonProperty("pk_org")
    public void setPkOrg(CodeInfoResponse value) {
      this.pkOrg = value;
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

    /** Wire field pk_org_v. */
    @JsonProperty("pk_org_v")
    private CodeInfoResponse pkOrgV;

    /**
     * @return pk_org_v
     */
    @JsonProperty("pk_org_v")
    public CodeInfoResponse getPkOrgV() {
      return pkOrgV;
    }

    /**
     * @param value pk_org_v
     */
    @JsonProperty("pk_org_v")
    public void setPkOrgV(CodeInfoResponse value) {
      this.pkOrgV = value;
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

    /** Wire field vdef1. */
    @JsonProperty("vdef1")
    private String vdef1;

    /**
     * @return vdef1
     */
    @JsonProperty("vdef1")
    public String getVdef1() {
      return vdef1;
    }

    /**
     * @param value vdef1
     */
    @JsonProperty("vdef1")
    public void setVdef1(String value) {
      this.vdef1 = value;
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
  }

  /**
   * Wire model for GeneralOutBodyVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class GeneralOutBodyVO {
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

    /** Wire field vnotebody. */
    @JsonProperty("vnotebody")
    private String vnotebody;

    /**
     * @return vnotebody
     */
    @JsonProperty("vnotebody")
    public String getVnotebody() {
      return vnotebody;
    }

    /**
     * @param value vnotebody
     */
    @JsonProperty("vnotebody")
    public void setVnotebody(String value) {
      this.vnotebody = value;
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

    /** Wire field pk_group. */
    @JsonProperty("pk_group")
    private CodeInfoResponse pkGroup;

    /**
     * @return pk_group
     */
    @JsonProperty("pk_group")
    public CodeInfoResponse getPkGroup() {
      return pkGroup;
    }

    /**
     * @param value pk_group
     */
    @JsonProperty("pk_group")
    public void setPkGroup(CodeInfoResponse value) {
      this.pkGroup = value;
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
    private CodeInfoResponse pkOrg;

    /**
     * @return pk_org
     */
    @JsonProperty("pk_org")
    public CodeInfoResponse getPkOrg() {
      return pkOrg;
    }

    /**
     * @param value pk_org
     */
    @JsonProperty("pk_org")
    public void setPkOrg(CodeInfoResponse value) {
      this.pkOrg = value;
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
    private CodeInfoResponse pkOrgV;

    /**
     * @return pk_org_v
     */
    @JsonProperty("pk_org_v")
    public CodeInfoResponse getPkOrgV() {
      return pkOrgV;
    }

    /**
     * @param value pk_org_v
     */
    @JsonProperty("pk_org_v")
    public void setPkOrgV(CodeInfoResponse value) {
      this.pkOrgV = value;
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

    /** Wire field vbdef6. */
    @JsonProperty("vbdef6")
    private String vbdef6;

    /**
     * @return vbdef6
     */
    @JsonProperty("vbdef6")
    public String getVbdef6() {
      return vbdef6;
    }

    /**
     * @param value vbdef6
     */
    @JsonProperty("vbdef6")
    public void setVbdef6(String value) {
      this.vbdef6 = value;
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
