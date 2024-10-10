package hva.vaccine;

import java.util.Arrays;
import java.util.Map;

import java.io.*;
public class Vaccine implements Serializable{
    private String _key;
    private String _name;
    private int _timesused;
    private Map<String, Specie> _species;

    public Vaccine(String key, String name, int timesused, Species species) {
        _key = key;
        _name = name;
        _timesused = timesused;
        _species = species;
    }


    @Override
    public String toString() {
        return "VACINA | " + _key + " | " + _name + " | " + _timesused + " | " + Arrays.toString(_species);
    }
}
