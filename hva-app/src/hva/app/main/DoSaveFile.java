package hva.app.main;

import hva.HotelManager;
import hva.exceptions.MissingFileAssociationException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import java.io.IOException;

import pt.tecnico.uilib.menus.CommandException;

class DoSaveFile extends Command<HotelManager> {
    DoSaveFile(HotelManager receiver) {
        super(Label.SAVE_FILE, receiver, r -> r.getHotel() != null);
    }

    @Override
    public final void execute() throws CommandException {
      try {
        try {
          _receiver.save();
        } catch (MissingFileAssociationException ex) {
          saveAs();
        }
      } catch (IOException e) {
        e.printStackTrace();
      }
    }

    private void saveAs() throws IOException {
      try {
        _receiver.saveAs(Form.requestString(Prompt.newSaveAs()));
      } catch (MissingFileAssociationException e) {
        saveAs();
      }
    }
}
