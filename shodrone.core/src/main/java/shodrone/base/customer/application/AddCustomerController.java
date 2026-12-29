package shodrone.base.customer.application;

import shodrone.base.customer.domain.*;
import shodrone.base.customer.repositories.CustomerRepository;
import shodrone.base.customer_representative.application.AddCustomerRepresentativeService;
import shodrone.base.infrastructure.persistence.PersistenceContext;

import java.util.Arrays;
import java.util.List;

/**
 * Controller for registering a new customer and a customer representative.
 * 
 * This controller implements the functionality required for customer registration
 * in the system. It handles the creation of customer entities with their basic
 * information such as name, VAT number, address, and type. The controller
 * interacts with CustomerRepository and AddCustomerRepresentativeService to accomplish
 * these tasks.
 * 
 * @author SHODrone Team
 */
public class AddCustomerController {

    private final CustomerRepository customerRepo;
    private final AddCustomerRepresentativeService repService;

    /**
     * Constructs a new AddCustomerController with the required repositories.
     * 
     * The repositories are obtained from the PersistenceContext, which provides
     * access to the customer and representative data stores.
     */
    public AddCustomerController() {
        this.customerRepo = PersistenceContext.repositories().customers();
        this.repService = new AddCustomerRepresentativeService();
    }

    /**
     * Get all available customer types defined in the system.
     * 
     * This method returns all possible values of the CustomerType enumeration,
     * which define the different categories of customers supported by the system.
     * Examples include individual clients, business clients, etc.
     * 
     * @return List of all CustomerType values
     */
    public List<CustomerType> getAllCustomerTypes() {
        return Arrays.asList(CustomerType.values());
    }

    /**
     * Register a new customer in the system with required information.
     * 
     * This method creates a new Customer entity using the provided information
     * and persists it to the repository. It uses the CustomerBuilder to construct
     * the customer object with proper validation of all fields.
     * 
     * @param name The name of the customer
     * @param vatNumber The VAT (tax) number of the customer
     * @param street The street address of the customer
     * @param city The city of the customer's address
     * @param state The state/province of the customer's address
     * @param postalCode The postal code of the customer's address
     * @param country The country of the customer's address
     * @param type The type of customer (e.g., individual, business)
     * @return The newly created Customer entity after being persisted to the repository
     * @throws IllegalArgumentException if any of the provided information is invalid
     * @deprecated Use registerCustomerWithRepresentative instead, as representatives are now required
     */
    @Deprecated
    public Customer registerCustomer(String name, String vatNumber, String street, String city, String state,
                                    String postalCode, String country, CustomerType type) {
        // Build and persist the customer
        CustomerBuilder builder = new CustomerBuilder();
        Customer customer = builder
                .withName(name)
                .withVAT(vatNumber)
                .withAddress(street, city, state, postalCode, country)
                .withType(type)
                .build();
        
        return customerRepo.save(customer);
    }

    /**
     * Register a new customer in the system with required information and a mandatory representative.
     * 
     * This method creates a new Customer entity using the provided information
     * and persists it to the repository. It also creates a customer representative
     * and associates it with the customer using the AddCustomerRepresentativeService.
     * 
     * @param name The name of the customer
     * @param vatNumber The VAT (tax) number of the customer
     * @param street The street address of the customer
     * @param city The city of the customer's address
     * @param state The state/province of the customer's address
     * @param postalCode The postal code of the customer's address
     * @param country The country of the customer's address
     * @param type The type of customer (e.g., individual, business)
     * @param repName The name of the representative
     * @param repEmail The email of the representative
     * @param repPhone The phone number of the representative
     * @param repPassword The password for the representative
     * @param repPosition The position of the representative
     * @param username The username of the representative
     * @return The newly created Customer entity after being persisted to the repository
     * @throws IllegalArgumentException if any of the provided information is invalid
     */
    public Customer registerCustomerWithRepresentative(String name, String vatNumber, 
                                    String street, String city, String state,
                                    String postalCode, String country, CustomerType type,
                                    String repName, String repEmail, String repPhone, 
                                    String repPassword, String repPosition,
                                    String username) {
        // Build and persist the customer
        CustomerBuilder builder = new CustomerBuilder();
        Customer customer = builder
                .withName(name)
                .withVAT(vatNumber)
                .withAddress(street, city, state, postalCode, country)
                .withType(type)
                .build();
        
        Customer savedCustomer = customerRepo.save(customer);
        
        // Use the AddCustomerRepresentativeService to create the representative and associate it with the customer
        repService.addCustomerRepresentativeToCustomer(
            repName, 
            repPhone, 
            repEmail, 
            repPassword, 
            repPosition, 
            savedCustomer,
            username
        );
        
        return savedCustomer;
    }
}
