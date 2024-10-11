package hva.employee;

import hva.animal.Animal;
import hva.animal.Specie;
import hva.employee.Employee;

import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;

import java.io.*;

public class Veterinarian extends Employee {
    private Map<String, Specie> _assignedSpecies;

    public Veterinarian(String key, String name, Map<String, Specie> assignedSpecies) {
        super(key, name);
        _assignedSpecies = assignedSpecies;
    }

    @Override
    public int calculateWork() {
        return 0;
    }

    @Override
    public String toString() {
        String vetMsg = "VET|" + super.getKey() + "|" + super.getName();
        boolean first = true;

        if (_assignedSpecies == null || _assignedSpecies.isEmpty()) {
          return vetMsg;
        }
        else {
          vetMsg += "|";
        }

        for (Specie s : _assignedSpecies.values()) {
            if (!first) {
                vetMsg += ",";
            }
            vetMsg += s.getKey();
            first = false;
        }

        return vetMsg;
    }
}
