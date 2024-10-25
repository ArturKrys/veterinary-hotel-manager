package hva.employee;

import hva.habitat.Habitat;
import hva.employee.Employee;
import hva.util.NaturalTextComparator;
import hva.employee.satisfaction.SatisfactionGroundskeeperStrategy;

import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;

public class Groundskeeper extends Employee {
    private Map<String, Habitat> _assignedHabitats;

    public Groundskeeper(String key, String name) {
      super(key, name, new SatisfactionGroundskeeperStrategy());
      _assignedHabitats = new TreeMap<>(new NaturalTextComparator());
    }

    public Groundskeeper(String key, String name, Map<String, Habitat> assignedHabitats) {
        super(key, name, new SatisfactionGroundskeeperStrategy());
        _assignedHabitats = assignedHabitats;
    }

    public void addHabitat(Habitat habitat) {
        _assignedHabitats.put(habitat.getKey(), habitat);
    }

    public void removeHabitat(Habitat habitat) {
        _assignedHabitats.remove(habitat.getKey());
    }

    /* getters */
    public Map<String, Habitat> getAssignedHabitats() { return _assignedHabitats; }

    @Override
    public String getEmployeeType() {
        return "TRT";
    }

    @Override
    public String getAssignedDetails() {
        if (_assignedHabitats.isEmpty()) {
            return "";
        }

        return String.join(",", _assignedHabitats.values().stream()
                                   .map(Habitat::getKey)
                                   .toArray(String[]::new));
    }
}
