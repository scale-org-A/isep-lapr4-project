package shodrone.base.customer_representative.application;

import eapli.framework.application.UseCaseController;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import jakarta.transaction.Transactional;
import shodrone.base.customer_representative.dto.CustomerRepresentativeDTO;
import shodrone.base.customer_representative.dto.CustomerRepresentativeDTOMapper;
import shodrone.base.customer_representative.application.viadto.ListCustomerRepresentativeDTOService;
import shodrone.base.customer_representative.domain.CustomerRepresentative;
import shodrone.base.customer_representative.repositories.CustomerRepresentativeRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.Roles;

@UseCaseController
public class EditCustomerRepresentativeController {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final CustomerRepresentativeRepository repo =
        PersistenceContext.repositories().customerRepresentatives();
    private final ListCustomerRepresentativeDTOService listSvc =
        new ListCustomerRepresentativeDTOService();
    private final CustomerRepresentativeDTOMapper dtoMapper =
        new CustomerRepresentativeDTOMapper();

    /**
     * Retorna todos os reps ativos como DTO.
     */
    public Iterable<CustomerRepresentativeDTO> allCustomerRepresentatives() {
        return listSvc.allCustomerRepresentatives();
    }

    /**
     * Edita apenas o e-mail e devolve o DTO atualizado.
     */
    @Transactional
    public CustomerRepresentativeDTO editEmail(final Long repId, final String rawEmail) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR, Roles.POWER_USER);

        CustomerRepresentative rep = repo.findById(repId)
            .orElseThrow(() -> new IllegalArgumentException(
               "Representative não encontrado: ID = " + repId));

        rep.editEmail(rawEmail);
        CustomerRepresentative saved = repo.save(rep);

        return dtoMapper.toDTO(saved);
    }

    /**
     * Edita apenas o telefone e devolve o DTO atualizado.
     */
    @Transactional
    public CustomerRepresentativeDTO editPhoneNumber(final Long repId, final String rawPhoneNumber) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR, Roles.POWER_USER);

        CustomerRepresentative rep = repo.findById(repId)
            .orElseThrow(() -> new IllegalArgumentException(
               "Representative não encontrado: ID = " + repId));

        rep.editPhoneNumber(rawPhoneNumber);
        CustomerRepresentative saved = repo.save(rep);

        return dtoMapper.toDTO(saved);
    }
}
