package hva.exceptions;

import java.io.Serial;

public class UnknownHabitatKeyException extends Exception {

  /**
   * Class serial number.
   */
  @Serial
  private static final long serialVersionUID = 202410091228L;

  private final String key;

  public UnknownHabitatKeyException(String key) {
    this.key = key;
  }

  public String getKey() {
    return key;
  }
}