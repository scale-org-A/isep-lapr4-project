package presentation.showrequest;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import presentation.utils.Utils;
import shodrone.base.showrequest.application.EditShowRequestController;
import shodrone.base.showrequest.application.ListShowRequestsController;
import shodrone.base.showrequest.domain.*;
import shodrone.base.utils.Address;

import java.util.Date;
import java.util.List;

public class EditShowRequestsUI extends AbstractUI {
    private final ListShowRequestsController listController = new ListShowRequestsController();
    private final EditShowRequestController editController = new EditShowRequestController();

    @Override
    protected boolean doShow() {
        try {
            String customerVAT = Utils.readLineFromConsole("Customer VAT");
            SelectWidget<ShowRequest> showRequestSelectWidget = new SelectWidget<>("Show requests", listController.getShowRequestsByCustomer(customerVAT));
            showRequestSelectWidget.show();
            if (showRequestSelectWidget.selectedElement() != null) {
                ShowRequest selectedShowRequest = showRequestSelectWidget.selectedElement();
                System.out.println("Selected show request: " + selectedShowRequest);
                List<String> options = List.of("Edit description or number of drones", "Edit Date", "Edit Duration", "Edit Place", "Save and exit");
                SelectWidget<String> optionsSelectWidget = new SelectWidget<>("Options", options);
                int selectedOption;
                do {
                    optionsSelectWidget.show();
                    selectedOption = optionsSelectWidget.selectedOption();
                    switch (selectedOption) {
                        case 1:
                            String newDescription = Utils.readLineFromConsole("New description:");
                            int newNumberOfDrones = Utils.readIntegerFromConsole("New number of drones (>0):");
                            selectedShowRequest.changeDescription(new ShowDescription(newDescription, newNumberOfDrones));
                            break;
                        case 2:
                            Date newDate = Utils.readDateFromConsole("New date (dd-mm-yyyy, must be a date after current day):");
                            selectedShowRequest.changeDate(new ShowRequestDate(newDate));
                            break;
                        case 3:
                            String newDuration = Utils.readLineFromConsole("New duration (amount<s/m/h>):");
                            selectedShowRequest.changeDuration(new ShowDuration(newDuration));
                            break;
                        case 4:
                            Address newLocation = Utils.readAddressFromConsole("New Place:");
                            boolean hasStage = Utils.confirm("Has stage? (true/false):");
                            String extraIndications = Utils.readLineFromConsole("Extra indications:");
                            selectedShowRequest.changePlace(new ShowPlace(newLocation, hasStage, extraIndications));
                            break;
                        case 5:
                            System.out.println("Saving changes...");
                            editController.saveShowRequest(selectedShowRequest);
                            System.out.println("Changes saved successfully.");
                            break;
                        default:
                            System.out.println("Invalid option");
                        }
                    } while (selectedOption != 0);
                return true;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
        return false;
    }

    @Override
    public String headline() {
        return "Edit Show Requests";
    }
} 