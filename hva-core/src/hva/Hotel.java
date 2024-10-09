package hva;

import hva.exceptions.DuplicateAnimalKeyException;
import hva.exceptions.DuplicateSpecieKeyException;
import hva.exceptions.DuplicateHabitatKeyException;
import hva.exceptions.DuplicateEmployeeKeyException;
import hva.exceptions.BadEntryException;
import hva.exceptions.IllegalEntryException;
import hva.exceptions.ImportFileException;

import java.io.*;
import java.util.Map;
import java.util.HashMap;

//FIXME import other Java classes
//FIXME import project classes

public class Hotel implements Serializable {

    @Serial
    private static final long serialVersionUID = 202407081733L;

    private Map<String, Animal> _animals = new HashMap<>();
    private Map<String, Specie> _species = new HashMap<>();
    private Map<String, Habitat> _habitats = new HashMap<>();
    private Map<String, Employee> _employees = new HashMap<>();

    //FIXME define attributes
    //FIXME define constructor(s)
    //FIXME define methods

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

  public void importHabitat(String[] fields) throws IllegalEntryException {
    /* Note: this should never happen since we assume the data of the files are correct */
    try {
      registerHabitat(fields[1], fields[2], Integer.parseInt(fields[3]), fields[4].split(","));
    } catch (DuplicateHabitatKeyException e) {
      throw new IllegalEntryException(fields);
    }
  }

  public void importAnimal(String[] fields) throws IllegalEntryException {
    /* Note: this should never happen since we assume the data of the files are correct */
    try {
      registerAnimal(fields[1], fields[2], fields[3] ,fields[4]);
    } catch (DuplicateAnimalKeyException e) {
      throw new IllegalEntryException(fields);
    }
  }

  public void importEmployee(String[] fields) throws IllegalEntryException {
    /* Note: this should never happen since we assume the data of the files are correct */
    /*
    try {

    } catch () {
      throw new IllegalEntryException(fields);
    }
    */
  }

  public void importVaccine(String[] fields) throws IllegalEntryException {
    /* Note: this should never happen since we assume the data of the files are correct */
    /*
    try {

    } catch () {
      throw new IllegalEntryException(fields);
    }
    */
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

        Habitat habitat = new Habitat(habitatKey, habitatName, area, trees);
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
                                    String[] responsabilities) 
      throws DuplicateEmployeeKeyException {
      if(_employees.containsKey(employeeKey)){
        throw new DuplicateEmployeeKeyException(employeeKey);
      }

      Groundskeeper groundskeeper = new Groundskeeper(employeeKey, employeeName, responsabilities);
      _employees.put(employeeKey, groundskeeper);
    }


  public void registerVeterinarian(String employeeKey,
                                   String employeeName,
                                   String[] responsabilities)
      throws DuplicateEmployeeKeyException {
      if(_employees.containsKey(employeeKey)){
        throw new DuplicateEmployeeKeyException(employeeKey);
      }

      Veterinarian veterinarian = new Veterinarian(employeeKey, employeeName, responsabilities);
      _employees.put(employeeKey, veterinarian);
    }



    public void registerVaccine(){}

  }


