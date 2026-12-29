package shodrone.base.customer_representative.application;

import shodrone.base.customer.dto.CustomerDTO;
import shodrone.base.customer_representative.domain.CustomerRepresentative;

import java.util.List;

/**
 * Controller for adding a customer representative to the system.
 *
 * This controller implements the functionality required for registering new customer
 * representatives in the system. It handles the creation of representative entities
 * and their association with customers. The controller delegates the business logic
 * to the AddCustomerRepresentativeService which manages the persistence operations
 * and user creation.
 *
 * The controller provides methods to list available customers and create new
 * customer representatives with proper validation of all fields.
 *
 * @author SHODrone Team
 */
public class AddCustomerRepresentativeController {

    private final AddCustomerRepresentativeService service;

    /**
     * Constructs a new AddCustomerRepresentativeController with the required service.
     *
     * Initializes the controller by creating a new AddCustomerRepresentativeService
     * which will be used to execute the business logic for representative management.
     */
    public AddCustomerRepresentativeController() {
        this.service = new AddCustomerRepresentativeService();
    }

    /**
     * Retrieves a list of all customers in the system.
     *
     * This method is typically used to populate selection lists in the UI,
     * allowing a user to select which customer the new representative will
     * be associated with.
     *
     * @return List of CustomerDTO objects representing all customers in the system
     */
    public List<CustomerDTO> listCustomers() {
        return service.listCustomers();
    }

    /**
     * Registers a new customer representative in the system and associates it with a customer.
     *
     * This method validates the provided information, creates a new CustomerRepresentative entity,
     * associates it with the specified customer, and also registers the representative as a
     * system user with appropriate permissions.
     *
     * @param repName The name of the representative
     * @param repPhoneNumber The phone number of the representative
     * @param repEmail The email address of the representative (will also be used as the username)
     * @param repPassword The password for the representative's system account
     * @param repPosition The position or job title of the representative within the customer organization
     * @param customer The customer to associate with this representative
     * @return The newly created CustomerRepresentative entity after being persisted
     * @throws IllegalArgumentException if any of the provided information is invalid
     */
    public CustomerRepresentative addCustomerRepresentative(String repName, String repPhoneNumber, String repEmail,
                                                            String repPassword, String repPosition, CustomerDTO customer, String username) {
        return service.addCustomerRepresentative(repName, repPhoneNumber, repEmail, repPassword, repPosition, customer, username);
    }
}