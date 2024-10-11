package hva.vaccine;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

import hva.animal.Specie;

import java.io.*;
public class Vaccine implements Serializable{
    private String _key;
    private String _name;
    private int _timesused;
    private Map<String, Specie> _species;

    public Vaccine(String key, String name, int timesused, Map<String, Specie> species) {
        _key = key;
        _name = name;
        _timesused = timesused;
        _species = species;
    }



    @Override
    public String toString() {
        String vaccineMsg = "VACINA|" + _key + "|" + _name + "|" + _timesused;
        boolean first = true; // Para rastrear o primeiro elemento

        if (_species == null || _species.isEmpty()) {
          return vaccineMsg;
        }
        else {
          vaccineMsg += "|";
        }

        for (Specie s : _species.values()) {
            if (!first) {
                vaccineMsg += ","; // Adiciona a vírgula apenas após o primeiro elemento
            }
            vaccineMsg += s.getKey();
            first = false; // Marca que o primeiro elemento já foi processado
        }

        return vaccineMsg;
    }
}
