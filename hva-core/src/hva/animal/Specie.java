package hva.animal;

import hva.animal.Animal;
import hva.employee.Veterinarian;

import java.util.Map;
import java.util.HashMap;

import java.io.*;

public class Specie implements Serializable{
  private String _key;
  private String _name;
  private Map<String, Animal> _animals;
  private Map<String, Veterinarian> _veterinarians;

  public Specie(String key, String name) {
    _key = key;
    _name = name;
    _animals = new HashMap<>();
    _veterinarians = new HashMap<>();
  }

    /*----------- getters -----------*/
    public String getKey() {
      return _key;
    }

    public String getName() {
        return _name;
    }


    public Map<String, Animal> getAnimals() {
      return _animals;
    }

    public Map<String, Veterinarian> getVeterinarians() {
      return _veterinarians;
    }
}
