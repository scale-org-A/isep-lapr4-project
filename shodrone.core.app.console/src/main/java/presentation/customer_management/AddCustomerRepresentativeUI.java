package presentation.customer_management;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.base.customer.dto.CustomerDTO;
import shodrone.base.customer_representative.application.AddCustomerRepresentativeController;
import shodrone.base.customer_representative.domain.CustomerRepresentative;

import java.util.List;

public class AddCustomerRepresentativeUI extends AbstractUI {

    private final AddCustomerRepresentativeController ctrl;

    public AddCustomerRepresentativeUI() {
        ctrl = new AddCustomerRepresentativeController();
    }

    @Override
    public boolean doShow() {
        System.out.println("=== Add Customer Representative ===");
        try {
            String name = Console.readLine("Enter representative name: ");
            String phoneNumber = Console.readLine("Enter representative phone number: ");
            String email = Console.readLine("Enter representative email: ");
            String position = Console.readLine("Enter representative position: ");
            String password = Console.readLine("Enter representative password: ");
            String username= Console.readLine("Enter representative username: ");

            List<CustomerDTO> customers = ctrl.listCustomers();

            SelectWidget<CustomerDTO> selector = new SelectWidget<>("Select a customer to associate with this representative:", customers);
            selector.show();
            CustomerDTO selectedCustomer = selector.selectedElement();

            CustomerRepresentative savedRep = ctrl.addCustomerRepresentative(
                    name,
                    phoneNumber,
                    email,
                    password,
                    position,
                    selectedCustomer,
                    username
            );

            System.out.println("\nCustomer representative successfully added!");
            System.out.println("Representative ID: " + savedRep.identity());
            System.out.println("Name: " + savedRep.getRepName());
            System.out.println("Email: " + savedRep.getRepEmail());
            System.out.println("Position: " + savedRep.getRepPosition());
            System.out.println("Status: " + savedRep.getRepPosition());

            return true;
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public String headline() {
        return "Add Customer Representative";
    }
}