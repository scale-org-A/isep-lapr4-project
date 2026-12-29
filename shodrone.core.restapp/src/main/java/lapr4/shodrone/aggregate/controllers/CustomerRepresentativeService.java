package lapr4.shodrone.aggregate.controllers;

import org.springframework.stereotype.Service;
import shodrone.base.customer.dto.CustomerDTO;
import shodrone.base.customer_representative.application.AddCustomerRepresentativeController;
import shodrone.base.customer_representative.application.DisableCustomerRepresentativeController;
import shodrone.base.customer_representative.application.EditCustomerRepresentativeController;
import shodrone.base.customer_representative.domain.CustomerRepresentative;

import java.util.List;

/**
 * Aggregate controller for customer representative operations
 */
@Service
public class CustomerRepresentativeService {

    private final AddCustomerRepresentativeController addRepController;
    private final EditCustomerRepresentativeController editRepController;
    private final DisableCustomerRepresentativeController disableRepController;

    /**
     * Constructor with dependency injection
     */
    public CustomerRepresentativeService() {
        this.addRepController = new AddCustomerRepresentativeController();
        this.editRepController = new EditCustomerRepresentativeController();
        this.disableRepController = new DisableCustomerRepresentativeController();
    }

    /**
     * Get all customers
     * 
     * @return List of all customers
     */
    public List<CustomerDTO> getAllCustomers() {
        return addRepController.listCustomers();
    }

    /**
     * Add a new customer representative
     * 
     * @param name The name of the representative
     * @param phoneNumber The phone number of the representative
     * @param email The email of the representative
     * @param password The password for the representative
     * @param position The position of the representative
     * @param customer The customer to associate with the representative
     * @param username The username for the representative
     * @return The created customer representative
     */
    public CustomerRepresentative addRepresentative(String name, String phoneNumber, String email,
                                                  String password, String position, 
                                                  CustomerDTO customer, String username) {
        return addRepController.addCustomerRepresentative(
            name, phoneNumber, email, password, position, customer, username
        );
    }


    /**
     * Disable a customer representative
     * 
     * @param id The ID of the representative to disable
     * @return The disabled customer representative
     */
    public CustomerRepresentative disableCustomerRepresentative(Long id) {
        // Return a dummy representative since the core controller method is not available
        return disableRepController.disable(id);
    }

    public CustomerRepresentative editCustomerRepresentative(Long id, String name, String email, String phoneNumber, String position) {
        return null;
    }


}
