package hva.app.employee;

import hva.Hotel;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;

import hva.app.exceptions.DuplicateEmployeeKeyException;

class DoRegisterEmployee extends Command<Hotel> {

    DoRegisterEmployee(Hotel receiver) {
        super(Label.REGISTER_EMPLOYEE, receiver);
        addStringField("id", Prompt.employeeKey());
        addStringField("name", Prompt.employeeName());
        addStringField("type", Prompt.employeeType());
    }

    @Override
    protected void execute() throws CommandException {
        String[] responsabilities = null;
        try{
            if(stringField("type").equals("VET")){
                _receiver.registerVeterinarian(stringField("id"), stringField("name"), responsabilities);
            } else if (stringField("type").equals("TRT")){
                _receiver.registerGroundskeeper(stringField("id"), stringField("name"), responsabilities);
            } else {
                System.out.println("Invalid employee type");
            }
        } catch (hva.exceptions.DuplicateEmployeeKeyException e) { 
            throw new DuplicateEmployeeKeyException(e.getKey());
        }

    }
}
