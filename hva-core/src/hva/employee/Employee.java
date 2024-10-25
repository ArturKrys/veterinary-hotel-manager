package hva.employee;

import java.io.Serializable;

import hva.employee.satisfaction.SatisfactionCalculation;

public abstract class Employee implements Serializable {
    private String _key;
    private String _name;
    private SatisfactionCalculation _satisfactionCalculation;

    public Employee(String key, String name, SatisfactionCalculation satisfactionCalculation) {
        _key = key;
        _name = name;
        _satisfactionCalculation = satisfactionCalculation;
    }

    public int calculateSatisfaction() {
        return _satisfactionCalculation.calculateSatisfaction(this);
    }

    public String getKey() { return _key; }

    public void setSatisfactionStrategy(SatisfactionCalculation satisfactionCalculationStrategy) {
      _satisfactionCalculation = satisfactionCalculationStrategy;
    }

    public abstract String getEmployeeType();
    public abstract String getAssignedDetails();

    @Override
    public String toString() {
        String msg = getEmployeeType() + "|" + _key + "|" + _name;
        String details = getAssignedDetails();

        if (details.isEmpty()) {
            return msg;
        }

        return msg + "|" + details;
    }
}
