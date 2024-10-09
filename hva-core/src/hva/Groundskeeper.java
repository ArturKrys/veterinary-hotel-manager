package hva;

import hva.Habitat;

import java.util.Map;
import java.util.HashMap;

public class Groundskeeper extends Employee {
    private Map<String, Habitat> _habitats;

    public Groundskeeper(String key, String name, String[] habitats) {
        super(key, name);
    }

    @Override
    public int calculateWork() {
        return 0;
    }

}