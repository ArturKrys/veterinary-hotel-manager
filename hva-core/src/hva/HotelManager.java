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

    public int advanceSeason() {
      return _hotel.advanceSeason();
    }

    /**
     * Saves the current application state to the current file (either that was
     * previously saved to, or loaded from) as binary data. Nothing is written to
     * disk if the application state has not changed since the last save.
     *
     * @throws IOException                     if any kind of I/O error occurs
     * @throws FileNotFoundException           if the parent folders of the file
     *                                         to be saved do not exist or the
     *                                         file path is invalid
     * @throws MissingFileAssociationException if the file to save to is unknown
     */
    public void save() throws IOException, FileNotFoundException, MissingFileAssociationException {
      if (_filename == null || _filename.isBlank())
        throw new MissingFileAssociationException();
      if (_hotel.isDirty()) {
        try (ObjectOutputStream out = new ObjectOutputStream(
                                      new BufferedOutputStream(
                                      new FileOutputStream(_filename)))) {
          out.writeObject(_hotel);
        }
        _hotel.clean();
      }
    }

    /**
    * Saves the current application state to the specified file as binary data.
    * Nothing is written if the application state has not changed since the last
    * save.
    *
    * @param fileName the name or path of the file to save to
    * @throws IOException                     if any kind of I/O error occurs
    * @throws FileNotFoundException           if the parent folders of the file
    *                                         to be saved do not exist or the
    *                                         file path is invalid
    * @throws MissingFileAssociationException if the file to save to is unknown
    */
    public void saveAs(String fileName) throws MissingFileAssociationException,
      FileNotFoundException, IOException {
      _filename = fileName;
      save();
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

    /**
     * @return changed?
     */
    public boolean changed() {return _hotel.isDirty();}

    /**
     * Reset the hotel.
     */
    public void reset() {
      _hotel = new Hotel();
      _filename = null;
    }
}
