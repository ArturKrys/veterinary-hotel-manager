package hva;

import hva.exceptions.DuplicateAnimalKeyException;
import hva.exceptions.DuplicateSpecieKeyException;
import hva.exceptions.DuplicateHabitatKeyException;
import hva.exceptions.DuplicateTreeKeyException;
import hva.exceptions.DuplicateEmployeeKeyException;
import hva.exceptions.DuplicateVaccineKeyException;
import hva.exceptions.BadEntryException;
import hva.exceptions.IllegalEntryException;
import hva.exceptions.ImportFileException;
import hva.exceptions.NoResponsibilityException;
import hva.exceptions.UnknownHabitatKeyException;
import hva.exceptions.UnknownAnimalKeyException;

import hva.animal.Animal;
import hva.animal.Specie;
import hva.employee.Employee;
import hva.employee.Groundskeeper;
import hva.employee.Veterinarian;
import hva.habitat.Habitat;
import hva.habitat.Tree;
import hva.habitat.EvergreenTree;
import hva.habitat.DeciduousTree;
import hva.habitat.season.SeasonOfYear;
import hva.vaccine.Vaccine;
import hva.util.NaturalTextComparator;

import java.io.*;
import java.util.Map;
import java.util.TreeMap;
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;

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
    private Map<String, Habitat> _habitats = new TreeMap<>(new NaturalTextComparator());
    private Map<String, Employee> _employees = new TreeMap<>(new NaturalTextComparator());
    private Map<String, Vaccine> _vaccines = new TreeMap<>(new NaturalTextComparator());
    private Map<String, Tree> _trees = new TreeMap<>(new NaturalTextComparator());

    private SeasonOfYear _seasonOfYear = new SeasonOfYear();

    public void addTreeToHabitat(String key,
                                 String treeKey,
                                 String treeName,
                                 int age,
                                 int cleaningDificulty,
                                 String type)
        throws UnknownHabitatKeyException, DuplicateTreeKeyException {
      if (!_habitats.containsKey(key)) {
        throw new UnknownHabitatKeyException(key);
      }
      if(_trees.containsKey(treeKey)){
        throw new DuplicateTreeKeyException(treeKey);
      }

      Tree tree;
      if (type.equals("PERENE")) {
        tree = new EvergreenTree(treeKey, treeName, age, cleaningDificulty, _seasonOfYear);
      } else {
        tree = new DeciduousTree(treeKey, treeName, age, cleaningDificulty, _seasonOfYear);
      }

      _trees.put(treeKey, tree);
      _habitats.get(key).addTree(tree);
      dirty();
    }

    public void changeHabitatArea(String id,
                                  int area)
        throws UnknownHabitatKeyException{
      if(!_habitats.containsKey(id)){
        throw new UnknownHabitatKeyException(id);
      }
      _habitats.get(id).setArea(area);
      dirty();
    }

    public void transferToHabitat(String animalKey, String habitatKey){
      Animal animal = _animals.get(animalKey);
      Habitat habitat = _habitats.get(habitatKey);
      Habitat oldHabitat = animal.getHabitat();

      oldHabitat.removeAnimal(animal);
      animal.setHabitat(habitat);
      habitat.addAnimal(animal);
      dirty();
    }

    public void addResponsibility(String id,
                                 String responsibilityKey)
        throws NoResponsibilityException {

        Employee employee = _employees.get(id);

        if(employee instanceof Groundskeeper){
          Groundskeeper groundskeeper = (Groundskeeper) employee;
          if(!_habitats.containsKey(responsibilityKey)){
            throw new NoResponsibilityException(id, responsibilityKey);
          }
          Habitat habitat = _habitats.get(responsibilityKey);
          groundskeeper.addHabitat(habitat);
          habitat.addGroundskeeper(groundskeeper);
        } else if(employee instanceof Veterinarian){
          Veterinarian veterinarian = (Veterinarian) employee;
          if(!_species.containsKey(responsibilityKey)){
            throw new NoResponsibilityException(id, responsibilityKey);
          }
          Specie specie = _species.get(responsibilityKey);
          veterinarian.addSpecies(specie);
          specie.addVeterinarian(veterinarian);
        }
        dirty();
    }

    public void removeResponsibility(String id,
                                    String responsibilityKey)
        throws NoResponsibilityException {

        Employee employee = _employees.get(id);

        if(employee instanceof Groundskeeper){
          Groundskeeper groundskeeper = (Groundskeeper) employee;
          if(!_habitats.containsKey(responsibilityKey)){
            throw new NoResponsibilityException(id, responsibilityKey);
          }
          Habitat habitat = _habitats.get(responsibilityKey);
          habitat.removeGroundskeeper(groundskeeper);
          groundskeeper.removeHabitat(habitat);
          dirty();
        } else if(employee instanceof Veterinarian){
          Veterinarian veterinarian = (Veterinarian) employee;
          if(!_species.containsKey(responsibilityKey)){
            throw new NoResponsibilityException(id, responsibilityKey);
          }
          Specie specie = _species.get(responsibilityKey);
          specie.removeVeterinarian(veterinarian);
          veterinarian.removeSpecies(specie);
          dirty();
        }
    }

    public int getEmployeeSatisfaction(String key) {
      return _employees.get(key).calculateSatisfaction();
    }

    public int getAnimalSatisfaction(String Key) throws UnknownAnimalKeyException {
      if(!_animals.containsKey(Key)){
        throw new UnknownAnimalKeyException(Key);
      }

      return _animals.get(Key).calculateSatisfaction();
    }

    public void changeHabitatInfluence(String habitatKey, String specieKey, String influence) {
        Habitat habitat = _habitats.get(habitatKey);
        Specie specie = _species.get(specieKey);
        switch (influence) {
          case "POS":
            habitat.addAdequacySpecie(specie, 20);
            break;
          case "NEG":
            habitat.addAdequacySpecie(specie, -20);
            break;
          case "NEU":
            habitat.addAdequacySpecie(specie, 0);
            break;
        }
    }

    public int advanceSeason() {
        return _seasonOfYear.changeSeason();
    }

    public Collection<Habitat> getHabitats() {
        return _habitats.values();
    }

    public Collection<Animal> getAnimals() {
        return _animals.values();
    }

    public Collection<Employee> getEmployees() {
        return _employees.values();
    }

    public Collection<Vaccine> getVaccines() {
        return _vaccines.values();
    }

    public Collection<Tree> getTrees() {
      return _trees.values();
    }

    public Map<String, Specie> getSpecies() {
        return _species;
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
     * Parse and import a partner entry from a plain text file.
    * <p>
    * A correct specie entry has the following format:
    * {@code ESPÉCIE|id|name|address}
    *
    * @param fields The fields of the partner to import, that were split by the
    *               separator
    * @throws IllegalEntryException if the entry does not have the correct fields
    *                               for its type (now only tests if the id is repeated)
    */
    public void importSpecie(String[] fields) throws IllegalEntryException {
    /* Note: error should never happen since we assume the data of the files are correct */
        registerSpecie(fields[1], fields[2]);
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
    public void importTree(String[] fields) throws IllegalEntryException {
    /* Note: error should never happen since we assume the data of the files are correct */
      try {
        switch (fields[5]) {
          case "PERENE" -> registerEvergreenTree(fields[1],
                                                 fields[2],
                                                 Integer.parseInt(fields[3]),
                                                 Integer.parseInt(fields[4]));
          case "CADUCA" -> registerDecidousTree(fields[1],
                                                fields[2],
                                                Integer.parseInt(fields[3]),
                                                Integer.parseInt(fields[4]));
        }
      } catch (DuplicateTreeKeyException e) {
        throw new IllegalEntryException(fields);
      }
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
      /* Note: error should never happen since we assume the data of the files are correct */
      try {
        String habitatKey = fields[1];
        String habitatName = fields[2];
        int area = Integer.parseInt(fields[3]);
        String[] treesKeys = (fields.length == 5) ? fields[4].split(",") : null;
        registerHabitat(habitatKey, habitatName, area, treesKeys);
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
      /* Note: error should never happen since we assume the data of the files are correct */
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
      /* Note: error should never happen since we assume the data of the files are correct */
      try {
        String employeeType = fields[0];
        String employeeKey = fields[1];
        String emplyeeName = fields[2];
        String[] responsabilityKeys = (fields.length == 4) ? fields[3].split(",") : null;
        switch (employeeType) {
          case "TRATADOR" -> registerGroundskeeper(employeeKey, emplyeeName, responsabilityKeys);
          case "VETERINÁRIO" -> registerVeterinarian(employeeKey, emplyeeName, responsabilityKeys);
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
      /* Note: error should never happen since we assume the data of the files are correct */
      try {
        String vaccinekey = fields[1];
        String vaccineName = fields[2];
        String[] speciesVaccinated = (fields.length == 4) ? fields[3].split(",") : null;
        registerVaccine(vaccinekey, vaccineName, speciesVaccinated);
      } catch (DuplicateVaccineKeyException e) {
        throw new IllegalEntryException(fields);
      }
    }

    public void registerSpecie(String specieKey,
                               String specieName){

      Specie specie = new Specie(specieKey, specieName);
      _species.put(specieKey, specie);
      dirty();
    }

    public void registerEvergreenTree(String treeKey,
                                      String treeName,
                                      int age,
                                      int cleaningDificulty)
        throws DuplicateTreeKeyException {
      if(_trees.containsKey(treeKey)){
        throw new DuplicateTreeKeyException(treeKey);
      }

      Tree tree = new EvergreenTree(treeKey, treeName, age, cleaningDificulty, _seasonOfYear);
      _trees.put(treeKey, tree);
      dirty();
    }

    public void registerDecidousTree(String treeKey,
                                     String treeName,
                                     int age,
                                     int cleaningDificulty)
        throws DuplicateTreeKeyException {
      if(_trees.containsKey(treeKey)){
        throw new DuplicateTreeKeyException(treeKey);
      }

      Tree tree = new DeciduousTree(treeKey, treeName, age, cleaningDificulty, _seasonOfYear);
      _trees.put(treeKey, tree);
      dirty();
    }

    public void registerHabitat(String habitatKey,
                                String habitatName,
                                int area,
                                String[] treesKeys)
        throws DuplicateHabitatKeyException {
      if( _habitats.containsKey(habitatKey)){
        throw new DuplicateHabitatKeyException(habitatKey);
      }

      Habitat habitat;

      if (treesKeys == null) {
        habitat = new Habitat(habitatKey, habitatName, area);
      }
      else {
        // more eficient search
        Set<String> keysSet = new HashSet<>(Arrays.asList(treesKeys));

        Map<String, Tree> treesPlanted = _trees.entrySet().stream()
              .filter(entry -> keysSet.contains(entry.getKey())) // Relevant keys
              .collect(Collectors.toMap(
                  Map.Entry::getKey,
                  Map.Entry::getValue,
                  (oldValue, newValue) -> oldValue, // Solve conflicts
                  () -> new TreeMap<>(new NaturalTextComparator())
              ));
        habitat = new Habitat(habitatKey, habitatName, area, treesPlanted);
        for (Tree tree : treesPlanted.values()) {
          tree.setHabitat(habitat);
        }
      }
      _habitats.put(habitatKey, habitat);
      dirty();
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

      Animal animal = new Animal(animalKey, animalName, specie, habitat);
      specie.addAnimal(animal);
      habitat.addAnimal(animal);
      _animals.put(animalKey, animal);

      dirty();
    }

    public void registerGroundskeeper(String employeeKey,
                                      String employeeName,
                                      String[] habitatKeys)
        throws DuplicateEmployeeKeyException {
      if(_employees.containsKey(employeeKey)){
        throw new DuplicateEmployeeKeyException(employeeKey);
      }
      Groundskeeper groundskeeper;

      if (habitatKeys == null) {
        groundskeeper = new Groundskeeper(employeeKey, employeeName);
      }
      else {
        // more eficient search
        Set<String> keysSet = new HashSet<>(Arrays.asList(habitatKeys));

        Map<String, Habitat> assignedHabitats = _habitats.entrySet().stream()
            .filter(entry -> keysSet.contains(entry.getKey()))  // Relevant keys
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (oldValue, newValue) -> oldValue,  // Solev conflicts
                () -> new TreeMap<>(new NaturalTextComparator())
            ));

        groundskeeper = new Groundskeeper(employeeKey, employeeName, assignedHabitats);
        for (Habitat habitat : assignedHabitats.values()) {
            habitat.addGroundskeeper(groundskeeper);
        }
      }

      _employees.put(employeeKey, groundskeeper);
      dirty();
    }

    public void registerVeterinarian(String employeeKey,
                                     String employeeName,
                                     String[] speciesKeys)
        throws DuplicateEmployeeKeyException {
      if(_employees.containsKey(employeeKey)){
        throw new DuplicateEmployeeKeyException(employeeKey);
      }

      Veterinarian veterinarian;

      if (speciesKeys == null) {
        veterinarian = new Veterinarian(employeeKey, employeeName);
      }
      else {
        // more eficient search
        Set<String> keysSet = new HashSet<>(Arrays.asList(speciesKeys));

        Map<String, Specie> assignedSpecies = _species.entrySet().stream()
            .filter(entry -> keysSet.contains(entry.getKey()))  // Relevant keys
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (oldValue, newValue) -> oldValue,  // Solev conflicts
                () -> new TreeMap<>(new NaturalTextComparator())
            ));
          veterinarian = new Veterinarian(employeeKey, employeeName, assignedSpecies);
          for (Specie specie : assignedSpecies.values()) {
              specie.addVeterinarian(veterinarian);
          }
      }

      _employees.put(employeeKey, veterinarian);
      dirty();
    }

    public void registerVaccine(String vaccineKey,
                                String vaccineName,
                                String[] speciesKeys)
        throws DuplicateVaccineKeyException {
      if(_vaccines.containsKey(vaccineKey)){
        throw new DuplicateVaccineKeyException(vaccineKey);
      }

      Vaccine vaccine;

      if (speciesKeys == null) {
        vaccine = new Vaccine(vaccineKey, vaccineName, 0);
      }
      else {
        // more eficient search
        Set<String> keysSet = new HashSet<>(Arrays.asList(speciesKeys));

        Map<String, Specie> speciesVaccinated = _species.entrySet().stream()
            .filter(entry -> keysSet.contains(entry.getKey()))  // Relevant keys
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (oldValue, newValue) -> oldValue,  // Solev conflicts
                () -> new TreeMap<>(new NaturalTextComparator())
            ));

        vaccine = new Vaccine(vaccineKey, vaccineName, 0, speciesVaccinated);
        for (Specie specie : speciesVaccinated.values()) {
          specie.addVaccine(vaccine);
        }
      }

      _vaccines.put(vaccineKey, vaccine);
      dirty();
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

    /**
     * Turn the dirty flag on to indicate a modification has occurred since last
     * clean-up (i.e. saved).
     */
    private void dirty() {
      _dirty = true;
    }
}
