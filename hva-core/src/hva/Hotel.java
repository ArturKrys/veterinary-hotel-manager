package hva;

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

    public void registerAnimal(String animalKey, String animalName, String specieKey,String historial, String habitatkey) throws DuplicateAnimalException {
        if( _animals.containsKey(animalKey)){
            throw new DuplicateAnimalException(animalKey);
        }
        Animal newAnimal = new Animal(animalKey, animalName, specieKey, historial, habitatkey);
        _animals.put(animalKey, newAnimal);
    }

    public void registerTrat(String tratKey, String tratName, String[] responsabilities){}

    public void registerVet(String vetKey, String tratName, String[] responsabilities){}

    /**
     * Read text input file and create domain entities.
     *
     * @param filename name of the text input file
     * @throws ImportFileException
     */
    void importFile(String filename) throws ImportFileException  {
        if (filename == null || filename.equals(""))
            return;

        try (BufferedReader in = new BufferedReader(new FileReader(filename))) {
            String s;
            while ((s = in.readLine()) != null) {
                String line = new String(s.getBytes(), "UTF-8");
                if (line.charAt(0) == '#')
                    continue;

                String[] fields = line.split(":");
                switch (fields[0]) {
                  /*  case "ANIMAL" -> registerAnimal(Double.parseDouble(fields[1]));
                    case "TRATADOR" -> registerEmployee();
                    case "VETERINÁRIO" -> registerEmployee();
                    case "HABITAT" -> registerHabitat(Integer.parseInt(fields[1]), fields[2]);
                    case "VACINA" -> registerVaccine()
                    default -> throw new BadEntryException(fields[0]); IMPLEMENTAR AS FUNÇÕES */
                }
            }
        } catch ( ImportFileException | IOException e) {
            e.printStackTrace();
        }
    }

}

