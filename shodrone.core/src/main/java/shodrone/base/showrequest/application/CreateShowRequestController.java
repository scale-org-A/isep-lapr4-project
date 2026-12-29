package shodrone.base.showrequest.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerVAT;
import shodrone.base.customer.repositories.CustomerRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.showrequest.domain.*;
import shodrone.base.showrequest.repositories.ShowRequestRepository;
import shodrone.base.user_management.domain.Roles;
import shodrone.base.utils.Address;

import java.util.Date;
import java.util.Optional;

/**
 * Controller responsible for creating new show requests in the system.
 *
 * This controller implements functionality for creating drone show requests
 * for customers. It ensures that only authorized users (CRM collaborators)
 * can create show requests and validates that the customer exists before
 * creating the request.
 *
 * The controller interacts with both the ShowRequestRepository and CustomerRepository
 * to retrieve and persist the necessary data.
 *
 * @author SHODrone Team
 */
public class CreateShowRequestController {
    private final AuthorizationService authz;
    private final ShowRequestRepository showRequestRepository;
    private final CustomerRepository customerRepository;

    /**
     * Constructs a new CreateShowRequestController with the required services and repositories.
     * The AuthorizationService is obtained from the AuthzRegistry, and the repositories
     * are obtained from the PersistenceContext.
     */
    public CreateShowRequestController() {
        this.authz = AuthzRegistry.authorizationService();
        this.showRequestRepository = PersistenceContext.repositories().showRequest();
        this.customerRepository = PersistenceContext.repositories().customers();
    }

    /**
     * Creates a new show request in the system for a specific customer.
     *
     * This method requires that the current authenticated user has the CRM_COLLABORATOR role.
     * It creates a new ShowRequest object with the provided parameters and persists it
     * to the repository.
     *
     * @param description The description of the drone show
     * @param date The date when the show should take place
     * @param location The address where the show will be performed
     * @param hasStage Whether the location has a stage available
     * @param extraIndications Any additional information about the show
     * @param duration The planned duration of the show
     * @param customerVAT The VAT of the customer requesting the show
     * @throws IllegalStateException if the current user doesn't have the required permissions
     * @throws IllegalArgumentException if no customer exists with the provided email address
     */
    public void createShowRequest(String description, int numberOfDrones, Date date, Address location, boolean hasStage, String extraIndications, String duration, String customerVAT) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR);

        Optional<Customer> customer = customerRepository.findCustomerByVAT(new CustomerVAT(customerVAT));
        if (customer.isEmpty()) {
            throw new IllegalArgumentException("Customer with VAT " + customerVAT + " does not exist.");
        }
        ShowRequest showRequest = new ShowRequest(description, numberOfDrones, date, location, hasStage, extraIndications, duration, customer.get());

        // Save the show request to the repository
        showRequestRepository.save(showRequest);
    }
}
