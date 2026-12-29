package lapr4.shodrone.aggregate.controllers;

import org.springframework.stereotype.Service;
import shodrone.base.customer.application.AddCustomerController;
import shodrone.base.customer.application.ListCustomersController;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerType;
import shodrone.base.customer.dto.CustomerDTO;

import java.util.List;

@Service
public class CustomerService {

    private final ListCustomersController listCustomersController;
    private final AddCustomerController registerCustomerController;


    /**
     * Constructor with dependency injection
     */
    public CustomerService() {
        this.listCustomersController = new ListCustomersController();
        this.registerCustomerController = new AddCustomerController();
    }

    /**
     * Get all customers
     * 
     * @return List of all customers as DTOs
     */
    public List<CustomerDTO> allCustomers() {
        return listCustomersController.allCustomers();
    }

    /**
     * Register a new customer
     * 
     * @param vat Customer VAT number
     * @param name Customer name
     * @param email Customer email
     * @param phone Customer phone
     * @param address Customer address in format "street,city,zipCode,country"
     * @return The created customer
     */
    public Customer registerCustomer(String vat, String name, String email, String phone, String address) {
        // Parse address components
        String[] addressParts = address.split(",");
        if (addressParts.length < 4) {
            throw new IllegalArgumentException("Address must be in format 'street,city,zipCode,country'");
        }
        
        String street = addressParts[0];
        String city = addressParts[1];
        String zipCode = addressParts[2];
        String country = addressParts[3];
        String state = addressParts.length > 4 ? addressParts[4] : ""; // Optional state
        
        // Default to INDIVIDUAL customer type
        return registerCustomerController.registerCustomer(
            name, vat, street, city, state, zipCode, country, CustomerType.valueOf("INDIVIDUAL")
        );
    }

    /**
     * Register a new customer with a representative
     * 
     * @param vat Customer VAT number
     * @param name Customer name
     * @param email Customer email
     * @param phone Customer phone
     * @param address Customer address in format "street,city,zipCode,country"
     * @param repName Representative name
     * @param repEmail Representative email
     * @param repPhone Representative phone
     * @param repPassword Representative password
     * @param repPosition Representative position
     * @param username Representative username
     * @return The created customer
     */
    public Customer registerCustomerWithRepresentative(
            String vat, String name, String email, String phone, String address,
            String repName, String repEmail, String repPhone, String repPassword, 
            String repPosition, String username) {
        
        // Parse address components
        String[] addressParts = address.split(",");
        if (addressParts.length < 4) {
            throw new IllegalArgumentException("Address must be in format 'street,city,zipCode,country'");
        }
        
        String street = addressParts[0];
        String city = addressParts[1];
        String zipCode = addressParts[2];
        String country = addressParts[3];
        String state = addressParts.length > 4 ? addressParts[4] : ""; // Optional state
        
        // Default to INDIVIDUAL customer type
        return registerCustomerController.registerCustomerWithRepresentative(
            name, vat, street, city, state, zipCode, country, CustomerType.valueOf("INDIVIDUAL"),
            repName, repEmail, repPhone, repPassword, repPosition, username
        );
    }

    /**
     * Get all available customer types
     * 
     * @return List of customer types
     */
    public List<CustomerType> getAllCustomerTypes() {
        return registerCustomerController.getAllCustomerTypes();
    }
}
