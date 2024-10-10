package hva.animal;

import hva.animal.Specie;
import hva.habitat.Habitat;

import java.io.*;

public class Animal implements Serializable{
    private String _key;
    private String _name;
    private Specie _specie;
    private Habitat _habitat;

    public Animal(String key, String name, Specie specie, Habitat habitat) {
        _key = key;
        _name = name;
        _specie = specie;
        _habitat = habitat;
    }

    /*----------- getters -----------*/
    public String getKey() {
        return _key;
    }

    public String getName() {
        return _name;
    }

    /*----------- setters -----------*/
    public void setKey(String key) {
        _key = key;
    }

    public void setName(String name) {
        _name = name;
    }

    public int calculateSatisfaction() {return 0;}

    public void registerVaccine(/*Vaccine vaccine*/){};

    public int getAdequacy(/*Specie specie*/){return 0;}

    @Override
    public String toString() {
        return "ANIMAL|" + _key + "|" + _name + "|" + _specie.getKey() + "|VOID|" + _habitat.getKey();
    }
}
