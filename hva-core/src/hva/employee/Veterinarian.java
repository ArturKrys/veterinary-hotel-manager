package hva.employee;

import hva.animal.Animal;
import hva.animal.Specie;
import hva.employee.Employee;
import hva.util.NaturalTextComparator;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

public class Veterinarian extends Employee {
    private Map<String, Specie> _assignedSpecies;

    public Veterinarian(String key, String name) {
      super(key, name);
      _assignedSpecies = new TreeMap<>(new NaturalTextComparator());
    }

    public Veterinarian(String key, String name, Map<String, Specie> assignedSpecies) {
        super(key, name);
        _assignedSpecies = assignedSpecies;
    }

    public void addSpecies(Specie specie) {
        _assignedSpecies.put(specie.getKey(), specie);
    }

    public void removeSpecies(Specie specie) {
        _assignedSpecies.remove(specie.getKey());
    }

    @Override
    public String getEmployeeType() {
        return "VET";
    }

    @Override
    public String getAssignedDetails() {
        if (_assignedSpecies.isEmpty()) {
            return "";
        }

        return String.join(",", _assignedSpecies.values().stream()
                                    .map(Specie::getKey)
                                    .toArray(String[]::new));
    }
}
