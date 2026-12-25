package cn.smallstrides.feign.spring.bip.supplychain.inventory.generalout.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for IcGeneralOutOperationSaveBipRequest.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class IcGeneralOutOperationSaveBipRequest {
  /** Wire field ic_generalout_h. */
  @JsonProperty("ic_generalout_h")
  private IcGeneralOutH ic_generalout_h;

  /**
   * @return ic_generalout_h
   */
  @JsonProperty("ic_generalout_h")
  public IcGeneralOutH getIc_generalout_h() {
    return ic_generalout_h;
  }

  /**
   * @param value ic_generalout_h
   */
  @JsonProperty("ic_generalout_h")
  public void setIc_generalout_h(IcGeneralOutH value) {
    this.ic_generalout_h = value;
  }

  /** Wire field ic_generalout_b. */
  @JsonProperty("ic_generalout_b")
  private List<IcGeneralOutB> ic_generalout_b;

  /**
   * @return ic_generalout_b
   */
  @JsonProperty("ic_generalout_b")
  public List<IcGeneralOutB> getIc_generalout_b() {
    return ic_generalout_b;
  }

  /**
   * @param value ic_generalout_b
   */
  @JsonProperty("ic_generalout_b")
  public void setIc_generalout_b(List<IcGeneralOutB> value) {
    this.ic_generalout_b = value;
  }

  /**
   * Wire model for IcGeneralOutH.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class IcGeneralOutH {
    /** Wire field cwarehouseid. */
    @JsonProperty("cwarehouseid")
    private String cwarehouseid;

    /**
     * @return cwarehouseid
     */
    @JsonProperty("cwarehouseid")
    public String getCwarehouseid() {
      return cwarehouseid;
    }

    /**
     * @param value cwarehouseid
     */
    @JsonProperty("cwarehouseid")
    public void setCwarehouseid(String value) {
      this.cwarehouseid = value;
    }

    /** Wire field cbizid. */
    @JsonProperty("cbizid")
    private String cbizid;

    /**
     * @return cbizid
     */
    @JsonProperty("cbizid")
    public String getCbizid() {
      return cbizid;
    }

    /**
     * @param value cbizid
     */
    @JsonProperty("cbizid")
    public void setCbizid(String value) {
      this.cbizid = value;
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

    /** Wire field vdef2. */
    @JsonProperty("vdef2")
    private String vdef2;

    /**
     * @return vdef2
     */
    @JsonProperty("vdef2")
    public String getVdef2() {
      return vdef2;
    }

    /**
     * @param value vdef2
     */
    @JsonProperty("vdef2")
    public void setVdef2(String value) {
      this.vdef2 = value;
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
  }

  /**
   * Wire model for IcGeneralOutB.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class IcGeneralOutB {
    /** Wire field cmaterialvid. */
    @JsonProperty("cmaterialvid")
    private String cmaterialvid;

    /**
     * @return cmaterialvid
     */
    @JsonProperty("cmaterialvid")
    public String getCmaterialvid() {
      return cmaterialvid;
    }

    /**
     * @param value cmaterialvid
     */
    @JsonProperty("cmaterialvid")
    public void setCmaterialvid(String value) {
      this.cmaterialvid = value;
    }

    /** Wire field nshouldassistnum. */
    @JsonProperty("nshouldassistnum")
    private Double nshouldassistnum;

    /**
     * @return nshouldassistnum
     */
    @JsonProperty("nshouldassistnum")
    public Double getNshouldassistnum() {
      return nshouldassistnum;
    }

    /**
     * @param value nshouldassistnum
     */
    @JsonProperty("nshouldassistnum")
    public void setNshouldassistnum(Double value) {
      this.nshouldassistnum = value;
    }

    /** Wire field ncostprice. */
    @JsonProperty("ncostprice")
    private Double ncostprice;

    /**
     * @return ncostprice
     */
    @JsonProperty("ncostprice")
    public Double getNcostprice() {
      return ncostprice;
    }

    /**
     * @param value ncostprice
     */
    @JsonProperty("ncostprice")
    public void setNcostprice(Double value) {
      this.ncostprice = value;
    }

    /** Wire field nassistnum. */
    @JsonProperty("nassistnum")
    private Double nassistnum;

    /**
     * @return nassistnum
     */
    @JsonProperty("nassistnum")
    public Double getNassistnum() {
      return nassistnum;
    }

    /**
     * @param value nassistnum
     */
    @JsonProperty("nassistnum")
    public void setNassistnum(Double value) {
      this.nassistnum = value;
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
  }
}
