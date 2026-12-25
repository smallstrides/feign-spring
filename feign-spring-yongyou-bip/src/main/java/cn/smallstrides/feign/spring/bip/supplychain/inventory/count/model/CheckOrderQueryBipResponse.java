package cn.smallstrides.feign.spring.bip.supplychain.inventory.count.model;

import cn.smallstrides.feign.spring.bip.BipResponseMetadata;
import cn.smallstrides.feign.spring.bip.supplychain.model.CodeInfoResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for CheckOrderQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CheckOrderQueryBipResponse extends BipResponseMetadata {
  /** Wire field ic.InvCountHeaderVO. */
  @JsonProperty("ic.InvCountHeaderVO")
  private InvCountHeaderVO invCountHeaderVO;

  /**
   * @return ic.InvCountHeaderVO
   */
  @JsonProperty("ic.InvCountHeaderVO")
  public InvCountHeaderVO getInvCountHeaderVO() {
    return invCountHeaderVO;
  }

  /**
   * @param value ic.InvCountHeaderVO
   */
  @JsonProperty("ic.InvCountHeaderVO")
  public void setInvCountHeaderVO(InvCountHeaderVO value) {
    this.invCountHeaderVO = value;
  }

  /** Wire field ic.InvCountBodyVO. */
  @JsonProperty("ic.InvCountBodyVO")
  private List<InvCountBodyVO> invCountBodyVO;

  /**
   * @return ic.InvCountBodyVO
   */
  @JsonProperty("ic.InvCountBodyVO")
  public List<InvCountBodyVO> getInvCountBodyVO() {
    return invCountBodyVO;
  }

  /**
   * @param value ic.InvCountBodyVO
   */
  @JsonProperty("ic.InvCountBodyVO")
  public void setInvCountBodyVO(List<InvCountBodyVO> value) {
    this.invCountBodyVO = value;
  }

  /**
   * Wire model for InvCountHeaderVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class InvCountHeaderVO {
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

    /** Wire field dcountdate. */
    @JsonProperty("dcountdate")
    private String dcountdate;

    /**
     * @return dcountdate
     */
    @JsonProperty("dcountdate")
    public String getDcountdate() {
      return dcountdate;
    }

    /**
     * @param value dcountdate
     */
    @JsonProperty("dcountdate")
    public void setDcountdate(String value) {
      this.dcountdate = value;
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

    /** Wire field cspecialhid. */
    @JsonProperty("cspecialhid")
    private String cspecialhid;

    /**
     * @return cspecialhid
     */
    @JsonProperty("cspecialhid")
    public String getCspecialhid() {
      return cspecialhid;
    }

    /**
     * @param value cspecialhid
     */
    @JsonProperty("cspecialhid")
    public void setCspecialhid(String value) {
      this.cspecialhid = value;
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

    /** Wire field bccountflag. */
    @JsonProperty("bccountflag")
    private String bccountflag;

    /**
     * @return bccountflag
     */
    @JsonProperty("bccountflag")
    public String getBccountflag() {
      return bccountflag;
    }

    /**
     * @param value bccountflag
     */
    @JsonProperty("bccountflag")
    public void setBccountflag(String value) {
      this.bccountflag = value;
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
  }

  /**
   * Wire model for InvCountBodyVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class InvCountBodyVO {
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

    /** Wire field nonhandnum. */
    @JsonProperty("nonhandnum")
    private String nonhandnum;

    /**
     * @return nonhandnum
     */
    @JsonProperty("nonhandnum")
    public String getNonhandnum() {
      return nonhandnum;
    }

    /**
     * @param value nonhandnum
     */
    @JsonProperty("nonhandnum")
    public void setNonhandnum(String value) {
      this.nonhandnum = value;
    }

    /** Wire field nadjustnum. */
    @JsonProperty("nadjustnum")
    private String nadjustnum;

    /**
     * @return nadjustnum
     */
    @JsonProperty("nadjustnum")
    public String getNadjustnum() {
      return nadjustnum;
    }

    /**
     * @param value nadjustnum
     */
    @JsonProperty("nadjustnum")
    public void setNadjustnum(String value) {
      this.nadjustnum = value;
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

    /** Wire field ndiffgrossnum. */
    @JsonProperty("ndiffgrossnum")
    private String ndiffgrossnum;

    /**
     * @return ndiffgrossnum
     */
    @JsonProperty("ndiffgrossnum")
    public String getNdiffgrossnum() {
      return ndiffgrossnum;
    }

    /**
     * @param value ndiffgrossnum
     */
    @JsonProperty("ndiffgrossnum")
    public void setNdiffgrossnum(String value) {
      this.ndiffgrossnum = value;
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

    /** Wire field cspecialhid. */
    @JsonProperty("cspecialhid")
    private String cspecialhid;

    /**
     * @return cspecialhid
     */
    @JsonProperty("cspecialhid")
    public String getCspecialhid() {
      return cspecialhid;
    }

    /**
     * @param value cspecialhid
     */
    @JsonProperty("cspecialhid")
    public void setCspecialhid(String value) {
      this.cspecialhid = value;
    }

    /** Wire field ngrossnum. */
    @JsonProperty("ngrossnum")
    private String ngrossnum;

    /**
     * @return ngrossnum
     */
    @JsonProperty("ngrossnum")
    public String getNgrossnum() {
      return ngrossnum;
    }

    /**
     * @param value ngrossnum
     */
    @JsonProperty("ngrossnum")
    public void setNgrossnum(String value) {
      this.ngrossnum = value;
    }

    /** Wire field ndiffastnum. */
    @JsonProperty("ndiffastnum")
    private String ndiffastnum;

    /**
     * @return ndiffastnum
     */
    @JsonProperty("ndiffastnum")
    public String getNdiffastnum() {
      return ndiffastnum;
    }

    /**
     * @param value ndiffastnum
     */
    @JsonProperty("ndiffastnum")
    public void setNdiffastnum(String value) {
      this.ndiffastnum = value;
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

    /** Wire field nadjustgrossnum. */
    @JsonProperty("nadjustgrossnum")
    private String nadjustgrossnum;

    /**
     * @return nadjustgrossnum
     */
    @JsonProperty("nadjustgrossnum")
    public String getNadjustgrossnum() {
      return nadjustgrossnum;
    }

    /**
     * @param value nadjustgrossnum
     */
    @JsonProperty("nadjustgrossnum")
    public void setNadjustgrossnum(String value) {
      this.nadjustgrossnum = value;
    }

    /** Wire field ndiffnum. */
    @JsonProperty("ndiffnum")
    private String ndiffnum;

    /**
     * @return ndiffnum
     */
    @JsonProperty("ndiffnum")
    public String getNdiffnum() {
      return ndiffnum;
    }

    /**
     * @param value ndiffnum
     */
    @JsonProperty("ndiffnum")
    public void setNdiffnum(String value) {
      this.ndiffnum = value;
    }

    /** Wire field nonhandastnum. */
    @JsonProperty("nonhandastnum")
    private String nonhandastnum;

    /**
     * @return nonhandastnum
     */
    @JsonProperty("nonhandastnum")
    public String getNonhandastnum() {
      return nonhandastnum;
    }

    /**
     * @param value nonhandastnum
     */
    @JsonProperty("nonhandastnum")
    public void setNonhandastnum(String value) {
      this.nonhandastnum = value;
    }

    /** Wire field nadjustastnum. */
    @JsonProperty("nadjustastnum")
    private String nadjustastnum;

    /**
     * @return nadjustastnum
     */
    @JsonProperty("nadjustastnum")
    public String getNadjustastnum() {
      return nadjustastnum;
    }

    /**
     * @param value nadjustastnum
     */
    @JsonProperty("nadjustastnum")
    public void setNadjustastnum(String value) {
      this.nadjustastnum = value;
    }

    /** Wire field cspecialbid. */
    @JsonProperty("cspecialbid")
    private String cspecialbid;

    /**
     * @return cspecialbid
     */
    @JsonProperty("cspecialbid")
    public String getCspecialbid() {
      return cspecialbid;
    }

    /**
     * @param value cspecialbid
     */
    @JsonProperty("cspecialbid")
    public void setCspecialbid(String value) {
      this.cspecialbid = value;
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
