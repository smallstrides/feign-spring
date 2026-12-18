package cn.smallstrides.feign.spring.maycur.organization.position.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Object wrapper for at most 30 position records.
 *
 * @author smallstrides
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SavePositionRequest {
  /** Positions. */
  private List<PositionInput> positions;

  /**
   * @return Positions.
   */
  public List<PositionInput> getPositions() {
    return positions;
  }

  /**
   * @param value Positions.
   */
  public void setPositions(List<PositionInput> value) {
    this.positions = value;
  }
}
