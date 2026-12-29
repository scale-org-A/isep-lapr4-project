package shodrone.base.showproposal.application.controller;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.showproposal.domain.ShowProposalId;
import shodrone.base.showproposal.repositories.ShowProposalRepository;
import shodrone.base.user_management.domain.Roles;

public class CRMAcceptProposalController {
    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final ShowProposalRepository proposalRepository = PersistenceContext.repositories().showProposals();

    public boolean crmAcceptProposal(ShowProposalId showProposalId) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR);

        var proposal = proposalRepository.findById(showProposalId)
                .orElseThrow(() -> new IllegalArgumentException("Proposal not found"));

        if (proposal.isAcceptedByCRM()) {
            throw new IllegalStateException("Proposal is already accepted");
        }

        proposal.crmAcceptProposal();
        proposalRepository.save(proposal);
        return true;
    }
}
