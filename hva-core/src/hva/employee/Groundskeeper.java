package hva.employee;

import hva.Habitat;
import hva.Employee;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;

import java.io.*;

public class Groundskeeper extends Employee implements Serializable{
    private Map<String, Habitat> _habitats;
    private String[] habitatsKey;

    public Groundskeeper(String key, String name, String[] habitats) {
        super(key, name);
        habitatsKey = habitats;
    }

    @Override
    public int calculateWork() {
        return 0;
    }

    @Override
    public String toString() {
        if (habitatsKey == null) {
            return "TRT | " + super.getKey() + " | " + super.getName();
        } else {
            return "TRT | "  + super.getKey() + " | " + super.getName() + " | " + Arrays.toString(habitatsKey);
        }
    }

}
