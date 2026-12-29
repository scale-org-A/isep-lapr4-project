package presentation.showrequest;

import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.presentation.console.AbstractUI;
import presentation.utils.Utils;
import shodrone.base.showrequest.application.CreateShowRequestController;
import shodrone.base.utils.Address;

import java.util.Date;

public class CreateShowRequestUI extends AbstractUI {
    private final CreateShowRequestController controller = new CreateShowRequestController();
    @Override
    protected boolean doShow() {
        String customerVAT = Utils.readLineFromConsole("Input the customer's VAT");
        Date date = Utils.readDateFromConsole("Input the date of the show request (dd-mm-yyyy)");
        Address location = Utils.readAddressFromConsole("Input the location of the show request");
        boolean hasStage = Utils.confirm("Does the show have a stage? (true/false)");
        String duration = Utils.readLineFromConsole("Input the duration of the show request (<number><h|m|s>)");
        String extraInfo = Utils.readLineFromConsole("Input any extra information regarding the location here");
        String description = Utils.readLineFromConsole("Input the show request description");
        int numberOfDrones = Utils.readIntegerFromConsole("Input the number of drones involved in the show request");
        controller.createShowRequest(description, numberOfDrones, date, location, hasStage, extraInfo, duration, customerVAT);
        return true;
    }

    @Override
    public String headline() {
        return "Create Show Request";
    }
}
