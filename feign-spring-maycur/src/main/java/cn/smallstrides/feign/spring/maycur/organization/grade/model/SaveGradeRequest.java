package cn.smallstrides.feign.spring.maycur.organization.grade.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Object wrapper for at most 30 grade records.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SaveGradeRequest {
  /** Class positions. */
  private List<GradeInput> classPositions;

  /**
   * @return Class positions.
   */
  public List<GradeInput> getClassPositions() {
    return classPositions;
  }

  /**
   * @param value Class positions.
   */
  public void setClassPositions(List<GradeInput> value) {
    this.classPositions = value;
  }
}
