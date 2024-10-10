package hva;

import hva.exceptions.DuplicateAnimalKeyException;
import hva.exceptions.DuplicateSpecieKeyException;
import hva.exceptions.DuplicateHabitatKeyException;
import hva.exceptions.DuplicateEmployeeKeyException;
import hva.exceptions.DuplicateVaccineKeyException;
import hva.exceptions.BadEntryException;
import hva.exceptions.IllegalEntryException;
import hva.exceptions.ImportFileException;

import hva.animal.Animal;
import hva.animal.Specie;
import hva.employee.Employee;
import hva.employee.Groundskeeper;
import hva.employee.Veterinarian;
import hva.habitat.Habitat;
import hva.habitat.Tree;
import hva.vaccine.Vaccine;


import hva.util.NaturalTextComparator;

import java.io.*;
import java.util.Map;
import java.util.TreeMap;
import java.util.HashMap;
import java.util.Collection;


//FIXME import other Java classes
//FIXME import project classes

public class Hotel implements Serializable {

    @Serial
    private static final long serialVersionUID = 202407081733L;

    /**
   * Whether the hotel is in a dirty state, that is, if it was modified
   * since the last time it was saved (or created).
   */
  private boolean _dirty = false;

    private Map<String, Animal> _animals = new TreeMap<>(new NaturalTextComparator());
    private Map<String, Specie> _species = new TreeMap<>(new NaturalTextComparator());
    private Map<String, Habitat> _habitats = new HashMap<>();
    private Map<String, Employee> _employees = new HashMap<>();
    private Map<String, Vaccine> _vaccines = new HashMap<>();
    private Map<String, Tree> _trees = new HashMap<>();


    // Método para obter todos os habitats
    public Collection<Habitat> getHabitats() {
        return _habitats.values(); // Retorna todos os habitats como uma coleção
    }

    // Método para obter todos os animais
    public Collection<Animal> getAnimals() {
        return _animals.values(); // Retorna todos os habitats como uma coleção
    }

    //Método para obter todos os empregados
    public Collection<Employee> getEmployees() {
        return _employees.values(); // Retorna todos os habitats como uma coleção
    }

    // Método para obter todos os habitats
    public Collection<Vaccine> getVaccines() {
        return _vaccines.values(); // Retorna todos as vacinas como uma coleção
    }

    /**
     * Import data (partners, batches, products) from a plain text file.
     *
     * @param textFile The name of the file to be loaded
     * @throws IOException           if any sort of IO error occurs, such as the
     *                               file not existing, or is a directory
     * @throws BadEntryException     if an entry (line) in the file has an unknown
     *                               type
     * @throws IllegalEntryException if an entry (line) in the file is not
     *                               correctly formatted for its type
     */
    void importFile(String textFile)
            throws IOException, BadEntryException, IllegalEntryException {
      try (BufferedReader s = new BufferedReader(new FileReader(textFile))) {
        String line;
        while ((line = s.readLine()) != null) {
          importFromFields(line.split("\\|"));
        }
      }
    }

    /**
     * Parse and import an entry (line) from a plain text file.
     *
     * @param fields The fields of the entry to import, that were split by the
     *               separator
     * @throws BadEntryException     if the entry type is unknown and not
     *                               supported by the program
     * @throws IllegalEntryException if the entry does not have the correct fields
     *                               for its type
     */
    private void importFromFields(String[] fields)
            throws BadEntryException, IllegalEntryException {
      switch (fields[0]) {
        case "ESPÉCIE" -> importSpecie(fields);
        case "ÁRVORE" -> importTree(fields);
        case "HABITAT" -> importHabitat(fields);
        case "ANIMAL" -> importAnimal(fields);
        case "TRATADOR" -> importEmployee(fields);
        case "VETERINÁRIO" -> importEmployee(fields);
        case "VACINA" -> importVaccine(fields);
        default -> throw new BadEntryException(String.join("|", fields));
      }
    }

