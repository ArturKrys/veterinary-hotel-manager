package hva;


import hva.Animal;
import hva.Specie;

import java.util.Map;
import java.util.HashMap;

public class Veterinarian extends Employee {
    private Map<String, Specie> _species;

    public Veterinarian(String key, String name, String[] species) {
        super(key, name);
    }

    @Override
    public int calculateWork() {
        return 0;
    }
    
    
}
