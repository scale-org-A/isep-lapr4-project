// File: shodrone/base/showproposal/application/AddFigureToProposalService.java
package shodrone.base.showproposal.application;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import eapli.framework.application.ApplicationService;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.figure.domain.Figure;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.showproposal.domain.DroneMapping;
import shodrone.base.showproposal.domain.FigureSP;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showproposal.repositories.ShowProposalRepository;
import shodrone.base.user_management.domain.Roles;

@ApplicationService
public class AddFigureToProposalService {

    private final AuthorizationService authz =
        AuthzRegistry.authorizationService();

    private final TransactionalContext txCtx =
        PersistenceContext.repositories().newTransactionalContext();
    private final ShowProposalRepository proposalRepo =
        PersistenceContext.repositories().showProposals(txCtx);

    /**
     * Adiciona as figuras na posição indicadad e retorna a proposta atualizada.
     */
    public ShowProposal addFigureToProposal(final ShowProposal proposal,
                                            final Map<Figure, List<DroneMapping>> mappingsByFigure,
                                            final int position) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR, Roles.POWER_USER);

        txCtx.beginTransaction();
        try {
            // Recarrega no mesmo contexto para ficar managed
            Optional<ShowProposal> opt = proposalRepo.findById(proposal.identity());
            ShowProposal managed = opt.orElseThrow(() ->
                new IllegalArgumentException("Proposal not found: " + proposal.identity())
            );

            int offset = 0;
            for (Map.Entry<Figure, List<DroneMapping>> entry : mappingsByFigure.entrySet()) {
                Figure fig = entry.getKey();
                List<DroneMapping> maps = entry.getValue();
                FigureSP fs = new FigureSP(fig, maps);
                managed.addFigureAtPosition(fs, position + offset++);
            }

            proposalRepo.save(managed);
            txCtx.commit();
            return managed;
        } catch (RuntimeException | Error e) {
            txCtx.rollback();
            throw e;
        }
    }

    public Iterable<Figure> listActiveFigures() {
        // Sem transação, apenas leitura
        return PersistenceContext.repositories().figure().findAllActiveFigures();
    }

    public Iterable<ShowProposal> listShowProposals() {
        return PersistenceContext.repositories().showProposals().findAll();
    }
}
