package hva.app.habitat;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME import other classes if needed

class DoChangeHabitatInfluence extends Command<Hotel> {

    DoChangeHabitatInfluence(Hotel receiver) {
        super(Label.CHANGE_HABITAT_INFLUENCE, receiver);
        addStringField("key", Prompt.habitatKey());
        addStringField("speciesKey", hva.app.animal.Prompt.speciesKey());
        addStringField("influence", Prompt.habitatInfluence());
    }

    @Override
    protected void execute() throws CommandException {
        _receiver.changeHabitatInfluence(stringField("key"),
                                        stringField("speciesKey"),
                                        stringField("influence"));
    }

}
