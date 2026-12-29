package shodrone.base.customer_representative.application.viadto;

import java.util.Optional;

import eapli.framework.application.ApplicationService;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.customer.domain.Customer;
import shodrone.base.customer.domain.CustomerVAT;
import shodrone.base.customer_representative.dto.CustomerRepresentativeDTOMapper;
import shodrone.base.customer.repositories.CustomerRepository;
import shodrone.base.customer_representative.dto.CustomerRepresentativeDTO;
import shodrone.base.customer_representative.repositories.CustomerRepresentativeRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.Roles;

@ApplicationService
public class ListCustomerRepresentativeDTOService {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final CustomerRepository custRepo = PersistenceContext.repositories().customers();
    private final CustomerRepresentativeRepository repRepo = PersistenceContext.repositories().customerRepresentatives();
    private final CustomerRepresentativeDTOMapper mapper = new CustomerRepresentativeDTOMapper();

    /**
     * @return apenas os CustomerRepresentativeDTO cujo status = ACTIVE
     */
    public Iterable<CustomerRepresentativeDTO> allActiveCustomerRepresentatives() {
        return mapper.toDTOList(repRepo.findAllActive());
    }

    /**
     * @return todos os CustomerRepresentativeDTO, independentemente do estado.
     */
    public Iterable<CustomerRepresentativeDTO> allCustomerRepresentatives() {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR, Roles.POWER_USER);
        return mapper.toDTOList(repRepo.findAll());
    }

    /**
     * Retorna todos os CustomerRepresentativeDTO para um dado VAT de cliente,
     * só os que estiverem activos.
     */
    public Iterable<CustomerRepresentativeDTO> activeRepsOfCustomer(final String vatStr) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.CRM_COLLABORATOR, Roles.POWER_USER);

        final CustomerVAT vat = CustomerVAT.valueOf(vatStr);
        final Optional<Customer> custOpt = custRepo.findCustomerByVAT(vat);
        if (custOpt.isEmpty()) {
            throw new IllegalArgumentException("Cliente com VAT " + vatStr + " não existe.");
        }

        return mapper.toDTOList(custOpt.get().getRepresentatives());
    }
}

