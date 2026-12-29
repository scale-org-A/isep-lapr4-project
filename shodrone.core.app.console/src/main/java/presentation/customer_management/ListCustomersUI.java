package presentation.customer_management;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.presentation.console.AbstractListUI;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.visitor.Visitor;
import shodrone.base.customer.application.ListCustomersController;
import shodrone.base.customer.dto.CustomerDTO;
public class ListCustomersUI extends AbstractListUI<CustomerDTO> {
    private ListCustomersController ctrl = new ListCustomersController();

    @Override
    protected Iterable<CustomerDTO> elements() {
        // Create a new controller each time to ensure fresh data
        return ctrl.allCustomers();
    }

    @Override
    protected Visitor<CustomerDTO> elementPrinter() {
        return new CustomerDTOPrinter();
    }

    @Override
    protected String elementName() {
        return "Customer";
    }

    @Override
    protected String listHeader() {
        return String.format("#  %-15s%-30s%-30s%-30s", "USERNAME", "F. NAME", "L. NAME", "STATUS");
    }

    @Override
    protected String emptyMessage() {
        return "No data found.";
    }

    @Override
    public String headline() {
        return "List Customers";
    }
} 