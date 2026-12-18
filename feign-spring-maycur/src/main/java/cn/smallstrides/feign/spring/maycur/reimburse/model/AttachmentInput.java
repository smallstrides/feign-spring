package cn.smallstrides.feign.spring.maycur.reimburse.model;

import com.fasterxml.jackson.annotation.*;
import java.util.*;

/**
 * Request model for the documented Maycur reimbursement import contract. Optional fields are
 * omitted when null.
 *
 * @author smallstrides
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AttachmentInput {
  /** Maycur url value. */
  @JsonProperty("url")
  private String url;

  /**
   * Returns url.
   *
   * @return Maycur url value.
   */
  public String getUrl() {
    return url;
  }

  /**
   * Sets url.
   *
   * @param value Maycur url value.
   */
  public void setUrl(String value) {
    this.url = value;
  }

  /** Maycur fileName value. */
  @JsonProperty("fileName")
  private String fileName;

  /**
   * Returns fileName.
   *
   * @return Maycur fileName value.
   */
  public String getFileName() {
    return fileName;
  }

  /**
   * Sets fileName.
   *
   * @param value Maycur fileName value.
   */
  public void setFileName(String value) {
    this.fileName = value;
  }

  /** Maycur fileType value. */
  @JsonProperty("fileType")
  private String fileType;

  /**
   * Returns fileType.
   *
   * @return Maycur fileType value.
   */
  public String getFileType() {
    return fileType;
  }

  /**
   * Sets fileType.
   *
   * @param value Maycur fileType value.
   */
  public void setFileType(String value) {
    this.fileType = value;
  }

  /** Maycur fileKey value. */
  @JsonProperty("fileKey")
  private String fileKey;

  /**
   * Returns fileKey.
   *
   * @return Maycur fileKey value.
   */
  public String getFileKey() {
    return fileKey;
  }

  /**
   * Sets fileKey.
   *
   * @param value Maycur fileKey value.
   */
  public void setFileKey(String value) {
    this.fileKey = value;
  }
}
