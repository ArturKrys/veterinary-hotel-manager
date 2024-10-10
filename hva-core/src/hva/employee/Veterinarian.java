package hva.employee;

import hva.Animal;
import hva.Specie;
import hva.Employee;

import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;

import java.io.*;

public class Veterinarian extends Employee implements Serializable {
    private Map<String, Specie> _species;
    private String[] speciesKey;

    public Veterinarian(String key, String name, String[] species) {
        super(key, name);
        speciesKey = species;
    }

    @Override
    public int calculateWork() {
        return 0;
    }

    @Override
    public String toString() {
        if (speciesKey == null) {
            return "VET | " + super.getKey() + " | " + super.getName() + "\n";
        } else {
            return "VET | "  + super.getKey() + " | " + super.getName() + " | " + Arrays.toString(speciesKey) + "\n";
        }
    }
}
