package hva;

import java.io.*;
import hva.exceptions.*;
//FIXME import other Java classes
//FIXME import other project classes

/**
 * Class that represents the hotel application.
 */
public class HotelManager {

     /** Name of file storing current hotel. */
    private String _filename = "";

    /** This is the current hotel. */
    private Hotel _hotel = new Hotel();

    // FIXME maybe add more fields if needed

    /**
     * Saves the serialized application's state into the file associated to the current network.
     *
     * @throws FileNotFoundException if for some reason the file cannot be created or opened.
     * @throws MissingFileAssociationException if the current network does not have a file.
     * @throws IOException if there is some error while serializing the state of the network to disk.
     */
    public void save() throws FileNotFoundException, MissingFileAssociationException, IOException {
        // FIXME implement serialization method
    }

    /**
     * Saves the serialized application's state into the file associated to the current network.
     *
     * @throws FileNotFoundException if for some reason the file cannot be created or opened.
     * @throws MissingFileAssociationException if the current network does not have a file.
     * @throws IOException if there is some error while serializing the state of the network to disk.
     */
    public void saveAs(String filename) throws FileNotFoundException, MissingFileAssociationException, IOException {
        // FIXME implement serialization method
    }

  /**
   * Loads the application state from the specified file, containing binary data
   * saved previously by the application. Additionally, stores the file
   * name/path for future saves using {@link HotelManager#save()}.
   *
   * @param fileName the name or path of the file to load from
   * @throws UnavailableFileException if an input/output error occurs, such as
   *                                  the file not existing or not having valid
   *                                  binary data
   */
  public void load(String fileName) throws UnavailableFileException {
    try (ObjectInputStream in = new ObjectInputStream(
            new BufferedInputStream(new FileInputStream(fileName)))) {
      _hotel = (Hotel) in.readObject();
      _filename = fileName;
    } catch (IOException | ClassNotFoundException e) {
      throw new UnavailableFileException(fileName);
    }
  }

  /**
   * Imports data from a plaintext file where each line represents a single
   * object.
   *
   * @param textFile the name or path of the text file to import data from
   * @throws ImportFileException if any I/O error occurs, such as the file not
   *                             existing, or if the file contains malformed
   *                             data
   */
  public void importFile(String textFile) throws ImportFileException {
    try {
      _hotel.importFile(textFile);
    } catch (IOException | BadEntryException | IllegalEntryException e) {
      throw new ImportFileException(textFile);
    }
  }

    public Hotel getHotel() { return _hotel; } /* copied from DM's video in order to compile the code */

}
