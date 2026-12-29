package shodrone.base.showproposal.application.controller;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.showproposal.application.services.AddDronesToProposalService;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.user_management.domain.Roles;

import java.util.Optional;

public class AddDronesToProposalController {
    private final AuthorizationService authService = AuthzRegistry.authorizationService();
    private final AddDronesToProposalService addDronesToProposalService = new AddDronesToProposalService();

    public Optional<ShowProposal> getProposalById(String proposalId) {
        authService.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR);
        return addDronesToProposalService.getProposalById(proposalId);
    }

    public Iterable<DroneModel> getAvailableDroneModels() {
        authService.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR);
        return addDronesToProposalService.getAvailableDroneModels();
    }

    public void saveProposal(ShowProposal proposal) {
        authService.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR);
        addDronesToProposalService.saveProposal(proposal);
    }
}
