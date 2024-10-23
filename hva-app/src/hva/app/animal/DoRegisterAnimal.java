package hva.app.animal;


import hva.Hotel;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;


import hva.app.exceptions.DuplicateAnimalKeyException;


class DoRegisterAnimal extends Command<Hotel> {

    DoRegisterAnimal(Hotel receiver) {
        super(Label.REGISTER_ANIMAL, receiver);
        addStringField("id", Prompt.animalKey());
        addStringField("name", Prompt.animalName());
        addStringField("specieKey", Prompt.speciesKey());
        addStringField("habitatKey", hva.app.habitat.Prompt.habitatKey());
        addStringField("speciesName" , Prompt.speciesName());

    }

    @Override
    protected final void execute() throws CommandException {
        if(!_receiver.getSpecies().containsKey(stringField("specieKey"))){
                _receiver.registerSpecie(stringField("specieKey"), stringField("speciesName"));

        }
        try {
            _receiver.registerAnimal(
                stringField("id"),
                stringField("name"),
                stringField("specieKey"),
                stringField("habitatKey")
            );
        } catch (hva.exceptions.DuplicateAnimalKeyException e) {
            throw new DuplicateAnimalKeyException(e.getKey());
        }
    }
}