    /**
     * Parse and import an entry (line) from a plain text file.
     *
     * @param fields The fields of the entry to import, split by the separator.
     *               Expected format: SPECIE | key | name
     * @throws DuplicateSpecieKeyException if there is already a specie registered
     *                                     with the same key.
     * @throws IllegalEntryException if the entry does not have the correct fields for its type.
     */
      public void importSpecie(String[] fields) throws IllegalEntryException {
        /* Note: this should never happen since we assume the data of the files are correct */
        try {
          registerSpecie(fields[1], fields[2]);
        } catch (DuplicateSpecieKeyException e) {
          throw new IllegalEntryException(fields);
        }
      }


      public void importTree(String[] fields) throws IllegalEntryException {
        /* Note: this should never happen since we assume the data of the files are correct */
        /*
        try {

        } catch () {
          throw new IllegalEntryException(fields);
        }
        */
      }

    /**
     * Parse and import an entry (line) from a plain text file.
     *
     * @param fields The fields of the entry to import, split by the separator.
     *               Expected format: HABITAT | key | name | area | treesNum
     * @throws DuplicateHabitatKeyException if there is already an habitat registered
     *                                      with the same key.
     * @throws IllegalEntryException if the entry does not have the correct fields for its type.
     */
    public void importHabitat(String[] fields) throws IllegalEntryException {
      /* Note: this should never happen since we assume the data of the files are correct */
      try {
        registerHabitat(fields[1], fields[2], Integer.parseInt(fields[3]), fields[4].split(","));
      } catch (DuplicateHabitatKeyException e) {
        throw new IllegalEntryException(fields);
      }
    }


    /**
     * Parse and import an entry (line) from a plain text file.
     *
     * @param fields The fields of the entry to import, split by the separator.
     *               Expected format: HABITAT | key | name | specieId | habitatId
     *
     * @throws IllegalEntryException if the entry does not have the correct fields for its type.
     */
    public void importAnimal(String[] fields) throws IllegalEntryException {
      /* Note: this should never happen since we assume the data of the files are correct */
      try {
        registerAnimal(fields[1], fields[2], fields[3] ,fields[4]);
      } catch (DuplicateAnimalKeyException e) {
        throw new IllegalEntryException(fields);
      }
    }

    /**
     * Parse and import an entry (line) from a plain text file.
     *
     * @param fields The fields of the entry to import, split by the separator.
     *               Expected format: [VETERINÁRIO/TRATADOR] | key | name | responsabilities
     *
     * @throws IllegalEntryException if the entry does not have the correct fields for its type.
     */
    public void importEmployee(String[] fields) throws IllegalEntryException {

      try {
        //Caso em que estamos perante um Groundskeeper
        if (fields[0].equals("TRATADOR")) {
          registerGroundskeeper(fields[1], fields[2], fields[3].split(","));
        //Aqui estamos a assumir que o tipo vem sempre num dos dois formatos certos
        } else {
          registerVeterinarian(fields[1], fields[2], fields[3].split(","));
        }
      } catch (DuplicateEmployeeKeyException e) {
        throw new IllegalEntryException(fields);
      }
    }

      /**
     * Parse and import an entry (line) from a plain text file.
     *
     * @param fields The fields of the entry to import, split by the separator.
     *               Expected format: VACINA | key | name | species
     * @throws IllegalEntryException if the entry does not have the correct fields for its type.
     */
    public void importVaccine(String[] fields) throws IllegalEntryException {
      /* Note: this should never happen since we assume the data of the files are correct */
      try {
        registerVaccine(fields[1], fields[2], fields[3].split(","));
      } catch (DuplicateVaccineKeyException e) {
        throw new IllegalEntryException(fields);
      }
    }


    public void registerSpecie(String specieKey, String specieName) throws DuplicateSpecieKeyException{
      if( _species.containsKey(specieKey)){
        throw new DuplicateSpecieKeyException(specieKey);
      }

      Specie specie = new Specie(specieKey, specieName);
      _species.put(specieKey, specie);
    }


