package cn.smallstrides.feign.spring.bip.supplychain.purchase.custom.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Wire model for MaterialQueryBipResponse.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class MaterialQueryBipResponse {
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

  /** Wire field code. */
  @JsonProperty("code")
  private String code;

  /**
   * @return code
   */
  @JsonProperty("code")
  public String getCode() {
    return code;
  }

  /**
   * @param value code
   */
  @JsonProperty("code")
  public void setCode(String value) {
    this.code = value;
  }

  /** Wire field name. */
  @JsonProperty("name")
  private String name;

  /**
   * @return name
   */
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  /**
   * @param value name
   */
  @JsonProperty("name")
  public void setName(String value) {
    this.name = value;
  }

  /** Wire field measdoc_code. */
  @JsonProperty("measdoc_code")
  private String measdoc_code;

  /**
   * @return measdoc_code
   */
  @JsonProperty("measdoc_code")
  public String getMeasdoc_code() {
    return measdoc_code;
  }

  /**
   * @param value measdoc_code
   */
  @JsonProperty("measdoc_code")
  public void setMeasdoc_code(String value) {
    this.measdoc_code = value;
  }

  /** Wire field measdoc_name. */
  @JsonProperty("measdoc_name")
  private String measdoc_name;

  /**
   * @return measdoc_name
   */
  @JsonProperty("measdoc_name")
  public String getMeasdoc_name() {
    return measdoc_name;
  }

  /**
   * @param value measdoc_name
   */
  @JsonProperty("measdoc_name")
  public void setMeasdoc_name(String value) {
    this.measdoc_name = value;
  }

  /** Wire field marbasclass_code. */
  @JsonProperty("marbasclass_code")
  private String marbasclass_code;

  /**
   * @return marbasclass_code
   */
  @JsonProperty("marbasclass_code")
  public String getMarbasclass_code() {
    return marbasclass_code;
  }

  /**
   * @param value marbasclass_code
   */
  @JsonProperty("marbasclass_code")
  public void setMarbasclass_code(String value) {
    this.marbasclass_code = value;
  }

  /** Wire field marbasclass_name. */
  @JsonProperty("marbasclass_name")
  private String marbasclass_name;

  /**
   * @return marbasclass_name
   */
  @JsonProperty("marbasclass_name")
  public String getMarbasclass_name() {
    return marbasclass_name;
  }

  /**
   * @param value marbasclass_name
   */
  @JsonProperty("marbasclass_name")
  public void setMarbasclass_name(String value) {
    this.marbasclass_name = value;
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

  /** Wire field mattaxes_code. */
  @JsonProperty("mattaxes_code")
  private String mattaxes_code;

  /**
   * @return mattaxes_code
   */
  @JsonProperty("mattaxes_code")
  public String getMattaxes_code() {
    return mattaxes_code;
  }

  /**
   * @param value mattaxes_code
   */
  @JsonProperty("mattaxes_code")
  public void setMattaxes_code(String value) {
    this.mattaxes_code = value;
  }

  /** Wire field mattaxes_name. */
  @JsonProperty("mattaxes_name")
  private String mattaxes_name;

  /**
   * @return mattaxes_name
   */
  @JsonProperty("mattaxes_name")
  public String getMattaxes_name() {
    return mattaxes_name;
  }

  /**
   * @param value mattaxes_name
   */
  @JsonProperty("mattaxes_name")
  public void setMattaxes_name(String value) {
    this.mattaxes_name = value;
  }

  /** Wire field invoice_code. */
  @JsonProperty("invoice_code")
  private String invoice_code;

  /**
   * @return invoice_code
   */
  @JsonProperty("invoice_code")
  public String getInvoice_code() {
    return invoice_code;
  }

  /**
   * @param value invoice_code
   */
  @JsonProperty("invoice_code")
  public void setInvoice_code(String value) {
    this.invoice_code = value;
  }

  /** Wire field invoice_name. */
  @JsonProperty("invoice_name")
  private String invoice_name;

  /**
   * @return invoice_name
   */
  @JsonProperty("invoice_name")
  public String getInvoice_name() {
    return invoice_name;
  }

  /**
   * @param value invoice_name
   */
  @JsonProperty("invoice_name")
  public void setInvoice_name(String value) {
    this.invoice_name = value;
  }

  /** Wire field taxrate. */
  @JsonProperty("taxrate")
  private String taxrate;

  /**
   * @return taxrate
   */
  @JsonProperty("taxrate")
  public String getTaxrate() {
    return taxrate;
  }

  /**
   * @param value taxrate
   */
  @JsonProperty("taxrate")
  public void setTaxrate(String value) {
    this.taxrate = value;
  }

  /** Wire field fee. */
  @JsonProperty("fee")
  private String fee;

  /**
   * @return fee
   */
  @JsonProperty("fee")
  public String getFee() {
    return fee;
  }

  /**
   * @param value fee
   */
  @JsonProperty("fee")
  public void setFee(String value) {
    this.fee = value;
  }

  /** Wire field discountflag. */
  @JsonProperty("discountflag")
  private String discountflag;

  /**
   * @return discountflag
   */
  @JsonProperty("discountflag")
  public String getDiscountflag() {
    return discountflag;
  }

  /**
   * @param value discountflag
   */
  @JsonProperty("discountflag")
  public void setDiscountflag(String value) {
    this.discountflag = value;
  }

  /** Wire field ishproitems. */
  @JsonProperty("ishproitems")
  private String ishproitems;

  /**
   * @return ishproitems
   */
  @JsonProperty("ishproitems")
  public String getIshproitems() {
    return ishproitems;
  }

  /**
   * @param value ishproitems
   */
  @JsonProperty("ishproitems")
  public void setIshproitems(String value) {
    this.ishproitems = value;
  }

  /** Wire field setpartsflag. */
  @JsonProperty("setpartsflag")
  private String setpartsflag;

  /**
   * @return setpartsflag
   */
  @JsonProperty("setpartsflag")
  public String getSetpartsflag() {
    return setpartsflag;
  }

  /**
   * @param value setpartsflag
   */
  @JsonProperty("setpartsflag")
  public void setSetpartsflag(String value) {
    this.setpartsflag = value;
  }

  /** Wire field isfeature. */
  @JsonProperty("isfeature")
  private String isfeature;

  /**
   * @return isfeature
   */
  @JsonProperty("isfeature")
  public String getIsfeature() {
    return isfeature;
  }

  /**
   * @param value isfeature
   */
  @JsonProperty("isfeature")
  public void setIsfeature(String value) {
    this.isfeature = value;
  }

  /** Wire field unitvolume. */
  @JsonProperty("unitvolume")
  private String unitvolume;

  /**
   * @return unitvolume
   */
  @JsonProperty("unitvolume")
  public String getUnitvolume() {
    return unitvolume;
  }

  /**
   * @param value unitvolume
   */
  @JsonProperty("unitvolume")
  public void setUnitvolume(String value) {
    this.unitvolume = value;
  }

  /** Wire field unitweight. */
  @JsonProperty("unitweight")
  private String unitweight;

  /**
   * @return unitweight
   */
  @JsonProperty("unitweight")
  public String getUnitweight() {
    return unitweight;
  }

  /**
   * @param value unitweight
   */
  @JsonProperty("unitweight")
  public void setUnitweight(String value) {
    this.unitweight = value;
  }

  /** Wire field intolerance. */
  @JsonProperty("intolerance")
  private String intolerance;

  /**
   * @return intolerance
   */
  @JsonProperty("intolerance")
  public String getIntolerance() {
    return intolerance;
  }

  /**
   * @param value intolerance
   */
  @JsonProperty("intolerance")
  public void setIntolerance(String value) {
    this.intolerance = value;
  }

  /** Wire field outtolerance. */
  @JsonProperty("outtolerance")
  private String outtolerance;

  /**
   * @return outtolerance
   */
  @JsonProperty("outtolerance")
  public String getOuttolerance() {
    return outtolerance;
  }

  /**
   * @param value outtolerance
   */
  @JsonProperty("outtolerance")
  public void setOuttolerance(String value) {
    this.outtolerance = value;
  }

  /** Wire field outcloselowerlimit. */
  @JsonProperty("outcloselowerlimit")
  private String outcloselowerlimit;

  /**
   * @return outcloselowerlimit
   */
  @JsonProperty("outcloselowerlimit")
  public String getOutcloselowerlimit() {
    return outcloselowerlimit;
  }

  /**
   * @param value outcloselowerlimit
   */
  @JsonProperty("outcloselowerlimit")
  public void setOutcloselowerlimit(String value) {
    this.outcloselowerlimit = value;
  }

  /** Wire field retail. */
  @JsonProperty("retail")
  private String retail;

  /**
   * @return retail
   */
  @JsonProperty("retail")
  public String getRetail() {
    return retail;
  }

  /**
   * @param value retail
   */
  @JsonProperty("retail")
  public void setRetail(String value) {
    this.retail = value;
  }

  /** Wire field iselectrans. */
  @JsonProperty("iselectrans")
  private String iselectrans;

  /**
   * @return iselectrans
   */
  @JsonProperty("iselectrans")
  public String getIselectrans() {
    return iselectrans;
  }

  /**
   * @param value iselectrans
   */
  @JsonProperty("iselectrans")
  public void setIselectrans(String value) {
    this.iselectrans = value;
  }

  /** Wire field productfamily. */
  @JsonProperty("productfamily")
  private String productfamily;

  /**
   * @return productfamily
   */
  @JsonProperty("productfamily")
  public String getProductfamily() {
    return productfamily;
  }

  /**
   * @param value productfamily
   */
  @JsonProperty("productfamily")
  public void setProductfamily(String value) {
    this.productfamily = value;
  }

  /** Wire field electronicsale. */
  @JsonProperty("electronicsale")
  private String electronicsale;

  /**
   * @return electronicsale
   */
  @JsonProperty("electronicsale")
  public String getElectronicsale() {
    return electronicsale;
  }

  /**
   * @param value electronicsale
   */
  @JsonProperty("electronicsale")
  public void setElectronicsale(String value) {
    this.electronicsale = value;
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

  /** Wire field dr. */
  @JsonProperty("dr")
  private String dr;

  /**
   * @return dr
   */
  @JsonProperty("dr")
  public String getDr() {
    return dr;
  }

  /**
   * @param value dr
   */
  @JsonProperty("dr")
  public void setDr(String value) {
    this.dr = value;
  }

  /** Wire field fobtype. */
  @JsonProperty("fobtype")
  private String fobtype;

  /**
   * @return fobtype
   */
  @JsonProperty("fobtype")
  public String getFobtype() {
    return fobtype;
  }

  /**
   * @param value fobtype
   */
  @JsonProperty("fobtype")
  public void setFobtype(String value) {
    this.fobtype = value;
  }

  /** Wire field pfdw. */
  @JsonProperty("pfdw")
  private String pfdw;

  /**
   * @return pfdw
   */
  @JsonProperty("pfdw")
  public String getPfdw() {
    return pfdw;
  }

  /**
   * @param value pfdw
   */
  @JsonProperty("pfdw")
  public void setPfdw(String value) {
    this.pfdw = value;
  }

  /** Wire field pfdwzh. */
  @JsonProperty("pfdwzh")
  private String pfdwzh;

  /**
   * @return pfdwzh
   */
  @JsonProperty("pfdwzh")
  public String getPfdwzh() {
    return pfdwzh;
  }

  /**
   * @param value pfdwzh
   */
  @JsonProperty("pfdwzh")
  public void setPfdwzh(String value) {
    this.pfdwzh = value;
  }

  /** Wire field dw1. */
  @JsonProperty("dw1")
  private String dw1;

  /**
   * @return dw1
   */
  @JsonProperty("dw1")
  public String getDw1() {
    return dw1;
  }

  /**
   * @param value dw1
   */
  @JsonProperty("dw1")
  public void setDw1(String value) {
    this.dw1 = value;
  }

  /** Wire field dwzh1. */
  @JsonProperty("dwzh1")
  private String dwzh1;

  /**
   * @return dwzh1
   */
  @JsonProperty("dwzh1")
  public String getDwzh1() {
    return dwzh1;
  }

  /**
   * @param value dwzh1
   */
  @JsonProperty("dwzh1")
  public void setDwzh1(String value) {
    this.dwzh1 = value;
  }

  /** Wire field dw2. */
  @JsonProperty("dw2")
  private String dw2;

  /**
   * @return dw2
   */
  @JsonProperty("dw2")
  public String getDw2() {
    return dw2;
  }

  /**
   * @param value dw2
   */
  @JsonProperty("dw2")
  public void setDw2(String value) {
    this.dw2 = value;
  }

  /** Wire field dwzh2. */
  @JsonProperty("dwzh2")
  private String dwzh2;

  /**
   * @return dwzh2
   */
  @JsonProperty("dwzh2")
  public String getDwzh2() {
    return dwzh2;
  }

  /**
   * @param value dwzh2
   */
  @JsonProperty("dwzh2")
  public void setDwzh2(String value) {
    this.dwzh2 = value;
  }

  /** Wire field dw3. */
  @JsonProperty("dw3")
  private String dw3;

  /**
   * @return dw3
   */
  @JsonProperty("dw3")
  public String getDw3() {
    return dw3;
  }

  /**
   * @param value dw3
   */
  @JsonProperty("dw3")
  public void setDw3(String value) {
    this.dw3 = value;
  }

  /** Wire field dwzh3. */
  @JsonProperty("dwzh3")
  private String dwzh3;

  /**
   * @return dwzh3
   */
  @JsonProperty("dwzh3")
  public String getDwzh3() {
    return dwzh3;
  }

  /**
   * @param value dwzh3
   */
  @JsonProperty("dwzh3")
  public void setDwzh3(String value) {
    this.dwzh3 = value;
  }

  /** Wire field dw4. */
  @JsonProperty("dw4")
  private String dw4;

  /**
   * @return dw4
   */
  @JsonProperty("dw4")
  public String getDw4() {
    return dw4;
  }

  /**
   * @param value dw4
   */
  @JsonProperty("dw4")
  public void setDw4(String value) {
    this.dw4 = value;
  }

  /** Wire field dwzh4. */
  @JsonProperty("dwzh4")
  private String dwzh4;

  /**
   * @return dwzh4
   */
  @JsonProperty("dwzh4")
  public String getDwzh4() {
    return dwzh4;
  }

  /**
   * @param value dwzh4
   */
  @JsonProperty("dwzh4")
  public void setDwzh4(String value) {
    this.dwzh4 = value;
  }

  /** Wire field bfdw. */
  @JsonProperty("bfdw")
  private String bfdw;

  /**
   * @return bfdw
   */
  @JsonProperty("bfdw")
  public String getBfdw() {
    return bfdw;
  }

  /**
   * @param value bfdw
   */
  @JsonProperty("bfdw")
  public void setBfdw(String value) {
    this.bfdw = value;
  }

  /** Wire field dbdw. */
  @JsonProperty("dbdw")
  private String dbdw;

  /**
   * @return dbdw
   */
  @JsonProperty("dbdw")
  public String getDbdw() {
    return dbdw;
  }

  /**
   * @param value dbdw
   */
  @JsonProperty("dbdw")
  public void setDbdw(String value) {
    this.dbdw = value;
  }

  /** Wire field pcdw. */
  @JsonProperty("pcdw")
  private String pcdw;

  /**
   * @return pcdw
   */
  @JsonProperty("pcdw")
  public String getPcdw() {
    return pcdw;
  }

  /**
   * @param value pcdw
   */
  @JsonProperty("pcdw")
  public void setPcdw(String value) {
    this.pcdw = value;
  }

  /** Wire field thdw. */
  @JsonProperty("thdw")
  private String thdw;

  /**
   * @return thdw
   */
  @JsonProperty("thdw")
  public String getThdw() {
    return thdw;
  }

  /**
   * @param value thdw
   */
  @JsonProperty("thdw")
  public void setThdw(String value) {
    this.thdw = value;
  }

  /** Wire field dhfs. */
  @JsonProperty("dhfs")
  private String dhfs;

  /**
   * @return dhfs
   */
  @JsonProperty("dhfs")
  public String getDhfs() {
    return dhfs;
  }

  /**
   * @param value dhfs
   */
  @JsonProperty("dhfs")
  public void setDhfs(String value) {
    this.dhfs = value;
  }

  /** Wire field pfwl. */
  @JsonProperty("pfwl")
  private String pfwl;

  /**
   * @return pfwl
   */
  @JsonProperty("pfwl")
  public String getPfwl() {
    return pfwl;
  }

  /**
   * @param value pfwl
   */
  @JsonProperty("pfwl")
  public void setPfwl(String value) {
    this.pfwl = value;
  }

  /** Wire field dhdwjd. */
  @JsonProperty("dhdwjd")
  private String dhdwjd;

  /**
   * @return dhdwjd
   */
  @JsonProperty("dhdwjd")
  public String getDhdwjd() {
    return dhdwjd;
  }

  /**
   * @param value dhdwjd
   */
  @JsonProperty("dhdwjd")
  public void setDhdwjd(String value) {
    this.dhdwjd = value;
  }

  /** Wire field dhdw. */
  @JsonProperty("dhdw")
  private String dhdw;

  /**
   * @return dhdw
   */
  @JsonProperty("dhdw")
  public String getDhdw() {
    return dhdw;
  }

  /**
   * @param value dhdw
   */
  @JsonProperty("dhdw")
  public void setDhdw(String value) {
    this.dhdw = value;
  }

  /** Wire field weight. */
  @JsonProperty("weight")
  private String weight;

  /**
   * @return weight
   */
  @JsonProperty("weight")
  public String getWeight() {
    return weight;
  }

  /**
   * @param value weight
   */
  @JsonProperty("weight")
  public void setWeight(String value) {
    this.weight = value;
  }

  /** Wire field volume. */
  @JsonProperty("volume")
  private String volume;

  /**
   * @return volume
   */
  @JsonProperty("volume")
  public String getVolume() {
    return volume;
  }

  /**
   * @param value volume
   */
  @JsonProperty("volume")
  public void setVolume(String value) {
    this.volume = value;
  }

  /** Wire field isquality. */
  @JsonProperty("isquality")
  private String isquality;

  /**
   * @return isquality
   */
  @JsonProperty("isquality")
  public String getIsquality() {
    return isquality;
  }

  /**
   * @param value isquality
   */
  @JsonProperty("isquality")
  public void setIsquality(String value) {
    this.isquality = value;
  }

  /** Wire field quality. */
  @JsonProperty("quality")
  private String quality;

  /**
   * @return quality
   */
  @JsonProperty("quality")
  public String getQuality() {
    return quality;
  }

  /**
   * @param value quality
   */
  @JsonProperty("quality")
  public void setQuality(String value) {
    this.quality = value;
  }

  /** Wire field qualitydw. */
  @JsonProperty("qualitydw")
  private String qualitydw;

  /**
   * @return qualitydw
   */
  @JsonProperty("qualitydw")
  public String getQualitydw() {
    return qualitydw;
  }

  /**
   * @param value qualitydw
   */
  @JsonProperty("qualitydw")
  public void setQualitydw(String value) {
    this.qualitydw = value;
  }

  /** Wire field storagetype. */
  @JsonProperty("storagetype")
  private String storagetype;

  /**
   * @return storagetype
   */
  @JsonProperty("storagetype")
  public String getStoragetype() {
    return storagetype;
  }

  /**
   * @param value storagetype
   */
  @JsonProperty("storagetype")
  public void setStoragetype(String value) {
    this.storagetype = value;
  }

  /** Wire field def1. */
  @JsonProperty("def1")
  private String def1;

  /**
   * @return def1
   */
  @JsonProperty("def1")
  public String getDef1() {
    return def1;
  }

  /**
   * @param value def1
   */
  @JsonProperty("def1")
  public void setDef1(String value) {
    this.def1 = value;
  }

  /** Wire field def2. */
  @JsonProperty("def2")
  private String def2;

  /**
   * @return def2
   */
  @JsonProperty("def2")
  public String getDef2() {
    return def2;
  }

  /**
   * @param value def2
   */
  @JsonProperty("def2")
  public void setDef2(String value) {
    this.def2 = value;
  }

  /** Wire field def3. */
  @JsonProperty("def3")
  private String def3;

  /**
   * @return def3
   */
  @JsonProperty("def3")
  public String getDef3() {
    return def3;
  }

  /**
   * @param value def3
   */
  @JsonProperty("def3")
  public void setDef3(String value) {
    this.def3 = value;
  }

  /** Wire field def4. */
  @JsonProperty("def4")
  private String def4;

  /**
   * @return def4
   */
  @JsonProperty("def4")
  public String getDef4() {
    return def4;
  }

  /**
   * @param value def4
   */
  @JsonProperty("def4")
  public void setDef4(String value) {
    this.def4 = value;
  }

  /** Wire field def5. */
  @JsonProperty("def5")
  private String def5;

  /**
   * @return def5
   */
  @JsonProperty("def5")
  public String getDef5() {
    return def5;
  }

  /**
   * @param value def5
   */
  @JsonProperty("def5")
  public void setDef5(String value) {
    this.def5 = value;
  }

  /** Wire field unitlength. */
  @JsonProperty("unitlength")
  private String unitlength;

  /**
   * @return unitlength
   */
  @JsonProperty("unitlength")
  public String getUnitlength() {
    return unitlength;
  }

  /**
   * @param value unitlength
   */
  @JsonProperty("unitlength")
  public void setUnitlength(String value) {
    this.unitlength = value;
  }

  /** Wire field unitwidth. */
  @JsonProperty("unitwidth")
  private String unitwidth;

  /**
   * @return unitwidth
   */
  @JsonProperty("unitwidth")
  public String getUnitwidth() {
    return unitwidth;
  }

  /**
   * @param value unitwidth
   */
  @JsonProperty("unitwidth")
  public void setUnitwidth(String value) {
    this.unitwidth = value;
  }

  /** Wire field unitheight. */
  @JsonProperty("unitheight")
  private String unitheight;

  /**
   * @return unitheight
   */
  @JsonProperty("unitheight")
  public String getUnitheight() {
    return unitheight;
  }

  /**
   * @param value unitheight
   */
  @JsonProperty("unitheight")
  public void setUnitheight(String value) {
    this.unitheight = value;
  }

  /** Wire field materialshortname. */
  @JsonProperty("materialshortname")
  private String materialshortname;

  /**
   * @return materialshortname
   */
  @JsonProperty("materialshortname")
  public String getMaterialshortname() {
    return materialshortname;
  }

  /**
   * @param value materialshortname
   */
  @JsonProperty("materialshortname")
  public void setMaterialshortname(String value) {
    this.materialshortname = value;
  }

  /** Wire field materialmnecode. */
  @JsonProperty("materialmnecode")
  private String materialmnecode;

  /**
   * @return materialmnecode
   */
  @JsonProperty("materialmnecode")
  public String getMaterialmnecode() {
    return materialmnecode;
  }

  /**
   * @param value materialmnecode
   */
  @JsonProperty("materialmnecode")
  public void setMaterialmnecode(String value) {
    this.materialmnecode = value;
  }

  /** Wire field wc. */
  @JsonProperty("wc")
  private String wc;

  /**
   * @return wc
   */
  @JsonProperty("wc")
  public String getWc() {
    return wc;
  }

  /**
   * @param value wc
   */
  @JsonProperty("wc")
  public void setWc(String value) {
    this.wc = value;
  }

  /** Wire field material_file. */
  @JsonProperty("material_file")
  private List<FileInfo> material_file;

  /**
   * @return material_file
   */
  @JsonProperty("material_file")
  public List<FileInfo> getMaterial_file() {
    return material_file;
  }

  /**
   * @param value material_file
   */
  @JsonProperty("material_file")
  public void setMaterial_file(List<FileInfo> value) {
    this.material_file = value;
  }

  /**
   * Wire model for MaterialImage.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class MaterialImage {
    /** Wire field file_info. */
    @JsonProperty("file_info")
    private String file_info;

    /**
     * @return file_info
     */
    @JsonProperty("file_info")
    public String getFile_info() {
      return file_info;
    }

    /**
     * @param value file_info
     */
    @JsonProperty("file_info")
    public void setFile_info(String value) {
      this.file_info = value;
    }

    /** Wire field file_name. */
    @JsonProperty("file_name")
    private String file_name;

    /**
     * @return file_name
     */
    @JsonProperty("file_name")
    public String getFile_name() {
      return file_name;
    }

    /**
     * @param value file_name
     */
    @JsonProperty("file_name")
    public void setFile_name(String value) {
      this.file_name = value;
    }

    /** Wire field file_size. */
    @JsonProperty("file_size")
    private String file_size;

    /**
     * @return file_size
     */
    @JsonProperty("file_size")
    public String getFile_size() {
      return file_size;
    }

    /**
     * @param value file_size
     */
    @JsonProperty("file_size")
    public void setFile_size(String value) {
      this.file_size = value;
    }

    /** Wire field file_type. */
    @JsonProperty("file_type")
    private String file_type;

    /**
     * @return file_type
     */
    @JsonProperty("file_type")
    public String getFile_type() {
      return file_type;
    }

    /**
     * @param value file_type
     */
    @JsonProperty("file_type")
    public void setFile_type(String value) {
      this.file_type = value;
    }

    /** Wire field file_ts. */
    @JsonProperty("file_ts")
    private String file_ts;

    /**
     * @return file_ts
     */
    @JsonProperty("file_ts")
    public String getFile_ts() {
      return file_ts;
    }

    /**
     * @param value file_ts
     */
    @JsonProperty("file_ts")
    public void setFile_ts(String value) {
      this.file_ts = value;
    }
  }

  /**
   * Wire model for FileInfo.
   *
   * @author smallstrides
   */
  @JsonInclude(JsonInclude.Include.NON_NULL)
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class FileInfo {
    /** Wire field file_downloadurl. */
    @JsonProperty("file_downloadurl")
    private String file_downloadurl;

    /**
     * @return file_downloadurl
     */
    @JsonProperty("file_downloadurl")
    public String getFile_downloadurl() {
      return file_downloadurl;
    }

    /**
     * @param value file_downloadurl
     */
    @JsonProperty("file_downloadurl")
    public void setFile_downloadurl(String value) {
      this.file_downloadurl = value;
    }

    /** Wire field file_name. */
    @JsonProperty("file_name")
    private String file_name;

    /**
     * @return file_name
     */
    @JsonProperty("file_name")
    public String getFile_name() {
      return file_name;
    }

    /**
     * @param value file_name
     */
    @JsonProperty("file_name")
    public void setFile_name(String value) {
      this.file_name = value;
    }

    /** Wire field file_size. */
    @JsonProperty("file_size")
    private String file_size;

    /**
     * @return file_size
     */
    @JsonProperty("file_size")
    public String getFile_size() {
      return file_size;
    }

    /**
     * @param value file_size
     */
    @JsonProperty("file_size")
    public void setFile_size(String value) {
      this.file_size = value;
    }

    /** Wire field file_type. */
    @JsonProperty("file_type")
    private String file_type;

    /**
     * @return file_type
     */
    @JsonProperty("file_type")
    public String getFile_type() {
      return file_type;
    }

    /**
     * @param value file_type
     */
    @JsonProperty("file_type")
    public void setFile_type(String value) {
      this.file_type = value;
    }

    /** Wire field file_ts. */
    @JsonProperty("file_ts")
    private String file_ts;

    /**
     * @return file_ts
     */
    @JsonProperty("file_ts")
    public String getFile_ts() {
      return file_ts;
    }

    /**
     * @param value file_ts
     */
    @JsonProperty("file_ts")
    public void setFile_ts(String value) {
      this.file_ts = value;
    }
  }
}
