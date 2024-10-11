package hva.employee;

import hva.habitat.Habitat;
import hva.employee.Employee;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;

import java.io.*;

public class Groundskeeper extends Employee {
    private Map<String, Habitat> _assignedHabitats;


    public Groundskeeper(String key, String name, Map<String, Habitat> assignedHabitats) {
        super(key, name);
        _assignedHabitats = assignedHabitats;
    }

    @Override
    public int calculateWork() {
        return 0;
    }

    @Override
    public String toString() {
        String trtMsg = "TRT|" + super.getKey() + "|" + super.getName();
        boolean first = true;

        if (_assignedHabitats == null || _assignedHabitats.isEmpty()) {
          return trtMsg;
        }
        else {
          trtMsg += "|";
        }

        for (Habitat h : _assignedHabitats.values()) {
            if (!first) {
                trtMsg += ",";
            }
            trtMsg += h.getKey();
            first = false;
        }

        return trtMsg;
    }

}
