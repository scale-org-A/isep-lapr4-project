package presentation.customer_management;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import presentation.utils.Utils;
import shodrone.base.customer.application.AddCustomerController;
import shodrone.base.customer.domain.CustomerType;

import java.util.List;

/**
 * UI for registering a new customer and a customer representative.
 */
public class AddCustomerUI extends AbstractUI {

    private final AddCustomerController controller = new AddCustomerController();

    @Override
    protected boolean doShow() {
        System.out.println("=== Register New Customer ===");
        
        // Get customer information
        String name = Utils.readLineFromConsole("Customer Name:");
        String vatNumber = Utils.readLineFromConsole("VAT Number (European format, e.g., PT123456789):");
        String street = Utils.readLineFromConsole("Street Address:");
        String city = Utils.readLineFromConsole("City:");
        String state = Utils.readLineFromConsole("State:");
        String postalCode = Utils.readLineFromConsole("Postal Code:");
        String country = Utils.readLineFromConsole("Country:");
        
        // Select customer type from available options
        List<CustomerType> availableTypes = controller.getAllCustomerTypes();
        SelectWidget<CustomerType> typeSelector = new SelectWidget<>("Customer Type:", availableTypes);
        typeSelector.show();
        CustomerType type = typeSelector.selectedElement();
        if (type == null) {
            System.out.println("Customer type selection was cancelled. Using default: CREATED");
            type = CustomerType.CREATED;
        }

        // Get representative information
        System.out.println("\n=== Customer Representative Information ===");
        String repName = Utils.readLineFromConsole("Representative Name:");
        String repEmail = Utils.readLineFromConsole("Representative Email:");
        String repPhone = Utils.readLineFromConsole("Representative Phone Number:");
        String repPosition = Utils.readLineFromConsole("Representative Position:");
        String repPassword = Utils.readLineFromConsole("Representative Password:");
        String repUsername = Utils.readLineFromConsole("Representative Username:");
        
        try {
            controller.registerCustomerWithRepresentative(
                name, vatNumber, street, city, state, postalCode, country, type,
                repName, repEmail, repPhone, repPassword, repPosition, repUsername
            );
            System.out.println("\nCustomer and representative successfully registered!");
            return true;
        } catch (Exception e) {
            System.out.println("Error registering customer: " + e.getMessage());
            return false;
        }
    }

    @Override
    public String headline() {
        return "Register Customer";
    }
} 