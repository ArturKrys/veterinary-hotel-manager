package hva.vaccine;

import java.util.Map;
import java.util.TreeMap;
import java.io.Serializable;

import hva.animal.Specie;
import hva.util.NaturalTextComparator;

public class Vaccine implements Serializable{
    private String _key;
    private String _name;
    private int _timesUsed;
    private Map<String, Specie> _species;

    public Vaccine(String key, String name, int timesUsed) {
      _key = key;
      _name = name;
      _timesUsed = timesUsed;
      _species = new TreeMap<>(new NaturalTextComparator());
    }

    public Vaccine(String key, String name, int timesUsed, Map<String, Specie> species) {
        _key = key;
        _name = name;
        _timesUsed = timesUsed;
        _species = species;
    }

    /* getters */
    public String getKey() { return _key;}

    @Override
    public String toString() {
        String vaccineMsg = "VACINA|" + _key + "|" + _name + "|" + _timesUsed;
        boolean first = true; // Para rastrear o primeiro elemento

        if (_species.isEmpty()) {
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
