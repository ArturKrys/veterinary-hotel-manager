package hva.employee.satisfaction;

import hva.employee.satisfaction.SatisfactionCalculation;
import hva.employee.Employee;
import hva.employee.Groundskeeper;

public class SatisfactionGroundskeeperStrategy implements SatisfactionCalculation {
  @Override
  public int calculateSatisfaction(Employee employee) {
      Groundskeeper groundskeeper = (Groundskeeper) employee;
      return (int) Math.round(300 - calculateWork(groundskeeper));
  }

  public double calculateWork(Groundskeeper groundskeeper) {
      return groundskeeper.getAssignedHabitats().values().stream()
                          .mapToDouble(habitat -> (habitat.calculateWork())
                                                   / habitat.obtainNumberGroundKeepersAssigned())
                          .sum();
  }
}
