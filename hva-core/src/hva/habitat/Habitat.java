package hva.habitat;

import hva.Tree;

import java.util.Map;
import java.util.HashMap;

import java.io.*;

public class Habitat implements Serializable{
    private String _key;
    private String _name;
    private int _area;
    private Map<String, Tree> _trees;
    private int _treesCount;
    //private Map<String, Species> _speciesInlfuenced;
    //private Map<String, Animal> _animals;

    public Habitat(String key, String name, int area, String[] treesIds) {
        _key = key;
        _name = name;
        _area = area;
        _trees = new HashMap<>();
        _treesCount = treesIds.length;
    }

    /*----------- getters -----------*/
    public String getKey() {
        return _key;
    }

    public String getName() {
        return _name;
    }

    public int getArea() {
        return _area;
    }

    public Map<String, Tree> getTrees() {
        return _trees;
    }

    /*----------- Tree Operations -----------*/
    public void addTree(Tree tree) {
        _trees.put(tree.getKey(), tree);
    }

    @Override
    public String toString() {
        return "HABITAT | " + _key + " | " + _name + " | " + _area + " | " + _treesCount + "\n";
    }
}
