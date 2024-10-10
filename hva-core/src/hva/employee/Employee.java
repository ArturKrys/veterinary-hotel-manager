package hva.employee;

import java.io.*;

public abstract class Employee implements Serializable{
    private String _key;
    private String _name;
    // private SatisfactionCalculator _satisfactionCalculation;

    public Employee(String key, String name) {
        _key = key;
        _name = name;
    }


    /*----------- getters -----------*/
    public String getKey() {
        return _key;
    }

    public String getName() {
        return _name;
    }

    public int calculateSatisfaction() {
        return 0;
    }

    public abstract int calculateWork();


}
