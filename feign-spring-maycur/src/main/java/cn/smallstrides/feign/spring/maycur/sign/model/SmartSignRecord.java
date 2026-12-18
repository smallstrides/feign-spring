package cn.smallstrides.feign.spring.maycur.sign.model;

import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Completed signing record; raw time values preserve the inconsistent documented wire formats.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SmartSignRecord {
  /** Enterprise code. */
  private String entCode;

  /**
   * @return Enterprise code.
   */
  public String getEntCode() {
    return entCode;
  }

  /**
   * @param value Enterprise code.
   */
  public void setEntCode(String value) {
    entCode = value;
  }

  /** Document category. */
  private String formType;

  /**
   * @return Document category.
   */
  public String getFormType() {
    return formType;
  }

  /**
   * @param value Document category.
   */
  public void setFormType(String value) {
    formType = value;
  }

  /** Internal document code. */
  private String formDataCode;

  /**
   * @return Internal document code.
   */
  public String getFormDataCode() {
    return formDataCode;
  }

  /**
   * @param value Internal document code.
   */
  public void setFormDataCode(String value) {
    formDataCode = value;
  }

  /** Document number. */
  private String formCode;

  /**
   * @return Document number.
   */
  public String getFormCode() {
    return formCode;
  }

  /**
   * @param value Document number.
   */
  public void setFormCode(String value) {
    formCode = value;
  }

  /** Document subtype code. */
  private String formSubTypeCode;

  /**
   * @return Document subtype code.
   */
  public String getFormSubTypeCode() {
    return formSubTypeCode;
  }

  /**
   * @param value Document subtype code.
   */
  public void setFormSubTypeCode(String value) {
    formSubTypeCode = value;
  }

  /** Document subtype name. */
  private String formSubTypeName;

  /**
   * @return Document subtype name.
   */
  public String getFormSubTypeName() {
    return formSubTypeName;
  }

  /**
   * @param value Document subtype name.
   */
  public void setFormSubTypeName(String value) {
    formSubTypeName = value;
  }

  /** Submitting user code. */
  private String formUserCode;

  /**
   * @return Submitting user code.
   */
  public String getFormUserCode() {
    return formUserCode;
  }

  /**
   * @param value Submitting user code.
   */
  public void setFormUserCode(String value) {
    formUserCode = value;
  }

  /** Submitting user name. */
  private String formUserName;

  /**
   * @return Submitting user name.
   */
  public String getFormUserName() {
    return formUserName;
  }

  /**
   * @param value Submitting user name.
   */
  public void setFormUserName(String value) {
    formUserName = value;
  }

  /** Optional signing summary number. */
  private String signMarkerCode;

  /**
   * @return Optional signing summary number.
   */
  public String getSignMarkerCode() {
    return signMarkerCode;
  }

  /**
   * @param value Optional signing summary number.
   */
  public void setSignMarkerCode(String value) {
    signMarkerCode = value;
  }

  /** Original submission time: timestamp or date string; no timezone is inferred. */
  private JsonNode submittedAt;

  /**
   * @return Original submission time: timestamp or date string; no timezone is inferred.
   */
  public JsonNode getSubmittedAt() {
    return submittedAt;
  }

  /**
   * @param value Original submission time: timestamp or date string; no timezone is inferred.
   */
  public void setSubmittedAt(JsonNode value) {
    submittedAt = value;
  }

  /** Original completion time: timestamp or date string; no timezone is inferred. */
  private JsonNode signCompleteAt;

  /**
   * @return Original completion time: timestamp or date string; no timezone is inferred.
   */
  public JsonNode getSignCompleteAt() {
    return signCompleteAt;
  }

  /**
   * @param value Original completion time: timestamp or date string; no timezone is inferred.
   */
  public void setSignCompleteAt(JsonNode value) {
    signCompleteAt = value;
  }
}
