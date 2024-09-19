package hva.app.main;

import hva.HotelManager;
import hva.app.exceptions.FileOpenFailedException; /* copied from DM's video in order to compile the code */
import hva.exceptions.UnavailableFileException; /* copied from DM's video in order to compile the code */
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME import other classes if needed

class DoOpenFile extends Command<HotelManager> {
    DoOpenFile(HotelManager receiver) {
        super(Label.OPEN_FILE, receiver);
    }

    @Override
    protected final void execute() throws CommandException {
        /* copied from DM's video in order to compile the code */
        /*try {
            //FIXME implement command
        } catch (UnavailableFileException e) {
            throw new FileOpenFailedException(e);
        }*/
    }
}
