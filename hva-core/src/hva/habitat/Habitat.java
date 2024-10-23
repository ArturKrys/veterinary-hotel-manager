package hva.habitat;

import hva.habitat.Tree;
import hva.util.NaturalTextComparator;

import java.util.Map;
import java.util.TreeMap;
import java.io.Serializable;

public class Habitat implements Serializable{
    private String _key;
    private String _name;
    private int _area;
    private Map<String, Tree> _trees;
    //private Map<String, Species> _speciesInlfuenced;
    //private Map<String, Animal> _animals;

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

    /* getters */
    public String getKey() { return _key; }

    public int getTreeCount() {return _trees.size(); }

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
