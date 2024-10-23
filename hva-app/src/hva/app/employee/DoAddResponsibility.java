package hva.app.employee;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;

import hva.app.exceptions.NoResponsibilityException;

class DoAddResponsibility extends Command<Hotel> {

    DoAddResponsibility(Hotel receiver) {
        super(Label.ADD_RESPONSABILITY, receiver);
        addStringField("id", Prompt.employeeKey());
        addStringField("responsibility", Prompt.responsibilityKey());
    }

    @Override
    protected void execute() throws CommandException {
       try{
           _receiver.addResponsibility(stringField("id"), stringField("responsibility"));
       } catch (hva.exceptions.NoResponsibilityException e) {
           throw new NoResponsibilityException(e.getEmployeeKey(), e.getResponsibilityKey());
       }
    }

}
