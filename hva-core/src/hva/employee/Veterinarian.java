package hva.employee;

import hva.animal.Animal;
import hva.animal.Specie;
import hva.employee.Employee;
import hva.util.NaturalTextComparator;
import hva.employee.satisfaction.SatisfactionVeterinarianStrategy;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

public class Veterinarian extends Employee {
    private Map<String, Specie> _specializedSpecies;

    public Veterinarian(String key, String name) {
      super(key, name, new SatisfactionVeterinarianStrategy());
      _specializedSpecies = new TreeMap<>(new NaturalTextComparator());
    }

    public Veterinarian(String key, String name, Map<String, Specie> specializedSpecies) {
        super(key, name, new SatisfactionVeterinarianStrategy());
        _specializedSpecies = specializedSpecies;
    }

    public void addSpecies(Specie specie) {
        _specializedSpecies.put(specie.getKey(), specie);
    }

    public void removeSpecies(Specie specie) {
        _specializedSpecies.remove(specie.getKey());
    }

    public Map<String, Animal> obtainAssignedAnimals() {
        Map<String, Animal> assignedAnimals = new TreeMap<>(new NaturalTextComparator());

        for (Specie specie : _specializedSpecies.values()) {
            assignedAnimals.putAll(specie.getAnimals());
        }

        return assignedAnimals;
    }

    public int getNumberAssignedAnimals() {
        return obtainAssignedAnimals().size();
    }

    /* getters */
    public Map<String, Specie> getSpecializedSpecies() { return _specializedSpecies; }

    @Override
    public String getEmployeeType() {
        return "VET";
    }

    @Override
    public String getAssignedDetails() {
        if (_specializedSpecies.isEmpty()) {
            return "";
        }

        return String.join(",", _specializedSpecies.values().stream()
                                    .map(Specie::getKey)
                                    .toArray(String[]::new));
    }
}
