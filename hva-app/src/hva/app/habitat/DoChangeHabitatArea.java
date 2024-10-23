package hva.app.habitat;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME import other classes if needed

class DoChangeHabitatArea extends Command<Hotel> {

    DoChangeHabitatArea(Hotel receiver) {
        super(Label.CHANGE_HABITAT_AREA, receiver);
        addStringField("id", Prompt.habitatKey());
        addIntegerField("area",Prompt.habitatArea());
    }

    @Override
    protected void execute() throws CommandException {
        _receiver.changeHabitatArea(stringField("id"), integerField("area"));
    }

}
