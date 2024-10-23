package hva.exceptions;

import java.io.Serial;

public class NoResponsibilityException extends Exception {

  /**
   * Class serial number.
   */
  @Serial
  private static final long serialVersionUID = 202410091228L;

  private final String employeeKey;

  private final String responsibilityKey;

  public NoResponsibilityException(String employeeKey, String responsibilityKey) {
    this.employeeKey = employeeKey;
    this.responsibilityKey = responsibilityKey;
  }

  public String getEmployeeKey() {
    return employeeKey;
  }

    public String getResponsibilityKey() {
        return responsibilityKey;
    }
}