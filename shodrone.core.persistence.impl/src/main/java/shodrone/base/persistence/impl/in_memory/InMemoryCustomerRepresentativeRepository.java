package shodrone.base.persistence.impl.in_memory;

import java.util.List;
import java.util.Optional;

import eapli.framework.general.domain.model.EmailAddress;
import eapli.framework.infrastructure.authz.domain.model.Username;
import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.base.customer_representative.domain.CustomerRepresentative;
import shodrone.base.customer_representative.domain.RepresentativePhoneNumber;
import shodrone.base.customer_representative.domain.RepresentativeStatus;
import shodrone.base.customer_representative.repositories.CustomerRepresentativeRepository;

public class InMemoryCustomerRepresentativeRepository
    extends InMemoryDomainRepository<CustomerRepresentative, Long>
    implements CustomerRepresentativeRepository {

    // construtor vazio — InMemoryDomainRepository fornece-o automaticamente

    @Override
    public CustomerRepresentative save(final CustomerRepresentative entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Cannot save null");
        }
        return super.save(entity);
    }


    @Override
    public Optional<CustomerRepresentative> ofIdentity(final Long id) {
        return super.ofIdentity(id);
    }

    @Override
    public Optional<CustomerRepresentative> ofIdentity(RepresentativePhoneNumber nr) {
        return Optional.empty();
    }

    @Override
    public void deleteOfIdentity(RepresentativePhoneNumber nr) {

    }


    @Override
    public Optional<CustomerRepresentative> findById(Long id) {
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }


    @Override
    public List<CustomerRepresentative> findAllActive() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAllActive'");
    }


    @Override
    public List<CustomerRepresentative> findAllByStatus(RepresentativeStatus status) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAllByStatus'");
    }


    @Override
    public Object entityManager() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'entityManager'");
    }

    @Override
    public CustomerRepresentative findByEmail(EmailAddress email) {
        return null;
    }

}
