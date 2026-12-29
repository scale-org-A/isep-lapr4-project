package shodrone.base.customer_representative.repositories;

import java.util.List;
import java.util.Optional;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.authz.domain.model.Username;
import shodrone.base.customer_representative.domain.CustomerRepresentative;
import shodrone.base.customer_representative.domain.RepresentativePhoneNumber;
import shodrone.base.customer_representative.domain.RepresentativeStatus;

public interface CustomerRepresentativeRepository
    extends DomainRepository<Long, CustomerRepresentative> {
    
     // EXISTENTES:
    Optional<CustomerRepresentative> ofIdentity(RepresentativePhoneNumber nr);
    void deleteOfIdentity(RepresentativePhoneNumber nr);

    // NOVO – procura pelo ID técnico (Long)
    Optional<CustomerRepresentative> findById(Long id);
    List<CustomerRepresentative>  findAllActive();
    List<CustomerRepresentative> findAllByStatus(RepresentativeStatus status);
    Object entityManager();
    CustomerRepresentative findByEmail(EmailAddress email);
}

