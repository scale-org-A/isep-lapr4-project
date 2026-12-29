package shodrone.base.customer.repositories;

import eapli.framework.general.domain.model.EmailAddress;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerVAT;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Customer entities.
 *
 * This interface defines operations for accessing and persisting Customer entities in the system.
 * It provides methods to find customers by various criteria, save customers, and retrieve
 * all customers in the system.
 *
 * @author SHODrone Team
 */
public interface CustomerRepository {
    /**
     * Finds a customer by their VAT.
     *
     * @param customerVAT The VAT of the customer to find
     * @return An Optional containing the customer if found, or empty if no customer has the given email
     */
    Optional<Customer> findCustomerByVAT(CustomerVAT customerVAT);
    /**
     * Retrieves all customers managed by a specific customer manager.
     *
     * @param CustomerManager The email address of the customer manager
     * @return A list of customers managed by the specified manager
     */
    List<Customer> customerListOfManager(EmailAddress CustomerManager);

    /**
     * Saves a customer entity to the repository.
     * If the customer already exists (has the same ID), it will be updated.
     * If the customer is new, it will be created.
     *
     * @param entity The customer entity to save
     * @return The saved customer entity (may have a generated ID if it was a new entity)
     */
    Customer save(Customer entity);

    /**
     * Finds a customer by their unique identifier.
     *
     * @param customerId The ID of the customer to find
     * @return The customer with the specified ID, or null if no customer is found
     */
    Customer findCustomerById(Long customerId);

    /**
     * Retrieves all customers in the system.
     *
     * @return A list of all customers
     */
    List<Customer> findAllCustomers();
}
