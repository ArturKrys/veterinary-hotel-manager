package hva.employee;

import hva.habitat.Habitat;
import hva.employee.Employee;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;

import java.io.*;

public class Groundskeeper extends Employee implements Serializable{
    private Map<String, Habitat> _habitats;


    public Groundskeeper(String key, String name, Map<String, Habitat> habitats) {
        super(key, name);
        _habitats = habitats;
    }

    @Override
    public int calculateWork() {
        return 0;
    }

    @Override
    public String toString() {
        String trtMsg = "TRT|" + super.getKey() + "|" + super.getName();
        boolean first = true;
        if (_habitats != null) {
            trtMsg += "|";
        }
        for (Habitat h : _habitats.values()) {
            if (!first) {
                trtMsg += ",";
            }
            trtMsg += h.getKey();
            first = false;
        }

        return trtMsg;
    }

}
