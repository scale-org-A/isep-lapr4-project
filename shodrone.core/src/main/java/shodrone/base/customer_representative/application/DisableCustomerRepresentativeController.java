package shodrone.base.customer_representative.application;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import shodrone.base.customer_representative.application.viadto.ListCustomerRepresentativeDTOService;
import shodrone.base.customer_representative.domain.CustomerRepresentative;
import shodrone.base.customer_representative.dto.CustomerRepresentativeDTO;
import shodrone.base.customer_representative.repositories.CustomerRepresentativeRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.Roles;

@UseCaseController
public class DisableCustomerRepresentativeController {

    private final AuthorizationService authz =
        AuthzRegistry.authorizationService();
    private final CustomerRepresentativeRepository repo =
        PersistenceContext.repositories().customerRepresentatives();

    private final ListCustomerRepresentativeDTOService listSvc =
        new ListCustomerRepresentativeDTOService();

    /**
     * @return todos os CustomerRepresentativeDTO (ativos e inativos)
     */
    public Iterable<CustomerRepresentativeDTO> allActiveCustomerRepresentatives() {
        return listSvc.allActiveCustomerRepresentatives();
    }

    /**
     * Desativa o representante identificado por repId.
     *
     * @param repId ID técnico do representante
     * @return o CustomerRepresentative desativado
     */
    public CustomerRepresentative disable(final Long repId) {
        // 1) autorização
        authz.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR, Roles.POWER_USER);

        CustomerRepresentative rep = repo.findById(repId)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "CustomerRepresentative não encontrado: ID = " + repId));

        rep.disable();

        return repo.save(rep);
    }
}
