package hva.habitat;

import hva.util.NaturalTextComparator;
import hva.animal.Animal;
import hva.habitat.Tree;
import hva.employee.Groundskeeper;

import java.util.Map;
import java.util.TreeMap;
import java.io.Serializable;

public class Habitat implements Serializable{
    private String _key;
    private String _name;
    private int _area;
    private Map<String, Tree> _trees;
    private Map<String, Animal> _animals = new TreeMap<>(new NaturalTextComparator());
    private Map<String, Groundskeeper> _groundskeepersAssigned = new TreeMap<>(new NaturalTextComparator());
    //private Map<String, Species, Integer> _speciesInlfuenced;

    public Habitat(String key, String name, int area) {
      _key = key;
      _name = name;
      _area = area;
      _trees = new TreeMap<>(new NaturalTextComparator());
    }

    public Habitat(String key, String name, int area, Map<String, Tree> trees) {
        _key = key;
        _name = name;
        _area = area;
        _trees = trees;
    }

    public void addTree(Tree tree) {
        _trees.put(tree.getKey(), tree);
    }

    public void addAnimal(Animal animal) {
      _animals.put(animal.getKey(), animal);
    }

    public void removeAnimal(Animal animal) {
      _animals.remove(animal.getKey());
    }

    public void addGroundskeeper(Groundskeeper groundskeeper) {
        _groundskeepersAssigned.put(groundskeeper.getKey(), groundskeeper);
    }

    public void removeGroundskeeper(Groundskeeper groundskeeper) {
      _groundskeepersAssigned.remove(groundskeeper.getKey());
    }

    public double calculateWork() {
        return _area + 3 * getPopulation() + _trees.values().stream()
                                                   .mapToDouble(Tree::calculateCleaningEffort)
                                                   .sum();
    }

    public int obtainNumberGroundKeepersAssigned() { return _groundskeepersAssigned.size(); }

    /* getters */
    public String getKey() { return _key; }

    public int getTreeCount() { return _trees.size(); }

    public int getPopulation() { return _animals.size(); }

    /* setters */
    public void setArea(int area) { _area = area; }

    @Override
    public String toString() {
      String habitatMsg = "HABITAT|" + _key + "|" + _name + "|" + _area + "|" + getTreeCount();

      if (_trees.isEmpty()) {
        return habitatMsg ;
      }

      for (Tree t : _trees.values()) {
        habitatMsg += "\n" + t;
      }

      return habitatMsg;
    }
}
