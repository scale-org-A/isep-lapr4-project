package shodrone.base.showrequest.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.showrequest.domain.ShowRequest;
import shodrone.base.showrequest.repositories.ShowRequestRepository;
import shodrone.base.user_management.domain.Roles;

public class EditShowRequestController {
    private final AuthorizationService authz;
    private final ShowRequestRepository showRequestRepository;

    /**
     * Constructs a new CreateShowRequestController with the required services and repositories.
     * The AuthorizationService is obtained from the AuthzRegistry, and the repositories
     * are obtained from the PersistenceContext.
     */
    public EditShowRequestController() {
        this.authz = AuthzRegistry.authorizationService();
        this.showRequestRepository = PersistenceContext.repositories().showRequest();
    }

    public void saveShowRequest(ShowRequest showRequest) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR);

        // Save the show request to the repository
        showRequestRepository.save(showRequest);
    }
}
