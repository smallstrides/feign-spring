package cn.smallstrides.feign.spring.bip.supplychain.purchase.order.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

/**
 * Purchase order line. Required quantities and prices follow the quoted decimal example.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderSaveLine {

  /** BIP field barriveclose. */
  @JsonProperty("barriveclose")
  private Boolean barriveclose;

  /** @return barriveclose */
  public Boolean getBarriveclose() {
    return barriveclose;
  }

  /** @param value barriveclose */
  public void setBarriveclose(Boolean value) {
    this.barriveclose = value;
  }

  /** BIP field bborrowpur. */
  @JsonProperty("bborrowpur")
  private Boolean bborrowpur;

  /** @return bborrowpur */
  public Boolean getBborrowpur() {
    return bborrowpur;
  }

  /** @param value bborrowpur */
  public void setBborrowpur(Boolean value) {
    this.bborrowpur = value;
  }

  /** BIP field binvoiceclose. */
  @JsonProperty("binvoiceclose")
  private Boolean binvoiceclose;

  /** @return binvoiceclose */
  public Boolean getBinvoiceclose() {
    return binvoiceclose;
  }

  /** @param value binvoiceclose */
  public void setBinvoiceclose(Boolean value) {
    this.binvoiceclose = value;
  }

  /** BIP field blargess. */
  @JsonProperty("blargess")
  private Boolean blargess;

  /** @return blargess */
  public Boolean getBlargess() {
    return blargess;
  }

  /** @param value blargess */
  public void setBlargess(Boolean value) {
    this.blargess = value;
  }

  /** BIP field bpayclose. */
  @JsonProperty("bpayclose")
  private Boolean bpayclose;

  /** @return bpayclose */
  public Boolean getBpayclose() {
    return bpayclose;
  }

  /** @param value bpayclose */
  public void setBpayclose(Boolean value) {
    this.bpayclose = value;
  }

  /** BIP field breceiveplan. */
  @JsonProperty("breceiveplan")
  private Boolean breceiveplan;

  /** @return breceiveplan */
  public Boolean getBreceiveplan() {
    return breceiveplan;
  }

  /** @param value breceiveplan */
  public void setBreceiveplan(Boolean value) {
    this.breceiveplan = value;
  }

  /** BIP field bstockclose. */
  @JsonProperty("bstockclose")
  private Boolean bstockclose;

  /** @return bstockclose */
  public Boolean getBstockclose() {
    return bstockclose;
  }

  /** @param value bstockclose */
  public void setBstockclose(Boolean value) {
    this.bstockclose = value;
  }

  /** BIP field btransclosed. */
  @JsonProperty("btransclosed")
  private Boolean btransclosed;

  /** @return btransclosed */
  public Boolean getBtransclosed() {
    return btransclosed;
  }

  /** @param value btransclosed */
  public void setBtransclosed(Boolean value) {
    this.btransclosed = value;
  }

  /** BIP field btriatradeflag. */
  @JsonProperty("btriatradeflag")
  private Boolean btriatradeflag;

  /** @return btriatradeflag */
  public Boolean getBtriatradeflag() {
    return btriatradeflag;
  }

  /** @param value btriatradeflag */
  public void setBtriatradeflag(Boolean value) {
    this.btriatradeflag = value;
  }

  /** BIP field casscustid. */
  @JsonProperty("casscustid")
  private String casscustid;

  /** @return casscustid */
  public String getCasscustid() {
    return casscustid;
  }

  /** @param value casscustid */
  public void setCasscustid(String value) {
    this.casscustid = value;
  }

  /** BIP field castunitid. */
  @JsonProperty("castunitid")
  private String castunitid;

  /** @return castunitid */
  public String getCastunitid() {
    return castunitid;
  }

  /** @param value castunitid */
  public void setCastunitid(String value) {
    this.castunitid = value;
  }

  /** BIP field ccontractid. */
  @JsonProperty("ccontractid")
  private String ccontractid;

  /** @return ccontractid */
  public String getCcontractid() {
    return ccontractid;
  }

  /** @param value ccontractid */
  public void setCcontractid(String value) {
    this.ccontractid = value;
  }

  /** BIP field ccontractrowid. */
  @JsonProperty("ccontractrowid")
  private String ccontractrowid;

  /** @return ccontractrowid */
  public String getCcontractrowid() {
    return ccontractrowid;
  }

  /** @param value ccontractrowid */
  public void setCcontractrowid(String value) {
    this.ccontractrowid = value;
  }

  /** BIP field ccurrencyid. */
  @JsonProperty("ccurrencyid")
  private String ccurrencyid;

  /** @return ccurrencyid */
  public String getCcurrencyid() {
    return ccurrencyid;
  }

  /** @param value ccurrencyid */
  public void setCcurrencyid(String value) {
    this.ccurrencyid = value;
  }

  /** BIP field cdestiareaid. */
  @JsonProperty("cdestiareaid")
  private String cdestiareaid;

  /** @return cdestiareaid */
  public String getCdestiareaid() {
    return cdestiareaid;
  }

  /** @param value cdestiareaid */
  public void setCdestiareaid(String value) {
    this.cdestiareaid = value;
  }

  /** BIP field cdesticountryid. */
  @JsonProperty("cdesticountryid")
  private String cdesticountryid;

  /** @return cdesticountryid */
  public String getCdesticountryid() {
    return cdesticountryid;
  }

  /** @param value cdesticountryid */
  public void setCdesticountryid(String value) {
    this.cdesticountryid = value;
  }

  /** BIP field cdevaddrid. */
  @JsonProperty("cdevaddrid")
  private String cdevaddrid;

  /** @return cdevaddrid */
  public String getCdevaddrid() {
    return cdevaddrid;
  }

  /** @param value cdevaddrid */
  public void setCdevaddrid(String value) {
    this.cdevaddrid = value;
  }

  /** BIP field cdevareaid. */
  @JsonProperty("cdevareaid")
  private String cdevareaid;

  /** @return cdevareaid */
  public String getCdevareaid() {
    return cdevareaid;
  }

  /** @param value cdevareaid */
  public void setCdevareaid(String value) {
    this.cdevareaid = value;
  }

  /** BIP field cecbillbid. */
  @JsonProperty("cecbillbid")
  private String cecbillbid;

  /** @return cecbillbid */
  public String getCecbillbid() {
    return cecbillbid;
  }

  /** @param value cecbillbid */
  public void setCecbillbid(String value) {
    this.cecbillbid = value;
  }

  /** BIP field cecbillid. */
  @JsonProperty("cecbillid")
  private String cecbillid;

  /** @return cecbillid */
  public String getCecbillid() {
    return cecbillid;
  }

  /** @param value cecbillid */
  public void setCecbillid(String value) {
    this.cecbillid = value;
  }

  /** BIP field cectypecode. */
  @JsonProperty("cectypecode")
  private String cectypecode;

  /** @return cectypecode */
  public String getCectypecode() {
    return cectypecode;
  }

  /** @param value cectypecode */
  public void setCectypecode(String value) {
    this.cectypecode = value;
  }

  /** BIP field cffileid. */
  @JsonProperty("cffileid")
  private String cffileid;

  /** @return cffileid */
  public String getCffileid() {
    return cffileid;
  }

  /** @param value cffileid */
  public void setCffileid(String value) {
    this.cffileid = value;
  }

  /** BIP field cfirstbid. */
  @JsonProperty("cfirstbid")
  private String cfirstbid;

  /** @return cfirstbid */
  public String getCfirstbid() {
    return cfirstbid;
  }

  /** @param value cfirstbid */
  public void setCfirstbid(String value) {
    this.cfirstbid = value;
  }

  /** BIP field cfirstid. */
  @JsonProperty("cfirstid")
  private String cfirstid;

  /** @return cfirstid */
  public String getCfirstid() {
    return cfirstid;
  }

  /** @param value cfirstid */
  public void setCfirstid(String value) {
    this.cfirstid = value;
  }

  /** BIP field cfirsttypecode. */
  @JsonProperty("cfirsttypecode")
  private String cfirsttypecode;

  /** @return cfirsttypecode */
  public String getCfirsttypecode() {
    return cfirsttypecode;
  }

  /** @param value cfirsttypecode */
  public void setCfirsttypecode(String value) {
    this.cfirsttypecode = value;
  }

  /** BIP field chandler. */
  @JsonProperty("chandler")
  private String chandler;

  /** @return chandler */
  public String getChandler() {
    return chandler;
  }

  /** @param value chandler */
  public void setChandler(String value) {
    this.chandler = value;
  }

  /** BIP field corigareaid. */
  @JsonProperty("corigareaid")
  private String corigareaid;

  /** @return corigareaid */
  public String getCorigareaid() {
    return corigareaid;
  }

  /** @param value corigareaid */
  public void setCorigareaid(String value) {
    this.corigareaid = value;
  }

  /** BIP field corigcountryid. */
  @JsonProperty("corigcountryid")
  private String corigcountryid;

  /** @return corigcountryid */
  public String getCorigcountryid() {
    return corigcountryid;
  }

  /** @param value corigcountryid */
  public void setCorigcountryid(String value) {
    this.corigcountryid = value;
  }

  /** BIP field corigcurrencyid. */
  @JsonProperty("corigcurrencyid")
  private String corigcurrencyid;

  /** @return corigcurrencyid */
  public String getCorigcurrencyid() {
    return corigcurrencyid;
  }

  /** @param value corigcurrencyid */
  public void setCorigcurrencyid(String value) {
    this.corigcurrencyid = value;
  }

  /** BIP field cpraybillbid. */
  @JsonProperty("cpraybillbid")
  private String cpraybillbid;

  /** @return cpraybillbid */
  public String getCpraybillbid() {
    return cpraybillbid;
  }

  /** @param value cpraybillbid */
  public void setCpraybillbid(String value) {
    this.cpraybillbid = value;
  }

  /** BIP field cpraybillcode. */
  @JsonProperty("cpraybillcode")
  private String cpraybillcode;

  /** @return cpraybillcode */
  public String getCpraybillcode() {
    return cpraybillcode;
  }

  /** @param value cpraybillcode */
  public void setCpraybillcode(String value) {
    this.cpraybillcode = value;
  }

  /** BIP field cpraybillhid. */
  @JsonProperty("cpraybillhid")
  private String cpraybillhid;

  /** @return cpraybillhid */
  public String getCpraybillhid() {
    return cpraybillhid;
  }

  /** @param value cpraybillhid */
  public void setCpraybillhid(String value) {
    this.cpraybillhid = value;
  }

  /** BIP field cpraybillrowno. */
  @JsonProperty("cpraybillrowno")
  private String cpraybillrowno;

  /** @return cpraybillrowno */
  public String getCpraybillrowno() {
    return cpraybillrowno;
  }

  /** @param value cpraybillrowno */
  public void setCpraybillrowno(String value) {
    this.cpraybillrowno = value;
  }

  /** BIP field cpraytypecode. */
  @JsonProperty("cpraytypecode")
  private String cpraytypecode;

  /** @return cpraytypecode */
  public String getCpraytypecode() {
    return cpraytypecode;
  }

  /** @param value cpraytypecode */
  public void setCpraytypecode(String value) {
    this.cpraytypecode = value;
  }

  /** BIP field cpriceaudit_bb1id. */
  @JsonProperty("cpriceaudit_bb1id")
  private String cpriceaudit_bb1id;

  /** @return cpriceaudit_bb1id */
  public String getCpriceaudit_bb1id() {
    return cpriceaudit_bb1id;
  }

  /** @param value cpriceaudit_bb1id */
  public void setCpriceaudit_bb1id(String value) {
    this.cpriceaudit_bb1id = value;
  }

  /** BIP field cpriceaudit_bid. */
  @JsonProperty("cpriceaudit_bid")
  private String cpriceaudit_bid;

  /** @return cpriceaudit_bid */
  public String getCpriceaudit_bid() {
    return cpriceaudit_bid;
  }

  /** @param value cpriceaudit_bid */
  public void setCpriceaudit_bid(String value) {
    this.cpriceaudit_bid = value;
  }

  /** BIP field cpriceauditid. */
  @JsonProperty("cpriceauditid")
  private String cpriceauditid;

  /** @return cpriceauditid */
  public String getCpriceauditid() {
    return cpriceauditid;
  }

  /** @param value cpriceauditid */
  public void setCpriceauditid(String value) {
    this.cpriceauditid = value;
  }

  /** BIP field cproductorid. */
  @JsonProperty("cproductorid")
  private String cproductorid;

  /** @return cproductorid */
  public String getCproductorid() {
    return cproductorid;
  }

  /** @param value cproductorid */
  public void setCproductorid(String value) {
    this.cproductorid = value;
  }

  /** BIP field cprojectid. */
  @JsonProperty("cprojectid")
  private String cprojectid;

  /** @return cprojectid */
  public String getCprojectid() {
    return cprojectid;
  }

  /** @param value cprojectid */
  public void setCprojectid(String value) {
    this.cprojectid = value;
  }

  /** BIP field cprojecttaskid. */
  @JsonProperty("cprojecttaskid")
  private String cprojecttaskid;

  /** @return cprojecttaskid */
  public String getCprojecttaskid() {
    return cprojecttaskid;
  }

  /** @param value cprojecttaskid */
  public void setCprojecttaskid(String value) {
    this.cprojecttaskid = value;
  }

  /** BIP field cqpbaseschemeid. */
  @JsonProperty("cqpbaseschemeid")
  private String cqpbaseschemeid;

  /** @return cqpbaseschemeid */
  public String getCqpbaseschemeid() {
    return cqpbaseschemeid;
  }

  /** @param value cqpbaseschemeid */
  public void setCqpbaseschemeid(String value) {
    this.cqpbaseschemeid = value;
  }

  /** BIP field cqtunitid. */
  @JsonProperty("cqtunitid")
  private String cqtunitid;

  /** @return cqtunitid */
  public String getCqtunitid() {
    return cqtunitid;
  }

  /** @param value cqtunitid */
  public void setCqtunitid(String value) {
    this.cqtunitid = value;
  }

  /** BIP field cqualitylevelid. */
  @JsonProperty("cqualitylevelid")
  private String cqualitylevelid;

  /** @return cqualitylevelid */
  public String getCqualitylevelid() {
    return cqualitylevelid;
  }

  /** @param value cqualitylevelid */
  public void setCqualitylevelid(String value) {
    this.cqualitylevelid = value;
  }

  /** BIP field crececountryid. */
  @JsonProperty("crececountryid")
  private String crececountryid;

  /** @return crececountryid */
  public String getCrececountryid() {
    return crececountryid;
  }

  /** @param value crececountryid */
  public void setCrececountryid(String value) {
    this.crececountryid = value;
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

  /** BIP field csendcountryid. */
  @JsonProperty("csendcountryid")
  private String csendcountryid;

  /** @return csendcountryid */
  public String getCsendcountryid() {
    return csendcountryid;
  }

  /** @param value csendcountryid */
  public void setCsendcountryid(String value) {
    this.csendcountryid = value;
  }

  /** BIP field csourcebid. */
  @JsonProperty("csourcebid")
  private String csourcebid;

  /** @return csourcebid */
  public String getCsourcebid() {
    return csourcebid;
  }

  /** @param value csourcebid */
  public void setCsourcebid(String value) {
    this.csourcebid = value;
  }

  /** BIP field csourceid. */
  @JsonProperty("csourceid")
  private String csourceid;

  /** @return csourceid */
  public String getCsourceid() {
    return csourceid;
  }

  /** @param value csourceid */
  public void setCsourceid(String value) {
    this.csourceid = value;
  }

  /** BIP field csourcetypecode. */
  @JsonProperty("csourcetypecode")
  private String csourcetypecode;

  /** @return csourcetypecode */
  public String getCsourcetypecode() {
    return csourcetypecode;
  }

  /** @param value csourcetypecode */
  public void setCsourcetypecode(String value) {
    this.csourcetypecode = value;
  }

  /** BIP field ctaxcodeid. */
  @JsonProperty("ctaxcodeid")
  private String ctaxcodeid;

  /** @return ctaxcodeid */
  public String getCtaxcodeid() {
    return ctaxcodeid;
  }

  /** @param value ctaxcodeid */
  public void setCtaxcodeid(String value) {
    this.ctaxcodeid = value;
  }

  /** BIP field ctaxcountryid. */
  @JsonProperty("ctaxcountryid")
  private String ctaxcountryid;

  /** @return ctaxcountryid */
  public String getCtaxcountryid() {
    return ctaxcountryid;
  }

  /** @param value ctaxcountryid */
  public void setCtaxcountryid(String value) {
    this.ctaxcountryid = value;
  }

  /** BIP field cunitid. */
  @JsonProperty("cunitid")
  private String cunitid;

  /** @return cunitid */
  public String getCunitid() {
    return cunitid;
  }

  /** @param value cunitid */
  public void setCunitid(String value) {
    this.cunitid = value;
  }

  /** BIP field cvenddevaddrid. */
  @JsonProperty("cvenddevaddrid")
  private String cvenddevaddrid;

  /** @return cvenddevaddrid */
  public String getCvenddevaddrid() {
    return cvenddevaddrid;
  }

  /** @param value cvenddevaddrid */
  public void setCvenddevaddrid(String value) {
    this.cvenddevaddrid = value;
  }

  /** BIP field cvenddevareaid. */
  @JsonProperty("cvenddevareaid")
  private String cvenddevareaid;

  /** @return cvenddevareaid */
  public String getCvenddevareaid() {
    return cvenddevareaid;
  }

  /** @param value cvenddevareaid */
  public void setCvenddevareaid(String value) {
    this.cvenddevareaid = value;
  }

  /** Order date. */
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

  /** BIP field dconfirmdate. */
  @JsonProperty("dconfirmdate")
  private String dconfirmdate;

  /** @return dconfirmdate */
  public String getDconfirmdate() {
    return dconfirmdate;
  }

  /** @param value dconfirmdate */
  public void setDconfirmdate(String value) {
    this.dconfirmdate = value;
  }

  /** BIP field dcorrectdate. */
  @JsonProperty("dcorrectdate")
  private String dcorrectdate;

  /** @return dcorrectdate */
  public String getDcorrectdate() {
    return dcorrectdate;
  }

  /** @param value dcorrectdate */
  public void setDcorrectdate(String value) {
    this.dcorrectdate = value;
  }

  /** BIP field dorigplanarrvdate. */
  @JsonProperty("dorigplanarrvdate")
  private String dorigplanarrvdate;

  /** @return dorigplanarrvdate */
  public String getDorigplanarrvdate() {
    return dorigplanarrvdate;
  }

  /** @param value dorigplanarrvdate */
  public void setDorigplanarrvdate(String value) {
    this.dorigplanarrvdate = value;
  }

  /** Planned arrival date. */
  @JsonProperty("dplanarrvdate")
  private String dplanarrvdate;

  /** @return dplanarrvdate */
  public String getDplanarrvdate() {
    return dplanarrvdate;
  }

  /** @param value dplanarrvdate */
  public void setDplanarrvdate(String value) {
    this.dplanarrvdate = value;
  }

  /** BIP field factpurtype. */
  @JsonProperty("factpurtype")
  private Integer factpurtype;

  /** @return factpurtype */
  public Integer getFactpurtype() {
    return factpurtype;
  }

  /** @param value factpurtype */
  public void setFactpurtype(Integer value) {
    this.factpurtype = value;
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

  /** BIP field fisactive. */
  @JsonProperty("fisactive")
  private Integer fisactive;

  /** @return fisactive */
  public Integer getFisactive() {
    return fisactive;
  }

  /** @param value fisactive */
  public void setFisactive(Integer value) {
    this.fisactive = value;
  }

  /** BIP field fneedpurtype. */
  @JsonProperty("fneedpurtype")
  private Integer fneedpurtype;

  /** @return fneedpurtype */
  public Integer getFneedpurtype() {
    return fneedpurtype;
  }

  /** @param value fneedpurtype */
  public void setFneedpurtype(Integer value) {
    this.fneedpurtype = value;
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

  /** BIP field istorestatus. */
  @JsonProperty("istorestatus")
  private Integer istorestatus;

  /** @return istorestatus */
  public Integer getIstorestatus() {
    return istorestatus;
  }

  /** @param value istorestatus */
  public void setIstorestatus(Integer value) {
    this.istorestatus = value;
  }

  /** BIP field nacccancelinvmny. */
  @JsonProperty("nacccancelinvmny")
  private BigDecimal nacccancelinvmny;

  /** @return nacccancelinvmny */
  public BigDecimal getNacccancelinvmny() {
    return nacccancelinvmny;
  }

  /** @param value nacccancelinvmny */
  public void setNacccancelinvmny(BigDecimal value) {
    this.nacccancelinvmny = value;
  }

  /** BIP field naccumarrvnum. */
  @JsonProperty("naccumarrvnum")
  private BigDecimal naccumarrvnum;

  /** @return naccumarrvnum */
  public BigDecimal getNaccumarrvnum() {
    return naccumarrvnum;
  }

  /** @param value naccumarrvnum */
  public void setNaccumarrvnum(BigDecimal value) {
    this.naccumarrvnum = value;
  }

  /** BIP field naccumdevnum. */
  @JsonProperty("naccumdevnum")
  private BigDecimal naccumdevnum;

  /** @return naccumdevnum */
  public BigDecimal getNaccumdevnum() {
    return naccumdevnum;
  }

  /** @param value naccumdevnum */
  public void setNaccumdevnum(BigDecimal value) {
    this.naccumdevnum = value;
  }

  /** BIP field naccuminvoicemny. */
  @JsonProperty("naccuminvoicemny")
  private BigDecimal naccuminvoicemny;

  /** @return naccuminvoicemny */
  public BigDecimal getNaccuminvoicemny() {
    return naccuminvoicemny;
  }

  /** @param value naccuminvoicemny */
  public void setNaccuminvoicemny(BigDecimal value) {
    this.naccuminvoicemny = value;
  }

  /** BIP field naccuminvoicenum. */
  @JsonProperty("naccuminvoicenum")
  private BigDecimal naccuminvoicenum;

  /** @return naccuminvoicenum */
  public BigDecimal getNaccuminvoicenum() {
    return naccuminvoicenum;
  }

  /** @param value naccuminvoicenum */
  public void setNaccuminvoicenum(BigDecimal value) {
    this.naccuminvoicenum = value;
  }

  /** BIP field naccumpickupnum. */
  @JsonProperty("naccumpickupnum")
  private BigDecimal naccumpickupnum;

  /** @return naccumpickupnum */
  public BigDecimal getNaccumpickupnum() {
    return naccumpickupnum;
  }

  /** @param value naccumpickupnum */
  public void setNaccumpickupnum(BigDecimal value) {
    this.naccumpickupnum = value;
  }

  /** BIP field naccumrpnum. */
  @JsonProperty("naccumrpnum")
  private BigDecimal naccumrpnum;

  /** @return naccumrpnum */
  public BigDecimal getNaccumrpnum() {
    return naccumrpnum;
  }

  /** @param value naccumrpnum */
  public void setNaccumrpnum(BigDecimal value) {
    this.naccumrpnum = value;
  }

  /** BIP field naccumstorenum. */
  @JsonProperty("naccumstorenum")
  private BigDecimal naccumstorenum;

  /** @return naccumstorenum */
  public BigDecimal getNaccumstorenum() {
    return naccumstorenum;
  }

  /** @param value naccumstorenum */
  public void setNaccumstorenum(BigDecimal value) {
    this.naccumstorenum = value;
  }

  /** BIP field naccumwastnum. */
  @JsonProperty("naccumwastnum")
  private BigDecimal naccumwastnum;

  /** @return naccumwastnum */
  public BigDecimal getNaccumwastnum() {
    return naccumwastnum;
  }

  /** @param value naccumwastnum */
  public void setNaccumwastnum(BigDecimal value) {
    this.naccumwastnum = value;
  }

  /** Quantity (required for creation). */
  @JsonProperty("nastnum")
  @JsonFormat(shape = JsonFormat.Shape.STRING)
  private BigDecimal nastnum;

  /** @return nastnum */
  public BigDecimal getNastnum() {
    return nastnum;
  }

  /** @param value nastnum */
  public void setNastnum(BigDecimal value) {
    this.nastnum = value;
  }

  /** BIP field nbackarrvnum. */
  @JsonProperty("nbackarrvnum")
  private BigDecimal nbackarrvnum;

  /** @return nbackarrvnum */
  public BigDecimal getNbackarrvnum() {
    return nbackarrvnum;
  }

  /** @param value nbackarrvnum */
  public void setNbackarrvnum(BigDecimal value) {
    this.nbackarrvnum = value;
  }

  /** BIP field nbackstorenum. */
  @JsonProperty("nbackstorenum")
  private BigDecimal nbackstorenum;

  /** @return nbackstorenum */
  public BigDecimal getNbackstorenum() {
    return nbackstorenum;
  }

  /** @param value nbackstorenum */
  public void setNbackstorenum(BigDecimal value) {
    this.nbackstorenum = value;
  }

  /** BIP field ncalcostmny. */
  @JsonProperty("ncalcostmny")
  private BigDecimal ncalcostmny;

  /** @return ncalcostmny */
  public BigDecimal getNcalcostmny() {
    return ncalcostmny;
  }

  /** @param value ncalcostmny */
  public void setNcalcostmny(BigDecimal value) {
    this.ncalcostmny = value;
  }

  /** BIP field ncaltaxmny. */
  @JsonProperty("ncaltaxmny")
  private BigDecimal ncaltaxmny;

  /** @return ncaltaxmny */
  public BigDecimal getNcaltaxmny() {
    return ncaltaxmny;
  }

  /** @param value ncaltaxmny */
  public void setNcaltaxmny(BigDecimal value) {
    this.ncaltaxmny = value;
  }

  /** BIP field ncanarrivenum. */
  @JsonProperty("ncanarrivenum")
  private BigDecimal ncanarrivenum;

  /** @return ncanarrivenum */
  public BigDecimal getNcanarrivenum() {
    return ncanarrivenum;
  }

  /** @param value ncanarrivenum */
  public void setNcanarrivenum(BigDecimal value) {
    this.ncanarrivenum = value;
  }

  /** BIP field ncaninnum. */
  @JsonProperty("ncaninnum")
  private BigDecimal ncaninnum;

  /** @return ncaninnum */
  public BigDecimal getNcaninnum() {
    return ncaninnum;
  }

  /** @param value ncaninnum */
  public void setNcaninnum(BigDecimal value) {
    this.ncaninnum = value;
  }

  /** BIP field ncaninvoicenum. */
  @JsonProperty("ncaninvoicenum")
  private BigDecimal ncaninvoicenum;

  /** @return ncaninvoicenum */
  public BigDecimal getNcaninvoicenum() {
    return ncaninvoicenum;
  }

  /** @param value ncaninvoicenum */
  public void setNcaninvoicenum(BigDecimal value) {
    this.ncaninvoicenum = value;
  }

  /** BIP field nconfirmmny. */
  @JsonProperty("nconfirmmny")
  private BigDecimal nconfirmmny;

  /** @return nconfirmmny */
  public BigDecimal getNconfirmmny() {
    return nconfirmmny;
  }

  /** @param value nconfirmmny */
  public void setNconfirmmny(BigDecimal value) {
    this.nconfirmmny = value;
  }

  /** BIP field nconfirmnum. */
  @JsonProperty("nconfirmnum")
  private BigDecimal nconfirmnum;

  /** @return nconfirmnum */
  public BigDecimal getNconfirmnum() {
    return nconfirmnum;
  }

  /** @param value nconfirmnum */
  public void setNconfirmnum(BigDecimal value) {
    this.nconfirmnum = value;
  }

  /** BIP field nexchangerate. */
  @JsonProperty("nexchangerate")
  private BigDecimal nexchangerate;

  /** @return nexchangerate */
  public BigDecimal getNexchangerate() {
    return nexchangerate;
  }

  /** @param value nexchangerate */
  public void setNexchangerate(BigDecimal value) {
    this.nexchangerate = value;
  }

  /** BIP field nfeemny. */
  @JsonProperty("nfeemny")
  private BigDecimal nfeemny;

  /** @return nfeemny */
  public BigDecimal getNfeemny() {
    return nfeemny;
  }

  /** @param value nfeemny */
  public void setNfeemny(BigDecimal value) {
    this.nfeemny = value;
  }

  /** BIP field nglobalexchgrate. */
  @JsonProperty("nglobalexchgrate")
  private BigDecimal nglobalexchgrate;

  /** @return nglobalexchgrate */
  public BigDecimal getNglobalexchgrate() {
    return nglobalexchgrate;
  }

  /** @param value nglobalexchgrate */
  public void setNglobalexchgrate(BigDecimal value) {
    this.nglobalexchgrate = value;
  }

  /** BIP field nglobalmny. */
  @JsonProperty("nglobalmny")
  private BigDecimal nglobalmny;

  /** @return nglobalmny */
  public BigDecimal getNglobalmny() {
    return nglobalmny;
  }

  /** @param value nglobalmny */
  public void setNglobalmny(BigDecimal value) {
    this.nglobalmny = value;
  }

  /** BIP field nglobaltaxmny. */
  @JsonProperty("nglobaltaxmny")
  private BigDecimal nglobaltaxmny;

  /** @return nglobaltaxmny */
  public BigDecimal getNglobaltaxmny() {
    return nglobaltaxmny;
  }

  /** @param value nglobaltaxmny */
  public void setNglobaltaxmny(BigDecimal value) {
    this.nglobaltaxmny = value;
  }

  /** BIP field ngroupexchgrate. */
  @JsonProperty("ngroupexchgrate")
  private BigDecimal ngroupexchgrate;

  /** @return ngroupexchgrate */
  public BigDecimal getNgroupexchgrate() {
    return ngroupexchgrate;
  }

  /** @param value ngroupexchgrate */
  public void setNgroupexchgrate(BigDecimal value) {
    this.ngroupexchgrate = value;
  }

  /** BIP field ngroupmny. */
  @JsonProperty("ngroupmny")
  private BigDecimal ngroupmny;

  /** @return ngroupmny */
  public BigDecimal getNgroupmny() {
    return ngroupmny;
  }

  /** @param value ngroupmny */
  public void setNgroupmny(BigDecimal value) {
    this.ngroupmny = value;
  }

  /** BIP field ngrouptaxmny. */
  @JsonProperty("ngrouptaxmny")
  private BigDecimal ngrouptaxmny;

  /** @return ngrouptaxmny */
  public BigDecimal getNgrouptaxmny() {
    return ngrouptaxmny;
  }

  /** @param value ngrouptaxmny */
  public void setNgrouptaxmny(BigDecimal value) {
    this.ngrouptaxmny = value;
  }

  /** BIP field nitemdiscountrate. */
  @JsonProperty("nitemdiscountrate")
  private BigDecimal nitemdiscountrate;

  /** @return nitemdiscountrate */
  public BigDecimal getNitemdiscountrate() {
    return nitemdiscountrate;
  }

  /** @param value nitemdiscountrate */
  public void setNitemdiscountrate(BigDecimal value) {
    this.nitemdiscountrate = value;
  }

  /** BIP field nmaxprice. */
  @JsonProperty("nmaxprice")
  private BigDecimal nmaxprice;

  /** @return nmaxprice */
  public BigDecimal getNmaxprice() {
    return nmaxprice;
  }

  /** @param value nmaxprice */
  public void setNmaxprice(BigDecimal value) {
    this.nmaxprice = value;
  }

  /** BIP field nmny. */
  @JsonProperty("nmny")
  private BigDecimal nmny;

  /** @return nmny */
  public BigDecimal getNmny() {
    return nmny;
  }

  /** @param value nmny */
  public void setNmny(BigDecimal value) {
    this.nmny = value;
  }

  /** BIP field nnetprice. */
  @JsonProperty("nnetprice")
  private BigDecimal nnetprice;

  /** @return nnetprice */
  public BigDecimal getNnetprice() {
    return nnetprice;
  }

  /** @param value nnetprice */
  public void setNnetprice(BigDecimal value) {
    this.nnetprice = value;
  }

  /** BIP field nnopayorgmny. */
  @JsonProperty("nnopayorgmny")
  private BigDecimal nnopayorgmny;

  /** @return nnopayorgmny */
  public BigDecimal getNnopayorgmny() {
    return nnopayorgmny;
  }

  /** @param value nnopayorgmny */
  public void setNnopayorgmny(BigDecimal value) {
    this.nnopayorgmny = value;
  }

  /** BIP field nnosubtax. */
  @JsonProperty("nnosubtax")
  private BigDecimal nnosubtax;

  /** @return nnosubtax */
  public BigDecimal getNnosubtax() {
    return nnosubtax;
  }

  /** @param value nnosubtax */
  public void setNnosubtax(BigDecimal value) {
    this.nnosubtax = value;
  }

  /** BIP field nnosubtaxrate. */
  @JsonProperty("nnosubtaxrate")
  private BigDecimal nnosubtaxrate;

  /** @return nnosubtaxrate */
  public BigDecimal getNnosubtaxrate() {
    return nnosubtaxrate;
  }

  /** @param value nnosubtaxrate */
  public void setNnosubtaxrate(BigDecimal value) {
    this.nnosubtaxrate = value;
  }

  /** BIP field nnum. */
  @JsonProperty("nnum")
  private BigDecimal nnum;

  /** @return nnum */
  public BigDecimal getNnum() {
    return nnum;
  }

  /** @param value nnum */
  public void setNnum(BigDecimal value) {
    this.nnum = value;
  }

  /** BIP field norigmny. */
  @JsonProperty("norigmny")
  private BigDecimal norigmny;

  /** @return norigmny */
  public BigDecimal getNorigmny() {
    return norigmny;
  }

  /** @param value norigmny */
  public void setNorigmny(BigDecimal value) {
    this.norigmny = value;
  }

  /** BIP field norignetprice. */
  @JsonProperty("norignetprice")
  private BigDecimal norignetprice;

  /** @return norignetprice */
  public BigDecimal getNorignetprice() {
    return norignetprice;
  }

  /** @param value norignetprice */
  public void setNorignetprice(BigDecimal value) {
    this.norignetprice = value;
  }

  /** BIP field norigordernum. */
  @JsonProperty("norigordernum")
  private BigDecimal norigordernum;

  /** @return norigordernum */
  public BigDecimal getNorigordernum() {
    return norigordernum;
  }

  /** @param value norigordernum */
  public void setNorigordernum(BigDecimal value) {
    this.norigordernum = value;
  }

  /** BIP field norigorderprice. */
  @JsonProperty("norigorderprice")
  private BigDecimal norigorderprice;

  /** @return norigorderprice */
  public BigDecimal getNorigorderprice() {
    return norigorderprice;
  }

  /** @param value norigorderprice */
  public void setNorigorderprice(BigDecimal value) {
    this.norigorderprice = value;
  }

  /** BIP field norigprice. */
  @JsonProperty("norigprice")
  private BigDecimal norigprice;

  /** @return norigprice */
  public BigDecimal getNorigprice() {
    return norigprice;
  }

  /** @param value norigprice */
  public void setNorigprice(BigDecimal value) {
    this.norigprice = value;
  }

  /** BIP field norigtaxmny. */
  @JsonProperty("norigtaxmny")
  private BigDecimal norigtaxmny;

  /** @return norigtaxmny */
  public BigDecimal getNorigtaxmny() {
    return norigtaxmny;
  }

  /** @param value norigtaxmny */
  public void setNorigtaxmny(BigDecimal value) {
    this.norigtaxmny = value;
  }

  /** BIP field norigtaxnetprice. */
  @JsonProperty("norigtaxnetprice")
  private BigDecimal norigtaxnetprice;

  /** @return norigtaxnetprice */
  public BigDecimal getNorigtaxnetprice() {
    return norigtaxnetprice;
  }

  /** @param value norigtaxnetprice */
  public void setNorigtaxnetprice(BigDecimal value) {
    this.norigtaxnetprice = value;
  }

  /** BIP field norigtaxprice. */
  @JsonProperty("norigtaxprice")
  private BigDecimal norigtaxprice;

  /** @return norigtaxprice */
  public BigDecimal getNorigtaxprice() {
    return norigtaxprice;
  }

  /** @param value norigtaxprice */
  public void setNorigtaxprice(BigDecimal value) {
    this.norigtaxprice = value;
  }

  /** BIP field npacknum. */
  @JsonProperty("npacknum")
  private BigDecimal npacknum;

  /** @return npacknum */
  public BigDecimal getNpacknum() {
    return npacknum;
  }

  /** @param value npacknum */
  public void setNpacknum(BigDecimal value) {
    this.npacknum = value;
  }

  /** BIP field nprice. */
  @JsonProperty("nprice")
  private BigDecimal nprice;

  /** @return nprice */
  public BigDecimal getNprice() {
    return nprice;
  }

  /** @param value nprice */
  public void setNprice(BigDecimal value) {
    this.nprice = value;
  }

  /** BIP field nqtnetprice. */
  @JsonProperty("nqtnetprice")
  private BigDecimal nqtnetprice;

  /** @return nqtnetprice */
  public BigDecimal getNqtnetprice() {
    return nqtnetprice;
  }

  /** @param value nqtnetprice */
  public void setNqtnetprice(BigDecimal value) {
    this.nqtnetprice = value;
  }

  /** BIP field nqtorignetprice. */
  @JsonProperty("nqtorignetprice")
  private BigDecimal nqtorignetprice;

  /** @return nqtorignetprice */
  public BigDecimal getNqtorignetprice() {
    return nqtorignetprice;
  }

  /** @param value nqtorignetprice */
  public void setNqtorignetprice(BigDecimal value) {
    this.nqtorignetprice = value;
  }

  /** Unit price excluding tax (required for creation). */
  @JsonProperty("nqtorigprice")
  @JsonFormat(shape = JsonFormat.Shape.STRING)
  private BigDecimal nqtorigprice;

  /** @return nqtorigprice */
  public BigDecimal getNqtorigprice() {
    return nqtorigprice;
  }

  /** @param value nqtorigprice */
  public void setNqtorigprice(BigDecimal value) {
    this.nqtorigprice = value;
  }

  /** BIP field nqtorigtaxnetprc. */
  @JsonProperty("nqtorigtaxnetprc")
  private BigDecimal nqtorigtaxnetprc;

  /** @return nqtorigtaxnetprc */
  public BigDecimal getNqtorigtaxnetprc() {
    return nqtorigtaxnetprc;
  }

  /** @param value nqtorigtaxnetprc */
  public void setNqtorigtaxnetprc(BigDecimal value) {
    this.nqtorigtaxnetprc = value;
  }

  /** Unit price including tax (required for creation). */
  @JsonProperty("nqtorigtaxprice")
  @JsonFormat(shape = JsonFormat.Shape.STRING)
  private BigDecimal nqtorigtaxprice;

  /** @return nqtorigtaxprice */
  public BigDecimal getNqtorigtaxprice() {
    return nqtorigtaxprice;
  }

  /** @param value nqtorigtaxprice */
  public void setNqtorigtaxprice(BigDecimal value) {
    this.nqtorigtaxprice = value;
  }

  /** BIP field nqtprice. */
  @JsonProperty("nqtprice")
  private BigDecimal nqtprice;

  /** @return nqtprice */
  public BigDecimal getNqtprice() {
    return nqtprice;
  }

  /** @param value nqtprice */
  public void setNqtprice(BigDecimal value) {
    this.nqtprice = value;
  }

  /** BIP field nqttaxnetprice. */
  @JsonProperty("nqttaxnetprice")
  private BigDecimal nqttaxnetprice;

  /** @return nqttaxnetprice */
  public BigDecimal getNqttaxnetprice() {
    return nqttaxnetprice;
  }

  /** @param value nqttaxnetprice */
  public void setNqttaxnetprice(BigDecimal value) {
    this.nqttaxnetprice = value;
  }

  /** BIP field nqttaxprice. */
  @JsonProperty("nqttaxprice")
  private BigDecimal nqttaxprice;

  /** @return nqttaxprice */
  public BigDecimal getNqttaxprice() {
    return nqttaxprice;
  }

  /** @param value nqttaxprice */
  public void setNqttaxprice(BigDecimal value) {
    this.nqttaxprice = value;
  }

  /** BIP field nqtunitnum. */
  @JsonProperty("nqtunitnum")
  private BigDecimal nqtunitnum;

  /** @return nqtunitnum */
  public BigDecimal getNqtunitnum() {
    return nqtunitnum;
  }

  /** @param value nqtunitnum */
  public void setNqtunitnum(BigDecimal value) {
    this.nqtunitnum = value;
  }

  /** BIP field nsendplannum. */
  @JsonProperty("nsendplannum")
  private BigDecimal nsendplannum;

  /** @return nsendplannum */
  public BigDecimal getNsendplannum() {
    return nsendplannum;
  }

  /** @param value nsendplannum */
  public void setNsendplannum(BigDecimal value) {
    this.nsendplannum = value;
  }

  /** BIP field nsourcenum. */
  @JsonProperty("nsourcenum")
  private BigDecimal nsourcenum;

  /** @return nsourcenum */
  public BigDecimal getNsourcenum() {
    return nsourcenum;
  }

  /** @param value nsourcenum */
  public void setNsourcenum(BigDecimal value) {
    this.nsourcenum = value;
  }

  /** BIP field nsuprsnum. */
  @JsonProperty("nsuprsnum")
  private BigDecimal nsuprsnum;

  /** @return nsuprsnum */
  public BigDecimal getNsuprsnum() {
    return nsuprsnum;
  }

  /** @param value nsuprsnum */
  public void setNsuprsnum(BigDecimal value) {
    this.nsuprsnum = value;
  }

  /** BIP field ntax. */
  @JsonProperty("ntax")
  private BigDecimal ntax;

  /** @return ntax */
  public BigDecimal getNtax() {
    return ntax;
  }

  /** @param value ntax */
  public void setNtax(BigDecimal value) {
    this.ntax = value;
  }

  /** BIP field ntaxmny. */
  @JsonProperty("ntaxmny")
  private BigDecimal ntaxmny;

  /** @return ntaxmny */
  public BigDecimal getNtaxmny() {
    return ntaxmny;
  }

  /** @param value ntaxmny */
  public void setNtaxmny(BigDecimal value) {
    this.ntaxmny = value;
  }

  /** BIP field ntaxnetprice. */
  @JsonProperty("ntaxnetprice")
  private BigDecimal ntaxnetprice;

  /** @return ntaxnetprice */
  public BigDecimal getNtaxnetprice() {
    return ntaxnetprice;
  }

  /** @param value ntaxnetprice */
  public void setNtaxnetprice(BigDecimal value) {
    this.ntaxnetprice = value;
  }

  /** BIP field ntaxprice. */
  @JsonProperty("ntaxprice")
  private BigDecimal ntaxprice;

  /** @return ntaxprice */
  public BigDecimal getNtaxprice() {
    return ntaxprice;
  }

  /** @param value ntaxprice */
  public void setNtaxprice(BigDecimal value) {
    this.ntaxprice = value;
  }

  /** BIP field ntaxrate. */
  @JsonProperty("ntaxrate")
  private BigDecimal ntaxrate;

  /** @return ntaxrate */
  public BigDecimal getNtaxrate() {
    return ntaxrate;
  }

  /** @param value ntaxrate */
  public void setNtaxrate(BigDecimal value) {
    this.ntaxrate = value;
  }

  /** BIP field nvolumn. */
  @JsonProperty("nvolumn")
  private BigDecimal nvolumn;

  /** @return nvolumn */
  public BigDecimal getNvolumn() {
    return nvolumn;
  }

  /** @param value nvolumn */
  public void setNvolumn(BigDecimal value) {
    this.nvolumn = value;
  }

  /** BIP field nweight. */
  @JsonProperty("nweight")
  private BigDecimal nweight;

  /** @return nweight */
  public BigDecimal getNweight() {
    return nweight;
  }

  /** @param value nweight */
  public void setNweight(BigDecimal value) {
    this.nweight = value;
  }

  /** BIP field pk_apfinanceorg. */
  @JsonProperty("pk_apfinanceorg")
  private String pk_apfinanceorg;

  /** @return pk_apfinanceorg */
  public String getPk_apfinanceorg() {
    return pk_apfinanceorg;
  }

  /** @param value pk_apfinanceorg */
  public void setPk_apfinanceorg(String value) {
    this.pk_apfinanceorg = value;
  }

  /** BIP field pk_apfinanceorg_v. */
  @JsonProperty("pk_apfinanceorg_v")
  private String pk_apfinanceorg_v;

  /** @return pk_apfinanceorg_v */
  public String getPk_apfinanceorg_v() {
    return pk_apfinanceorg_v;
  }

  /** @param value pk_apfinanceorg_v */
  public void setPk_apfinanceorg_v(String value) {
    this.pk_apfinanceorg_v = value;
  }

  /** BIP field pk_apliabcenter. */
  @JsonProperty("pk_apliabcenter")
  private String pk_apliabcenter;

  /** @return pk_apliabcenter */
  public String getPk_apliabcenter() {
    return pk_apliabcenter;
  }

  /** @param value pk_apliabcenter */
  public void setPk_apliabcenter(String value) {
    this.pk_apliabcenter = value;
  }

  /** BIP field pk_apliabcenter_v. */
  @JsonProperty("pk_apliabcenter_v")
  private String pk_apliabcenter_v;

  /** @return pk_apliabcenter_v */
  public String getPk_apliabcenter_v() {
    return pk_apliabcenter_v;
  }

  /** @param value pk_apliabcenter_v */
  public void setPk_apliabcenter_v(String value) {
    this.pk_apliabcenter_v = value;
  }

  /** BIP field pk_arrliabcenter. */
  @JsonProperty("pk_arrliabcenter")
  private String pk_arrliabcenter;

  /** @return pk_arrliabcenter */
  public String getPk_arrliabcenter() {
    return pk_arrliabcenter;
  }

  /** @param value pk_arrliabcenter */
  public void setPk_arrliabcenter(String value) {
    this.pk_arrliabcenter = value;
  }

  /** BIP field pk_arrliabcenter_v. */
  @JsonProperty("pk_arrliabcenter_v")
  private String pk_arrliabcenter_v;

  /** @return pk_arrliabcenter_v */
  public String getPk_arrliabcenter_v() {
    return pk_arrliabcenter_v;
  }

  /** @param value pk_arrliabcenter_v */
  public void setPk_arrliabcenter_v(String value) {
    this.pk_arrliabcenter_v = value;
  }

  /** BIP field pk_arrvstoorg. */
  @JsonProperty("pk_arrvstoorg")
  private String pk_arrvstoorg;

  /** @return pk_arrvstoorg */
  public String getPk_arrvstoorg() {
    return pk_arrvstoorg;
  }

  /** @param value pk_arrvstoorg */
  public void setPk_arrvstoorg(String value) {
    this.pk_arrvstoorg = value;
  }

  /** BIP field pk_arrvstoorg_v. */
  @JsonProperty("pk_arrvstoorg_v")
  private String pk_arrvstoorg_v;

  /** @return pk_arrvstoorg_v */
  public String getPk_arrvstoorg_v() {
    return pk_arrvstoorg_v;
  }

  /** @param value pk_arrvstoorg_v */
  public void setPk_arrvstoorg_v(String value) {
    this.pk_arrvstoorg_v = value;
  }

  /** BIP field pk_batchcode. */
  @JsonProperty("pk_batchcode")
  private String pk_batchcode;

  /** @return pk_batchcode */
  public String getPk_batchcode() {
    return pk_batchcode;
  }

  /** @param value pk_batchcode */
  public void setPk_batchcode(String value) {
    this.pk_batchcode = value;
  }

  /** BIP field pk_cenpurule_b. */
  @JsonProperty("pk_cenpurule_b")
  private String pk_cenpurule_b;

  /** @return pk_cenpurule_b */
  public String getPk_cenpurule_b() {
    return pk_cenpurule_b;
  }

  /** @param value pk_cenpurule_b */
  public void setPk_cenpurule_b(String value) {
    this.pk_cenpurule_b = value;
  }

  /** BIP field pk_detail_info. */
  @JsonProperty("pk_detail_info")
  private String pk_detail_info;

  /** @return pk_detail_info */
  public String getPk_detail_info() {
    return pk_detail_info;
  }

  /** @param value pk_detail_info */
  public void setPk_detail_info(String value) {
    this.pk_detail_info = value;
  }

  /** BIP field pk_discount. */
  @JsonProperty("pk_discount")
  private String pk_discount;

  /** @return pk_discount */
  public String getPk_discount() {
    return pk_discount;
  }

  /** @param value pk_discount */
  public void setPk_discount(String value) {
    this.pk_discount = value;
  }

  /** BIP field pk_flowstockorg. */
  @JsonProperty("pk_flowstockorg")
  private String pk_flowstockorg;

  /** @return pk_flowstockorg */
  public String getPk_flowstockorg() {
    return pk_flowstockorg;
  }

  /** @param value pk_flowstockorg */
  public void setPk_flowstockorg(String value) {
    this.pk_flowstockorg = value;
  }

  /** BIP field pk_flowstockorg_v. */
  @JsonProperty("pk_flowstockorg_v")
  private String pk_flowstockorg_v;

  /** @return pk_flowstockorg_v */
  public String getPk_flowstockorg_v() {
    return pk_flowstockorg_v;
  }

  /** @param value pk_flowstockorg_v */
  public void setPk_flowstockorg_v(String value) {
    this.pk_flowstockorg_v = value;
  }

  /** BIP field pk_group. */
  @JsonProperty("pk_group")
  private String pk_group;

  /** @return pk_group */
  public String getPk_group() {
    return pk_group;
  }

  /** @param value pk_group */
  public void setPk_group(String value) {
    this.pk_group = value;
  }

  /** Material (required for creation). */
  @JsonProperty("pk_material")
  private String pk_material;

  /** @return pk_material */
  public String getPk_material() {
    return pk_material;
  }

  /** @param value pk_material */
  public void setPk_material(String value) {
    this.pk_material = value;
  }

  /** BIP field pk_order_b. */
  @JsonProperty("pk_order_b")
  private String pk_order_b;

  /** @return pk_order_b */
  public String getPk_order_b() {
    return pk_order_b;
  }

  /** @param value pk_order_b */
  public void setPk_order_b(String value) {
    this.pk_order_b = value;
  }

  /** BIP field pk_order_bb. */
  @JsonProperty("pk_order_bb")
  private String pk_order_bb;

  /** @return pk_order_bb */
  public String getPk_order_bb() {
    return pk_order_bb;
  }

  /** @param value pk_order_bb */
  public void setPk_order_bb(String value) {
    this.pk_order_bb = value;
  }

  /** BIP field pk_order_bb1. */
  @JsonProperty("pk_order_bb1")
  private String pk_order_bb1;

  /** @return pk_order_bb1 */
  public String getPk_order_bb1() {
    return pk_order_bb1;
  }

  /** @param value pk_order_bb1 */
  public void setPk_order_bb1(String value) {
    this.pk_order_bb1 = value;
  }

  /** Procurement organization. */
  @JsonProperty("pk_org")
  private String pk_org;

  /** @return pk_org */
  public String getPk_org() {
    return pk_org;
  }

  /** @param value pk_org */
  public void setPk_org(String value) {
    this.pk_org = value;
  }

  /** BIP field pk_org_v. */
  @JsonProperty("pk_org_v")
  private String pk_org_v;

  /** @return pk_org_v */
  public String getPk_org_v() {
    return pk_org_v;
  }

  /** @param value pk_org_v */
  public void setPk_org_v(String value) {
    this.pk_org_v = value;
  }

  /** BIP field pk_psfinanceorg. */
  @JsonProperty("pk_psfinanceorg")
  private String pk_psfinanceorg;

  /** @return pk_psfinanceorg */
  public String getPk_psfinanceorg() {
    return pk_psfinanceorg;
  }

  /** @param value pk_psfinanceorg */
  public void setPk_psfinanceorg(String value) {
    this.pk_psfinanceorg = value;
  }

  /** BIP field pk_psfinanceorg_v. */
  @JsonProperty("pk_psfinanceorg_v")
  private String pk_psfinanceorg_v;

  /** @return pk_psfinanceorg_v */
  public String getPk_psfinanceorg_v() {
    return pk_psfinanceorg_v;
  }

  /** @param value pk_psfinanceorg_v */
  public void setPk_psfinanceorg_v(String value) {
    this.pk_psfinanceorg_v = value;
  }

  /** BIP field pk_receiveaddress. */
  @JsonProperty("pk_receiveaddress")
  private String pk_receiveaddress;

  /** @return pk_receiveaddress */
  public String getPk_receiveaddress() {
    return pk_receiveaddress;
  }

  /** @param value pk_receiveaddress */
  public void setPk_receiveaddress(String value) {
    this.pk_receiveaddress = value;
  }

  /** BIP field pk_receiveplan. */
  @JsonProperty("pk_receiveplan")
  private String pk_receiveplan;

  /** @return pk_receiveplan */
  public String getPk_receiveplan() {
    return pk_receiveplan;
  }

  /** @param value pk_receiveplan */
  public void setPk_receiveplan(String value) {
    this.pk_receiveplan = value;
  }

  /** BIP field pk_recvstordoc. */
  @JsonProperty("pk_recvstordoc")
  private String pk_recvstordoc;

  /** @return pk_recvstordoc */
  public String getPk_recvstordoc() {
    return pk_recvstordoc;
  }

  /** @param value pk_recvstordoc */
  public void setPk_recvstordoc(String value) {
    this.pk_recvstordoc = value;
  }

  /** BIP field pk_reqcorp. */
  @JsonProperty("pk_reqcorp")
  private String pk_reqcorp;

  /** @return pk_reqcorp */
  public String getPk_reqcorp() {
    return pk_reqcorp;
  }

  /** @param value pk_reqcorp */
  public void setPk_reqcorp(String value) {
    this.pk_reqcorp = value;
  }

  /** BIP field pk_reqdept. */
  @JsonProperty("pk_reqdept")
  private String pk_reqdept;

  /** @return pk_reqdept */
  public String getPk_reqdept() {
    return pk_reqdept;
  }

  /** @param value pk_reqdept */
  public void setPk_reqdept(String value) {
    this.pk_reqdept = value;
  }

  /** BIP field pk_reqdept_v. */
  @JsonProperty("pk_reqdept_v")
  private String pk_reqdept_v;

  /** @return pk_reqdept_v */
  public String getPk_reqdept_v() {
    return pk_reqdept_v;
  }

  /** @param value pk_reqdept_v */
  public void setPk_reqdept_v(String value) {
    this.pk_reqdept_v = value;
  }

  /** BIP field pk_reqstoorg. */
  @JsonProperty("pk_reqstoorg")
  private String pk_reqstoorg;

  /** @return pk_reqstoorg */
  public String getPk_reqstoorg() {
    return pk_reqstoorg;
  }

  /** @param value pk_reqstoorg */
  public void setPk_reqstoorg(String value) {
    this.pk_reqstoorg = value;
  }

  /** BIP field pk_reqstoorg_v. */
  @JsonProperty("pk_reqstoorg_v")
  private String pk_reqstoorg_v;

  /** @return pk_reqstoorg_v */
  public String getPk_reqstoorg_v() {
    return pk_reqstoorg_v;
  }

  /** @param value pk_reqstoorg_v */
  public void setPk_reqstoorg_v(String value) {
    this.pk_reqstoorg_v = value;
  }

  /** BIP field pk_reqstordoc. */
  @JsonProperty("pk_reqstordoc")
  private String pk_reqstordoc;

  /** @return pk_reqstordoc */
  public String getPk_reqstordoc() {
    return pk_reqstordoc;
  }

  /** @param value pk_reqstordoc */
  public void setPk_reqstordoc(String value) {
    this.pk_reqstordoc = value;
  }

  /** BIP field pk_schedule. */
  @JsonProperty("pk_schedule")
  private String pk_schedule;

  /** @return pk_schedule */
  public String getPk_schedule() {
    return pk_schedule;
  }

  /** @param value pk_schedule */
  public void setPk_schedule(String value) {
    this.pk_schedule = value;
  }

  /** BIP field pk_schedule_b. */
  @JsonProperty("pk_schedule_b")
  private String pk_schedule_b;

  /** @return pk_schedule_b */
  public String getPk_schedule_b() {
    return pk_schedule_b;
  }

  /** @param value pk_schedule_b */
  public void setPk_schedule_b(String value) {
    this.pk_schedule_b = value;
  }

  /** BIP field pk_srcmaterial. */
  @JsonProperty("pk_srcmaterial")
  private String pk_srcmaterial;

  /** @return pk_srcmaterial */
  public String getPk_srcmaterial() {
    return pk_srcmaterial;
  }

  /** @param value pk_srcmaterial */
  public void setPk_srcmaterial(String value) {
    this.pk_srcmaterial = value;
  }

  /** BIP field pk_srcorder_b. */
  @JsonProperty("pk_srcorder_b")
  private String pk_srcorder_b;

  /** @return pk_srcorder_b */
  public String getPk_srcorder_b() {
    return pk_srcorder_b;
  }

  /** @param value pk_srcorder_b */
  public void setPk_srcorder_b(String value) {
    this.pk_srcorder_b = value;
  }

  /** Supplier. */
  @JsonProperty("pk_supplier")
  private String pk_supplier;

  /** @return pk_supplier */
  public String getPk_supplier() {
    return pk_supplier;
  }

  /** @param value pk_supplier */
  public void setPk_supplier(String value) {
    this.pk_supplier = value;
  }

  /** BIP field sourcebts. */
  @JsonProperty("sourcebts")
  private String sourcebts;

  /** @return sourcebts */
  public String getSourcebts() {
    return sourcebts;
  }

  /** @param value sourcebts */
  public void setSourcebts(String value) {
    this.sourcebts = value;
  }

  /** BIP field sourcets. */
  @JsonProperty("sourcets")
  private String sourcets;

  /** @return sourcets */
  public String getSourcets() {
    return sourcets;
  }

  /** @param value sourcets */
  public void setSourcets(String value) {
    this.sourcets = value;
  }

  /** BIP field vbatchcode. */
  @JsonProperty("vbatchcode")
  private String vbatchcode;

  /** @return vbatchcode */
  public String getVbatchcode() {
    return vbatchcode;
  }

  /** @param value vbatchcode */
  public void setVbatchcode(String value) {
    this.vbatchcode = value;
  }

  /** BIP field vbmemo. */
  @JsonProperty("vbmemo")
  private String vbmemo;

  /** @return vbmemo */
  public String getVbmemo() {
    return vbmemo;
  }

  /** @param value vbmemo */
  public void setVbmemo(String value) {
    this.vbmemo = value;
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

  /** BIP field vcontractcode. */
  @JsonProperty("vcontractcode")
  private String vcontractcode;

  /** @return vcontractcode */
  public String getVcontractcode() {
    return vcontractcode;
  }

  /** @param value vcontractcode */
  public void setVcontractcode(String value) {
    this.vcontractcode = value;
  }

  /** BIP field vecbillcode. */
  @JsonProperty("vecbillcode")
  private String vecbillcode;

  /** @return vecbillcode */
  public String getVecbillcode() {
    return vecbillcode;
  }

  /** @param value vecbillcode */
  public void setVecbillcode(String value) {
    this.vecbillcode = value;
  }

  /** BIP field vfirstcode. */
  @JsonProperty("vfirstcode")
  private String vfirstcode;

  /** @return vfirstcode */
  public String getVfirstcode() {
    return vfirstcode;
  }

  /** @param value vfirstcode */
  public void setVfirstcode(String value) {
    this.vfirstcode = value;
  }

  /** BIP field vfirstrowno. */
  @JsonProperty("vfirstrowno")
  private String vfirstrowno;

  /** @return vfirstrowno */
  public String getVfirstrowno() {
    return vfirstrowno;
  }

  /** @param value vfirstrowno */
  public void setVfirstrowno(String value) {
    this.vfirstrowno = value;
  }

  /** BIP field vfirsttrantype. */
  @JsonProperty("vfirsttrantype")
  private String vfirsttrantype;

  /** @return vfirsttrantype */
  public String getVfirsttrantype() {
    return vfirsttrantype;
  }

  /** @param value vfirsttrantype */
  public void setVfirsttrantype(String value) {
    this.vfirsttrantype = value;
  }

  /** BIP field vpriceauditcode. */
  @JsonProperty("vpriceauditcode")
  private String vpriceauditcode;

  /** @return vpriceauditcode */
  public String getVpriceauditcode() {
    return vpriceauditcode;
  }

  /** @param value vpriceauditcode */
  public void setVpriceauditcode(String value) {
    this.vpriceauditcode = value;
  }

  /** BIP field vqtunitrate. */
  @JsonProperty("vqtunitrate")
  private String vqtunitrate;

  /** @return vqtunitrate */
  public String getVqtunitrate() {
    return vqtunitrate;
  }

  /** @param value vqtunitrate */
  public void setVqtunitrate(String value) {
    this.vqtunitrate = value;
  }

  /** BIP field vsourcecode. */
  @JsonProperty("vsourcecode")
  private String vsourcecode;

  /** @return vsourcecode */
  public String getVsourcecode() {
    return vsourcecode;
  }

  /** @param value vsourcecode */
  public void setVsourcecode(String value) {
    this.vsourcecode = value;
  }

  /** BIP field vsourcerowno. */
  @JsonProperty("vsourcerowno")
  private String vsourcerowno;

  /** @return vsourcerowno */
  public String getVsourcerowno() {
    return vsourcerowno;
  }

  /** @param value vsourcerowno */
  public void setVsourcerowno(String value) {
    this.vsourcerowno = value;
  }

  /** BIP field vsourcetrantype. */
  @JsonProperty("vsourcetrantype")
  private String vsourcetrantype;

  /** @return vsourcetrantype */
  public String getVsourcetrantype() {
    return vsourcetrantype;
  }

  /** @param value vsourcetrantype */
  public void setVsourcetrantype(String value) {
    this.vsourcetrantype = value;
  }

  /** BIP field vvenddevaddr. */
  @JsonProperty("vvenddevaddr")
  private String vvenddevaddr;

  /** @return vvenddevaddr */
  public String getVvenddevaddr() {
    return vvenddevaddr;
  }

  /** @param value vvenddevaddr */
  public void setVvenddevaddr(String value) {
    this.vvenddevaddr = value;
  }

  /** BIP field vvendinventorycode. */
  @JsonProperty("vvendinventorycode")
  private String vvendinventorycode;

  /** @return vvendinventorycode */
  public String getVvendinventorycode() {
    return vvendinventorycode;
  }

  /** @param value vvendinventorycode */
  public void setVvendinventorycode(String value) {
    this.vvendinventorycode = value;
  }

  /** BIP field vvendinventoryname. */
  @JsonProperty("vvendinventoryname")
  private String vvendinventoryname;

  /** @return vvendinventoryname */
  public String getVvendinventoryname() {
    return vvendinventoryname;
  }

  /** @param value vvendinventoryname */
  public void setVvendinventoryname(String value) {
    this.vvendinventoryname = value;
  }

  /** BIP field vvendorordercode. */
  @JsonProperty("vvendorordercode")
  private String vvendorordercode;

  /** @return vvendorordercode */
  public String getVvendorordercode() {
    return vvendorordercode;
  }

  /** @param value vvendorordercode */
  public void setVvendorordercode(String value) {
    this.vvendorordercode = value;
  }

  /** BIP field vvendororderrow. */
  @JsonProperty("vvendororderrow")
  private String vvendororderrow;

  /** @return vvendororderrow */
  public String getVvendororderrow() {
    return vvendororderrow;
  }

  /** @param value vvendororderrow */
  public void setVvendororderrow(String value) {
    this.vvendororderrow = value;
  }
}
