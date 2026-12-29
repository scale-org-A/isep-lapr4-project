package bootstrappers.demo;

import eapli.framework.actions.Action;
import eapli.framework.general.domain.model.EmailAddress;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shodrone.base.customer.application.AddCustomerController;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerType;

/**
 * Bootstrapper for registering sample customers in the system for testing purposes.
 */
public class CustomerBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(CustomerBootstrapper.class);
    
    private final AddCustomerController controller = new AddCustomerController();

    @Override
    public boolean execute() {
        // Register a few sample customers of different types
        registerRegularCustomer();
        registerVIPCustomer();
        registerBusinessCustomer();
        
        return true;
    }
    
    private Customer registerRegularCustomer() {
        final String name = "Regular Customer Ltd";
        final String vatNumber = "PT123456789";
        final String street = "123 Main Street";
        final String city = "Porto";
        final String state = "Porto";
        final String postalCode = "4000-123";
        final String country = "Portugal";
        final CustomerType type = CustomerType.REGULAR;
        
        try {
            Customer customer = controller.registerCustomer(
                name, vatNumber, street, city, state, postalCode, country, type);
            LOGGER.info("Registered regular customer: {}", name);
            return customer;
        } catch (Exception e) {
            LOGGER.error("Failed to register regular customer: {}", e.getMessage());
            return null;
        }
    }
    
    private Customer registerVIPCustomer() {
        final String name = "Premium Company SA";
        final String vatNumber = "PT987654321";
        final String street = "456 VIP Avenue";
        final String city = "Lisboa";
        final String state = "Lisboa";
        final String postalCode = "1000-456";
        final String country = "Portugal";
        final CustomerType type = CustomerType.VIP;
        
        try {
            Customer customer = controller.registerCustomer(
                name, vatNumber, street, city, state, postalCode, country, type);
            LOGGER.info("Registered VIP customer: {}", name);
            return customer;
        } catch (Exception e) {
            LOGGER.error("Failed to register VIP customer: {}", e.getMessage());
            return null;
        }
    }
    
    private Customer registerBusinessCustomer() {
        final String name = "Business Solutions Inc";
        final String vatNumber = "PT555666777";
        final String street = "789 Commerce Park";
        final String city = "Braga";
        final String state = "Braga";
        final String postalCode = "4700-789";
        final String country = "Portugal";
        final CustomerType type = CustomerType.CREATED;
        
        try {
            Customer customer = controller.registerCustomer(
                name, vatNumber, street, city, state, postalCode, country, type);
            LOGGER.info("Registered business customer: {}", name);
            return customer;
        } catch (Exception e) {
            LOGGER.error("Failed to register business customer: {}", e.getMessage());
            return null;
        }
    }
} 