package hva.employee;

import java.io.Serializable;

public abstract class Employee implements Serializable {
  private String key;
  private String name;

  public Employee(String key, String name) {
      this.key = key;
      this.name = name;
  }

  public String getKey() { return key; }

  public abstract String getEmployeeType();
  public abstract String getAssignedDetails();

  @Override
  public String toString() {
      String msg = getEmployeeType() + "|" + key + "|" + name;
      String details = getAssignedDetails();

      if (details.isEmpty()) {
          return msg;
      }

      return msg + "|" + details;
  }
}