    public void registerArvore() {}


    public void registerHabitat(String habitatKey,
                                String habitatName,
                                int area,
                                String[] trees)
        throws DuplicateHabitatKeyException {
          if( _habitats.containsKey(habitatKey)){
            throw new DuplicateHabitatKeyException(habitatKey);
          }

        //não sei se é necessário verificar aqui se as arvores existem ou nao

        Map<String, Tree> treesPlanted = new TreeMap<>();
        for (String treeKey : trees) {
          Tree tree = _trees.get(treeKey);
          treesPlanted.put(treeKey, tree);
        }
        Habitat habitat = new Habitat(habitatKey, habitatName, area, treesPlanted);
        _habitats.put(habitatKey, habitat);
    }


    public void registerAnimal(String animalKey,
                              String animalName,
                              String specieKey,
                              String habitatkey)
        throws DuplicateAnimalKeyException {
      if( _animals.containsKey(animalKey)){
        throw new DuplicateAnimalKeyException(animalKey);
      }
      if (!_habitats.containsKey(habitatkey)) {/* throw error */}

      if (!_species.containsKey(specieKey)) {/* criar specie */}

      Specie specie = _species.get(specieKey);
      Habitat habitat = _habitats.get(habitatkey);

      Animal newAnimal = new Animal(animalKey, animalName, specie, habitat);
      _animals.put(animalKey, newAnimal);
    }

    public void registerGroundskeeper(String employeeKey,
                                      String employeeName,
                                      String[] habitatKeys)
        throws DuplicateEmployeeKeyException {
      if(_employees.containsKey(employeeKey)){
        throw new DuplicateEmployeeKeyException(employeeKey);
      }

      Map<String, Habitat> resHabitats = new TreeMap<>();
      for (String habitatKey : habitatKeys) {
        Habitat habitat = _habitats.get(habitatKey);
        resHabitats.put(habitatKey, habitat);
      }
      Groundskeeper groundskeeper = new Groundskeeper(employeeKey, employeeName, resHabitats);
      _employees.put(employeeKey, groundskeeper);
    }


    public void registerVeterinarian(String employeeKey,
                                    String employeeName,
                                    String[] speciesKeys)
        throws DuplicateEmployeeKeyException {
      if(_employees.containsKey(employeeKey)){
        throw new DuplicateEmployeeKeyException(employeeKey);
      }
      Map<String, Specie> resSpecies = new TreeMap<>();
      for(String specieKey : speciesKeys){
        Specie specie = _species.get(specieKey);
        resSpecies.put(specieKey, specie);
      }
      Veterinarian veterinarian = new Veterinarian(employeeKey, employeeName, resSpecies);
      _employees.put(employeeKey, veterinarian);
    }


    public void registerVaccine(String vaccineKey,
                                String vaccineName,
                                String[] speciesKeys)
        throws DuplicateVaccineKeyException {
      if(_vaccines.containsKey(vaccineKey)){
        throw new DuplicateVaccineKeyException(vaccineKey);
      }
      
    for (String specie : speciesKeys) {
      if (!_species.containsKey(specie)) {/* lançar erro */}
    }

    Map<String, Specie> speciesVaccinated = new TreeMap<>();
    for (String specieKey : speciesKeys) {
      Specie specie = _species.get(specieKey);
      speciesVaccinated.put(specieKey, specie);

    }
    Vaccine vaccine = new Vaccine(vaccineKey, vaccineName, 0, speciesVaccinated);
    _vaccines.put(vaccineKey, vaccine);
    }
          /**
   * Get whether the warehouse has been modified since it was last cleaned. The
   * warehouse is cleaned when it is saved to disk.
   *
   * @return the value of the dirty flag
   */
  public boolean isDirty() {
    return _dirty;
  }

  /**
   * Turn the dirty flag off to indicate the warehouse state has been saved.
   */
  public void clean() {
    _dirty = false;
  }
}
