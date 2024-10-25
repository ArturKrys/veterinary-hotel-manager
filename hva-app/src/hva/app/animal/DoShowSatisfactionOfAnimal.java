package hva.app.animal;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
import hva.app.exceptions.UnknownAnimalKeyException;

class DoShowSatisfactionOfAnimal extends Command<Hotel> {

    DoShowSatisfactionOfAnimal(Hotel receiver) {
        super(Label.SHOW_SATISFACTION_OF_ANIMAL, receiver);
        addStringField("id", Prompt.animalKey());
    }

    @Override
    protected final void execute() throws CommandException {
        try {
          _display.popup(_receiver.getAnimalSatisfaction(stringField("id")));
        } catch (hva.exceptions.UnknownAnimalKeyException e) {
          throw new UnknownAnimalKeyException(e.getKey());
        }
    }

}
