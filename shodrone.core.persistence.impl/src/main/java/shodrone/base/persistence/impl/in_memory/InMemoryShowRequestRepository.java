package shodrone.base.persistence.impl.in_memory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.base.customer.domain.Customer;
import shodrone.base.showrequest.domain.ShowRequest;
import shodrone.base.showrequest.domain.ShowRequestId;
import shodrone.base.showrequest.repositories.ShowRequestRepository;

import java.util.Optional;

public class InMemoryShowRequestRepository extends InMemoryDomainRepository<ShowRequest, ShowRequestId> implements ShowRequestRepository {
    @Override
    public Iterable<ShowRequest> findByCustomer(Long customer) {
        return match(showRequest -> showRequest.getCustomer().getId().equals(customer));
    }

    @Override
    public Optional<ShowRequest> findById(String id) {
        return super.findById(new ShowRequestId(id));
    }
}
