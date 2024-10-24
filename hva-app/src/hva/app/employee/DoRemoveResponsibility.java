package hva.app.employee;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;

import hva.app.exceptions.NoResponsibilityException;

class DoRemoveResponsibility extends Command<Hotel> {

    DoRemoveResponsibility(Hotel receiver) {
        super(Label.REMOVE_RESPONSABILITY, receiver);
        addStringField("id", Prompt.employeeKey());
        addStringField("responsibility", Prompt.responsibilityKey());
    }

    @Override
    protected void execute() throws CommandException {
        try {
            _receiver.removeResponsibility(stringField("id"), stringField("responsibility"));
        } catch (hva.exceptions.NoResponsibilityException e) {
            throw new NoResponsibilityException(e.getEmployeeKey(), e.getResponsibilityKey());
        }
    }

}
