package hva.animal;

import hva.animal.Animal;
import hva.employee.Veterinarian;
import hva.vaccine.Vaccine;
import hva.util.NaturalTextComparator;

import java.util.Map;
import java.util.TreeMap;

import java.io.*;

public class Specie implements Serializable{
  private String _key;
  private String _name;
  private Map<String, Animal> _animals = new TreeMap<>(new NaturalTextComparator());
  private Map<String, Veterinarian> _veterinarians = new TreeMap<>(new NaturalTextComparator());
  private Map<String, Vaccine> _vaccines = new TreeMap<>(new NaturalTextComparator());

    public Specie(String key, String name) {
      _key = key;
      _name = name;
    }

    public void addAnimal(Animal animal) {
        _animals.put(animal.getKey(), animal);
    }

    public void addVeterinarian(Veterinarian veterinarian) {
      _veterinarians.put(veterinarian.getKey(), veterinarian);
    }

    public void addVaccine(Vaccine vaccine) {
      _vaccines.put(vaccine.getKey(), vaccine);
    }

    public int obtainNumberAnimals() {
        return _animals.size();
    }

    public int obtainNumberVeterinarians() {
        return _veterinarians.size();
    }

    public void removeVeterinarian(Veterinarian veterinarian) {
      _veterinarians.remove(veterinarian.getKey());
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
