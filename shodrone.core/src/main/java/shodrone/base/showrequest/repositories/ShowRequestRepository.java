package shodrone.base.showrequest.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.base.showrequest.domain.ShowRequest;
import shodrone.base.showrequest.domain.ShowRequestId;

import java.util.Optional;

public interface ShowRequestRepository extends DomainRepository<ShowRequestId, ShowRequest> {
    Iterable<ShowRequest> findByCustomer(final Long customer);
    
    /**
     * Finds a show request by its string ID.
     * 
     * @param id The string ID of the show request
     * @return An Optional containing the found show request, or empty if not found
     */
    Optional<ShowRequest> findById(String id);
}
