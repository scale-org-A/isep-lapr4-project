package shodrone.base.showrequest.application;

import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerVAT;
import shodrone.base.customer.repositories.CustomerRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.showrequest.domain.ShowRequest;
import shodrone.base.showrequest.repositories.ShowRequestRepository;
import java.util.Optional;

/**
 * Controller responsible for retrieving show requests from the system.
 *
 * This controller implements functionality for listing show requests filtered by customer,
 * which is required for viewing and managing drone show requests in the application.
 * It interacts with both the ShowRequestRepository and CustomerRepository to retrieve
 * the necessary data.
 *
 * @author SHODrone Team
 */
public class ListShowRequestsController {
    private final ShowRequestRepository showRequestRepository;
    private final CustomerRepository customerRepository;

    /**
     * Constructs a new ListShowRequestsController with the required repositories.
     * The repositories are obtained from the PersistenceContext.
     */
    public ListShowRequestsController() {
        this.showRequestRepository = PersistenceContext.repositories().showRequest();
        this.customerRepository = PersistenceContext.repositories().customers();
    }

    /**
     * Retrieves all show requests associated with a specific customer.
     *
     * @param customerVat The VAT of the customer whose show requests are to be retrieved
     * @return An iterable collection of ShowRequest objects belonging to the specified customer
     * @throws IllegalArgumentException if no customer exists with the provided email address
     */
    public Iterable<ShowRequest> getShowRequestsByCustomer(String customerVat) {
        Optional<Customer> customer;
        try {
            customer = customerRepository.findCustomerByVAT(new CustomerVAT(customerVat));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid VAT format: " + customerVat, e);
        }
        if (customer.isEmpty()) {
            throw new IllegalArgumentException("Customer with VAT " + customerVat + " does not exist.");
        }
        return showRequestRepository.findByCustomer(customer.get().getId());
    }
}
