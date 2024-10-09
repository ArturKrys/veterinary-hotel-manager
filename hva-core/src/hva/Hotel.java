package hva;

import hva.exceptions.BadEntryException;
import hva.exceptions.IllegalEntryException;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

import hva.exceptions.ImportFileException; /* copied from DM's video in order to compile the code */

//FIXME import other Java classes
//FIXME import project classes

public class Hotel implements Serializable {

    @Serial
    private static final long serialVersionUID = 202407081733L;

    private Map<String, Animal> _animals = new HashMap<>();
    private Map<String, Specie> _species = new HashMap<>();
    private Map<String, Habitat> _habitats = new HashMap<>();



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
      case "ESPÉCIE" -> importEspecie(fields);
      case "ÁRVORE" -> importArvore(fields);
      case "HABITAT" -> importHabitat(fields);
      case "ANIMAL" -> importAnimal(fields);
      case "TRATADOR" -> importEmployee(fields);
      case "VETERINÁRIO" -> importEmployee(fields);
      case "VACINA" -> importVaccine(fields);
      default -> throw new BadEntryException(String.join("|", fields));
    }
  }

  public void importEspecie(String[] fields) throws IllegalEntryException {
    /* Note: this should never happen since we assume the data of the files are correct */
    /*
    try {

    } catch () {
      throw new IllegalEntryException(fields);
    }
    */
  }

  public void importArvore(String[] fields) throws IllegalEntryException {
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
    /*
    try {

    } catch () {
      throw new IllegalEntryException(fields);
    }
    */
  }

  public void importAnimal(String[] fields) throws IllegalEntryException {
    /* Note: this should never happen since we assume the data of the files are correct */
    try {
      registerAnimal(fields[1], fields[2], fields[3] ,fields[4], fields[5]);
    } catch (DuplicateAnimalException e) {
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

  public void registerEspecie() {}

  public void registerArvore() {}

  public void registerHabitat() {}

  public void registerAnimal(String animalKey,
                             String animalName,
                             String specieKey, /* note: eu acho que aqui seria melhor passar a classse mesmo specie mas idk */
                             String historial,
                             String habitatkey)
      throws DuplicateAnimalException {
    if( _animals.containsKey(animalKey)){
      throw new DuplicateAnimalException(animalKey);
    }

    Animal newAnimal = new Animal(animalKey, animalName, specieKey, historial, habitatkey);
    _animals.put(animalKey, newAnimal);
  }

public void registerEmployee(String emplyeeKey, String employeetName, String[] responsabilities){ /* maybe é preciso separar vet e trat, eu não sei eu só preparei as coisas para compilar */ }

public void registerVaccine(){}

}
