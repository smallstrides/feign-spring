package cn.smallstrides.feign.spring.bip.supplychain.inventory.generalin.model;

import cn.smallstrides.feign.spring.bip.BipResponseMetadata;
import cn.smallstrides.feign.spring.bip.supplychain.model.CodeInfoResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for PutIntoStorageOtherQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PutIntoStorageOtherQueryBipResponse extends BipResponseMetadata {
  /** Wire field ic.GeneralInHeadVO. */
  @JsonProperty("ic.GeneralInHeadVO")
  private GeneralInHeadVO icGeneralInHeadVO;

  /**
   * @return ic.GeneralInHeadVO
   */
  @JsonProperty("ic.GeneralInHeadVO")
  public GeneralInHeadVO getIcGeneralInHeadVO() {
    return icGeneralInHeadVO;
  }

  /**
   * @param value ic.GeneralInHeadVO
   */
  @JsonProperty("ic.GeneralInHeadVO")
  public void setIcGeneralInHeadVO(GeneralInHeadVO value) {
    this.icGeneralInHeadVO = value;
  }

  /** Wire field ic.GeneralInBodyVO. */
  @JsonProperty("ic.GeneralInBodyVO")
  private List<GeneralInBodyVO> icGeneralInBodyVO;

  /**
   * @return ic.GeneralInBodyVO
   */
  @JsonProperty("ic.GeneralInBodyVO")
  public List<GeneralInBodyVO> getIcGeneralInBodyVO() {
    return icGeneralInBodyVO;
  }

  /**
   * @param value ic.GeneralInBodyVO
   */
  @JsonProperty("ic.GeneralInBodyVO")
  public void setIcGeneralInBodyVO(List<GeneralInBodyVO> value) {
    this.icGeneralInBodyVO = value;
  }

  /**
   * Wire model for GeneralInHeadVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class GeneralInHeadVO {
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
   * Wire model for GeneralInBodyVO.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class GeneralInBodyVO {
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

    /** Wire field bhasiabill. */
    @JsonProperty("bhasiabill")
    private String bhasiabill;

    /**
     * @return bhasiabill
     */
    @JsonProperty("bhasiabill")
    public String getBhasiabill() {
      return bhasiabill;
    }

    /**
     * @param value bhasiabill
     */
    @JsonProperty("bhasiabill")
    public void setBhasiabill(String value) {
      this.bhasiabill = value;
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
  }
}
