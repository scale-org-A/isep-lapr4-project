package presentation.customer_management;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ListWidget;
import presentation.utils.Utils;
import shodrone.base.customer_representative.application.viadto.ListCustomerRepresentativeDTOService;
import shodrone.base.customer_representative.dto.CustomerRepresentativeDTO;

public class ListCustomerRepresentativesUI extends AbstractUI {
    private final ListCustomerRepresentativeDTOService controller = new ListCustomerRepresentativeDTOService();

    @Override
    protected boolean doShow() {
        String customerVAT = Utils.readLineFromConsole("Customer VAT");
        ListWidget<CustomerRepresentativeDTO> customerRepresentativeListWidget = new ListWidget<>("Customer Representatives", controller.activeRepsOfCustomer(customerVAT));
        customerRepresentativeListWidget.show();

        return true;
    }

    @Override
    public String headline() {
        return "List Show Requests";
    }
}
