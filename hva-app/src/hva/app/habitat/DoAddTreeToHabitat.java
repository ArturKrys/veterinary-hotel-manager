package hva.app.habitat;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;

import hva.app.exceptions.UnknownHabitatKeyException;
import hva.app.exceptions.DuplicateTreeKeyException;

class DoAddTreeToHabitat extends Command<Hotel> {

    DoAddTreeToHabitat(Hotel receiver) {
        super(Label.ADD_TREE_TO_HABITAT, receiver);
        addStringField("id", Prompt.habitatKey());
        addStringField("tree", Prompt.treeKey());
        addStringField("name", Prompt.treeName());
        addIntegerField("age", Prompt.treeAge());
        addIntegerField("cleaningDif", Prompt.treeDifficulty());
        addStringField("type", Prompt.treeType());

    }

    @Override
    protected void execute() throws CommandException {
        try{
            _receiver.addTreeToHabitat( stringField("id"),
                                        stringField("tree"),
                                        stringField("name"), 
                                        integerField("age"), 
                                        integerField("cleaningDif"), 
                                        stringField("type"));  
        } catch (hva.exceptions.UnknownHabitatKeyException e){
            throw new UnknownHabitatKeyException(e.getKey());            
        } catch (hva.exceptions.DuplicateTreeKeyException e) {
            throw new DuplicateTreeKeyException(e.getKey());
        }
    }

}
