package cn.smallstrides.feign.spring.bip;

/**
 * Direct ufinterface wrapper for master data writes.
 *
 * @param <T> request type
 * @author smallstrides
 */
public class BipRequestEnvelope<T> {
  /** Wrapped request. */
  private T ufinterface;

  /**
   * @return wrapped request
   */
  public T getUfinterface() {
    return ufinterface;
  }

  /**
   * @param value wrapped request
   */
  public void setUfinterface(T value) {
    ufinterface = value;
  }
}
