package hva;

import java.util.Arrays;


public class Vaccine{
    private String _key;
    private String _name;
    private int _timesused;
    private String[] _speciesKeys;
    private Map<String, Specie> _species;

    public Vaccine(String key, String name, int timesused, String[] species) {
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
