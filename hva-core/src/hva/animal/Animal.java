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

    public int calculateSatisfaction() {
        //System.out.println( _habitat.obtainNumberAnimalsSameSpecie(this) + "," + _habitat.obtainNumberAnimalsDifferentSpecie(this) + "," + _habitat.getArea() + "," + _habitat.getPopulation() + "," + _habitat.obtainAdequacySpecie(_specie) + ",");
        return Math.round(20
                          + 3 * _habitat.obtainNumberAnimalsSameSpecie(this)
                          - 2 * _habitat.obtainNumberAnimalsDifferentSpecie(this)
                          + _habitat.getArea()
                          / _habitat.getPopulation()
                          + _habitat.obtainAdequacySpecie(_specie));
    }

    /*----------- getters -----------*/
    public String getKey() { return _key; }

    public Habitat getHabitat() { return _habitat; }

    public Specie getSpecie() { return _specie; }

    /*----------- setters -----------*/
    public void setHabitat (Habitat habitat){
        _habitat = habitat;
    }

    public void registerVaccine(/*Vaccine vaccine*/){};

    public int getAdequacy(/*Specie specie*/){return 0;}

    @Override
    public String toString() {
        return "ANIMAL|" + _key + "|" + _name + "|" + _specie.getKey() + "|VOID|" + _habitat.getKey();
    }
}
