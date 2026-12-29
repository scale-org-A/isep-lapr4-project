package presentation.showrequest;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ListWidget;
import eapli.framework.presentation.console.SelectWidget;
import presentation.utils.Utils;
import shodrone.base.showrequest.application.ListShowRequestsController;
import shodrone.base.showrequest.domain.ShowRequest;

public class ListShowRequestsUI extends AbstractUI {
    private final ListShowRequestsController controller = new ListShowRequestsController();

    @Override
    protected boolean doShow() {
        try {
            String customerVAT = Utils.readLineFromConsole("Customer VAT");
            ListWidget<ShowRequest> showRequestSelectWidget = new ListWidget<>("Show requests", controller.getShowRequestsByCustomer(customerVAT));
            showRequestSelectWidget.show();
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
        return false;
    }

    @Override
    public String headline() {
        return "List Show Requests";
    }
}
