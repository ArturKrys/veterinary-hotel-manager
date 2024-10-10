package hva.habitat;

import hva.habitat.Habitat;

import java.io.*;

public class Tree implements Serializable {
    private String _key;
    private String _name;
    private int _age;
    private int _cleaningDificulty;
    private int _seasonCounter;
    private Habitat _habitat;

    public Tree(String key, String name, int age, int _cleaningDificulty, int _seasonCounter) {
        _key = key;
        _name = name;
        _age = age;
        _cleaningDificulty = _cleaningDificulty;
        _seasonCounter = _seasonCounter;
    }

    /*----------- getters -----------*/
    public String getKey() {
        return _key;
    }

    public String getName() {
        return _name;
    }

    public int getAge() {
        return _age;
    }

    public int getCleaningDificulty() {
        return _cleaningDificulty;
    }

    public int getSeasonCounter() {
        return _seasonCounter;
    }
}
