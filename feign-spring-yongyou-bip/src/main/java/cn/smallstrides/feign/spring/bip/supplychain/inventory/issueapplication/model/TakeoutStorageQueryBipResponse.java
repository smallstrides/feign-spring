package cn.smallstrides.feign.spring.bip.supplychain.inventory.issueapplication.model;

import cn.smallstrides.feign.spring.bip.BipResponseMetadata;
import cn.smallstrides.feign.spring.bip.supplychain.model.CodeInfoResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * Wire model for TakeoutStorageQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TakeoutStorageQueryBipResponse extends BipResponseMetadata {
  /** Wire field ic.SapplyBillHeadVO. */
  @JsonProperty("ic.SapplyBillHeadVO")
  private SapplyBillHeadVO icSapplyBillHeadVO;

  /**
   * @return ic.SapplyBillHeadVO
   */
  @JsonProperty("ic.SapplyBillHeadVO")
  public SapplyBillHeadVO getIcSapplyBillHeadVO() {
    return icSapplyBillHeadVO;
  }

  /**
   * @param value ic.SapplyBillHeadVO
   */
  @JsonProperty("ic.SapplyBillHeadVO")
  public void setIcSapplyBillHeadVO(SapplyBillHeadVO value) {
    this.icSapplyBillHeadVO = value;
  }

  /** Wire field ic.SapplyBillBodyVO. */
  @JsonProperty("ic.SapplyBillBodyVO")
  private List<SapplyBillBodyVO> icSapplyBillBodyVO;

  /**
   * @return ic.SapplyBillBodyVO
   */
  @JsonProperty("ic.SapplyBillBodyVO")
  public List<SapplyBillBodyVO> getIcSapplyBillBodyVO() {
    return icSapplyBillBodyVO;
  }

  /**
   * @param value ic.SapplyBillBodyVO
   */
  @JsonProperty("ic.SapplyBillBodyVO")
  public void setIcSapplyBillBodyVO(List<SapplyBillBodyVO> value) {
    this.icSapplyBillBodyVO = value;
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
   * Wire model for SapplyBillHeadVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class SapplyBillHeadVO {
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

    /** Wire field cbizid. */
    @JsonProperty("cbizid")
    private CodeInfoResponse cbizid;

    /**
     * @return cbizid
     */
    @JsonProperty("cbizid")
    public CodeInfoResponse getCbizid() {
      return cbizid;
    }

    /**
     * @param value cbizid
     */
    @JsonProperty("cbizid")
    public void setCbizid(CodeInfoResponse value) {
      this.cbizid = value;
    }

    /** Wire field cconstructvendorid. */
    @JsonProperty("cconstructvendorid")
    private String cconstructvendorid;

    /**
     * @return cconstructvendorid
     */
    @JsonProperty("cconstructvendorid")
    public String getCconstructvendorid() {
      return cconstructvendorid;
    }

    /**
     * @param value cconstructvendorid
     */
    @JsonProperty("cconstructvendorid")
    public void setCconstructvendorid(String value) {
      this.cconstructvendorid = value;
    }

    /** Wire field ccustomerid. */
    @JsonProperty("ccustomerid")
    private String ccustomerid;

    /**
     * @return ccustomerid
     */
    @JsonProperty("ccustomerid")
    public String getCcustomerid() {
      return ccustomerid;
    }

    /**
     * @param value ccustomerid
     */
    @JsonProperty("ccustomerid")
    public void setCcustomerid(String value) {
      this.ccustomerid = value;
    }

    /** Wire field cdptid. */
    @JsonProperty("cdptid")
    private CodeInfoResponse cdptid;

    /**
     * @return cdptid
     */
    @JsonProperty("cdptid")
    public CodeInfoResponse getCdptid() {
      return cdptid;
    }

    /**
     * @param value cdptid
     */
    @JsonProperty("cdptid")
    public void setCdptid(CodeInfoResponse value) {
      this.cdptid = value;
    }

    /** Wire field cdptvid. */
    @JsonProperty("cdptvid")
    private CodeInfoResponse cdptvid;

    /**
     * @return cdptvid
     */
    @JsonProperty("cdptvid")
    public CodeInfoResponse getCdptvid() {
      return cdptvid;
    }

    /**
     * @param value cdptvid
     */
    @JsonProperty("cdptvid")
    public void setCdptvid(CodeInfoResponse value) {
      this.cdptvid = value;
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

    /** Wire field cissueorg. */
    @JsonProperty("cissueorg")
    private CodeInfoResponse cissueorg;

    /**
     * @return cissueorg
     */
    @JsonProperty("cissueorg")
    public CodeInfoResponse getCissueorg() {
      return cissueorg;
    }

    /**
     * @param value cissueorg
     */
    @JsonProperty("cissueorg")
    public void setCissueorg(CodeInfoResponse value) {
      this.cissueorg = value;
    }

    /** Wire field cissueorg_v. */
    @JsonProperty("cissueorg_v")
    private CodeInfoResponse cissueorg_v;

    /**
     * @return cissueorg_v
     */
    @JsonProperty("cissueorg_v")
    public CodeInfoResponse getCissueorg_v() {
      return cissueorg_v;
    }

    /**
     * @param value cissueorg_v
     */
    @JsonProperty("cissueorg_v")
    public void setCissueorg_v(CodeInfoResponse value) {
      this.cissueorg_v = value;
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

    /** Wire field iprintcount. */
    @JsonProperty("iprintcount")
    private Integer iprintcount;

    /**
     * @return iprintcount
     */
    @JsonProperty("iprintcount")
    public Integer getIprintcount() {
      return iprintcount;
    }

    /**
     * @param value iprintcount
     */
    @JsonProperty("iprintcount")
    public void setIprintcount(Integer value) {
      this.iprintcount = value;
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
    private BigDecimal ntotalnum;

    /**
     * @return ntotalnum
     */
    @JsonProperty("ntotalnum")
    public BigDecimal getNtotalnum() {
      return ntotalnum;
    }

    /**
     * @param value ntotalnum
     */
    @JsonProperty("ntotalnum")
    public void setNtotalnum(BigDecimal value) {
      this.ntotalnum = value;
    }

    /** Wire field ntotalpiece. */
    @JsonProperty("ntotalpiece")
    private BigDecimal ntotalpiece;

    /**
     * @return ntotalpiece
     */
    @JsonProperty("ntotalpiece")
    public BigDecimal getNtotalpiece() {
      return ntotalpiece;
    }

    /**
     * @param value ntotalpiece
     */
    @JsonProperty("ntotalpiece")
    public void setNtotalpiece(BigDecimal value) {
      this.ntotalpiece = value;
    }

    /** Wire field ntotalvolume. */
    @JsonProperty("ntotalvolume")
    private BigDecimal ntotalvolume;

    /**
     * @return ntotalvolume
     */
    @JsonProperty("ntotalvolume")
    public BigDecimal getNtotalvolume() {
      return ntotalvolume;
    }

    /**
     * @param value ntotalvolume
     */
    @JsonProperty("ntotalvolume")
    public void setNtotalvolume(BigDecimal value) {
      this.ntotalvolume = value;
    }

    /** Wire field ntotalweight. */
    @JsonProperty("ntotalweight")
    private BigDecimal ntotalweight;

    /**
     * @return ntotalweight
     */
    @JsonProperty("ntotalweight")
    public BigDecimal getNtotalweight() {
      return ntotalweight;
    }

    /**
     * @param value ntotalweight
     */
    @JsonProperty("ntotalweight")
    public void setNtotalweight(BigDecimal value) {
      this.ntotalweight = value;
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

    /** Wire field vdef10. */
    @JsonProperty("vdef10")
    private String vdef10;

    /**
     * @return vdef10
     */
    @JsonProperty("vdef10")
    public String getVdef10() {
      return vdef10;
    }

    /**
     * @param value vdef10
     */
    @JsonProperty("vdef10")
    public void setVdef10(String value) {
      this.vdef10 = value;
    }

    /** Wire field vdef11. */
    @JsonProperty("vdef11")
    private String vdef11;

    /**
     * @return vdef11
     */
    @JsonProperty("vdef11")
    public String getVdef11() {
      return vdef11;
    }

    /**
     * @param value vdef11
     */
    @JsonProperty("vdef11")
    public void setVdef11(String value) {
      this.vdef11 = value;
    }

    /** Wire field vdef12. */
    @JsonProperty("vdef12")
    private String vdef12;

    /**
     * @return vdef12
     */
    @JsonProperty("vdef12")
    public String getVdef12() {
      return vdef12;
    }

    /**
     * @param value vdef12
     */
    @JsonProperty("vdef12")
    public void setVdef12(String value) {
      this.vdef12 = value;
    }

    /** Wire field vdef13. */
    @JsonProperty("vdef13")
    private String vdef13;

    /**
     * @return vdef13
     */
    @JsonProperty("vdef13")
    public String getVdef13() {
      return vdef13;
    }

    /**
     * @param value vdef13
     */
    @JsonProperty("vdef13")
    public void setVdef13(String value) {
      this.vdef13 = value;
    }

    /** Wire field vdef14. */
    @JsonProperty("vdef14")
    private String vdef14;

    /**
     * @return vdef14
     */
    @JsonProperty("vdef14")
    public String getVdef14() {
      return vdef14;
    }

    /**
     * @param value vdef14
     */
    @JsonProperty("vdef14")
    public void setVdef14(String value) {
      this.vdef14 = value;
    }

    /** Wire field vdef15. */
    @JsonProperty("vdef15")
    private String vdef15;

    /**
     * @return vdef15
     */
    @JsonProperty("vdef15")
    public String getVdef15() {
      return vdef15;
    }

    /**
     * @param value vdef15
     */
    @JsonProperty("vdef15")
    public void setVdef15(String value) {
      this.vdef15 = value;
    }

    /** Wire field vdef16. */
    @JsonProperty("vdef16")
    private String vdef16;

    /**
     * @return vdef16
     */
    @JsonProperty("vdef16")
    public String getVdef16() {
      return vdef16;
    }

    /**
     * @param value vdef16
     */
    @JsonProperty("vdef16")
    public void setVdef16(String value) {
      this.vdef16 = value;
    }

    /** Wire field vdef17. */
    @JsonProperty("vdef17")
    private String vdef17;

    /**
     * @return vdef17
     */
    @JsonProperty("vdef17")
    public String getVdef17() {
      return vdef17;
    }

    /**
     * @param value vdef17
     */
    @JsonProperty("vdef17")
    public void setVdef17(String value) {
      this.vdef17 = value;
    }

    /** Wire field vdef18. */
    @JsonProperty("vdef18")
    private String vdef18;

    /**
     * @return vdef18
     */
    @JsonProperty("vdef18")
    public String getVdef18() {
      return vdef18;
    }

    /**
     * @param value vdef18
     */
    @JsonProperty("vdef18")
    public void setVdef18(String value) {
      this.vdef18 = value;
    }

    /** Wire field vdef19. */
    @JsonProperty("vdef19")
    private String vdef19;

    /**
     * @return vdef19
     */
    @JsonProperty("vdef19")
    public String getVdef19() {
      return vdef19;
    }

    /**
     * @param value vdef19
     */
    @JsonProperty("vdef19")
    public void setVdef19(String value) {
      this.vdef19 = value;
    }

    /** Wire field vdef2. */
    @JsonProperty("vdef2")
    private CodeInfoResponse vdef2;

    /**
     * @return vdef2
     */
    @JsonProperty("vdef2")
    public CodeInfoResponse getVdef2() {
      return vdef2;
    }

    /**
     * @param value vdef2
     */
    @JsonProperty("vdef2")
    public void setVdef2(CodeInfoResponse value) {
      this.vdef2 = value;
    }

    /** Wire field vdef20. */
    @JsonProperty("vdef20")
    private String vdef20;

    /**
     * @return vdef20
     */
    @JsonProperty("vdef20")
    public String getVdef20() {
      return vdef20;
    }

    /**
     * @param value vdef20
     */
    @JsonProperty("vdef20")
    public void setVdef20(String value) {
      this.vdef20 = value;
    }

    /** Wire field vdef3. */
    @JsonProperty("vdef3")
    private String vdef3;

    /**
     * @return vdef3
     */
    @JsonProperty("vdef3")
    public String getVdef3() {
      return vdef3;
    }

    /**
     * @param value vdef3
     */
    @JsonProperty("vdef3")
    public void setVdef3(String value) {
      this.vdef3 = value;
    }

    /** Wire field vdef4. */
    @JsonProperty("vdef4")
    private String vdef4;

    /**
     * @return vdef4
     */
    @JsonProperty("vdef4")
    public String getVdef4() {
      return vdef4;
    }

    /**
     * @param value vdef4
     */
    @JsonProperty("vdef4")
    public void setVdef4(String value) {
      this.vdef4 = value;
    }

    /** Wire field vdef5. */
    @JsonProperty("vdef5")
    private String vdef5;

    /**
     * @return vdef5
     */
    @JsonProperty("vdef5")
    public String getVdef5() {
      return vdef5;
    }

    /**
     * @param value vdef5
     */
    @JsonProperty("vdef5")
    public void setVdef5(String value) {
      this.vdef5 = value;
    }

    /** Wire field vdef6. */
    @JsonProperty("vdef6")
    private String vdef6;

    /**
     * @return vdef6
     */
    @JsonProperty("vdef6")
    public String getVdef6() {
      return vdef6;
    }

    /**
     * @param value vdef6
     */
    @JsonProperty("vdef6")
    public void setVdef6(String value) {
      this.vdef6 = value;
    }

    /** Wire field vdef7. */
    @JsonProperty("vdef7")
    private String vdef7;

    /**
     * @return vdef7
     */
    @JsonProperty("vdef7")
    public String getVdef7() {
      return vdef7;
    }

    /**
     * @param value vdef7
     */
    @JsonProperty("vdef7")
    public void setVdef7(String value) {
      this.vdef7 = value;
    }

    /** Wire field vdef8. */
    @JsonProperty("vdef8")
    private String vdef8;

    /**
     * @return vdef8
     */
    @JsonProperty("vdef8")
    public String getVdef8() {
      return vdef8;
    }

    /**
     * @param value vdef8
     */
    @JsonProperty("vdef8")
    public void setVdef8(String value) {
      this.vdef8 = value;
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
   * Wire model for SapplyBillBodyVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class SapplyBillBodyVO {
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

    /** Wire field casscustid. */
    @JsonProperty("casscustid")
    private CodeInfoResponse casscustid;

    /**
     * @return casscustid
     */
    @JsonProperty("casscustid")
    public CodeInfoResponse getCasscustid() {
      return casscustid;
    }

    /**
     * @param value casscustid
     */
    @JsonProperty("casscustid")
    public void setCasscustid(CodeInfoResponse value) {
      this.casscustid = value;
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

    /** Wire field ccostobjectid. */
    @JsonProperty("ccostobjectid")
    private String ccostobjectid;

    /**
     * @return ccostobjectid
     */
    @JsonProperty("ccostobjectid")
    public String getCcostobjectid() {
      return ccostobjectid;
    }

    /**
     * @param value ccostobjectid
     */
    @JsonProperty("ccostobjectid")
    public void setCcostobjectid(String value) {
      this.ccostobjectid = value;
    }

    /** Wire field cffileid. */
    @JsonProperty("cffileid")
    private String cffileid;

    /**
     * @return cffileid
     */
    @JsonProperty("cffileid")
    public String getCffileid() {
      return cffileid;
    }

    /**
     * @param value cffileid
     */
    @JsonProperty("cffileid")
    public void setCffileid(String value) {
      this.cffileid = value;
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

    /** Wire field closed. */
    @JsonProperty("closed")
    private Boolean closed;

    /**
     * @return closed
     */
    @JsonProperty("closed")
    public Boolean getClosed() {
      return closed;
    }

    /**
     * @param value closed
     */
    @JsonProperty("closed")
    public void setClosed(Boolean value) {
      this.closed = value;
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

    /** Wire field cmffileid. */
    @JsonProperty("cmffileid")
    private String cmffileid;

    /**
     * @return cmffileid
     */
    @JsonProperty("cmffileid")
    public String getCmffileid() {
      return cmffileid;
    }

    /**
     * @param value cmffileid
     */
    @JsonProperty("cmffileid")
    public void setCmffileid(String value) {
      this.cmffileid = value;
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

    /** Wire field costclsidreason. */
    @JsonProperty("costclsidreason")
    private String costclsidreason;

    /**
     * @return costclsidreason
     */
    @JsonProperty("costclsidreason")
    public String getCostclsidreason() {
      return costclsidreason;
    }

    /**
     * @param value costclsidreason
     */
    @JsonProperty("costclsidreason")
    public void setCostclsidreason(String value) {
      this.costclsidreason = value;
    }

    /** Wire field cprodasscustid. */
    @JsonProperty("cprodasscustid")
    private CodeInfoResponse cprodasscustid;

    /**
     * @return cprodasscustid
     */
    @JsonProperty("cprodasscustid")
    public CodeInfoResponse getCprodasscustid() {
      return cprodasscustid;
    }

    /**
     * @param value cprodasscustid
     */
    @JsonProperty("cprodasscustid")
    public void setCprodasscustid(CodeInfoResponse value) {
      this.cprodasscustid = value;
    }

    /** Wire field cprodproductorid. */
    @JsonProperty("cprodproductorid")
    private CodeInfoResponse cprodproductorid;

    /**
     * @return cprodproductorid
     */
    @JsonProperty("cprodproductorid")
    public CodeInfoResponse getCprodproductorid() {
      return cprodproductorid;
    }

    /**
     * @param value cprodproductorid
     */
    @JsonProperty("cprodproductorid")
    public void setCprodproductorid(CodeInfoResponse value) {
      this.cprodproductorid = value;
    }

    /** Wire field cprodprojectid. */
    @JsonProperty("cprodprojectid")
    private CodeInfoResponse cprodprojectid;

    /**
     * @return cprodprojectid
     */
    @JsonProperty("cprodprojectid")
    public CodeInfoResponse getCprodprojectid() {
      return cprodprojectid;
    }

    /**
     * @param value cprodprojectid
     */
    @JsonProperty("cprodprojectid")
    public void setCprodprojectid(CodeInfoResponse value) {
      this.cprodprojectid = value;
    }

    /** Wire field cproductorid. */
    @JsonProperty("cproductorid")
    private CodeInfoResponse cproductorid;

    /**
     * @return cproductorid
     */
    @JsonProperty("cproductorid")
    public CodeInfoResponse getCproductorid() {
      return cproductorid;
    }

    /**
     * @param value cproductorid
     */
    @JsonProperty("cproductorid")
    public void setCproductorid(CodeInfoResponse value) {
      this.cproductorid = value;
    }

    /** Wire field cprodvendorid. */
    @JsonProperty("cprodvendorid")
    private CodeInfoResponse cprodvendorid;

    /**
     * @return cprodvendorid
     */
    @JsonProperty("cprodvendorid")
    public CodeInfoResponse getCprodvendorid() {
      return cprodvendorid;
    }

    /**
     * @param value cprodvendorid
     */
    @JsonProperty("cprodvendorid")
    public void setCprodvendorid(CodeInfoResponse value) {
      this.cprodvendorid = value;
    }

    /** Wire field cprojectcostclsid. */
    @JsonProperty("cprojectcostclsid")
    private String cprojectcostclsid;

    /**
     * @return cprojectcostclsid
     */
    @JsonProperty("cprojectcostclsid")
    public String getCprojectcostclsid() {
      return cprojectcostclsid;
    }

    /**
     * @param value cprojectcostclsid
     */
    @JsonProperty("cprojectcostclsid")
    public void setCprojectcostclsid(String value) {
      this.cprojectcostclsid = value;
    }

    /** Wire field cprojectid. */
    @JsonProperty("cprojectid")
    private CodeInfoResponse cprojectid;

    /**
     * @return cprojectid
     */
    @JsonProperty("cprojectid")
    public CodeInfoResponse getCprojectid() {
      return cprojectid;
    }

    /**
     * @param value cprojectid
     */
    @JsonProperty("cprojectid")
    public void setCprojectid(CodeInfoResponse value) {
      this.cprojectid = value;
    }

    /** Wire field cprojecttaskid. */
    @JsonProperty("cprojecttaskid")
    private String cprojecttaskid;

    /**
     * @return cprojecttaskid
     */
    @JsonProperty("cprojecttaskid")
    public String getCprojecttaskid() {
      return cprojecttaskid;
    }

    /**
     * @param value cprojecttaskid
     */
    @JsonProperty("cprojecttaskid")
    public void setCprojecttaskid(String value) {
      this.cprojecttaskid = value;
    }

    /** Wire field cqualitylevelid. */
    @JsonProperty("cqualitylevelid")
    private String cqualitylevelid;

    /**
     * @return cqualitylevelid
     */
    @JsonProperty("cqualitylevelid")
    public String getCqualitylevelid() {
      return cqualitylevelid;
    }

    /**
     * @param value cqualitylevelid
     */
    @JsonProperty("cqualitylevelid")
    public void setCqualitylevelid(String value) {
      this.cqualitylevelid = value;
    }

    /** Wire field crcid. */
    @JsonProperty("crcid")
    private String crcid;

    /**
     * @return crcid
     */
    @JsonProperty("crcid")
    public String getCrcid() {
      return crcid;
    }

    /**
     * @param value crcid
     */
    @JsonProperty("crcid")
    public void setCrcid(String value) {
      this.crcid = value;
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

    /** Wire field cwastewarehouseid. */
    @JsonProperty("cwastewarehouseid")
    private String cwastewarehouseid;

    /**
     * @return cwastewarehouseid
     */
    @JsonProperty("cwastewarehouseid")
    public String getCwastewarehouseid() {
      return cwastewarehouseid;
    }

    /**
     * @param value cwastewarehouseid
     */
    @JsonProperty("cwastewarehouseid")
    public void setCwastewarehouseid(String value) {
      this.cwastewarehouseid = value;
    }

    /** Wire field cworkcenterid. */
    @JsonProperty("cworkcenterid")
    private String cworkcenterid;

    /**
     * @return cworkcenterid
     */
    @JsonProperty("cworkcenterid")
    public String getCworkcenterid() {
      return cworkcenterid;
    }

    /**
     * @param value cworkcenterid
     */
    @JsonProperty("cworkcenterid")
    public void setCworkcenterid(String value) {
      this.cworkcenterid = value;
    }

    /** Wire field cwp. */
    @JsonProperty("cwp")
    private String cwp;

    /**
     * @return cwp
     */
    @JsonProperty("cwp")
    public String getCwp() {
      return cwp;
    }

    /**
     * @param value cwp
     */
    @JsonProperty("cwp")
    public void setCwp(String value) {
      this.cwp = value;
    }

    /** Wire field dinbounddate. */
    @JsonProperty("dinbounddate")
    private String dinbounddate;

    /**
     * @return dinbounddate
     */
    @JsonProperty("dinbounddate")
    public String getDinbounddate() {
      return dinbounddate;
    }

    /**
     * @param value dinbounddate
     */
    @JsonProperty("dinbounddate")
    public void setDinbounddate(String value) {
      this.dinbounddate = value;
    }

    /** Wire field dplanrecvdate. */
    @JsonProperty("dplanrecvdate")
    private String dplanrecvdate;

    /**
     * @return dplanrecvdate
     */
    @JsonProperty("dplanrecvdate")
    public String getDplanrecvdate() {
      return dplanrecvdate;
    }

    /**
     * @param value dplanrecvdate
     */
    @JsonProperty("dplanrecvdate")
    public void setDplanrecvdate(String value) {
      this.dplanrecvdate = value;
    }

    /** Wire field ibcversion. */
    @JsonProperty("ibcversion")
    private Integer ibcversion;

    /**
     * @return ibcversion
     */
    @JsonProperty("ibcversion")
    public Integer getIbcversion() {
      return ibcversion;
    }

    /**
     * @param value ibcversion
     */
    @JsonProperty("ibcversion")
    public void setIbcversion(Integer value) {
      this.ibcversion = value;
    }

    /** Wire field isclosed. */
    @JsonProperty("isclosed")
    private Boolean isclosed;

    /**
     * @return isclosed
     */
    @JsonProperty("isclosed")
    public Boolean getIsclosed() {
      return isclosed;
    }

    /**
     * @param value isclosed
     */
    @JsonProperty("isclosed")
    public void setIsclosed(Boolean value) {
      this.isclosed = value;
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

    /** Wire field noriginalnum. */
    @JsonProperty("noriginalnum")
    private BigDecimal noriginalnum;

    /**
     * @return noriginalnum
     */
    @JsonProperty("noriginalnum")
    public BigDecimal getNoriginalnum() {
      return noriginalnum;
    }

    /**
     * @param value noriginalnum
     */
    @JsonProperty("noriginalnum")
    public void setNoriginalnum(BigDecimal value) {
      this.noriginalnum = value;
    }

    /** Wire field noriginaloutboundnum. */
    @JsonProperty("noriginaloutboundnum")
    private BigDecimal noriginaloutboundnum;

    /**
     * @return noriginaloutboundnum
     */
    @JsonProperty("noriginaloutboundnum")
    public BigDecimal getNoriginaloutboundnum() {
      return noriginaloutboundnum;
    }

    /**
     * @param value noriginaloutboundnum
     */
    @JsonProperty("noriginaloutboundnum")
    public void setNoriginaloutboundnum(BigDecimal value) {
      this.noriginaloutboundnum = value;
    }

    /** Wire field noutboundastnum. */
    @JsonProperty("noutboundastnum")
    private BigDecimal noutboundastnum;

    /**
     * @return noutboundastnum
     */
    @JsonProperty("noutboundastnum")
    public BigDecimal getNoutboundastnum() {
      return noutboundastnum;
    }

    /**
     * @param value noutboundastnum
     */
    @JsonProperty("noutboundastnum")
    public void setNoutboundastnum(BigDecimal value) {
      this.noutboundastnum = value;
    }

    /** Wire field noutboundnum. */
    @JsonProperty("noutboundnum")
    private BigDecimal noutboundnum;

    /**
     * @return noutboundnum
     */
    @JsonProperty("noutboundnum")
    public BigDecimal getNoutboundnum() {
      return noutboundnum;
    }

    /**
     * @param value noutboundnum
     */
    @JsonProperty("noutboundnum")
    public void setNoutboundnum(BigDecimal value) {
      this.noutboundnum = value;
    }

    /** Wire field noutboundrsnum. */
    @JsonProperty("noutboundrsnum")
    private BigDecimal noutboundrsnum;

    /**
     * @return noutboundrsnum
     */
    @JsonProperty("noutboundrsnum")
    public BigDecimal getNoutboundrsnum() {
      return noutboundrsnum;
    }

    /**
     * @param value noutboundrsnum
     */
    @JsonProperty("noutboundrsnum")
    public void setNoutboundrsnum(BigDecimal value) {
      this.noutboundrsnum = value;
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

    /** Wire field pk_cbsnode. */
    @JsonProperty("pk_cbsnode")
    private String pk_cbsnode;

    /**
     * @return pk_cbsnode
     */
    @JsonProperty("pk_cbsnode")
    public String getPk_cbsnode() {
      return pk_cbsnode;
    }

    /**
     * @param value pk_cbsnode
     */
    @JsonProperty("pk_cbsnode")
    public void setPk_cbsnode(String value) {
      this.pk_cbsnode = value;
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

    /** Wire field tsourcebodyts. */
    @JsonProperty("tsourcebodyts")
    private String tsourcebodyts;

    /**
     * @return tsourcebodyts
     */
    @JsonProperty("tsourcebodyts")
    public String getTsourcebodyts() {
      return tsourcebodyts;
    }

    /**
     * @param value tsourcebodyts
     */
    @JsonProperty("tsourcebodyts")
    public void setTsourcebodyts(String value) {
      this.tsourcebodyts = value;
    }

    /** Wire field tsourceheadts. */
    @JsonProperty("tsourceheadts")
    private String tsourceheadts;

    /**
     * @return tsourceheadts
     */
    @JsonProperty("tsourceheadts")
    public String getTsourceheadts() {
      return tsourceheadts;
    }

    /**
     * @param value tsourceheadts
     */
    @JsonProperty("tsourceheadts")
    public void setTsourceheadts(String value) {
      this.tsourceheadts = value;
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

    /** Wire field vbcdef1. */
    @JsonProperty("vbcdef1")
    private String vbcdef1;

    /**
     * @return vbcdef1
     */
    @JsonProperty("vbcdef1")
    public String getVbcdef1() {
      return vbcdef1;
    }

    /**
     * @param value vbcdef1
     */
    @JsonProperty("vbcdef1")
    public void setVbcdef1(String value) {
      this.vbcdef1 = value;
    }

    /** Wire field vbcdef10. */
    @JsonProperty("vbcdef10")
    private String vbcdef10;

    /**
     * @return vbcdef10
     */
    @JsonProperty("vbcdef10")
    public String getVbcdef10() {
      return vbcdef10;
    }

    /**
     * @param value vbcdef10
     */
    @JsonProperty("vbcdef10")
    public void setVbcdef10(String value) {
      this.vbcdef10 = value;
    }

    /** Wire field vbcdef11. */
    @JsonProperty("vbcdef11")
    private String vbcdef11;

    /**
     * @return vbcdef11
     */
    @JsonProperty("vbcdef11")
    public String getVbcdef11() {
      return vbcdef11;
    }

    /**
     * @param value vbcdef11
     */
    @JsonProperty("vbcdef11")
    public void setVbcdef11(String value) {
      this.vbcdef11 = value;
    }

    /** Wire field vbcdef12. */
    @JsonProperty("vbcdef12")
    private String vbcdef12;

    /**
     * @return vbcdef12
     */
    @JsonProperty("vbcdef12")
    public String getVbcdef12() {
      return vbcdef12;
    }

    /**
     * @param value vbcdef12
     */
    @JsonProperty("vbcdef12")
    public void setVbcdef12(String value) {
      this.vbcdef12 = value;
    }

    /** Wire field vbcdef13. */
    @JsonProperty("vbcdef13")
    private String vbcdef13;

    /**
     * @return vbcdef13
     */
    @JsonProperty("vbcdef13")
    public String getVbcdef13() {
      return vbcdef13;
    }

    /**
     * @param value vbcdef13
     */
    @JsonProperty("vbcdef13")
    public void setVbcdef13(String value) {
      this.vbcdef13 = value;
    }

    /** Wire field vbcdef14. */
    @JsonProperty("vbcdef14")
    private String vbcdef14;

    /**
     * @return vbcdef14
     */
    @JsonProperty("vbcdef14")
    public String getVbcdef14() {
      return vbcdef14;
    }

    /**
     * @param value vbcdef14
     */
    @JsonProperty("vbcdef14")
    public void setVbcdef14(String value) {
      this.vbcdef14 = value;
    }

    /** Wire field vbcdef15. */
    @JsonProperty("vbcdef15")
    private String vbcdef15;

    /**
     * @return vbcdef15
     */
    @JsonProperty("vbcdef15")
    public String getVbcdef15() {
      return vbcdef15;
    }

    /**
     * @param value vbcdef15
     */
    @JsonProperty("vbcdef15")
    public void setVbcdef15(String value) {
      this.vbcdef15 = value;
    }

    /** Wire field vbcdef16. */
    @JsonProperty("vbcdef16")
    private String vbcdef16;

    /**
     * @return vbcdef16
     */
    @JsonProperty("vbcdef16")
    public String getVbcdef16() {
      return vbcdef16;
    }

    /**
     * @param value vbcdef16
     */
    @JsonProperty("vbcdef16")
    public void setVbcdef16(String value) {
      this.vbcdef16 = value;
    }

    /** Wire field vbcdef17. */
    @JsonProperty("vbcdef17")
    private String vbcdef17;

    /**
     * @return vbcdef17
     */
    @JsonProperty("vbcdef17")
    public String getVbcdef17() {
      return vbcdef17;
    }

    /**
     * @param value vbcdef17
     */
    @JsonProperty("vbcdef17")
    public void setVbcdef17(String value) {
      this.vbcdef17 = value;
    }

    /** Wire field vbcdef18. */
    @JsonProperty("vbcdef18")
    private String vbcdef18;

    /**
     * @return vbcdef18
     */
    @JsonProperty("vbcdef18")
    public String getVbcdef18() {
      return vbcdef18;
    }

    /**
     * @param value vbcdef18
     */
    @JsonProperty("vbcdef18")
    public void setVbcdef18(String value) {
      this.vbcdef18 = value;
    }

    /** Wire field vbcdef19. */
    @JsonProperty("vbcdef19")
    private String vbcdef19;

    /**
     * @return vbcdef19
     */
    @JsonProperty("vbcdef19")
    public String getVbcdef19() {
      return vbcdef19;
    }

    /**
     * @param value vbcdef19
     */
    @JsonProperty("vbcdef19")
    public void setVbcdef19(String value) {
      this.vbcdef19 = value;
    }

    /** Wire field vbcdef2. */
    @JsonProperty("vbcdef2")
    private String vbcdef2;

    /**
     * @return vbcdef2
     */
    @JsonProperty("vbcdef2")
    public String getVbcdef2() {
      return vbcdef2;
    }

    /**
     * @param value vbcdef2
     */
    @JsonProperty("vbcdef2")
    public void setVbcdef2(String value) {
      this.vbcdef2 = value;
    }

    /** Wire field vbcdef20. */
    @JsonProperty("vbcdef20")
    private String vbcdef20;

    /**
     * @return vbcdef20
     */
    @JsonProperty("vbcdef20")
    public String getVbcdef20() {
      return vbcdef20;
    }

    /**
     * @param value vbcdef20
     */
    @JsonProperty("vbcdef20")
    public void setVbcdef20(String value) {
      this.vbcdef20 = value;
    }

    /** Wire field vbcdef3. */
    @JsonProperty("vbcdef3")
    private String vbcdef3;

    /**
     * @return vbcdef3
     */
    @JsonProperty("vbcdef3")
    public String getVbcdef3() {
      return vbcdef3;
    }

    /**
     * @param value vbcdef3
     */
    @JsonProperty("vbcdef3")
    public void setVbcdef3(String value) {
      this.vbcdef3 = value;
    }

    /** Wire field vbcdef4. */
    @JsonProperty("vbcdef4")
    private String vbcdef4;

    /**
     * @return vbcdef4
     */
    @JsonProperty("vbcdef4")
    public String getVbcdef4() {
      return vbcdef4;
    }

    /**
     * @param value vbcdef4
     */
    @JsonProperty("vbcdef4")
    public void setVbcdef4(String value) {
      this.vbcdef4 = value;
    }

    /** Wire field vbcdef5. */
    @JsonProperty("vbcdef5")
    private String vbcdef5;

    /**
     * @return vbcdef5
     */
    @JsonProperty("vbcdef5")
    public String getVbcdef5() {
      return vbcdef5;
    }

    /**
     * @param value vbcdef5
     */
    @JsonProperty("vbcdef5")
    public void setVbcdef5(String value) {
      this.vbcdef5 = value;
    }

    /** Wire field vbcdef6. */
    @JsonProperty("vbcdef6")
    private String vbcdef6;

    /**
     * @return vbcdef6
     */
    @JsonProperty("vbcdef6")
    public String getVbcdef6() {
      return vbcdef6;
    }

    /**
     * @param value vbcdef6
     */
    @JsonProperty("vbcdef6")
    public void setVbcdef6(String value) {
      this.vbcdef6 = value;
    }

    /** Wire field vbcdef7. */
    @JsonProperty("vbcdef7")
    private String vbcdef7;

    /**
     * @return vbcdef7
     */
    @JsonProperty("vbcdef7")
    public String getVbcdef7() {
      return vbcdef7;
    }

    /**
     * @param value vbcdef7
     */
    @JsonProperty("vbcdef7")
    public void setVbcdef7(String value) {
      this.vbcdef7 = value;
    }

    /** Wire field vbcdef8. */
    @JsonProperty("vbcdef8")
    private String vbcdef8;

    /**
     * @return vbcdef8
     */
    @JsonProperty("vbcdef8")
    public String getVbcdef8() {
      return vbcdef8;
    }

    /**
     * @param value vbcdef8
     */
    @JsonProperty("vbcdef8")
    public void setVbcdef8(String value) {
      this.vbcdef8 = value;
    }

    /** Wire field vbcdef9. */
    @JsonProperty("vbcdef9")
    private String vbcdef9;

    /**
     * @return vbcdef9
     */
    @JsonProperty("vbcdef9")
    public String getVbcdef9() {
      return vbcdef9;
    }

    /**
     * @param value vbcdef9
     */
    @JsonProperty("vbcdef9")
    public void setVbcdef9(String value) {
      this.vbcdef9 = value;
    }

    /** Wire field vbdef1. */
    @JsonProperty("vbdef1")
    private String vbdef1;

    /**
     * @return vbdef1
     */
    @JsonProperty("vbdef1")
    public String getVbdef1() {
      return vbdef1;
    }

    /**
     * @param value vbdef1
     */
    @JsonProperty("vbdef1")
    public void setVbdef1(String value) {
      this.vbdef1 = value;
    }

    /** Wire field vbdef10. */
    @JsonProperty("vbdef10")
    private String vbdef10;

    /**
     * @return vbdef10
     */
    @JsonProperty("vbdef10")
    public String getVbdef10() {
      return vbdef10;
    }

    /**
     * @param value vbdef10
     */
    @JsonProperty("vbdef10")
    public void setVbdef10(String value) {
      this.vbdef10 = value;
    }

    /** Wire field vbdef11. */
    @JsonProperty("vbdef11")
    private String vbdef11;

    /**
     * @return vbdef11
     */
    @JsonProperty("vbdef11")
    public String getVbdef11() {
      return vbdef11;
    }

    /**
     * @param value vbdef11
     */
    @JsonProperty("vbdef11")
    public void setVbdef11(String value) {
      this.vbdef11 = value;
    }

    /** Wire field vbdef12. */
    @JsonProperty("vbdef12")
    private String vbdef12;

    /**
     * @return vbdef12
     */
    @JsonProperty("vbdef12")
    public String getVbdef12() {
      return vbdef12;
    }

    /**
     * @param value vbdef12
     */
    @JsonProperty("vbdef12")
    public void setVbdef12(String value) {
      this.vbdef12 = value;
    }

    /** Wire field vbdef13. */
    @JsonProperty("vbdef13")
    private String vbdef13;

    /**
     * @return vbdef13
     */
    @JsonProperty("vbdef13")
    public String getVbdef13() {
      return vbdef13;
    }

    /**
     * @param value vbdef13
     */
    @JsonProperty("vbdef13")
    public void setVbdef13(String value) {
      this.vbdef13 = value;
    }

    /** Wire field vbdef14. */
    @JsonProperty("vbdef14")
    private String vbdef14;

    /**
     * @return vbdef14
     */
    @JsonProperty("vbdef14")
    public String getVbdef14() {
      return vbdef14;
    }

    /**
     * @param value vbdef14
     */
    @JsonProperty("vbdef14")
    public void setVbdef14(String value) {
      this.vbdef14 = value;
    }

    /** Wire field vbdef15. */
    @JsonProperty("vbdef15")
    private String vbdef15;

    /**
     * @return vbdef15
     */
    @JsonProperty("vbdef15")
    public String getVbdef15() {
      return vbdef15;
    }

    /**
     * @param value vbdef15
     */
    @JsonProperty("vbdef15")
    public void setVbdef15(String value) {
      this.vbdef15 = value;
    }

    /** Wire field vbdef16. */
    @JsonProperty("vbdef16")
    private String vbdef16;

    /**
     * @return vbdef16
     */
    @JsonProperty("vbdef16")
    public String getVbdef16() {
      return vbdef16;
    }

    /**
     * @param value vbdef16
     */
    @JsonProperty("vbdef16")
    public void setVbdef16(String value) {
      this.vbdef16 = value;
    }

    /** Wire field vbdef17. */
    @JsonProperty("vbdef17")
    private String vbdef17;

    /**
     * @return vbdef17
     */
    @JsonProperty("vbdef17")
    public String getVbdef17() {
      return vbdef17;
    }

    /**
     * @param value vbdef17
     */
    @JsonProperty("vbdef17")
    public void setVbdef17(String value) {
      this.vbdef17 = value;
    }

    /** Wire field vbdef18. */
    @JsonProperty("vbdef18")
    private String vbdef18;

    /**
     * @return vbdef18
     */
    @JsonProperty("vbdef18")
    public String getVbdef18() {
      return vbdef18;
    }

    /**
     * @param value vbdef18
     */
    @JsonProperty("vbdef18")
    public void setVbdef18(String value) {
      this.vbdef18 = value;
    }

    /** Wire field vbdef19. */
    @JsonProperty("vbdef19")
    private String vbdef19;

    /**
     * @return vbdef19
     */
    @JsonProperty("vbdef19")
    public String getVbdef19() {
      return vbdef19;
    }

    /**
     * @param value vbdef19
     */
    @JsonProperty("vbdef19")
    public void setVbdef19(String value) {
      this.vbdef19 = value;
    }

    /** Wire field vbdef2. */
    @JsonProperty("vbdef2")
    private String vbdef2;

    /**
     * @return vbdef2
     */
    @JsonProperty("vbdef2")
    public String getVbdef2() {
      return vbdef2;
    }

    /**
     * @param value vbdef2
     */
    @JsonProperty("vbdef2")
    public void setVbdef2(String value) {
      this.vbdef2 = value;
    }

    /** Wire field vbdef20. */
    @JsonProperty("vbdef20")
    private String vbdef20;

    /**
     * @return vbdef20
     */
    @JsonProperty("vbdef20")
    public String getVbdef20() {
      return vbdef20;
    }

    /**
     * @param value vbdef20
     */
    @JsonProperty("vbdef20")
    public void setVbdef20(String value) {
      this.vbdef20 = value;
    }

    /** Wire field vbdef3. */
    @JsonProperty("vbdef3")
    private String vbdef3;

    /**
     * @return vbdef3
     */
    @JsonProperty("vbdef3")
    public String getVbdef3() {
      return vbdef3;
    }

    /**
     * @param value vbdef3
     */
    @JsonProperty("vbdef3")
    public void setVbdef3(String value) {
      this.vbdef3 = value;
    }

    /** Wire field vbdef4. */
    @JsonProperty("vbdef4")
    private String vbdef4;

    /**
     * @return vbdef4
     */
    @JsonProperty("vbdef4")
    public String getVbdef4() {
      return vbdef4;
    }

    /**
     * @param value vbdef4
     */
    @JsonProperty("vbdef4")
    public void setVbdef4(String value) {
      this.vbdef4 = value;
    }

    /** Wire field vbdef5. */
    @JsonProperty("vbdef5")
    private String vbdef5;

    /**
     * @return vbdef5
     */
    @JsonProperty("vbdef5")
    public String getVbdef5() {
      return vbdef5;
    }

    /**
     * @param value vbdef5
     */
    @JsonProperty("vbdef5")
    public void setVbdef5(String value) {
      this.vbdef5 = value;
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

    /** Wire field vbdef7. */
    @JsonProperty("vbdef7")
    private String vbdef7;

    /**
     * @return vbdef7
     */
    @JsonProperty("vbdef7")
    public String getVbdef7() {
      return vbdef7;
    }

    /**
     * @param value vbdef7
     */
    @JsonProperty("vbdef7")
    public void setVbdef7(String value) {
      this.vbdef7 = value;
    }

    /** Wire field vbdef8. */
    @JsonProperty("vbdef8")
    private String vbdef8;

    /**
     * @return vbdef8
     */
    @JsonProperty("vbdef8")
    public String getVbdef8() {
      return vbdef8;
    }

    /**
     * @param value vbdef8
     */
    @JsonProperty("vbdef8")
    public void setVbdef8(String value) {
      this.vbdef8 = value;
    }

    /** Wire field vbdef9. */
    @JsonProperty("vbdef9")
    private String vbdef9;

    /**
     * @return vbdef9
     */
    @JsonProperty("vbdef9")
    public String getVbdef9() {
      return vbdef9;
    }

    /**
     * @param value vbdef9
     */
    @JsonProperty("vbdef9")
    public void setVbdef9(String value) {
      this.vbdef9 = value;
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

    /** Wire field vcontractcode. */
    @JsonProperty("vcontractcode")
    private String vcontractcode;

    /**
     * @return vcontractcode
     */
    @JsonProperty("vcontractcode")
    public String getVcontractcode() {
      return vcontractcode;
    }

    /**
     * @param value vcontractcode
     */
    @JsonProperty("vcontractcode")
    public void setVcontractcode(String value) {
      this.vcontractcode = value;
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

    /** Wire field vfree1. */
    @JsonProperty("vfree1")
    private String vfree1;

    /**
     * @return vfree1
     */
    @JsonProperty("vfree1")
    public String getVfree1() {
      return vfree1;
    }

    /**
     * @param value vfree1
     */
    @JsonProperty("vfree1")
    public void setVfree1(String value) {
      this.vfree1 = value;
    }

    /** Wire field vfree10. */
    @JsonProperty("vfree10")
    private String vfree10;

    /**
     * @return vfree10
     */
    @JsonProperty("vfree10")
    public String getVfree10() {
      return vfree10;
    }

    /**
     * @param value vfree10
     */
    @JsonProperty("vfree10")
    public void setVfree10(String value) {
      this.vfree10 = value;
    }

    /** Wire field vfree2. */
    @JsonProperty("vfree2")
    private String vfree2;

    /**
     * @return vfree2
     */
    @JsonProperty("vfree2")
    public String getVfree2() {
      return vfree2;
    }

    /**
     * @param value vfree2
     */
    @JsonProperty("vfree2")
    public void setVfree2(String value) {
      this.vfree2 = value;
    }

    /** Wire field vfree3. */
    @JsonProperty("vfree3")
    private String vfree3;

    /**
     * @return vfree3
     */
    @JsonProperty("vfree3")
    public String getVfree3() {
      return vfree3;
    }

    /**
     * @param value vfree3
     */
    @JsonProperty("vfree3")
    public void setVfree3(String value) {
      this.vfree3 = value;
    }

    /** Wire field vfree4. */
    @JsonProperty("vfree4")
    private String vfree4;

    /**
     * @return vfree4
     */
    @JsonProperty("vfree4")
    public String getVfree4() {
      return vfree4;
    }

    /**
     * @param value vfree4
     */
    @JsonProperty("vfree4")
    public void setVfree4(String value) {
      this.vfree4 = value;
    }

    /** Wire field vfree5. */
    @JsonProperty("vfree5")
    private String vfree5;

    /**
     * @return vfree5
     */
    @JsonProperty("vfree5")
    public String getVfree5() {
      return vfree5;
    }

    /**
     * @param value vfree5
     */
    @JsonProperty("vfree5")
    public void setVfree5(String value) {
      this.vfree5 = value;
    }

    /** Wire field vfree6. */
    @JsonProperty("vfree6")
    private String vfree6;

    /**
     * @return vfree6
     */
    @JsonProperty("vfree6")
    public String getVfree6() {
      return vfree6;
    }

    /**
     * @param value vfree6
     */
    @JsonProperty("vfree6")
    public void setVfree6(String value) {
      this.vfree6 = value;
    }

    /** Wire field vfree7. */
    @JsonProperty("vfree7")
    private String vfree7;

    /**
     * @return vfree7
     */
    @JsonProperty("vfree7")
    public String getVfree7() {
      return vfree7;
    }

    /**
     * @param value vfree7
     */
    @JsonProperty("vfree7")
    public void setVfree7(String value) {
      this.vfree7 = value;
    }

    /** Wire field vfree8. */
    @JsonProperty("vfree8")
    private String vfree8;

    /**
     * @return vfree8
     */
    @JsonProperty("vfree8")
    public String getVfree8() {
      return vfree8;
    }

    /**
     * @param value vfree8
     */
    @JsonProperty("vfree8")
    public void setVfree8(String value) {
      this.vfree8 = value;
    }

    /** Wire field vfree9. */
    @JsonProperty("vfree9")
    private String vfree9;

    /**
     * @return vfree9
     */
    @JsonProperty("vfree9")
    public String getVfree9() {
      return vfree9;
    }

    /**
     * @param value vfree9
     */
    @JsonProperty("vfree9")
    public void setVfree9(String value) {
      this.vfree9 = value;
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

    /** Wire field vprodfree1. */
    @JsonProperty("vprodfree1")
    private String vprodfree1;

    /**
     * @return vprodfree1
     */
    @JsonProperty("vprodfree1")
    public String getVprodfree1() {
      return vprodfree1;
    }

    /**
     * @param value vprodfree1
     */
    @JsonProperty("vprodfree1")
    public void setVprodfree1(String value) {
      this.vprodfree1 = value;
    }

    /** Wire field vprodfree10. */
    @JsonProperty("vprodfree10")
    private String vprodfree10;

    /**
     * @return vprodfree10
     */
    @JsonProperty("vprodfree10")
    public String getVprodfree10() {
      return vprodfree10;
    }

    /**
     * @param value vprodfree10
     */
    @JsonProperty("vprodfree10")
    public void setVprodfree10(String value) {
      this.vprodfree10 = value;
    }

    /** Wire field vprodfree2. */
    @JsonProperty("vprodfree2")
    private String vprodfree2;

    /**
     * @return vprodfree2
     */
    @JsonProperty("vprodfree2")
    public String getVprodfree2() {
      return vprodfree2;
    }

    /**
     * @param value vprodfree2
     */
    @JsonProperty("vprodfree2")
    public void setVprodfree2(String value) {
      this.vprodfree2 = value;
    }

    /** Wire field vprodfree3. */
    @JsonProperty("vprodfree3")
    private String vprodfree3;

    /**
     * @return vprodfree3
     */
    @JsonProperty("vprodfree3")
    public String getVprodfree3() {
      return vprodfree3;
    }

    /**
     * @param value vprodfree3
     */
    @JsonProperty("vprodfree3")
    public void setVprodfree3(String value) {
      this.vprodfree3 = value;
    }

    /** Wire field vprodfree4. */
    @JsonProperty("vprodfree4")
    private String vprodfree4;

    /**
     * @return vprodfree4
     */
    @JsonProperty("vprodfree4")
    public String getVprodfree4() {
      return vprodfree4;
    }

    /**
     * @param value vprodfree4
     */
    @JsonProperty("vprodfree4")
    public void setVprodfree4(String value) {
      this.vprodfree4 = value;
    }

    /** Wire field vprodfree5. */
    @JsonProperty("vprodfree5")
    private String vprodfree5;

    /**
     * @return vprodfree5
     */
    @JsonProperty("vprodfree5")
    public String getVprodfree5() {
      return vprodfree5;
    }

    /**
     * @param value vprodfree5
     */
    @JsonProperty("vprodfree5")
    public void setVprodfree5(String value) {
      this.vprodfree5 = value;
    }

    /** Wire field vprodfree6. */
    @JsonProperty("vprodfree6")
    private String vprodfree6;

    /**
     * @return vprodfree6
     */
    @JsonProperty("vprodfree6")
    public String getVprodfree6() {
      return vprodfree6;
    }

    /**
     * @param value vprodfree6
     */
    @JsonProperty("vprodfree6")
    public void setVprodfree6(String value) {
      this.vprodfree6 = value;
    }

    /** Wire field vprodfree7. */
    @JsonProperty("vprodfree7")
    private String vprodfree7;

    /**
     * @return vprodfree7
     */
    @JsonProperty("vprodfree7")
    public String getVprodfree7() {
      return vprodfree7;
    }

    /**
     * @param value vprodfree7
     */
    @JsonProperty("vprodfree7")
    public void setVprodfree7(String value) {
      this.vprodfree7 = value;
    }

    /** Wire field vprodfree8. */
    @JsonProperty("vprodfree8")
    private String vprodfree8;

    /**
     * @return vprodfree8
     */
    @JsonProperty("vprodfree8")
    public String getVprodfree8() {
      return vprodfree8;
    }

    /**
     * @param value vprodfree8
     */
    @JsonProperty("vprodfree8")
    public void setVprodfree8(String value) {
      this.vprodfree8 = value;
    }

    /** Wire field vprodfree9. */
    @JsonProperty("vprodfree9")
    private String vprodfree9;

    /**
     * @return vprodfree9
     */
    @JsonProperty("vprodfree9")
    public String getVprodfree9() {
      return vprodfree9;
    }

    /**
     * @param value vprodfree9
     */
    @JsonProperty("vprodfree9")
    public void setVprodfree9(String value) {
      this.vprodfree9 = value;
    }

    /** Wire field vproductbatch. */
    @JsonProperty("vproductbatch")
    private String vproductbatch;

    /**
     * @return vproductbatch
     */
    @JsonProperty("vproductbatch")
    public String getVproductbatch() {
      return vproductbatch;
    }

    /**
     * @param value vproductbatch
     */
    @JsonProperty("vproductbatch")
    public void setVproductbatch(String value) {
      this.vproductbatch = value;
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

    /** Wire field ncostmny. */
    @JsonProperty("ncostmny")
    private BigDecimal ncostmny;

    /**
     * @return ncostmny
     */
    @JsonProperty("ncostmny")
    public BigDecimal getNcostmny() {
      return ncostmny;
    }

    /**
     * @param value ncostmny
     */
    @JsonProperty("ncostmny")
    public void setNcostmny(BigDecimal value) {
      this.ncostmny = value;
    }

    /** Wire field ncostprice. */
    @JsonProperty("ncostprice")
    private BigDecimal ncostprice;

    /**
     * @return ncostprice
     */
    @JsonProperty("ncostprice")
    public BigDecimal getNcostprice() {
      return ncostprice;
    }

    /**
     * @param value ncostprice
     */
    @JsonProperty("ncostprice")
    public void setNcostprice(BigDecimal value) {
      this.ncostprice = value;
    }
  }
}
