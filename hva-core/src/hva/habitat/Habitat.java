package hva.habitat;

import hva.util.NaturalTextComparator;
import hva.animal.Animal;
import hva.animal.Specie;
import hva.habitat.Tree;
import hva.employee.Groundskeeper;
import hva.habitat.AdequacySpecie;

import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.io.Serializable;

public class Habitat implements Serializable{
    private String _key;
    private String _name;
    private int _area;
    private Map<String, Tree> _trees;
    private Map<String, Animal> _animals = new TreeMap<>(new NaturalTextComparator());
    private Map<String, Groundskeeper> _groundskeepersAssigned = new TreeMap<>(new NaturalTextComparator());
    private Map<String, AdequacySpecie> _speciesInfluenced = new TreeMap<>(new NaturalTextComparator());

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

    public void addAdequacySpecie(Specie specie, int adequacy) {
        _speciesInfluenced.put(specie.getKey(), new AdequacySpecie(specie, adequacy));
    }

    public int obtainAdequacySpecie(Specie specie) {
        AdequacySpecie adequacySpecie = _speciesInfluenced.get(specie.getKey());
        return (adequacySpecie != null) ? adequacySpecie.getAdequacy() : 0;
    }

    public double calculateWork() {
        return _area + 3 * getPopulation() + _trees.values().stream()
                                                   .mapToDouble(Tree::calculateCleaningEffort)
                                                   .sum();
    }

    public int obtainNumberGroundKeepersAssigned() { return _groundskeepersAssigned.size(); }

    public Map<String, Animal> obtainAnimalsSameSpecie(Animal animal) {
      return _animals.entrySet().stream()
              .filter(entry -> entry.getValue().getSpecie().getKey().equals(animal.getSpecie().getKey())
                      && !entry.getKey().equals(animal.getKey()))  // Exclude the animal itself
              .collect(Collectors.toMap(
                      Map.Entry::getKey,
                      Map.Entry::getValue,
                      (existing, replacement) -> existing,  // If duplicates exist, keep the existing value
                      () -> new TreeMap<>(new NaturalTextComparator())
              ));
  }


    public int obtainNumberAnimalsSameSpecie(Animal animal) {
        return obtainAnimalsSameSpecie(animal).size();
    }

    public Map<String, Animal> obtainAnimalsDifferentSpecie(Animal animal) {
        return _animals.entrySet().stream()
                .filter(entry -> !entry.getValue().getSpecie().getKey().equals(animal.getSpecie().getKey()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (existing, replacement) -> existing,  // Caso existam duplicatas, mantém o valor existente
                        () -> new TreeMap<>(new NaturalTextComparator())
                ));
    }

    public int obtainNumberAnimalsDifferentSpecie(Animal animal) {
        return obtainAnimalsDifferentSpecie(animal).size();
    }

    /* getters */
    public String getKey() { return _key; }

    public int getTreeCount() { return _trees.size(); }

    public int getPopulation() { return _animals.size(); }

    public int getArea() { return _area; }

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
